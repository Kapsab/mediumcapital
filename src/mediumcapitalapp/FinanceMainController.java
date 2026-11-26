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
import java.util.ResourceBundle;
import javafx.animation.FadeTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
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
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;
import mediumcapitalapp.MediumCapitalApp;
import tableview.FinanceTableModel;

/**
 * FXML Controller class
 *
 * @author Chikumbi Bwalya
 */
public class FinanceMainController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    private ComboBox accountType;
    @FXML
    private Label pageTitle;
    @FXML
    TableView<FinanceTableModel> accountsTable;
    @FXML
    TableColumn<FinanceTableModel, String> dateCol;
    @FXML
    TableColumn<FinanceTableModel, Double> amountCol;
    @FXML
    TableColumn<FinanceTableModel, Double> opbCol;
    @FXML
    TableColumn<FinanceTableModel, String> descCol;

    TextField interestBtn = new TextField();
    TextField feeBtn = new TextField();
    TextField investmentBtn = new TextField();
    TextField opbalanceField = new TextField();
    TextField amountField = new TextField();
    TextArea descripField = new TextArea();
    ComboBox<String> clientList = new ComboBox();
    ComboBox<String> expenseList = new ComboBox();
    ComboBox<String> assetList = new ComboBox();
    RadioButton chequeBtn = new RadioButton();
    RadioButton moneyBtn = new RadioButton();
    RadioButton transferBtn = new RadioButton();
    DatePicker createDateField = new DatePicker();
    RadioButton expenseBtn = new RadioButton();
    RadioButton provisionBtn = new RadioButton();
    RadioButton assetBtn = new RadioButton();
    RadioButton loansBtn = new RadioButton();
    ToggleGroup tGroup = new ToggleGroup();
    ToggleGroup tGroup1 = new ToggleGroup();
    ToggleGroup tGroup2 = new ToggleGroup();
    Tooltip toolTip = new Tooltip();

    @FXML
    public void handleIncomeBtn(ActionEvent ext) throws SQLException, ClassNotFoundException {

        try {Dialog dialog = new Dialog();
        dialog.setTitle("Income Account Details");
        ButtonType okBtn = new ButtonType("View Data", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelButtonType = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().addAll(okBtn, cancelButtonType);

        GridPane grid = new GridPane();
        grid.setHgap(6);
        grid.setVgap(6);
        grid.setPadding(new Insets(20, 10, 10, 10));

        ColumnConstraints column1 = new ColumnConstraints();
        column1.setHalignment(HPos.RIGHT);
        grid.getColumnConstraints().add(column1);
        VBox vbox = new VBox();
        vbox.setSpacing(6);
        
        ObservableList<String> options = FXCollections.observableArrayList("Fees", "Interest", "Investment");
        clientList.setPromptText("Select type");
        clientList.setPrefWidth(240);
        clientList.getItems().addAll(options);
        grid.add(clientList, 1, 1);
        
        Label custLabel = new Label("Select type of Income");
        custLabel.setFont(Font.font("Comic Sans MS", 16));
        custLabel.setTextFill(Color.web("#006400"));
        grid.add(custLabel, 0, 0, 2, 1);
        grid.add(new Label("Income:"), 0, 1);
        
        dialog.getDialogPane().setContent(grid);
        Platform.runLater(() -> clientList.requestFocus());
        dialog.showAndWait();

        accountsTable.getItems().clear();
        double amount, balance, cbalance;
        String date, desc, trans;
        String choice = clientList.getSelectionModel().getSelectedItem();
        String url = null;

        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            if (null != choice) switch (choice) {
                case "Fees":
                    url = "select transdate, initbalance, amount, closingbalance, naration, transactiontype from fees";
                    break;
                case "Interest":
                    url = "select transdate, initbalance, amount, closingbalance, naration, transactiontype from interest";
                    break;
                case "Investment":
                    url = "select transdate, initbalance, amount, closingbalance, naration, transactiontype from investment";
                    break;
                default:
                    break;
            }
            
            PreparedStatement ps = conn.prepareStatement(url);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                date = rs.getString(1);
                balance = Double.parseDouble(rs.getString(2));
                amount = Double.parseDouble(rs.getString(3));
                cbalance = Double.parseDouble(rs.getString(4));
                desc = rs.getString(5);
                trans = rs.getString(6);
                ObservableList<FinanceTableModel> data = accountsTable.getItems();
                data.add(new FinanceTableModel(date, balance, amount, cbalance, desc, trans));
            }

            conn.commit();
            conn.close();
            
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.initOwner(null);
            alert.setTitle("Finaces - Income");
            alert.setHeaderText("Data was collected successfully.");
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
            alert.showAndWait();
        }
        } catch(Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(null);
                alert.setTitle("Error message");
                alert.setHeaderText("Data is missing."+e.getMessage());
                alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
                alert.showAndWait();
        }

    }

    @FXML
    public void handleExpensesBtn(ActionEvent ext) throws SQLException, ClassNotFoundException {
        try {Dialog dialog = new Dialog();
        dialog.setTitle("New Expensing Details");

        ButtonType loginButtonType = new ButtonType("View Data", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelBtn = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().addAll(loginButtonType, cancelBtn);

        GridPane grid = new GridPane();
        grid.setHgap(6);
        grid.setVgap(6);
        grid.setPadding(new Insets(20, 10, 10, 10));

        ColumnConstraints column1 = new ColumnConstraints();
        column1.setHalignment(HPos.RIGHT);
        grid.getColumnConstraints().add(column1);

        HBox hbox = new HBox();
        hbox.setSpacing(20);

        expenseList.setPromptText("Type of Expense");
        expenseList.setPrefWidth(240);

        ObservableList<String> options = FXCollections.observableArrayList("Office rent", "Salaries", "NAPSA",
                "Withholding Tax", "Pay As You Earn (PAYE)", "Turnover Tax",
                "Corporate Tax", "Internet", "Telephone and Talktime", "Office Supplies",
                "Fuel", "Vehicle Expenses", "Lease Rentals", "Staff welfare",
                "Travel", "Marketing", "Legal", "Consultancy",
                "Printing and Stationery", "Bank Charges", "Depreciation",
                "Board Expenses", "Cleaning", "Loan Loss Provision",
                "Interest Expense", "Equipment", "Insurance", "Loan Insurance", "Medical", "Provision");
        //toolTip.getUserData().equals(options);
        //expenseList.setTooltip(toolTip);
        expenseList.getItems().addAll(options.sorted());
        grid.add(expenseList, 1, 2);

        Label custLabel = new Label("New Expenses Form");
        custLabel.setFont(Font.font("Comic Sans MS", 16));
        custLabel.setTextFill(Color.web("#006400"));

        grid.add(custLabel, 0, 0, 2, 1);

        dialog.getDialogPane().setContent(grid);
        Platform.runLater(() -> expenseBtn.requestFocus());
        dialog.showAndWait();

        accountsTable.getItems().clear();
        double amount, balance, cbalance;
        String date, desc, trans;
        String url = null;
        String myName = expenseList.getSelectionModel().getSelectedItem();
        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            //*******if block*******//
            /*if (myName == "NAPSA") {
                url = "select expensedate, amount, initbalance, description from napsa";
            } else if (myName == "Office rent") {
                url = "select expensedate, amount, initbalance, description from officerent";
            } else if (myName == "Salaries") {
                url = "select expensedate, amount, initbalance, description from salaries";
            } else if (myName == "Withholding Tax") {
                url = "select expensedate, amount, initbalance, description from withholdingtax";
            } else if (myName == "Pay As You Earn(PAYE)") {
                url = "select expensedate, amount, initbalance, description from payasyouearn";
            } else if (myName == "Turnover Tax") {
                url = "select expensedate, amount, initbalance, description from turnovertax";
            } else if (myName == "Corporate Tax") {
                url = "select expensedate, amount, initbalance, description from corporatetax";
            } else if (myName == "Internet") {
                url = "select expensedate, amount, initbalance, description from internet";
            } else if (myName == "Telephone and Talktime") {
                url = "select expensedate, amount, initbalance, description from telephoneandtalktime";
            } else if (myName == "Office Supplies") {
                url = "select expensedate, amount, initbalance, description from officesupplies";
            } else if (myName == "Fuel") {
                url = "select expensedate, amount, initbalance, description from fuel";
            } else if (myName == "Vehicle Expenses") {
                url = "select expensedate, amount, initbalance, description from vehicleexpenses";
            } else if (myName == "Lease Rentals") {
                url = "select expensedate,"
                        + " amount, initbalance, description from leaserentals";
            } else if (myName == "Staff welfare") {
                url = "select expensedate, amount, initbalance, description from staffwelfare";
            } else if (myName == "Travel") {
                url = "select expensedate, amount, initbalance, description from travel";
            } else if (myName == "Marketing") {
                url = "select expensedate, amount, initbalance, description from marketing";
            } else if (myName == "Legal") {
                url = "select expensedate, amount, initbalance, description from legal";
            } else if (myName == "Consultancy") {
                url = "select expensedate, amount, initbalance, description from consultancy";
            } else if (myName == "Printing and Stationery") {
                url = "select expensedate, amount, initbalance, description from printingandstationery";
            } else if (myName == "Bank Charges") {
                url = "select expensedate, amount, initbalance, description from bankcharges";
            } else if (myName == "Depreciation") {
                url = "select expensedate, amount, initbalance, description from depreciation";
            } else if (myName == "Board Expenses") {
                url = "select expensedate, amount, initbalance, description from boardexpenses";
            } else if (myName == "Cleaning") {
                url = "select expensedate, amount, initbalance, description from cleaning";
            } else if (myName == "Loan Loss Provision") {
                url = "select expensedate, amount, initbalance, description from loanlossprovision";
            } else if (myName == "Interest Expense") {
                url = "select expensedate, amount, initbalance, description from interestexpense";
            } else if (myName == "Equipment") {
                url = "select expensedate, amount, initbalance, description from equipment";
            } else if (myName == "Insurance") {
                url = "select expensedate, amount, initbalance, description from insurance";
            } else if (myName == "Loan Insurance") {
                url = "select expensedate, amount, initbalance, description from loaninsurance";
            } else if (myName == "Medical") {
                url = "select expensedate, amount, initbalance, description from medical";
            } else if (myName == "Provision") {
                url = "select expensedate, amount, initbalance, description from provision";
            }*/
            //*******end if block
            
            url = "select expensedate, amount, initbalance, closingbalance, description, transactiontype from allexpenses where expensename=?";

            PreparedStatement ps = conn.prepareStatement(url);
            ps.setString(1, myName);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                date = rs.getString(1);
                balance = Double.parseDouble(rs.getString(2));
                amount = Double.parseDouble(rs.getString(3));
                cbalance = Double.parseDouble(rs.getString(4));
                desc = rs.getString(5);
                trans = rs.getString(6);
                ObservableList<FinanceTableModel> data = accountsTable.getItems();
                data.add(new FinanceTableModel(date, balance, amount, cbalance, desc, trans));
            }

            conn.commit();
            conn.close();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.initOwner(null);
            alert.setTitle("Finance - Expenses");
            alert.setHeaderText("Data collected successfully.");
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
            alert.showAndWait();
        }
        } catch(Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(null);
                alert.setTitle("Error message");
                alert.setHeaderText("Data is missing."+e.getMessage());
                alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
                alert.showAndWait();
        }

    }

    @FXML
    public void handleAssetBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.assetsMain);
        /*Dialog dialog = new Dialog();
        dialog.setTitle("New Expensing Details");

        ButtonType loginButtonType = new ButtonType("View Data", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(loginButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(6);
        grid.setVgap(6);
        grid.setPadding(new Insets(20, 10, 10, 10));
        
        ColumnConstraints column1 = new ColumnConstraints();
        column1.setHalignment(HPos.RIGHT);
        grid.getColumnConstraints().add(column1);
        
        HBox hbox = new HBox();
        hbox.setSpacing(20);
        
        loansBtn.setText("Provisions");
        loansBtn.setUserData("Provisions");
        loansBtn.setToggleGroup(tGroup1);
        loansBtn.setOnAction(new EventHandler <ActionEvent>() {
            public void handle(ActionEvent evt) {
                assetList.setPromptText("View Loans");
                assetList.isEditable();
            }
        });

        assetBtn.setText("Fixed Assets");
        assetBtn.setUserData("EFixed Assets");
        assetBtn.setToggleGroup(tGroup1);
        assetBtn.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent evt) {
                assetList.setPromptText("View Assets");
                //assetList
            }
        });
        
        hbox.getChildren().addAll(loansBtn, assetBtn);
        grid.add(hbox, 1, 1);
        
        assetList.setPrefWidth(240);
                
        ObservableList<String> options = FXCollections.observableArrayList("Tables", "Laptops", "Chairs",
                "Vehicles");
        //toolTip.getUserData().equals(options);
        //expenseList.setTooltip(toolTip);
        assetList.getItems().addAll(options.sorted());
        grid.add(assetList, 1, 2);
        
        Label custLabel = new Label("New Expenses Form");
        custLabel.setFont(Font.font("Comic Sans MS", 16));
        custLabel.setTextFill(Color.web("#006400"));

        grid.add(custLabel, 0, 0, 2, 1);

        dialog.getDialogPane().setContent(grid);
        Platform.runLater(() -> loansBtn.requestFocus());
        dialog.showAndWait();*/

    }

    @FXML
    public void handleLiabilityBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.liabilityForm);
    }

    @FXML
    public void handleAccountBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.bankAccount);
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
        FadeTransition fade = new FadeTransition(Duration.millis(3000), pageTitle);
        fade.setFromValue(1.0);
        fade.setToValue(0.1);
        fade.setCycleCount(Timeline.INDEFINITE);
        fade.play();

    }

}
