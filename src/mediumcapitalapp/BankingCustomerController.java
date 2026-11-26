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
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.animation.FadeTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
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
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.util.Duration;
import mediumcapitalapp.MediumCapitalApp;
import tableview.BankingCustomerTableModel;

/**
 * FXML Controller class
 *
 * @author Chikumbi Bwalya
 */
public class BankingCustomerController implements Initializable, ControlledScreen {

    ScreensController myController;

    /*@FXML
    private ComboBox searchClients;*/
    @FXML
    private Button startBtn;
    @FXML
    private Label pageTitle;
    @FXML
    private TableView<BankingCustomerTableModel> clientsTable;
    @FXML
    private TableColumn<BankingCustomerTableModel, String> dateCol;
    @FXML
    private TableColumn<BankingCustomerTableModel, Double> opbalanceCol;
    @FXML
    private TableColumn<BankingCustomerTableModel, Double> rateCol;
    @FXML
    private TableColumn<BankingCustomerTableModel, Double> interestCol;
    @FXML
    private TableColumn<BankingCustomerTableModel, Double> totalLoanCol;
    @FXML
    private TableColumn<BankingCustomerTableModel, Double> loanInterest;
    @FXML
    private TableColumn<BankingCustomerTableModel, Double> principleCol;
    @FXML
    private TableColumn<BankingCustomerTableModel, Double> clbalanceCol;
    TextField opbalanceField = new TextField();
    TextField rateField = new TextField();
    TextField interestField = new TextField();
    TextField loanInterestField = new TextField();
    TextField loanField = new TextField();
    TextField amountField = new TextField();
    TextField insuranceField = new TextField();
    TextField tenorField = new TextField();
    TextField feeField = new TextField();
    TextField principleField = new TextField();
    RadioButton disburseBtn = new RadioButton();
    RadioButton receiptBtn = new RadioButton();
    RadioButton chequeBtn = new RadioButton();
    RadioButton moneyBtn = new RadioButton();
    RadioButton transferBtn = new RadioButton();
    DatePicker createDateField = new DatePicker();
    ToggleGroup tGroup = new ToggleGroup();
    ToggleGroup tGroup1 = new ToggleGroup();
    ComboBox searchClients = new ComboBox();

    @FXML
    Label amountLabel;
    @FXML
    Label rateLabel;
    @FXML
    Label tenorLabel;
    @FXML
    WebView webView;
    @FXML
    WebEngine webEngine;

    @FXML
    public void handlePaymentBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        //try {
        Dialog dialog = new Dialog();
        dialog.setTitle("New Loan Payment Details");

        ButtonType loginBtn = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        ButtonType closeBtn = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().addAll(loginBtn, closeBtn);

        GridPane grid = new GridPane();
        grid.setHgap(6);
        grid.setVgap(6);
        grid.setPadding(new Insets(20, 10, 10, 10));

        HBox hbox = new HBox();
        hbox.setSpacing(20);

        HBox hbox1 = new HBox();
        hbox1.setSpacing(25);

        HBox hbox2 = new HBox();
        hbox2.setSpacing(20);

        searchClients.setPromptText("Search Clients");
        searchClients.setPrefWidth(240);
        grid.add(searchClients, 1, 1);
        searchClients.setOnMouseClicked((MouseEvent me) -> {
            try {
                searchClients.getItems().clear();
                Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
                try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

                    PreparedStatement preparedStatement = conn.prepareStatement("Select clientname from clients");

                    ResultSet rs = preparedStatement.executeQuery();
                    while (rs.next()) {
                        searchClients.getItems().addAll(rs.getString(1));
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(CustomerMainController.class.getName()).log(Level.SEVERE, null, ex);
                }
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(CustomerMainController.class.getName()).log(Level.SEVERE, null, ex);
            }
        });

        disburseBtn.setText("Disburse");
        disburseBtn.setUserData("Disburse");
        disburseBtn.setToggleGroup(tGroup1);
        disburseBtn.setOnAction((ActionEvent evt1) -> {
            amountField.setDisable(false);
            rateField.setDisable(false);
            tenorField.setDisable(false);
            feeField.setDisable(false);
            insuranceField.setDisable(false);
            principleField.setDisable(true);
            loanInterestField.setDisable(true);
            principleField.setText("");
            loanInterestField.setText("");
        });

        receiptBtn.setText("Receipt");
        receiptBtn.setUserData("Receipt");
        receiptBtn.setToggleGroup(tGroup1);
        receiptBtn.setOnAction((ActionEvent evt1) -> {
            amountField.setText("");
            rateField.setText("");
            tenorField.setText("");
            feeField.setText("");
            insuranceField.setText("");
            amountField.setDisable(true);
            rateField.setDisable(true);
            tenorField.setDisable(true);
            feeField.setDisable(true);
            insuranceField.setDisable(true);
            principleField.setDisable(false);
            loanInterestField.setDisable(false);
        });

        hbox1.getChildren().addAll(disburseBtn, receiptBtn);
        grid.add(hbox1, 1, 2);

        amountField.setPromptText("");
        amountField.setPrefWidth(240);
        grid.add(amountField, 1, 3);

        rateField.setPromptText("20, 30");
        rateField.setPrefWidth(240);
        grid.add(rateField, 1, 4);

        tenorField.setPromptText("number of months");
        tenorField.setPrefWidth(240);
        grid.add(tenorField, 1, 5);

        /*feeField.setPromptText("");
        feeField.setPrefWidth(240);
        //feeField.setText(String.valueOf(Double.parseDouble(amountField.getText()) * 2.5 / 100));
        grid.add(feeField, 1, 6);

        insuranceField.setPromptText("");
        insuranceField.setPrefWidth(240);
        grid.add(insuranceField, 1, 7);*/
        createDateField.setPromptText("dd/mm/yyyy");
        createDateField.setPrefWidth(240);
        createDateField.setValue(LocalDate.now());
        grid.add(createDateField, 1, 6);

        principleField.setPromptText("Principle");
        principleField.setPrefWidth(240);
        grid.add(principleField, 1, 7);

        loanInterestField.setPromptText("Interest");
        loanInterestField.setPrefWidth(240);
        grid.add(loanInterestField, 1, 8);

        /*if (amountField.getText().length() != 0 || amountField.getText() != null) {
            amountField.textProperty().addListener((observable, oldValue, newValue) -> {
                feeField.setText(String.valueOf((Double.parseDouble(newValue) + 0) * 2.5 / 100));
                insuranceField.setText(String.valueOf((Double.parseDouble(newValue) + 0) * 2 / 100));
            });
        } else {
            //amountField.textProperty().addListener((observable, oldValue, newValue) -> {
            feeField.setText("");
            insuranceField.setText("");
            //});
        }*/
        moneyBtn.setText("Cash");
        moneyBtn.setUserData("Cash");
        moneyBtn.setToggleGroup(tGroup);
        chequeBtn.setText("Cheque");
        chequeBtn.setUserData("Cheque");
        chequeBtn.setToggleGroup(tGroup);
        transferBtn.setText("Transfer");
        transferBtn.setUserData("Transfer");
        transferBtn.setToggleGroup(tGroup);
        hbox.getChildren().addAll(moneyBtn, chequeBtn, transferBtn);
        grid.add(hbox, 1, 11, 2, 1);

        Label custLabel = new Label("New Customer Payments");
        custLabel.setFont(Font.font("Comic Sans MS", 16));
        custLabel.setTextFill(Color.web("#006400"));

        grid.add(custLabel, 0, 0, 2, 1);
        grid.add(new Label("Client:"), 0, 1);
        grid.add(new Label("Transaction:"), 0, 2);
        grid.add(new Label("Amount:"), 0, 3);
        grid.add(new Label("Rate:"), 0, 4);
        grid.add(new Label("Tenor:"), 0, 5);
        //grid.add(new Label("Fee:"), 0, 6);
        //grid.add(new Label("Loan Insurance:"), 0, 7);
        grid.add(new Label("Pay. Date:"), 0, 6);
        grid.add(new Label("Principle:"), 0, 7);
        grid.add(new Label("Loan Interest:"), 0, 8);
        grid.add(new Label("Payment as:"), 0, 9);

        dialog.getDialogPane().setContent(grid);
        Platform.runLater(() -> searchClients.requestFocus());
        dialog.showAndWait();

        //if (isInputValid()) {
        int id = 0;
        double total = 0, total1 = 0, total2 = 0, total3 = 0, total4 = 0, gtotal = 0, totals = 0, ntotal = 0, tot = 0;
        String myName = null, choice = null, transaction = null;
        double rated = 0, feed = 0, insured = 0, intrest = 0;

        if (tGroup1.getSelectedToggle() != null) {
            choice = tGroup1.getSelectedToggle().getUserData().toString();
        }
        if (tGroup.getSelectedToggle() != null) {
            transaction = tGroup.getSelectedToggle().getUserData().toString();
        }

        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            if (searchClients.getValue() != null) {
                myName = searchClients.getSelectionModel().getSelectedItem().toString();
            }
            if (choice == "Disburse") {

                //***** get the INITBALANCE for ADMINS and OPERATIONS
                PreparedStatement ps1 = conn.prepareStatement(
                        "Select closingbalance from admins order by transdate desc fetch first row only");
                ResultSet rs1 = ps1.executeQuery();
                while (rs1.next()) {
                    total1 = Double.parseDouble(rs1.getString(1));
                }
                PreparedStatement ps2 = conn.prepareStatement(
                        "Select closingbalance from operations order by transdate desc fetch first row only");
                ResultSet rs2 = ps2.executeQuery();
                while (rs2.next()) {
                    total2 = Double.parseDouble(rs2.getString(1));
                }
                PreparedStatement ps3 = conn.prepareStatement(
                        "Select closingbalance from fees order by transdate desc fetch first row only");
                ResultSet rs3 = ps3.executeQuery();
                while (rs3.next()) {
                    feed = Double.parseDouble(rs3.getString(1));
                }
                PreparedStatement ps4 = conn.prepareStatement(
                        "Select closingbalance from insurance order by transdate desc fetch first row only");
                ResultSet rs4 = ps4.executeQuery();
                while (rs4.next()) {
                    insured = Double.parseDouble(rs4.getString(1));
                }
                PreparedStatement ps5 = conn.prepareStatement(
                        "Select clientid from clients where clientname=?");
                ps5.setString(1, myName);
                ResultSet rs5 = ps5.executeQuery();
                while (rs5.next()) {
                    id = Integer.parseInt(rs5.getString(1));
                }
                PreparedStatement ps6 = conn.prepareStatement(
                        "Select closingbalance from loans order by loandate desc fetch first row only");
                ResultSet rs6 = ps6.executeQuery();
                while (rs6.next()) {
                    total3 = Double.parseDouble(rs6.getString(1));
                }
                PreparedStatement ps7 = conn.prepareStatement(
                        "Select closingbalance from interest order by transdate desc fetch first row only");
                ResultSet rs7 = ps7.executeQuery();
                while (rs7.next()) {
                    intrest = Double.parseDouble(rs7.getString(1));
                }
                //***** reduce amount in Operations
                PreparedStatement ps8 = conn.prepareStatement("Insert into Operations"
                        + "(transdate, initbalance, principle, interest, transactiontype, additional, narration) values (?,?,?,?,?,?,?)");

                ps8.setString(1, createDateField.getValue().toString());
                ps8.setDouble(2, total2);
                ps8.setDouble(3, -Double.parseDouble(amountField.getText()));
                ps8.setDouble(4, 0.0);
                ps8.setString(5, transaction);
                ps8.setString(6, "0.0");
                ps8.setString(7, myName);
                ps8.executeUpdate();
                //***** end STEP 3

                //***** insert into Admins FEE and INSURANCE
                PreparedStatement pst1 = conn.prepareStatement("Insert into Admins"
                        + "(transdate, initbalance, principle, interest, description) values (?,?,?,?,?)");

                pst1.setString(1, createDateField.getValue().toString());
                pst1.setDouble(2, total1);
                pst1.setDouble(3, Double.parseDouble(amountField.getText()) * (2.5 / 100));
                pst1.setDouble(4, Double.parseDouble(amountField.getText()) * (2.0 / 100));
                pst1.setString(5, transaction);
                pst1.executeUpdate();

                PreparedStatement pst2 = conn.prepareStatement("Insert into insurance"
                        + "(transdate, initbalance, amount, naration, transactiontype) values (?,?,?,?,?)");
                pst2.setString(1, createDateField.getValue().toString());
                pst2.setDouble(2, insured);
                pst2.setDouble(3, Double.parseDouble(amountField.getText()) * (2.0 / 100));
                pst2.setString(4, myName);
                pst2.setString(5, transaction);
                pst2.executeUpdate();

                PreparedStatement pst3 = conn.prepareStatement("Insert into fees"
                        + "(transdate, initbalance, amount, naration, transactiontype) values (?,?,?,?,?)");
                pst3.setString(1, createDateField.getValue().toString());
                pst3.setDouble(2, feed);
                pst3.setDouble(3, Double.parseDouble(amountField.getText()) * (2.5 / 100));
                pst3.setString(4, myName);
                pst3.setString(5, transaction);
                pst3.executeUpdate();

                PreparedStatement pst4 = conn.prepareStatement("Insert into interest"
                        + "(transdate, initbalance, amount, naration, transactiontype) values (?,?,?,?,?)");
                pst4.setString(1, createDateField.getValue().toString());
                pst4.setDouble(2, intrest);
                pst4.setDouble(3, Double.parseDouble(amountField.getText()) * (Double.parseDouble(rateField.getText()) / 100));
                pst4.setString(4, myName);
                pst4.setString(5, transaction);
                pst4.executeUpdate();

                PreparedStatement pst5 = conn.prepareStatement("Insert into loans"
                        + "(loandate, initbalance, amount, description, clientid, clientname) values (?,?,?,?,?,?)");
                pst5.setString(1, createDateField.getValue().toString());
                pst5.setDouble(2, total3);  //changed here************************************************
                pst5.setDouble(3, Double.parseDouble(amountField.getText()) * (1 + (4.5 / 100)));
                pst5.setString(4, tGroup.getSelectedToggle().getUserData().toString());
                pst5.setInt(5, id);
                pst5.setString(6, myName);
                pst5.executeUpdate();

                //***** insert into clientloans for statement *****
                PreparedStatement pst9 = conn.prepareStatement("Insert into clientloans"
                        + "(clientid, clientname, rate, tenor, fee, insurance) values (?,?,?,?,?,?)");
                pst9.setInt(1, id);
                pst9.setString(2, myName);
                pst9.setDouble(3, Double.parseDouble(rateField.getText()));
                pst9.setDouble(4, Double.parseDouble(tenorField.getText()));
                pst9.setDouble(5, Double.parseDouble(amountField.getText()) * (2.5 / 100));
                pst9.setDouble(6, Double.parseDouble(amountField.getText()) * (2.0 / 100));
                pst9.executeUpdate();
                //***** end STEP 4

                /*//***** start STEP 5
                    total = -Double.parseDouble(feeField.getText());
                    total1 = -Double.parseDouble(insuranceField.getText());
                    total2 = -Double.parseDouble(amountField.getText());
                    //***** end STEP 5

                    //***** start STEP 6
                    PreparedStatement pst5 = conn.prepareStatement("Insert into alltrans(amount, paidby, clientid, acc) values(?,?,?,?)");
                    pst5.setDouble(1, total);
                    pst5.setString(2, "placer");
                    pst5.setInt(3, id);
                    pst5.setString(4, "Fee");
                    pst5.executeUpdate();

                    PreparedStatement pst6 = conn.prepareStatement("Insert into alltrans(amount, paidby, clientid, acc) values(?,?,?,?)");
                    pst6.setDouble(1, total1);
                    pst6.setString(2, "placer");
                    pst6.setInt(3, id);
                    pst6.setString(4, "Insurance");
                    pst6.executeUpdate();

                    PreparedStatement pst7 = conn.prepareStatement("Insert into alltrans(amount, paidby, clientid, acc) values(?,?,?,?)");
                    pst7.setDouble(1, total2);
                    pst7.setString(2, "placer");
                    pst7.setInt(3, id);
                    pst7.setString(4, "disburse");
                    pst7.executeUpdate();

                    PreparedStatement pst10 = conn.prepareStatement("Insert into alltrans(amount, paidby, clientid) values(?,?,?)");
                    pst10.setDouble(1, total2);
                    pst10.setString(2, "curbalance");
                    pst10.setInt(3, id);
                    //pst10.setString(4,"curbalance");
                    pst10.executeUpdate();

                    //***** insert into totalloan
                    PreparedStatement pst8 = conn.prepareStatement(
                            "Insert into totalloan(initbalance, rate, fee, insurance, clientid) values(?,?,?,?,?)");
                    pst8.setDouble(1, Double.parseDouble(amountField.getText()));
                    pst8.setDouble(2, Double.parseDouble(rateField.getText()));
                    pst8.setDouble(3, Double.parseDouble(feeField.getText()));
                    pst8.setDouble(4, Double.parseDouble(insuranceField.getText()));
                    pst8.setInt(5, id);
                    pst8.executeUpdate();*/
                conn.commit();
                conn.close();

                Alert alert = new Alert(AlertType.INFORMATION);
                alert.initOwner(null);
                alert.setTitle("Loan Disbursement");
                alert.setHeaderText("The Loan was disbursed successfully.");
                alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
                alert.showAndWait();

                principleField.setText("");
                loanInterestField.setText("");
                amountField.setText("");
                rateField.setText("");
                tenorField.setText("");
                disburseBtn.setSelected(false);
                moneyBtn.setSelected(false);
                chequeBtn.setSelected(false);
                transferBtn.setSelected(false);
                searchClients.getItems().clear();

            } else {    //***** Toggle is now receipt
                /*PreparedStatement ps = conn.prepareStatement(
                            "Select clientid from clients where clientname=?");
                    ps.setString(1, myName);
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) {
                        id = Integer.parseInt(rs.getString(1));
                    }

                    PreparedStatement ps1 = conn.prepareStatement("Select sum(amount) from alltrans where paidby=? and acc=?");
                    ps1.setString(1, "placer");
                    ps1.setString(2, "disburse");
                    //ps1.setString(3, "receipt");
                    ResultSet rs1 = ps1.executeQuery();
                    while (rs1.next()) {
                        total = Double.parseDouble(rs1.getString(1));   //all clients
                    }

                    PreparedStatement pst = conn.prepareStatement("Insert into operations"
                            + "(transdate, placerid, initbalance, principle, interest, description, additional) values (?,?,?,?,?,?,?)");

                    pst.setString(1, createDateField.getValue().toString());
                    pst.setInt(2, id);
                    pst.setDouble(3, total);
                    pst.setString(4, principleField.getText());
                    pst.setString(5, loanInterestField.getText());
                    pst.setString(6, tGroup.getSelectedToggle().getUserData().toString());
                    pst.setDouble(7, 0.0);
                    pst.executeUpdate();

                    /******* send data to proposals2 *****
                    PreparedStatement ps2 = conn.prepareStatement(
                            "Select rate, fee, insurance from clientloans where clientid=?");
                    ps2.setInt(1, id);
                    ResultSet rs2 = ps2.executeQuery();
                    while (rs2.next()) {
                        //id2 = Integer.parseInt(rs.getString(1));
                        rated = rs2.getString(1);
                        feed = rs2.getString(2);
                        insured = rs2.getString(3);
                    }

                    PreparedStatement ps3 = conn.prepareStatement("Select amount from alltrans where clientid=? and paidby=?");
                    ps3.setInt(1, id);
                    ps3.setString(2, "curbalance");
                    ResultSet rs3 = ps3.executeQuery();
                    while (rs3.next()) {
                        totals = -Double.parseDouble(rs3.getString(1));   //all clients
                    }

                    PreparedStatement pst1 = conn.prepareStatement("Insert into proposals2"
                            + "(repaydate, initbalance, rate, fee, insurance, pripaid, intpaid, clientid, clientname) values (?,?,?,?,?,?,?,?,?)");

                    //totals = totals *(1 + Double.parseDouble(rated)/100) + Double.parseDouble(feed) + Double.parseDouble(insured) - (Double.parseDouble(principleField.getText()) + Double.parseDouble(loanInterestField.getText()));
                    pst1.setString(1, createDateField.getValue().toString());
                    pst1.setDouble(2, totals);
                    pst1.setString(3, rated);
                    pst1.setString(4, feed);
                    pst1.setString(5, insured);
                    pst1.setDouble(6, Double.parseDouble(principleField.getText()));
                    pst1.setDouble(7, Double.parseDouble(loanInterestField.getText()));
                    pst1.setInt(8, id);
                    pst1.setString(9, myName);
                    pst1.executeUpdate();

                    PreparedStatement ps4 = conn.prepareStatement("Select amount from alltrans where clientid=? and paidby=?");
                    ps4.setInt(1, id);
                    ps4.setString(2, "curinterest");
                    ResultSet rs4 = ps4.executeQuery();
                    while (rs.next()) {
                        tot = Double.parseDouble(rs3.getString(1));   //all clients
                    }

                    ntotal = tot * Double.parseDouble(rated) / 100;

                    PreparedStatement pst2 = conn.prepareStatement("Insert into interests(expensedate, initbalance, amount, description) values(?,?,?,?)"); //select repaydate, initbalance, interest, 'repayment' from proposals2");
                    pst2.setString(1, createDateField.getValue().toString());
                    pst2.setDouble(2, tot);
                    pst2.setDouble(3, ntotal);
                    pst2.setString(4, "receipt");
                    pst2.executeUpdate();
                    //******

                    total = Double.parseDouble(principleField.getText()) + Double.parseDouble(loanInterestField.getText());
                    totals = totals * (1 + Double.parseDouble(rated) / 100) + Double.parseDouble(feed) + Double.parseDouble(insured) - (Double.parseDouble(principleField.getText()) + Double.parseDouble(loanInterestField.getText()));
                    //System.out.println(totals);

                    PreparedStatement pst3 = conn.prepareStatement("update alltrans set amount=? where clientid=? and paidby=?");
                    pst3.setDouble(1, -totals);
                    pst3.setInt(2, id);
                    pst3.setString(3, "curbalance");
                    pst3.executeUpdate();

                    PreparedStatement pst4 = conn.prepareStatement("Insert into alltrans(amount, paidby, clientid, acc) values(?,?,?,?)");
                    pst4.setDouble(1, total);
                    pst4.setString(2, "placer");
                    pst4.setInt(3, id);
                    pst4.setString(4, "receipt");
                    pst4.executeUpdate();

                    conn.commit();
                    conn.close();*/
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.initOwner(null);
                alert.setTitle("Loan Repayment");
                alert.setHeaderText("RECEIPT BUTTON");//"A Loan Repayment was made successful.");
                alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
                alert.showAndWait();

                principleField.setText("");
                loanInterestField.setText("");
                amountField.setText("");
                rateField.setText("");
                tenorField.setText("");
                receiptBtn.setSelected(false);
                moneyBtn.setSelected(false);
                chequeBtn.setSelected(false);
                transferBtn.setSelected(false);
                searchClients.getItems().clear();
            }
        }
        /*} catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Error message");
            alert.setHeaderText("Data is missing.\n" + e.getMessage());
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
            alert.showAndWait();
        }*/
    }

    /*@FXML
    public void handleMouseClicked(MouseEvent mc) {
        try {
            searchClients.getItems().clear();
            //proposedClientsTable.getItems().clear();
            try {
                Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
                try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
                    PreparedStatement preparedStatement = conn.prepareStatement("Select clientname from clients");
                    ResultSet rs = preparedStatement.executeQuery();

                    while (rs.next()) {
                        searchClients.getItems().addAll(rs.getString(1));
                    }

                } catch (SQLException ex) {
                    Logger.getLogger(ProposalFormController.class
                            .getName()).log(Level.SEVERE, null, ex);

                }
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(ProposalFormController.class
                        .getName()).log(Level.SEVERE, null, ex);
            }
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Error message");
            alert.setHeaderText("Data is missing." + e.getMessage());
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
            alert.showAndWait();
        }
    }*/
    private boolean isInputValid() {
        String errorMessage = "";
        if (principleField.getText() == null || principleField.getText().length() == 0) {
            errorMessage += "You have not entered the Client's principle\n";
        }
        if (loanInterestField.getText() == null || loanInterestField.getText().length() == 0) {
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
        Alert alert = new Alert(AlertType.INFORMATION);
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
        webEngine.load("http://www.mediumcapital.com/");
        try {
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

                PreparedStatement preparedStatement = conn.prepareStatement("Select clientname from clients");

                ResultSet rs = preparedStatement.executeQuery();
                while (rs.next()) {
                    searchClients.getItems().addAll(rs.getString(1));

                }
            } catch (SQLException ex) {
                Logger.getLogger(CustomerMainController.class
                        .getName()).log(Level.SEVERE, null, ex);

            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(CustomerMainController.class
                    .getName()).log(Level.SEVERE, null, ex);
        }

        FadeTransition fade = new FadeTransition(Duration.millis(3000), pageTitle);
        fade.setFromValue(1.0);
        fade.setToValue(0.1);
        fade.setCycleCount(Timeline.INDEFINITE);
        fade.play();
    }

}
