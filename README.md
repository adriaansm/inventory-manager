# inventory-manager
“Console-based inventory app with add, list, and search features. Future-ready for frameworks and databases.”

# How to run it 
Open the project in any IDE (e.g. IntelliJ, Eclipse, VS Code with Java extension)

# How it works
When you run the program, it show's you a menu you can choose any option typing "1,2,3 or 4" on the terminal. depending of what have you choosed it will show you this options.

* **1: You can add the amount of products you want and then it will ask you to type the Name, Quantity and Price of the product when you're finished, the amount of products and their characteristics will be saved in the class "Productos"**

* **2: If you choose the second option of the menu after you choosed the first one, it will show you the List which the products are saved. (If you choose this option first it will show you a message saying that there's no products)**

* **3: You can search and specific product typing the name and it will be shown if there's any**

* **4: You can exit que program typing this numbers on the menu after you finished**

# Files structure 
- `Inventory.java` → main class with menu logic
- `Producto.java` → model class representing products
- `README.md` → project documentation


# Future features.
- Replace menu conditionals with `switch` for cleaner code
- Add input validation (e.g. no negative numbers, invalid formats)
- Persist data to a database or file
- Develop REST API with Spring Boot

