package Main;

import Config.config;
import java.util.Scanner;

public class main {

    // ====== VIEW USERS ======
    public static void viewUsers() {
        String Query = "SELECT * FROM tbl_users";
        String[] usersHeaders = {"ID", "Name", "Email", "Password", "Type", "Status"};
        String[] usersColumns = {"u_id", "u_name", "u_email", "u_pass", "u_type", "u_status"};
        config con = new config();
        con.viewUsers(Query, usersHeaders, usersColumns);
    }

    // ====== VIEW PRODUCT======
    public static void viewProduct() {
        String Query = "SELECT * FROM tbl_product";
        String[] productHeaders = {"ID", "Name", "Category", "Price"};
        String[] productColumns = {"p_id", "p_name", "p_category", "p_price"};
        config con = new config();
        con.viewProduct(Query, productHeaders, productColumns);
    }

    // ====== MANAGE PRODUCT ======
    public static void manageProduct(Scanner sc, config con) {
        int choice;
        do {
            System.out.println("\n--- MANAGE PRODUCT ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Product");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Back");
            System.out.println("------------------------");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String pname = sc.nextLine();
                    System.out.print("Enter Category: ");
                    String pcategory = sc.nextLine();
                    System.out.print("Enter Price: ");
                    String pprice = sc.nextLine();
                    
                    String sqlProd = "INSERT INTO tbl_product(p_name, p_category, p_price) VALUES (?, ?, ? )";
                    con.addProduct(sqlProd, pname, pcategory, pprice);
                    break;

                case 2:
                    viewProduct();
                    break;

                case 3:
                    viewProduct();
                    System.out.print("Enter ID to Update: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String nme = sc.nextLine();
                    System.out.print("Enter New Category: ");
                    String ncat = sc.nextLine();
                    System.out.print("Enter New Price: ");
                    String npr = sc.nextLine();
                    

                    sqlProd = "UPDATE tbl_product SET p_name = ?, p_category = ?, p_price = ? WHERE p_id = ?";
                    con.updateProduct(sqlProd , nme, ncat, npr,id);
                    break;

                case 4:
                    viewProduct();
                    System.out.print("Enter ID to Delete: ");
                    int delId = sc.nextInt();
                    String delSql = "DELETE FROM tbl_product WHERE p_id = ?";
                    con.deleteProduct(delSql, delId);
                    break;

                case 5:
                    System.out.println("Returning to previous menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    // ====== ADMIN DASHBOARD ======
    public static void adminDashboard(Scanner sc, config con) {
        int action;
        do {
            System.out.println("\n--- ADMIN DASHBOARD ---");
            System.out.println("1. Manage Product");
            System.out.println("2. View Users");
            System.out.println("3. Logout");
            System.out.println("-------------------------");
            System.out.print("Enter choice: ");
            action = sc.nextInt();

            switch (action) {
                case 1:
                    manageProduct(sc, con);
                    break;

                case 2:
                    viewUsers();
                    break;

                case 3:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        } while (action != 3);
    }

    // ====== CASHIER DASHBOARD ======
    public static void cashierDashboard(Scanner sc, config con) {
        int action;
        do {
            System.out.println("\n--- CASHIER DASHBOARD ---");
            System.out.println("1. Manage Product");
            System.out.println("2. Manage Sales");
            System.out.println("4. Logout");
            System.out.println("---------------------------");
            System.out.print("Enter choice: ");
            action = sc.nextInt();

            switch (action) {
                case 1:
                    manageProduct(sc, con);
                    break;

                case 2:
                    System.out.println("Manage Product  soon...");
                    break;

                case 3:
                    System.out.println("Manage Sales  soon...");
                    break;

                case 4:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (action != 4);
    }

    // ====== MAIN METHOD ======
    public static void main(String[] args) {
        config con = new config();
        con.connectDB();
        Scanner sc = new Scanner(System.in);

        int choice;
        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.println("=====================");
            
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter email: ");
                    String em = sc.next();
                    System.out.print("Enter password: ");
                    String pas = sc.next();

                    String qry = "SELECT * FROM tbl_users WHERE u_email = ? AND u_pass = ?";
                    java.util.List<java.util.Map<String, Object>> result = con.fetchUsers(qry, em, pas);

                    if (result.isEmpty()) {
                        System.out.println("INVALID CREDENTIALS");
                    } else {
                        java.util.Map<String, Object> user = result.get(0);
                        String stat = user.get("u_status").toString();
                        String type = user.get("u_type").toString();
                        if (stat.equalsIgnoreCase("Pending")) {
                            System.out.println("Account is Pending, Contact the Admin!");
                            break;
                        } else {
                            System.out.println("LOGIN SUCCESS!");

                            if(type.equals("Admin")){
                            System.out.println("\n---WELCOME TO ADMIN DASHBOARD---");
                            System.out.println("1. View Users");
                            System.out.println("2. Approve Accounts");
                            System.out.println("3. Manage Product");
                            System.out.println("4. Logout");
                            System.out.println("----------------------------------");
                            System.out.print("Enter choice: ");
                            int respo = sc.nextInt();
                                        
                            switch(respo){
                                case 1:
                                    viewUsers();
                                    ;
                                    
                             break;
                                    
                                                    
                                    
                                case 2:
                                viewUsers();
                                    System.out.print("Enter ID to Approve: ");
                                    int ids = sc.nextInt();
                                    
                                    String sql = "UPDATE tbl_users SET u_status = ? WHERE u_id = ?";
                                    con.updateRecord(sql, "Approved", ids);
                                        
                            break;
                            }
                            }else if(type.equals("Cashier")){
                             System.out.println("WELCOME TO Cashier DASHBOARD");
                            }   
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    String email;
                    while (true) {
                        System.out.print("Enter email: ");
                        email = sc.nextLine();

                        String checkQry = "SELECT * FROM tbl_users WHERE u_email = ?";
                        java.util.List<java.util.Map<String, Object>> exists = con.fetchUsers(checkQry, email);

                        if (exists.isEmpty()) {
                            break; 
                        } else {
                            System.out.println("Email already exists. Please use another email.");
                        }
                    }

                    System.out.print("Enter user Type (1 - Admin / 2 - Cashier): ");
                    int type = sc.nextInt();
                    sc.nextLine();
                    while (type < 1 || type > 2) {
                        System.out.print("Invalid. Choose 1 or 2: ");
                        type = sc.nextInt();
                        sc.nextLine();
                    }
                    String tp = (type == 1) ? "Admin" : "Cashier";

                    System.out.print("Enter password: ");
                    String pass = sc.nextLine();

                    String sql = "INSERT INTO tbl_users(u_name, u_email, u_pass, u_type, u_status) VALUES (?, ?, ?, ?, ?)";
                    con.addUsers(sql, name, email, pass, tp, "Pending");
                    System.out.println("Account registered. Waiting for admin approval.");
                    break;

                case 3:
                    System.out.println("Exiting system... Goodbye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
            }
        }
    }

 

