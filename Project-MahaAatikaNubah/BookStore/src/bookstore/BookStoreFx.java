/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package bookstore;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class BookStoreFx extends Application {
    private Bookstore bookstore = new Bookstore();
    private ObservableList<Book> books = FXCollections.observableArrayList();
    private TableView<Book> bookTable = new TableView<>();
    private User currentUser;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        setupBookTable();
        showLoginScreen(primaryStage);
    }

    private void setupBookTable() {
        TableColumn<Book, String> nameColumn = new TableColumn<>("Book Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        
        TableColumn<Book, Double> priceColumn = new TableColumn<>("Price ($)");
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceColumn.setStyle("-fx-alignment: CENTER-RIGHT;");
        
        bookTable.getColumns().addAll(nameColumn, priceColumn);
        bookTable.setItems(books);
    }

    private void showLoginScreen(Stage primaryStage) {
        Label userLabel = new Label("Username:");
        TextField usernameInput = new TextField();
        Label passLabel = new Label("Password:");
        PasswordField passwordInput = new PasswordField();
        Button loginButton = new Button("Login");

        loginButton.setOnAction(e -> {
            String username = usernameInput.getText();
            String password = passwordInput.getText();
            
            if (username.equals("admin") && password.equals("admin")) {
                currentUser = new Owner();
                showMainScreenOwner(primaryStage);
            } else {
                for (User user : bookstore.getUserList()) {
                    if (user.getUsername().equals(username) && user.getPassword().equals(password) && user instanceof Customer) {
                        currentUser = user;
                        showMainScreenCustomer(primaryStage);
                        return;
                    }
                }
                showAlert("Usrename or Password does not exist");
            }
        });

        VBox loginLayout = new VBox(10);
        loginLayout.getChildren().addAll(userLabel, usernameInput, passLabel, passwordInput, loginButton);
        loginLayout.setAlignment(Pos.CENTER);

        Scene loginScene = new Scene(loginLayout, 300, 200);
        primaryStage.setScene(loginScene);
        primaryStage.setTitle("Login");
        primaryStage.show();
    }

    private void showMainScreenOwner(Stage primaryStage) {
        books.setAll(bookstore.getBookList());
        primaryStage.setTitle("Bookstore Management");
        Button BookButton = new Button("Manage Books");
        Button CustomerButton = new Button("Manage Customers");
        Button logoutButton = new Button("Logout");
        logoutButton.setOnAction(e -> {
            currentUser = null;
            showLoginScreen(primaryStage);
        });
    
        BookButton.setOnAction(e -> showBookScreenOwner(primaryStage));
        CustomerButton.setOnAction(e -> showCustomerScreenOwner(primaryStage));
        VBox layout = new VBox(10);
        layout.getChildren().addAll(bookTable, logoutButton, CustomerButton, BookButton);
        layout.setAlignment(Pos.CENTER);

        Scene scene = new Scene(layout, 500, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void showBookScreenOwner(Stage primaryStage) {
        books.setAll(bookstore.getBookList());
        Label label = new Label("Book Management:");
        TextField bookNameInput = new TextField();
        bookNameInput.setPromptText("Book Name");
        TextField bookPriceInput = new TextField();
        bookPriceInput.setPromptText("Book Price");
        Button addButton = new Button("Add Book");
        Button removeButton = new Button("Remove Book");
        Button backButton = new Button("Back to Dashboard");
        backButton.setOnAction(e -> showMainScreenOwner(primaryStage));
        
        addButton.setOnAction(e -> {
            String name = bookNameInput.getText().trim();
            String priceText = bookPriceInput.getText().trim();
            
            if (name.isEmpty()) {
                showAlert("Please enter a book name");
                return;
            }
            
            try {
                double price = Double.parseDouble(priceText);
                if (price <= 0) {
                    showAlert("Price must be greater than 0");
                    return;
                }
                
                Book newBook = new Book(name, price);
                bookstore.addBook(newBook);
                books.add(newBook);
                bookNameInput.clear();
                bookPriceInput.clear();
                approved("Book added successfully!");
            } catch (NumberFormatException ex) {
                showAlert("Invalid price! Please enter a valid number.");
            }
        });

        removeButton.setOnAction(e -> {
            Book selectedBook = bookTable.getSelectionModel().getSelectedItem();
            if (selectedBook != null) {
                bookstore.getBookList().remove(selectedBook);
                
                bookstore.deleteBook(selectedBook.getName());
                books.remove(selectedBook);
                approved("The book '"+ selectedBook.getName()+"' has been removed successfully!");
            } else {
                showAlert("Please select a book to remove");
            }
        });
        
        VBox layout = new VBox(10);
        layout.getChildren().addAll(label, bookNameInput, bookPriceInput, 
            new HBox(10, addButton, removeButton), backButton, bookTable);
        Scene scene = new Scene(layout, 500, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void showCustomerScreenOwner(Stage primaryStage) {    
        ObservableList<User> customers = FXCollections.observableArrayList(
            bookstore.getUserList().stream()
                .filter(user -> user instanceof Customer)
                .toList()
        );
        
        TableView<User> customerTable = new TableView<>();
        TableColumn<User, String> nameCol = new TableColumn<>("Username");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("username"));
        customerTable.getColumns().add(nameCol);
        customerTable.setItems(customers);
        
        TextField customerNameInput = new TextField();
        customerNameInput.setPromptText("Username");
        TextField customerPassInput = new TextField();
        customerPassInput.setPromptText("Password");
        Button addCustomerButton = new Button("Add Customer");
        Button removeCustomerButton = new Button("Remove Selected");
        Button backButton = new Button("Back to Dashboard");
        backButton.setOnAction(e -> showMainScreenOwner(primaryStage));
        
        addCustomerButton.setOnAction(e -> {
            String username = customerNameInput.getText().trim();
            String password = customerPassInput.getText().trim();
            
            if (username.isEmpty() || password.isEmpty()) {
                showAlert("Please enter both username and password");
                return;
            }
            
            Customer newCustomer = new Customer(username, password);
            bookstore.getUserList().add(newCustomer);
            customers.add(newCustomer);
            approved("Customer added: " + username);
            customerNameInput.clear();
            customerPassInput.clear();
        });

        removeCustomerButton.setOnAction(e -> {
            User selected = customerTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                bookstore.getUserList().remove(selected);
                customers.remove(selected);
                approved("Customer removed: " + selected.getUsername());
            } else {
                showAlert("Please select the customer you want to remove");
            }
        });
        
        VBox layout = new VBox(10);
        layout.getChildren().addAll(
            new Label("Customer Management:"),
            customerNameInput, 
            customerPassInput,
            new HBox(10, addCustomerButton, removeCustomerButton),
            backButton,
            customerTable
        );
        Scene scene = new Scene(layout, 500, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }   
    
  private void showMainScreenCustomer(Stage primaryStage) {
    primaryStage.setTitle("Customer Home");
    
    Button buyButton = new Button("Buy Books");
    buyButton.setOnAction(e -> showBuyScreen(primaryStage));
    
    Button viewPurchasedButton = new Button("View Purchased Books");
    viewPurchasedButton.setOnAction(e -> showPurchasedBooksScreen(primaryStage));
    
    Button logoutButton = new Button("Logout");
    logoutButton.setOnAction(e -> {
        currentUser = null;
        showLoginScreen(primaryStage);
    });
    
    VBox layout = new VBox(10);
    layout.getChildren().addAll(
        new Label("Welcome, " + currentUser.getUsername()+"!"),
        buyButton,
        viewPurchasedButton,
        logoutButton
    );
    layout.setAlignment(Pos.CENTER);

    Scene scene = new Scene(layout, 400, 400);
    primaryStage.setScene(scene);
}
    
    private void showBuyScreen(Stage primaryStage) {
        books.setAll(bookstore.getBookList());
        
        if (currentUser instanceof Customer customer) {
            Label titleLabel = new Label("Available Books:");
            Button backButton = new Button("Back");
            backButton.setOnAction(e -> showMainScreenCustomer(primaryStage));
            
            Button purchaseButton = new Button("Purchase");
            purchaseButton.setOnAction(e -> {
                Book selectedBook = bookTable.getSelectionModel().getSelectedItem();
                if (selectedBook != null) {
                    customer.buyBook(selectedBook);
                    approved(String.format(
                        "Successfully purchased:\n%s\nPrice: $%.2f\nNew Points: %d",
                        selectedBook.getName(),
                        selectedBook.getPrice(),
                        customer.getPoints()
                    ));
                } else {
                    showAlert("Please select a book to purchase");
                }
            });
        
            VBox layout = new VBox(10);
            layout.getChildren().addAll(titleLabel, bookTable, purchaseButton, backButton);
            Scene scene = new Scene(layout, 500, 600);
            primaryStage.setScene(scene);
            primaryStage.show();
        }
    }
    private void showPurchasedBooksScreen(Stage primaryStage) {
    if (currentUser instanceof Customer customer) {
        // Create table for purchased books
        TableView<Book> purchasedTable = new TableView<>();
        
        TableColumn<Book, String> nameColumn = new TableColumn<>("Book Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        
        TableColumn<Book, Double> priceColumn = new TableColumn<>("Price");
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        
        purchasedTable.getColumns().addAll(nameColumn, priceColumn);
        purchasedTable.setItems(FXCollections.observableArrayList(customer.getPurchasedBooks()));
        
        // Points display
        Label pointsLabel = new Label("Your Points: " + customer.getPoints());
        Label statusLabel = new Label("Status: " + customer.getStatus().getClass().getSimpleName());
        
        Button backButton = new Button("Back");
        backButton.setOnAction(e -> showMainScreenCustomer(primaryStage));
        
        VBox layout = new VBox(10);
        layout.getChildren().addAll(
            new Label("Your Purchased Books:"),pointsLabel,statusLabel,purchasedTable,
            backButton
        );
        
        Scene scene = new Scene(layout, 500, 600);
        primaryStage.setScene(scene);
    }
}

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void approved(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}