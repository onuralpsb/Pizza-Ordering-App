# Pizza Ordering App

A Java Swing pizza-ordering application with live price calculation.

## Features
- Customer name and pizza quantity
- Optional toppings: cheese, mushrooms, olives, sucuk, peppers, and corn
- Optional home delivery
- Automatic total update
- Order confirmation and reset

## Price List
| Item | Price |
|---|---:|
| Base pizza | 200 ₺ |
| Cheese | 30 ₺ |
| Mushrooms | 25 ₺ |
| Olives | 20 ₺ |
| Sucuk | 40 ₺ |
| Peppers | 20 ₺ |
| Corn | 15 ₺ |
| Home delivery | 30 ₺ per order |

The base pizza and toppings are multiplied by the quantity. Delivery is charged once per order.

## Requirements
- Java JDK 8 or newer

## Run
```bash
javac PizzaOrderingApp.java
java PizzaOrderingApp
```
