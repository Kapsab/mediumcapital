/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mediumcapitalapp;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import javafx.animation.FadeTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.util.Duration;
import mediumcapitalapp.MediumCapitalApp;

/**
 * FXML Controller class
 *
 * @author Chikumbi Bwalya
 */
public class BankingExpensingController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    private ComboBox searchClients;
    @FXML
    private Button startBtn;
    @FXML
    private Label pageTitle;
    @FXML
    private TableView clientsTable;
    @FXML
    private TableColumn dateCol;
    @FXML
    private TableColumn amountCol;
    @FXML
    private TableColumn expenseCol;
    @FXML
    private TableColumn transferCol;
    @FXML
    private TableColumn descripCol;
    @FXML
    WebView webView;
    @FXML
    WebEngine webEngine;

    TextField amountField = new TextField();
    TextArea descripField = new TextArea();
    ComboBox<String> expenseList = new ComboBox<>();
    ComboBox<String> accountList = new ComboBox();
    RadioButton chequeBtn = new RadioButton();
    RadioButton moneyBtn = new RadioButton();
    RadioButton transferBtn = new RadioButton();
    DatePicker createDateField = new DatePicker();
    ToggleGroup tGroup = new ToggleGroup();
    Tooltip toolTip = new Tooltip();

    @FXML
    public void handleExpenseBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {

        try {
            Dialog dialog = new Dialog();
            dialog.setTitle("New Expensing Details");

            ButtonType loginButtonType = new ButtonType("Expense", ButtonBar.ButtonData.OK_DONE);
            ButtonType closeButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
            dialog.getDialogPane().getButtonTypes().addAll(loginButtonType, closeButton);

            GridPane grid = new GridPane();
            grid.setHgap(6);
            grid.setVgap(6);
            grid.setPadding(new Insets(20, 10, 10, 10));
            HBox hbox = new HBox();
            hbox.setSpacing(20);

            expenseList.setPromptText("Select type");
            expenseList.setPrefWidth(240);
            ObservableList<String> options = FXCollections.observableArrayList("Office rent", "Salaries", "NAPSA",
                    "Withholding Tax", "Pay As You Earn(PAYE)", "Turnover Tax",
                    "Corporate Tax", "Internet", "Telephone and Talktime", "Office Supplies",
                    "Fuel", "Vehicle Expenses", "Lease Rentals", "Staff welfare",
                    "Travel", "Marketing", "Legal", "Consultancy",
                    "Printing and Stationery", "Bank Charges", "Depreciation",
                    "Board Expenses", "Cleaning", "Loan Loss Provision",
                    "Interest Expense", "Equipment", "Insurance", "Loan Insurance", "Medical", "Provision", "Placement principle", "placement interest");
            expenseList.getItems().addAll(options.sorted());
            expenseList.setTooltip(new Tooltip());
            //expenseList.setEditable(true);
            //expenseList.setStyle("-fx-border-color: rgb(0, 180, 0)");
            grid.add(expenseList, 1, 1);

            /*accountList.setPromptText("Select type");
            accountList.setPrefWidth(240);
            ObservableList<String> opts = FXCollections.observableArrayList("Admin", "Operations", "Petty Cash", "Dollar", "Kwacha", "Rand");
            accountList.getItems().addAll(opts);
            grid.add(accountList, 1, 2);*/
            createDateField.setPromptText("dd/mm/yyyy");
            createDateField.setPrefWidth(240);
            createDateField.setValue(LocalDate.now());
            grid.add(createDateField, 1, 2);

            amountField.setPromptText("Amount");
            amountField.setPrefWidth(240);
            grid.add(amountField, 1, 3);

            descripField.setPromptText("Use of this expense");
            descripField.setPrefWidth(240);
            descripField.setWrapText(true);
            grid.add(descripField, 1, 4, 2, 3);

            moneyBtn.setText("Cash");
            moneyBtn.setUserData("Cash");
            moneyBtn.setToggleGroup(tGroup);
            chequeBtn.setText("Cheque");
            chequeBtn.setUserData("Cheque");
            chequeBtn.setToggleGroup(tGroup);
            transferBtn.setText("Transfer");
            transferBtn.setUserData("Transfer");
            transferBtn.setToggleGroup(tGroup);

            Label custLabel = new Label("New Expenses Form");
            custLabel.setFont(Font.font("Comic Sans MS", 16));
            //custLabel.setEffect("DropShadow");
            custLabel.setTextFill(Color.web("#006400"));

            grid.add(custLabel, 0, 0, 2, 1);
            grid.add(new Label("Expense:"), 0, 1);
        
            grid.add(new Label("Date:"), 0, 2);
            grid.add(new Label("Amount:"), 0, 3);
            grid.add(new Label("Description:"), 0, 4);
            hbox.getChildren().addAll(moneyBtn, chequeBtn, transferBtn);
            grid.add(hbox, 1, 7, 2, 1);

            dialog.getDialogPane().setContent(grid);
            Platform.runLater(() -> expenseList.requestFocus());
            dialog.showAndWait();

            new ComboBoxAutoComplete<String>(expenseList);
            
            if (isInputValid()) {
                double total = 0, total1 = 0, totals=0;
                String myName = expenseList.getSelectionModel().getSelectedItem();

                Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
                try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

                    PreparedStatement ps1 = conn.prepareStatement(
                            "Select sum(amount) from alltrans where acc=?");
                    ps1.setString(1, myName);
                    ResultSet rs1 = ps1.executeQuery();
                    while (rs1.next()) {
                        total = Double.parseDouble(rs1.getString(1));   // = -15,000
                    }
                    
                    PreparedStatement ps2 = conn.prepareStatement(
                            "Select sum(amount) from alltrans where trans=?");
                    ps2.setString(1, "expense");
                    ResultSet rs2 = ps2.executeQuery();
                    while (rs2.next()) {
                        totals = Double.parseDouble(rs2.getString(1));   // = -15,000
                    }
                    //******select placer
                    PreparedStatement ps = conn.prepareStatement("Select sum(amount) from alltrans where paidby=?");
                    ps.setString(1, "placer");
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) {
                        total1 = Double.parseDouble(rs.getString(1));   // => 100,000 - 15,000 = 85,000
                    }

                    PreparedStatement pst1 = conn.prepareStatement(
                            "Insert into admins (transdate, initbalance, principle, interest, description) values (?,?,?,?,?)");
                    pst1.setString(1, createDateField.getValue().format(DateTimeFormatter.ISO_DATE));
                    pst1.setDouble(2, total1); //this is interesting/////////////
                    pst1.setDouble(3, -Double.parseDouble(amountField.getText()));
                    pst1.setDouble(4, 0);
                    pst1.setString(5, descripField.getText());
                    pst1.executeUpdate();

                    PreparedStatement pst = conn.prepareStatement(
                            "Insert into allexpenses(expensename, expensedate, initbalance, amount, description, transactiontype) values (?,?,?,?,?,?)");
                    pst.setString(1, myName);
                    pst.setString(2, createDateField.getValue().format(DateTimeFormatter.ISO_DATE));
                    pst.setDouble(3, -total);
                    pst.setDouble(4, Double.parseDouble(amountField.getText()));
                    pst.setString(5, descripField.getText());
                    pst.setString(6, tGroup.getSelectedToggle().getUserData().toString());
                    pst.executeUpdate();
                    
                    total = -Double.parseDouble(amountField.getText()); //*** BECOMES NEGATIVE

                    PreparedStatement pst2 = conn.prepareStatement("Insert into alltrans(amount, paidby, acc, trans) values (?,?,?,?)");
                    pst2.setDouble(1, total);
                    pst2.setString(2, "placer");
                    pst2.setString(3, myName);
                    pst2.setString(4, "expense");
                    pst2.executeUpdate();

                    conn.commit();
                    conn.close();

                    amountField.setText("");
                    descripField.setText("");
                    expenseList.getItems().clear();
                    accountList.getItems().clear();

                    Alert alert = new Alert(AlertType.ERROR);
                    alert.initOwner(null);
                    alert.setTitle("Creating an Expense");
                    alert.setHeaderText("An Expense was made successful.");
                    alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
                    alert.showAndWait();

                }
            }
        } catch (Exception e) {

            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
                PreparedStatement pst1 = conn.prepareStatement("Insert into alltrans (amount, paidby) values (?,?)");
                pst1.setString(1, "0.0");
                pst1.setString(2, "placer");
                pst1.executeUpdate();
            }
            /*
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Error message");
            alert.setHeaderText("Data is missing." + e.getMessage());
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
            alert.showAndWait();*/
        }
    }

    private boolean isInputValid() {
        //throw new UnsupportedOperationException("Not supported yet.");
        String errorMessage = "";
        if (amountField.getText() == null || amountField.getText().length() == 0) {
            errorMessage += "You have not entered the Client's principle\n";
        }
        if (descripField.getText() == null || descripField.getText().length() == 0) {
            errorMessage += "You have not entered the Client's loan interest\n";
        }
        if (createDateField.getValue() == null || createDateField.getValue().toString().length() == 0) {
            errorMessage += "You have not entered the Payment date\n";
        }
        if (errorMessage.length() == 0) {
            return true;
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Some fields are invalid.");
            alert.setHeaderText("Enter correct data into the fields");
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo2.png").toString()));
            alert.setContentText(errorMessage);
            alert.showAndWait();
            return false;
        }
    }

    @FXML
    public void handlePrintBtn(ActionEvent evt) {
        //myController.setScreen(MediumCapitalApp.bankingMain);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Printing Button");
        alert.setHeaderText("Work in progress");
        alert.setContentText("This button will be enabled soon.");
        alert.showAndWait();
    }

    @FXML
    public void handleBankingBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.bankingMain);
    }

    @FXML
    public void handleStartBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.indexPage);
    }

    @Override
    public void setScreenParent(ScreensController screenParent) {
        myController = screenParent;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        webEngine = webView.getEngine();
        webEngine.load("http://www.mediumcapital.com");
        /*try {
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

                PreparedStatement preparedStatement = conn.prepareStatement("Select placername from placers");

                ResultSet rs = preparedStatement.executeQuery();
                while (rs.next()) {
                    searchClients.getItems().addAll(rs.getString(1));
                }
            } catch (SQLException ex) {
                Logger.getLogger(CustomerMainController.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(CustomerMainController.class.getName()).log(Level.SEVERE, null, ex);
        }*/

        FadeTransition fade = new FadeTransition(Duration.millis(3000), pageTitle);
        fade.setFromValue(1.0);
        fade.setToValue(0.1);
        fade.setCycleCount(Timeline.INDEFINITE);
        fade.play();
    }
}
