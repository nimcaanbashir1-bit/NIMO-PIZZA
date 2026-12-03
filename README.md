# NIMO-PIZZA 🍕 – PIZZA-licious Point of Sale
 
A command-line **point of sale (POS) app** for PIZZA-licious, a custom pizza shop moving off paper orders. Customers build fully customized pizzas, add drinks and garlic knots, review the order at checkout, and get a receipt saved as a text file.
 
Built in Java for Year Up Capstone 2, using object-oriented design: an interface, abstract classes, inheritance and packages.
 
## Main features
 
- **Build your own pizza:** pick a crust (thin, regular, thick, cauliflower) and a size (8", 12", 16"), then add meats, cheeses, regular toppings, sauces and sides. Any topping can be ordered as extra.
- **Signature pizzas (bonus):** the Margherita and Veggie start with preset toppings. The customer can remove toppings or add more.
- **Stuffed crust** option on any pizza (+$2.00)
- **Drinks** (Small, Medium, Large, in 5 flavors) and **garlic knots**
- **Order screen** that lists items in the order they were added, with a running total
- **Checkout:** shows every item, its toppings and the total, then confirm or cancel
- **Receipts:** every confirmed order is saved to `receipts/yyyyMMdd-HHmmss.txt`
- **Order history:** every confirmed order is also added as one line to `receipts/orders.csv` (date, time, item counts, total, receipt file)
- **Input checks:** letters or out-of-range numbers re-prompt, and empty orders can't be checked out
 
## Pricing
 
| | 8" | 12" | 16" |
|---|---|---|---|
| Crust | $8.50 | $12.00 | $16.50 |
| Meat (extra) | $1.00 (+$0.50) | $2.00 (+$1.00) | $3.00 (+$1.50) |
| Cheese (extra) | $0.75 (+$0.30) | $1.50 (+$0.60) | $2.25 (+$0.90) |
| Regular toppings, sauces, sides | included | included | included |
 
Drinks: Small $2.00, Medium $2.50, Large $3.00. Garlic knots: $1.50. Stuffed crust: $2.00 (a price I chose, since the requirements don't set one).
 
## How to run
 
1. Clone the repo:
```
git clone <your-repo-url>
```
2. Open the `NIMO-PIZZA` folder in IntelliJ IDEA (Java 17 or newer).
3. Run `src/main/java/com/pluralsight/PizzaApp.java`.
4. Follow the menus. Receipts are saved in the `receipts` folder at the project root.
 
## Project structure
 
```
src/main/java/com/pluralsight
├── PizzaApp.java            starts the app
├── models/                  the data and business rules
│   ├── OrderItem            interface: anything with a price and description
│   ├── Order                holds items, totals them, builds the receipt text
│   ├── Pizza                crust, size, toppings, price
│   ├── SignaturePizza       abstract preset pizza (bonus)
│   ├── Margherita, Veggie   signature pizzas (bonus)
│   ├── Drink, GarlicKnots   other order items
│   └── Topping              abstract; Meat, Cheese, RegularTopping extend it
├── data/
│   ├── ReceiptWriter        saves receipts to files
│   └── OrderCsvWriter       appends every order to orders.csv
└── ui/
    └── UserInterface        all the menus and screens
```
 
## Class diagram
 
```mermaid
classDiagram
    direction TB
 
    class OrderItem {
        <<interface>>
        +getPrice() double
        +getDescription() String
    }
 
    class Pizza {
        -int size
        -String crust
        -boolean stuffedCrust
        -List~Topping~ toppings
        +addTopping(Topping topping) void
        +removeTopping(String name) boolean
        +getCrustPrice() double
        +getTitle() String
        +getPrice() double
        +getDescription() String
    }
 
    class Drink {
        -String size
        -String flavor
        +getPrice() double
        +getDescription() String
    }
 
    class GarlicKnots {
        +getPrice() double
        +getDescription() String
    }
 
    class Topping {
        <<abstract>>
        -String name
        -boolean extra
        +getName() String
        +isExtra() boolean
        +getPrice(int size)* double
    }
 
    class Meat {
        +getPrice(int size) double
    }
 
    class Cheese {
        +getPrice(int size) double
    }
 
    class RegularTopping {
        -String category
        +getPrice(int size) double
    }
 
    class Order {
        -List~OrderItem~ items
        -LocalDateTime orderTime
        +addItem(OrderItem item) void
        +getTotal() double
        +isValid() boolean
        +getDetails() String
        +getFileName() String
    }
 
    class ReceiptWriter {
        +saveReceipt(Order order) boolean
    }
 
    class OrderCsvWriter {
        +appendOrder(Order order) boolean
    }
 
    class UserInterface {
        -Scanner scanner
        -Order currentOrder
        +display() void
        -showOrderScreen() void
        -addPizza() void
        -addDrink() void
        -addGarlicKnots() void
        -checkout() void
    }
 
    class PizzaApp {
        +main(String[] args) void
    }
 
    class SignaturePizza {
        <<abstract>>
        -String name
    }
    class Margherita
    class Veggie
 
    OrderItem <|.. Pizza
    OrderItem <|.. Drink
    OrderItem <|.. GarlicKnots
 
    Topping <|-- Meat
    Topping <|-- Cheese
    Topping <|-- RegularTopping
 
    Pizza "1" o-- "*" Topping : has
    Order "1" o-- "*" OrderItem : has
 
    PizzaApp --> UserInterface : starts
    UserInterface --> Order : builds
    UserInterface --> ReceiptWriter : uses
    UserInterface --> OrderCsvWriter : uses
 
    Pizza <|-- SignaturePizza : bonus
    SignaturePizza <|-- Margherita
    SignaturePizza <|-- Veggie
```
 
### Design decisions
 
- **`OrderItem` interface:** `Pizza`, `Drink` and `GarlicKnots` all implement it, so `Order` keeps one list and totals it with a single loop. Adding a new menu item (like wings) wouldn't change `Order` at all.
- **Abstract `Topping` class:** every topping shares a name and an "extra" flag, but `Meat`, `Cheese` and `RegularTopping` each price themselves for the pizza's size.
- **Signature pizzas extend `Pizza`:** a Margherita *is a* pizza, so customers can still add and remove toppings on it.
- **One job per class:** `ReceiptWriter` only saves files, and `UserInterface` only handles input and output.
 
## Code I'm proud of
 
`Order.getTotal()` prices pizzas, drinks and garlic knots with one loop, because they all implement `OrderItem`:
 
```java
public double getTotal() {
    double total = 0;
    for (OrderItem item : items) {
        total += item.getPrice(); // works for any kind of OrderItem
    }
    return total;
}
```
 
## Screenshots
 
| Home screen | Building a pizza |
|---|---|
| ![Home screen](screenshots/home.png) | ![Building a pizza](screenshots/add-pizza.png) |
 
| Checkout | Receipt file |
|---|---|
| ![Checkout](screenshots/checkout.png) | ![Receipt](screenshots/receipt.png) |
 
## Future improvements
 
- A web or GUI front end so customers can order online
- Save orders to a database instead of text files
- More signature pizzas and a daily specials menu
