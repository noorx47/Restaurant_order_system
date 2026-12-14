# Restaurant Order System: Report Guide

This is a **plan** for your report, not the report itself. Write every section in your own words.

---

## How to run

IntelliJ: open the `RestaurantOrderSystem` folder and run `Main.java`.

Terminal:

```bash
cd ~/IdeaProjects/RestaurantOrderSystem
javac -d out src/*.java
java -cp out Main
```

Data is saved in `menu.txt` and `orders.txt` in the folder you run it from (created on the first run).

---

## Files (one class per file)

```
src/
├── Main.java          Console menu, reads user input
├── Restaurant.java    Holds the menu and orders, creates orders, sales total
├── FileManager.java   Saves and loads menu.txt and orders.txt
├── Saveable.java      Interface: toFileString()
├── MenuItem.java      Abstract parent class (id, name, price)
├── Food.java          extends MenuItem (vegetarian, spiceLevel)
├── Drink.java         extends MenuItem (sizeMl, alcoholic)
├── Dessert.java       extends MenuItem (hasNuts)
├── OrderItem.java     One line of an order: MenuItem + quantity
└── Order.java         Table, list of OrderItems, status, bill
```

## Class diagram (draw this in draw.io for the report)

```
              «interface»
               Saveable
            + toFileString()
             ▲           ▲
             │           │
  «abstract» MenuItem    Order ──has many──> OrderItem ──has a──> MenuItem
  - id, name, price      - orderId, tableNumber, status
  + getCategory()        + getTotal(), nextStatus(), printBill()
  + getDetails()
     ▲     ▲     ▲
     │     │     │
   Food  Drink  Dessert

  Main ──uses──> Restaurant ──uses──> FileManager
```

---

## Where each OOP principle is

| Principle | Where in the code |
|---|---|
| **Encapsulation** | All fields are `private` and used through getters; `setPrice()` only accepts a price above 0 |
| **Inheritance** | `Food`, `Drink` and `Dessert` extend `MenuItem` and call `super(id, name, price)` |
| **Polymorphism** | `showMenu()` loops over `ArrayList<MenuItem>` and calls `display()`; each item gives a different `getCategory()` and `getDetails()` |
| **Abstraction** | `MenuItem` is abstract (you can't create a plain MenuItem); `Saveable` interface |
| **Composition** | `Order` has an `ArrayList<OrderItem>`, `OrderItem` has a `MenuItem` |

---

## Report sections

### 1. Introduction
- Problem: small restaurants often take orders on paper, so orders get lost, bills are wrong, and there is no sales record.
- Mention your own kitchen work experience as the motivation.
- Objectives: manage the menu, take orders per table, track order status, calculate the bill with 19% VAT, save data to files, show a sales report.

### 2. System Architecture
- Console-based Java application.
- `Main` handles input and output, `Restaurant` holds the logic, `FileManager` handles the text files.
- Include the file list and class diagram above.
- Explain the file format, for example `FOOD;1;Butter Chicken;14.5;false;1` and `1001;5;PAID;1:2,5:1,8:1`.

### 3. Implementation
1. **Requirements**: what the program must do (the objectives).
2. **Design**: finding the classes (menu item, order, order item) and drawing the class diagram.
3. **Coding**: the order you built it in: MenuItem and its subclasses → OrderItem and Order → Restaurant → FileManager → Main.
4. **Testing**: a table with input, expected result and actual result, for example:
   - 2 x Butter Chicken → 29.00 EUR
   - Subtotal 38.50 → VAT 7.32 → Total 45.82
   - Typing `abc` as a choice → "Please enter a number"
   - Adding an item to a PAID order → error message
   - Restarting the program → the orders are still there
- Add 2–3 short code snippets (MenuItem, Food, `getTotal()`).

### 4. Results (screenshots)
- Main menu
- Menu list (Food, Drink and Dessert show different details)
- Creating an order and adding items
- The printed bill
- Status going PENDING → PREPARING → SERVED → PAID
- An error message for wrong input
- `menu.txt` and `orders.txt` opened in a text editor
- Sales report after restarting the program

### 5. Challenges and Solutions
| Challenge | Solution |
|---|---|
| Program crashed when letters were typed instead of numbers | `readNumber()` uses try/catch in a loop and asks again |
| Saving different item types in one file and loading them back as the right class | Each line starts with `FOOD`, `DRINK` or `DESSERT`, and loading uses if/else on that word |
| Orders only save item ids, not the whole item | Load the menu first, then find each item by id when loading orders |
| Loading a PAID order failed because items can only be added when PENDING | Add the items first, then set the status |
| A `;` in an item name would break the file | Names containing `;` are rejected |
| Same item added twice made two lines on the bill | `addItem()` checks if the item is already there and increases the quantity |

### 6. Conclusion and Future Work
- Summary: the objectives were met, OOP principles were used, and the data stays saved between runs.
- Future work: use a database (SQLite with JDBC), add a GUI (JavaFX or Swing), add a staff login with roles, split the bill, remove or edit menu items, add JUnit tests.
