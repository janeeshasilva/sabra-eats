package com.example.sabra_eats.controller;

import com.example.sabra_eats.entity.Cart;
import com.example.sabra_eats.entity.MenuItem;
import com.example.sabra_eats.entity.Order;
import com.example.sabra_eats.entity.User;
import com.example.sabra_eats.repository.CartRepository;
import com.example.sabra_eats.repository.MenuItemRepository;
import com.example.sabra_eats.repository.OrderRepository;
import com.example.sabra_eats.service.TelegramService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CartController {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private TelegramService telegramService;

    // 1. Cart ekata item ekak add karanawa
    @GetMapping("/shop/{shopId}/item/{itemId}/addToCart")
    public String addToCart(@PathVariable("shopId") Long shopId,
                            @PathVariable("itemId") Long itemId,
                            HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        MenuItem menuItem = menuItemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid item Id:" + itemId));

        Cart cartItem = cartRepository
                .findByUserIdAndMenuItemId(user.getId(), menuItem.getItem_id());

        if (cartItem != null) {
            cartItem.setQuantity(cartItem.getQuantity() + 1);
        } else {
            cartItem = new Cart();
            cartItem.setUserId(user.getId());
            cartItem.setMenuItemId(menuItem.getItem_id());
            cartItem.setItemName(menuItem.getName());
            cartItem.setPrice(menuItem.getPrice());
            cartItem.setQuantity(1);
        }

        cartRepository.save(cartItem);
        return "redirect:/shop/" + shopId;
    }

    // 2. Cart page eka
    @GetMapping("/cart")
    public String viewCart(Model model, HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        List<Cart> cartItems = cartRepository.findByUserId(user.getId());

        double grandTotal = cartItems.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("total", grandTotal);
        return "cart";
    }

    // 3a. Checkout form eka
    @GetMapping("/cart/checkout")
    public String checkoutForm(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        List<Cart> cartItems = cartRepository.findByUserId(user.getId());
        if (cartItems.isEmpty()) {
            return "redirect:/cart";
        }

        addCheckoutModel(model, cartItems);
        model.addAttribute("phone", user.getPhone() == null ? "" : user.getPhone());
        model.addAttribute("address", "");
        return "checkout";
    }

    // 3b. Details check karala order eka hadanawa
    @Transactional
    @PostMapping("/cart/checkout")
    public String placeOrder(@RequestParam("phone") String phone,
                             @RequestParam("address") String address,
                             HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        List<Cart> cartItems = cartRepository.findByUserId(user.getId());
        if (cartItems.isEmpty()) {
            return "redirect:/cart";
        }

        String cleanPhone = phone.replaceAll("[\\s-]", "");
        String cleanAddress = address.trim();

        String error = null;
        if (!cleanPhone.matches("^(\\+94|0)\\d{9}$")) {
            error = "Enter a valid phone number, like 0771234567.";
        } else if (cleanAddress.length() < 5) {
            error = "Enter your full delivery address.";
        } else if (cleanAddress.length() > 300) {
            error = "Your address is too long. Keep it under 300 characters.";
        }

        if (error != null) {
            addCheckoutModel(model, cartItems);
            model.addAttribute("error", error);
            model.addAttribute("phone", phone);
            model.addAttribute("address", address);
            return "checkout";
        }

        StringBuilder msg = new StringBuilder("🍔 New Order!\nCustomer: " + user.getName()
                + "\nPhone: " + cleanPhone
                + "\nAddress: " + cleanAddress + "\n\n");
        double orderTotal = 0;

        for (Cart item : cartItems) {
            double lineTotal = item.getPrice() * item.getQuantity();

            Order order = new Order();
            order.setUserId(user.getId());
            order.setItemName(item.getItemName());
            order.setPrice(item.getPrice());
            order.setQuantity(item.getQuantity());
            order.setStatus("PENDING");
            order.setTotalPrice(lineTotal);
            order.setPhone(cleanPhone);
            order.setAddress(cleanAddress);
            orderRepository.save(order);

            msg.append(item.getItemName())
                    .append(" x").append(item.getQuantity())
                    .append(" = ").append(lineTotal).append("\n");
            orderTotal += lineTotal;
        }

        cartRepository.deleteAll(cartItems);

        msg.append("Total: Rs. ").append(orderTotal);
        telegramService.sendMessage(msg.toString());

        return "redirect:/cart?ordered=true";
    }

    private void addCheckoutModel(Model model, List<Cart> cartItems) {
        double total = cartItems.stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("total", total);
    }

    // 4. My Orders page eka
    @GetMapping("/orders")
    public String viewMyOrders(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");

        if (user != null) {
            List<Order> myOrders = orderRepository.findByUserId(user.getId());
            model.addAttribute("myOrders", myOrders);
            return "orders";
        } else {
            return "redirect:/login";
        }
    }

    // 5. Cart eken item ekak remove karanawa (own cart item witharai)
    @GetMapping("/cart/remove/{id}")
    public String removeFromCart(@PathVariable("id") Long id, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        cartRepository.findById(id)
                .filter(c -> c.getUserId().equals(user.getId()))
                .ifPresent(cartRepository::delete);

        return "redirect:/cart";
    }
}