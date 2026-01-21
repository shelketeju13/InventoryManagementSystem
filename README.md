# Inventory Management System  
**Java | Console-Based | Collections Framework**

---

## Project Overview
The **Inventory Management System** is a console-based Java application that manages products efficiently using the **Java Collections Framework** and **Object-Oriented Programming (OOP)** principles.

The system supports product management, sorting, searching, transaction tracking, low-stock alerts, and undo functionality.  
It is designed in a **modular, package-based structure** and demonstrates the practical use of multiple collection types.

---

## Objectives
- Maintain inventory with **unique product SKUs**
- Optimize operations using appropriate **Java collections**
- Provide sorted and searchable product views
- Track inventory updates using transaction history
- Implement undo functionality for critical updates
- Generate inventory statistics for analysis

---

## Features
- Add new products
- Update product quantity
- Search product by SKU
- View products sorted by:
  - SKU
  - Name
  - Price
  - Total Value
- Low stock alerts (quantity < 10)
- Transaction history
- Undo last update
- Inventory statistics

---

## Technologies & Concepts Used
- **Language:** Java  
- **Core Concepts:**  
  - Object-Oriented Programming (OOP)  
  - Java Collections Framework  
  - Comparable & Comparator  
  - Generics  
  - Package-based architecture  
- **Application Type:** Console-based

---

## Java Collections Used

| Collection | Purpose |
|----------|--------|
| `HashSet<Product>` | Stores unique products (no duplicate SKU) |
| `TreeSet<Product>` | Displays products in sorted order |
| `LinkedList<Transaction>` | Maintains transaction history |
| `Stack<Product>` | Supports undo functionality |
| `Queue<Product>` | Manages low stock alerts |

---

## Project Structure

```

InventoryManagementSystem/
│
├── README.md
│
├── src/
│   └── com/
│       └── inventory/
│
│           ├── Main.java
│           │
│           ├── model/
│           │   ├── Product.java
│           │   └── Transaction.java
│           │
│           ├── comparators/
│           │   ├── NameComparator.java
│           │   ├── PriceComparator.java
│           │   └── ValueComparator.java
│           │
│           └──collections/
│               └── InventoryManagementSystem.java
│                └── InventoryUtils.java
│           
├── data/
│   └── sample_data.txt
│
├── docs/
│   ├── project_documentation.md
│   └── Collection_Diagram.png

```

---

## Setup and Execution

1. Java JDK 8 or above
2. Any Java IDE (Spring Tool Suite)  
3. Download or clone the repository
4. Open the project folder `InventoryManagementSystem`
5. Ensure the directory structure is preserved
6. Navigate to the `src/com/inventory` folder
7. Locate `Main.java`
8. Run as Java Application

---

## Menu options

1. Add Product
2. Update Quantity
3. View Products (Sorted)
4. Search Products
5. Low Stock Alerts
6. Transaction History
7. Inventory Statistics
8. Undo Last Update
9. Exit

---

## Testing Details

The Inventory Management System was tested manually using a menu-driven approach.  
Different scenarios were executed to validate functionality, data integrity, and edge cases.

### Test Cases Table

| Test ID | Feature Tested | Input / Action | Expected Result | Actual Result |
|-------|---------------|---------------|----------------|---------------|
| T01 | Add Product | Unique SKU product | Product added successfully | ✅ Passed |
| T02 | Add Product | Duplicate SKU | Product rejected | ✅ Passed |
| T03 | Update Quantity | Valid SKU & quantity | Quantity updated | ✅ Passed |
| T04 | Update Quantity | Invalid SKU | Error message | ✅ Passed |
| T05 | View Sorted Products | Sort by Name | Products sorted alphabetically | ✅ Passed |
| T06 | View Sorted Products | Sort by Price | Products sorted by price | ✅ Passed |
| T07 | Search Product | Existing SKU | Product found | ✅ Passed |
| T08 | Search Product | Non-existing SKU | Product not found | ✅ Passed |
| T09 | Low Stock Alert | Quantity < 10 | Product listed in alerts | ✅ Passed |
| T10 | Transaction History | View last N records | Correct transactions shown | ✅ Passed |
| T11 | Undo Operation | Undo last update | Quantity reverted | ✅ Passed |
| T12 | Undo Operation | No updates available | Warning message shown | ✅ Passed |

---

## Collection Diagram Explanation

The **Collection Diagram** represents how different Java collection types are used inside the Inventory Management System to optimize performance and data handling.

### Collections Used and Purpose

| Collection Type | Class Used | Purpose |
|---------------|-----------|--------|
| `HashSet<Product>` | InventoryManagementSystem | Stores unique products using SKU |
| `TreeSet<Product>` | InventoryManagementSystem (temporary) | Displays products in sorted order |
| `LinkedList<Transaction>` | InventoryManagementSystem | Maintains transaction history |
| `Stack<Product>` | InventoryManagementSystem | Supports undo functionality |
| `Queue<Product>` | InventoryManagementSystem | Manages low stock alerts |

### Diagram Notes
- `HashSet` ensures **no duplicate SKUs**
- `TreeSet` uses **Comparable & Comparator**
- `LinkedList` preserves **transaction order**
- `Stack` follows **LIFO** for undo operations
- `Queue` follows **FIFO** for alert processing

The diagram is provided in:
`docs/Collection_Diagram.png`

---

## Conclusion

The **Inventory Management System** is a robust, console-based Java application that demonstrates the effective use of the **Java Collections Framework** and **Object-Oriented Programming principles**.

### Key Achievements:
- Efficient inventory management using multiple collection types
- Clean package-based project structure
- Real-world features such as undo operations and low stock alerts
- Flexible sorting using Comparable and Comparator
- Scalable and maintainable design

---

## Author

**Tejaswini Shelke**
