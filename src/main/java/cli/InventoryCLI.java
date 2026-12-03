package cli;

import exception.*;
import model.Category;
import model.Product;
import model.StockMovement;
import model.Supplier;
import service.CategoryService;
import service.InventoryService;
import service.ProductService;
import service.SupplierService;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class InventoryCLI {

    private final CategoryService categoryService;
    private final InventoryService inventoryService;
    private final ProductService productService;
    private final SupplierService supplierService;

    private final Scanner scanner;



    public InventoryCLI(CategoryService categoryService, InventoryService inventoryService, ProductService productService, SupplierService supplierService){
        if (categoryService == null){
            throw new IllegalArgumentException("category Service cannot be null");
        }

        if (inventoryService == null){
            throw new IllegalArgumentException("Inventory Service cannot be null");
        }

        if (productService == null){
            throw new IllegalArgumentException("Product Service cannot be null");
        }

        if (supplierService == null){
            throw new IllegalArgumentException("Supplier Service cannot be null");
        }

        this.categoryService = categoryService;
        this.inventoryService = inventoryService;
        this.productService = productService;
        this.supplierService = supplierService;
        this.scanner = new Scanner(System.in);
    }

    private void displayMenu(){
        System.out.println("""
        ========== INVENTORY MANAGEMENT SYSTEM ==========
        1. Create Category
        2. List Categories
        3. Create Supplier
        4. List Suppliers
        5. Create Product
        6. List Products
        7. Stock In
        8. Stock Out
        0. Exit
        ==============================================""");
    }

    private boolean handleChoice(int choice){
        switch (choice){
            case 0 -> {
                System.out.println("Exiting Application");
                return false;
            }
            case 1 -> {
                createCategory();
                return true;
            }
            case 2 -> {
                listCategories();
                return true;
            }
            case 3 -> {
                createSupplier();
                return true;
            }
            case 4 -> {
                listSuppliers();
                return true;
            }
            case 5 -> {
                createProduct();
                return true;
            }
            case 6 -> {
                listProducts();
                return true;
            }
            case 7 -> {
                stockIn();
                return true;
            }
            case 8 -> {
                stockOut();
                return true;
            }
            default -> {
                System.out.println("Invalid choice");
                return true;
            }
        }
    }

    private void createCategory(){
        System.out.print("Enter category id: ");
        String categoryId = scanner.nextLine();

        System.out.print("Enter category name: ");
        String categoryName = scanner.nextLine();


        System.out.print("Want to provide a description : Y : N ");
        String choice = scanner.nextLine();

        String description = null;

        if (choice.equalsIgnoreCase("Y")){
            System.out.print("Enter category description : ");
            description = scanner.nextLine();
        }
        try{
            Category category = categoryService.createCategory(categoryId, categoryName, description);
            System.out.println("Category created successfully " + category);
        }
        catch (DuplicateCategoryException | IllegalArgumentException e){
            System.err.println("Error: " + e.getMessage());
        }

    }

    private void listCategories(){
        List<Category> categories = categoryService.findAll();

        if (categories.isEmpty()){
            System.out.println("No categories found.");
            return;
        }

        categories.forEach(System.out::println);
    }

    private void createSupplier(){
        System.out.print("Enter Supplier Id : ");
        String supplierId = scanner.nextLine();

        System.out.print("Enter Supplier name : ");
        String supplierName = scanner.nextLine();

        System.out.print("Enter Supplier Email : ");
        String supplierEmail = scanner.nextLine();

        System.out.print("Want to provide a phone number : Y : N  ");
        String choice = scanner.nextLine();

        String supplierPhone = null;

        if (choice.equalsIgnoreCase("y")){
            System.out.print("Enter Supplier Phone Number : ");
            supplierPhone = scanner.nextLine();
        }

        try{
            Supplier supplier = supplierService.createSupplier(supplierId, supplierName, supplierEmail, supplierPhone);
            System.out.println("Supplier created Successfully " + supplier);
        }
        catch (DuplicateSupplierException | IllegalArgumentException e){
            System.err.println("Error " + e.getMessage());
        }
    }

    private void listSuppliers(){
        List<Supplier> suppliers = supplierService.findAll();

        if (suppliers.isEmpty()){
            System.out.println("No suppliers found.");
            return;
        }

        suppliers.forEach(System.out::println);
    }

    private void createProduct(){
        System.out.print("Enter product Id : ");
        String productId = scanner.nextLine();

        System.out.print("Enter product sku : ");
        String productSku = scanner.nextLine();

        System.out.print("Enter product name : ");
        String productName = scanner.nextLine();

        System.out.print("Enter category id: ");
        String categoryId = scanner.nextLine();

        BigDecimal productPrice = readBigDecimal("Enter product price : ");

        int productQuantity = readInt("Enter product Quantity : ");

        int productReorderLevel = readInt("Enter product reorder level : ");

        try{
            Product product = productService.createProduct(productId, productSku, productName, categoryId, productPrice, productQuantity, productReorderLevel);
            System.out.println("Product created successfully " + product);
        }
        catch(DuplicateProductException | CategoryNotFoundException | IllegalArgumentException e){
            System.err.println("Error " + e.getMessage());
        }

    }

    private void listProducts(){
        List<Product> products = productService.findAll();

        if (products.isEmpty()){
            System.out.println("No products found.");
            return;
        }

        products.forEach(System.out::println);
    }

    private void stockIn(){
        System.out.print("Enter Movement Id : ");
        String movementId = scanner.nextLine();

        System.out.print("Enter product Id : ");
        String productId = scanner.nextLine();

        int amount = readInt("Enter stock In amount : ");

        try{
            StockMovement stockMovement = inventoryService.stockIn(movementId, productId, amount);
            System.out.println("Stock In successfully " + stockMovement);
        }
        catch (ProductNotFoundException | IllegalArgumentException e){
            System.err.println("Error " + e.getMessage());
        }

    }

    private void stockOut(){
        System.out.print("Enter Movement Id : ");
        String movementId = scanner.nextLine();

        System.out.print("Enter product Id : ");
        String productId = scanner.nextLine();

        int amount = readInt("Enter stock Out amount : ");

        try{
            StockMovement stockMovement = inventoryService.stockOut(movementId, productId, amount);
            System.out.println("Stock Out successfully " + stockMovement);
        }
        catch (ProductNotFoundException | IllegalArgumentException | InsufficientStockException  e){
            System.err.println("Error " + e.getMessage());
        }
    }

    private int readInt(String message){
        while (true){
            try{
                System.out.print(message);
                System.out.flush();
                return Integer.parseInt(scanner.nextLine().trim());
            }
            catch (NumberFormatException e){
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private BigDecimal readBigDecimal(String message){
        while (true){
            try{
                System.out.print(message);
                return new BigDecimal(scanner.nextLine().trim());
            }
            catch (NumberFormatException e){
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public void start(){
        try{
            boolean running = true;

            while (running){
                displayMenu();
                int choice = readInt("Enter choice:");
                running = handleChoice(choice);
            }
        }
        catch (NoSuchElementException e){
            System.err.println("Input closed. Exiting application.");
        }
    }
}
