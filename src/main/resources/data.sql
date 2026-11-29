INSERT IGNORE INTO `menu_items` (`item_id`, `shop_id`, `item_name`, `price`, `image`) VALUES
(1, 1, 'Chicken Rice & Curry', 250, 'rice.jpg'),
(2, 1, 'Egg Fried Rice', 300, 'fried-rice.jpg'),
(3, 1, 'Parotta with Gravy', 60, 'parata.jpg'),
(5, 2, 'Chicken Burger', 350, 'burger.jpg'),
(6, 2, 'Fruit Salad', 150, 'friutsalad.jpg'),
(7, 1, 'Koththu', 500, 'kottu.jpg');
(8, 1, 'Ice', 50, 'ice.jpg');


INSERT IGNORE INTO `orders` (`order_id`, `user_id`, `item_name`, `price`, `quantity`, `status`, `total_price`) VALUES
(1, 2, 'Chicken Burger', 350, 1, 'PENDING', 350),
(2, 2, 'Fruit Salad', 150, 1, 'PENDING', 150),
(3, 2, 'Fruit Salad', 150, 1, 'COOKING', 150),
(4, 2, 'Chicken Burger', 350, 1, 'COOKING', 350),
(5, 2, 'Chicken Burger', 350, 1, 'PENDING', 350),
(6, 2, 'Fruit Salad', 150, 1, 'PENDING', 150);

INSERT IGNORE INTO `shops` (`shop_id`, `shop_name`, `location`, `image`) VALUES
(1, 'Matta Canteen', 'Near the Play Ground', 'matta.jpg'),
(2, 'Samanala Lodge', 'Near the Agree Faculty', 'samanala.jpg'),
(6, 'Royal Box', 'Front the campus main gate', 'royalbox.jpg');

INSERT IGNORE INTO `users` (`user_id`, `name`, `email`, `password`, `phone`, `role`) VALUES
(1, 'Janeesha', 'janeeshasilva@gmail.com', '0502', '0750855218', 'ADMIN'),
(2, 'janeesha hansaka', 'infodigitalmarket.lk@gmail.com', '0502', NULL, 'USER');