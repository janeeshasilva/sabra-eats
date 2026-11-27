INSERT IGNORE INTO `menu_items` (`item_id`, `shop_id`, `item_name`, `price`, `is_available`) VALUES
(1, 1, 'Chicken Rice & Curry', 250, 1),
(2, 1, 'Egg Fried Rice', 300, 1),
(3, 1, 'Parotta with Gravy', 60, 1),
(5, 2, 'Chicken Burger', 350, 1),
(6, 2, 'Fruit Salad', 150, 1),
(7, 1, 'Koththu', 500, 1);

INSERT IGNORE INTO `orders` (`order_id`, `user_id`, `shop_id`, `total_price`, `status`, `order_time`, `item_name`, `price`, `quantity`) VALUES
(1, 2, NULL, 350, 'PENDING', '2026-07-09 10:01:20', 'Chicken Burger', 350, 1),
(2, 2, NULL, 150, 'PENDING', '2026-07-09 10:01:20', 'Fruit Salad', 150, 1),
(3, 2, NULL, 150, 'COOKING', '2026-07-09 10:01:20', 'Fruit Salad', 150, 1),
(4, 2, NULL, 350, 'COOKING', '2026-07-09 10:01:20', 'Chicken Burger', 350, 1),
(5, 2, NULL, 350, 'PENDING', '2026-07-09 11:56:01', 'Chicken Burger', 350, 1),
(6, 2, NULL, 150, 'PENDING', '2026-07-09 11:56:01', 'Fruit Salad', 150, 1);


INSERT IGNORE INTO `shops` (`shop_id`, `shop_name`, `owner_name`, `phone`, `location`, `image`) VALUES
(1, 'Matta Canteen', 'Asela Perera', '0711234567', 'Near the Play Ground', NULL),
(2, 'Samanala Lodge', 'Anura Silva', '0777654321', 'Near the Agree Faculty', NULL),
(6, 'Royal Box', NULL, NULL, 'Front the campus main gate', '1783530173820_OIP (2).webp');


INSERT IGNORE INTO `users` (`user_id`, `name`, `email`, `password`, `phone`, `role`) VALUES
(1, 'Janeesha', 'janeeshasilva@gmail.com', '0502', '0750855218', 'ADMIN'),
(2, 'janeesha hansaka', 'infodigitalmarket.lk@gmail.com', '0502', NULL, 'USER');

