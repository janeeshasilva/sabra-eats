INSERT IGNORE INTO `shops` (`shop_id`, `shop_name`, `location`, `image`) VALUES
(1, 'Matta Canteen', 'Near the Play Ground', 'matta.jpg'),
(2, 'Samanala Lodge', 'Near the Agree Faculty', 'samanala.jpg'),
(6, 'Royal Box', 'Front the campus main gate', 'royalbox.jpg');

INSERT IGNORE INTO `menu_items` (`item_id`, `shop_id`, `item_name`, `price`, `image`) VALUES
(1, 1, 'Chicken Rice & Curry', 250, 'rice.jpg'),
(2, 1, 'Egg Fried Rice', 300, 'fried-rice.jpg'),
(3, 1, 'Parotta with Gravy', 60, 'parata.jpg'),
(5, 2, 'Chicken Burger', 350, 'burger.jpg'),
(6, 2, 'Fruit Salad', 150, 'salad.jpg'),
(7, 1, 'Koththu', 500, 'kottu.jpg'),
(8, 1, 'Ice', 50, 'ice.jpg');

-- Aiven eke thiyena Fruit Salad row eka fix karanna (INSERT IGNORE eken update wenne nae)
UPDATE `menu_items` SET `image` = 'salad.jpg' WHERE `item_id` = 6;

INSERT IGNORE INTO `users` (`user_id`, `name`, `email`, `password`, `phone`, `role`) VALUES
(1, 'Janeesha', 'janeeshasilva@gmail.com', '0502', '0750855218', 'ADMIN'),
(2, 'janeesha hansaka', 'infodigitalmarket.lk@gmail.com', '0502', NULL, 'USER');