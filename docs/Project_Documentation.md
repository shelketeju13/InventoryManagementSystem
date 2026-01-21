# Inventory Management System  
## Project Documentation

---

## 1. Project Overview

The **Inventory Management System** is a console-based Java application designed to manage products efficiently using the **Java Collections Framework**.  
The system supports inventory operations such as adding products, updating stock, sorting, searching, transaction tracking, low-stock alerts, and undo functionality.

This project focuses on **choosing the right data structure for the right operation** to achieve optimized performance and clean design.

---

## 2. Project Objectives

- To manage inventory using **unique product identifiers (SKU)**
- To apply **multiple Java collection types** effectively
- To implement **sorting and searching strategies**
- To maintain a **transaction history**
- To support **undo operations** for updates
- To analyze inventory using statistics

---

## 3. Technologies Used

| Technology | Description |
|----------|-------------|
| Java | Core programming language |
| Java Collections Framework | Efficient data storage and management |
| Object-Oriented Programming (OOP) | Encapsulation, abstraction, inheritance |
| Comparable & Comparator | Sorting mechanisms |

---

## 4. System Requirements

- JDK 8
- Java IDE(Spring Tool Suite)
- Operating System:Windows

---

## 5. System Architecture

The Inventory Management System follows a **layered and modular architecture**, separating responsibilities into distinct packages for better maintainability and scalability.

### Architectural Layers

1. **Presentation Layer**
   - `Main.java`
   - Handles user interaction through a menu-driven console interface

2. **Business Logic Layer**
   - `InventoryManagementSystem.java`
   - Implements inventory operations and business rules

3. **Data Model Layer**
   - `Product.java`
   - `Transaction.java`
   - Represents core data entities

4. **Utility Layer**
   - `InventoryUtils.java`
   - Provides reusable helper functions

### Architecture Characteristics
- Loose coupling between components
- High cohesion within packages
- Easy to extend and modify
- Clear separation of concerns

---

## 6. Code Structure Explanation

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

## Package Responsibilities

| Package / File | Responsibility |
|---------------|----------------|
| `model` | Core data entities |
| `comparators` | Custom sorting logic |
| `collections` | Inventory logic using collections |

---

## 7. Setup and Installation Instructions

### Prerequisites
- Java JDK 
- Java IDE (Spring Tool Suite)  
- Operating System: Windows 

### Installation Steps
1. Download or clone the project repository
2. Open the project folder `InventoryManagementSystem`
3. Ensure the directory structure is preserved
4. Navigate to the `src` directory

### Execution
1. Open the project
2. Locate Main.java
3. Run as Java Application

---

## 8. Collection Diagram

The **Collection Diagram** visually represents how Java collections are used within the system.

- `HashSet` → Product storage  
- `TreeSet` → Sorted view  
- `LinkedList` → Transactions  
- `Stack` → Undo operations  
- `Queue` → Low stock alerts  

Diagram File:
`docs/Collection_Diagram.png`

---

## 9. Technical Details

### Collection Types Used and Explanation

| Collection | Purpose | Reason for Choice |
|----------|--------|------------------|
| `HashSet<Product>` | Store products | Ensures unique SKU, O(1) lookup |
| `TreeSet<Product>` | Sorted display | Automatically sorted using Comparator |
| `LinkedList<Transaction>` | Transaction history | Fast insertion, ordered data |
| `Stack<Product>` | Undo operations | LIFO behavior |
| `Queue<Product>` | Low stock alerts | FIFO processing |

---

### Performance Characteristics

| Operation | Collection Used | Time Complexity |
|---------|----------------|----------------|
| Add Product | HashSet | O(1) |
| Search Product | HashSet | O(1) |
| Sort Products | TreeSet | O(n log n) |
| Add Transaction | LinkedList | O(1) |
| Undo Update | Stack | O(1) |
| Low Stock Alert | Queue | O(1) |

---

### Sorting Strategies

- **Natural Sorting**  
  Implemented using the `Comparable` interface (SKU-based sorting)

- **Custom Sorting**  
  Implemented using `Comparator` interface:
  - `NameComparator`
  - `PriceComparator`
  - `ValueComparator` (price × quantity)

Sorting is performed **dynamically** without modifying the original data structure.

---

### Architecture Design

- Layered package structure
- Loose coupling between logic and data
- Reusable utility methods
- Menu-driven interaction

---

## 10. User Manual

### Menu Options

1. Add Product
2. Update Quantity
3. View Products (Sorted)
4. Search Products
5. Low Stock Alerts
6. Transaction History
7. Inventory Statistics
8. Undo Last Update
9. Exit


### Add Product

**Purpose:**  
Add a new product to the inventory.

**Input Required:**
- SKU (unique)
- Name
- Category
- Price
- Quantity

**Result:**
- Product is added successfully
- Duplicate SKU entries are rejected

---

### Update Quantity

**Purpose:**  
Modify the stock quantity of an existing product.

**Input Required:**
- SKU
- New quantity

**Result:**
- Quantity updated successfully
- Transaction recorded in history
- Undo option becomes available

---

### View Products (Sorted)

**Purpose:**  
Display inventory products in sorted order.

**Sorting Options:**
- SKU
- Name
- Price
- Total Value (Price × Quantity)

**Result:**
- Products displayed in a tabular format

---

### Search Products

**Purpose:**  
Search for a product using its SKU.

**Input Required:**
- SKU

**Result:**
- Product details displayed if found
- Error message shown if product does not exist

---

### Low Stock Alerts

**Purpose:**  
Identify products with low stock levels.

**Condition:**  
- Quantity less than 10

**Result:**
- List of low-stock products displayed

---

### Transaction History

**Purpose:**  
View recent inventory transactions.

**Input Required:**
- Number of transactions to display

**Result:**
- Displays add and update operations with timestamps

---

### Inventory Statistics

**Purpose:**  
View summary statistics of the inventory.

**Displays:**
- Total number of products
- Total inventory value
- Category-wise inventory breakdown

---

### Undo Last Update

**Purpose:**  
Revert the most recent quantity update.

**Result:**
- Quantity restored to its previous value
- Only update operations can be undone

---

### Exit

**Purpose:**  
Close the application safely.

**Result:**
- Program terminates successfully

---


## 11. Technical Requirements

| Requirement | Implementation |
|-----------|----------------|
| HashSet usage | Unique product storage |
| TreeSet usage | Sorted product display |
| LinkedList usage | Transaction history |
| Stack usage | Undo functionality |
| Queue usage | Low stock alerts |
| Comparable | Natural product sorting |
| Comparator | Custom sorting |
| Generics | Reusable utility methods |

All technical requirements are fully implemented.

---

## 12. Testing Evidence

### Manual Testing Approach
The application was tested using menu-driven inputs.

### Sample Test Cases

| Test Case | Description | Result |
|----------|------------|--------|
| Add Product | Unique SKU | Passed |
| Add Product | Duplicate SKU | Passed |
| Update Quantity | Valid SKU | Passed |
| Sorting | Name / Price / Value | Passed |
| Search | Existing SKU | Passed |
| Low Stock | Quantity < 10 | Passed |
| Undo | Last update revert | Passed |

All test cases produced the expected output.

---

## 13. Conclusion

The **Inventory Management System** successfully meets all functional and technical requirements using optimized data structures and clean architecture.

### Key Highlights:
- Correct selection of data structures
- Efficient performance
- Modular design
- Real-world features
- Academic and industry relevance

This project demonstrates strong understanding of **Java, Collections Framework, and Object-Oriented Programming**, making it suitable for academic submission and professional evaluation.

---

## 14. Author

**Tejaswini Shelke**
