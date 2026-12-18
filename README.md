# Restaurant Order System

this is a  console application in Java for a small restaurant. It manages the menu, takes orders, tracks each order until it is paid and prints bills.

## Features

- It shows the menu with food, drinks and desserts
- Create an order for a table and choose a waiter
- Add items to an order and print the bill
- Move an order from PENDING to PREPARING, SERVED and PAID
- Cancel an order that is not paid yet
- Add menu items, change prices and remove items
- Check the customer's age before adding alcohol
- Show the staff list and a sales report with sales per waiter
- Save the menu and orders in text files

## How to run

Firstly You need a Java JDK and IntelliJ IDEA or another IDE which supports Java
**Terminal (macOS or windows):**

```bash
git clone https://github.com/noorx47/Restaurant_order_system.git
cd Restaurant_order_system
```

Type the number of an option and press Enter. Type `0` to exit.

The program creates `menu.txt` on the first run and saves orders in `orders.txt`. Delete both files to start again with the default menu.

## Classes

| File | Purpose |
| --- | --- |
| `Main` | Console menu and user input |
| `Restaurant` | Menu, orders, staff and sales |
| `FileManager` | Saves and loads the text files |
| `Saveable` | Interface for objects that are saved to a file |
| `MenuItem` | Abstract class for all menu items |
| `Food`, `Drink`, `Dessert` | Types of menu items |
| `Order` | Table, waiter, status, items and bill |
| `OrderItem` | One item in an order with quantity and price |
| `Employee` | Abstract class for all staff |
| `Waiter`, `Chef` | Types of employees |




