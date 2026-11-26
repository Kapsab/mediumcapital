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
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;
import tableview.CustomerMainTableModel;

/**
 * FXML Controller class
 *
 * @author HOME
 */
public class CustomerMainController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    private Button saveBtn;
    TextField cnameField = new TextField();
    TextField cemailField = new TextField();
    TextField cplotField = new TextField();
    TextField cresField = new TextField();
    TextField ctownField = new TextField();
    TextField cphoneField = new TextField();
    TextField gnameField = new TextField();
    TextField gemailField = new TextField();
    TextField gplotField = new TextField();
    TextField gresField = new TextField();
    TextField gtownField = new TextField();
    TextField gphoneField = new TextField();
    TextField amountField = new TextField();
    TextField rateField = new TextField();
    TextField tenorField = new TextField();
    TextField feeField = new TextField();
    TextField other1Field = new TextField();
    TextField other2Field = new TextField();
    TextField specify1Field = new TextField();
    TextField specify2Field = new TextField();
    TextField specify3Field = new TextField();
    TextField insuranceField = new TextField();
    ComboBox relationshipBox1 = new ComboBox();
    ComboBox typeBox = new ComboBox();
    DatePicker createDateField = new DatePicker();
    DatePicker startDateField = new DatePicker();

    @FXML
    private ComboBox<String> searchClients;
    @FXML
    private Label pageTitle;
    @FXML
    private TableView<CustomerMainTableModel> clientsTable;
    @FXML
    private TableColumn<CustomerMainTableModel, String> nameCol;
    @FXML
    private TableColumn<CustomerMainTableModel, String> emailCol;
    @FXML
    private TableColumn<CustomerMainTableModel, String> plotCol;
    @FXML
    private TableColumn<CustomerMainTableModel, String> resCol;
    @FXML
    private TableColumn<CustomerMainTableModel, String> townCol;
    @FXML
    private TableColumn<CustomerMainTableModel, String> phoneCol;
    @FXML
    private TableColumn<CustomerMainTableModel, String> dateCol;
    @FXML
    private Button proposalBtn;
    @FXML
    private Button statusBtn;
    @FXML
    private Button printBtn;
    @FXML
    private Button startBtn;
    @FXML
    private Button updateBtn;

    @FXML
    public void handleClientBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {

        try {
            Dialog dialog = new Dialog();
            dialog.setTitle("New Loan Application Details");

            ButtonType loginButtonType = new ButtonType("Save New", ButtonBar.ButtonData.OK_DONE);
            ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
            dialog.getDialogPane().getButtonTypes().addAll(loginButtonType, cancelButton);

            GridPane grid = new GridPane();
            grid.setHgap(6);
            grid.setVgap(6);
            grid.setPadding(new Insets(20, 10, 10, 10));

            /*ColumnConstraints column1 = new ColumnConstraints();
        column1.setHalignment(HPos.RIGHT);
        //grid.getColumnConstraints().add(column1);
        
        ColumnConstraints column2 = new ColumnConstraints();
        column2.setHalignment(HPos.RIGHT);
        //grid.getColumnConstraints().add(column2);
        
        ColumnConstraints column3 = new ColumnConstraints();
        column3.setHalignment(HPos.RIGHT);
        grid.getColumnConstraints().addAll(column1,column2, column3);*/
            cnameField.setPromptText("Customer name");
            cnameField.setPrefWidth(240);
            grid.add(cnameField, 1, 1);

            cemailField.setPromptText("someone@email.com");
            cemailField.setPrefWidth(240);
            grid.add(cemailField, 1, 2);

            cplotField.setPromptText("12345 NameOfRoad");
            cplotField.setPrefWidth(240);
            grid.add(cplotField, 1, 3);

            cresField.setPromptText("Woodlands, Roma...");
            cresField.setPrefWidth(240);
            grid.add(cresField, 1, 4);

            ctownField.setPromptText("Lusaka, Ndola....");
            ctownField.setPrefWidth(240);
            grid.add(ctownField, 1, 5);

            cphoneField.setPromptText("097xxxxxxx");
            cphoneField.setPrefWidth(240);
            grid.add(cphoneField, 1, 6);

            gnameField.setPromptText("Customer name");
            gnameField.setPrefWidth(240);
            grid.add(gnameField, 1, 8);

            gemailField.setPromptText("someone@email.com");
            gemailField.setPrefWidth(240);
            grid.add(gemailField, 1, 9);

            gplotField.setPromptText("12345 NameOfRoad");
            gplotField.setPrefWidth(240);
            grid.add(gplotField, 1, 10);

            gresField.setPromptText("Woodlands, Roma...");
            gresField.setPrefWidth(240);
            grid.add(gresField, 1, 11);

            gtownField.setPromptText("Lusaka, Ndola....");
            gtownField.setPrefWidth(240);
            grid.add(gtownField, 1, 12);

            gphoneField.setPromptText("097xxxxxxx");
            gphoneField.setPrefWidth(240);
            grid.add(gphoneField, 1, 13);

            relationshipBox1.setPromptText("Guarantor's related as...");
            relationshipBox1.getItems().addAll("Spouse", "Parent", "Child", "Sibling", "Friend", "Business Partner");
            relationshipBox1.setPrefWidth(240);
            grid.add(relationshipBox1, 1, 14);

            createDateField.setPromptText("dd/mm/yyyy");
            createDateField.setPrefWidth(240);
            //createDateField.set(new EventHandler<MouseEvent t>() {
            createDateField.setValue(LocalDate.now());
            //});
            grid.add(createDateField, 1, 15);

            /*amountField.setPromptText("");
        amountField.setPrefWidth(240);
        grid.add(amountField, 4, 1);

        rateField.setPromptText("20, 30");
        rateField.setPrefWidth(240);
        grid.add(rateField, 4, 2);

        tenorField.setPromptText("number of months");
        tenorField.setPrefWidth(240);
        grid.add(tenorField, 4, 3);

        startDateField.setPromptText("dd/mm/yyyy");
        startDateField.setPrefWidth(240);
        grid.add(startDateField, 4, 4);

        feeField.setPromptText("");
        feeField.setPrefWidth(240);
        grid.add(feeField, 4, 5);

        insuranceField.setPromptText("");
        insuranceField.setPrefWidth(240);
        grid.add(insuranceField, 4, 6);*/
            typeBox.setPromptText("Type of Collateral");
            typeBox.getItems().addAll("Car", "Land", "Machine", "PD Cheque", "Other");
            typeBox.setPrefWidth(240);
            typeBox.setOnAction(new EventHandler<ActionEvent>() {
                public void handle(ActionEvent evt) {
                    String index = typeBox.getSelectionModel().getSelectedItem().toString();
                    if ("Other".equals(index)) {
                        other1Field.setDisable(false);
                        other2Field.setDisable(false);
                        specify1Field.setDisable(false);
                        specify2Field.setDisable(false);
                        specify3Field.setDisable(false);

                    } else {
                        other1Field.setDisable(true);
                        other2Field.setDisable(true);
                        specify1Field.setDisable(true);
                        specify2Field.setDisable(true);
                        specify3Field.setDisable(true);
                    }
                }
            });
            grid.add(typeBox, 4, 1);

            other1Field.setPromptText("");
            other1Field.setPrefWidth(240);
            other1Field.setDisable(true);
            grid.add(other1Field, 4, 2);

            other2Field.setPromptText("");
            other2Field.setPrefWidth(240);
            other2Field.setDisable(true);
            grid.add(other2Field, 4, 3);

            specify1Field.setPromptText("");
            specify1Field.setPrefWidth(240);
            specify1Field.setDisable(true);
            grid.add(specify1Field, 4, 4);

            specify2Field.setPromptText("");
            specify2Field.setPrefWidth(240);
            specify2Field.setDisable(true);
            grid.add(specify2Field, 4, 5);

            specify3Field.setPromptText("");
            specify3Field.setPrefWidth(240);
            specify3Field.setDisable(true);
            grid.add(specify3Field, 4, 6);

            Label custLabel = new Label("New Customer Details");
            custLabel.setFont(Font.font("Comic Sans MS", 16));
            custLabel.setTextFill(Color.web("#006400"));
            Label gLabel = new Label("Guarantor Details");
            gLabel.setFont(Font.font("Comic Sans MS", 16));
            gLabel.setTextFill(Color.web("#006400"));
            Label appLabel = new Label("Loan Application Details");
            appLabel.setFont(Font.font("Comic Sans MS", 16));
            appLabel.setTextFill(Color.web("#006400"));
            Label modeLabel = new Label("Loan Security Details");
            modeLabel.setFont(Font.font("Comic Sans MS", 16));
            modeLabel.setTextFill(Color.web("#006400"));

            grid.add(custLabel, 0, 0, 2, 1);
            grid.add(new Label("Name:"), 0, 1);
            grid.add(new Label("Email:"), 0, 2);
            grid.add(new Label("Address:"), 0, 3);
            grid.add(new Label("Phone:"), 0, 6);
            grid.add(gLabel, 0, 7, 2, 1);
            grid.add(new Label("Name:"), 0, 8);
            grid.add(new Label("Email:"), 0, 9);
            grid.add(new Label("Address:"), 0, 10);
            grid.add(new Label("Phone:"), 0, 13);
            grid.add(new Label("Relationship:"), 0, 14);
            grid.add(new Label("Date:"), 0, 15);
            /*grid.add(appLabel, 3, 0, 2, 1);
        grid.add(new Label("Amount:"), 3, 1);
        grid.add(new Label("Rate:"), 3, 2);
        grid.add(new Label("Tenor:"), 3, 3);
        grid.add(new Label("Effective Date:"), 3, 4);
        grid.add(new Label("Fee:"), 3, 5);
        grid.add(new Label("Insurance:"), 3, 6);*/
            grid.add(modeLabel, 3, 0, 2, 1);
            grid.add(new Label("Type:"), 3, 1);
            grid.add(new Label("Other(Specify):"), 3, 2);
            grid.add(new Label("Serial Num:"), 3, 4);

            dialog.getDialogPane().setContent(grid);
            Platform.runLater(() -> cnameField.requestFocus());
            dialog.showAndWait();

            if (isInputValid()) {
                int id = 0;
                double startRepay = 0.0;
                ObservableList<CustomerMainTableModel> clientData = clientsTable.getItems();
                clientData.add(new CustomerMainTableModel(
                        cnameField.getText(), cemailField.getText(), cplotField.getText(),
                        cresField.getText(), ctownField.getText(), cphoneField.getText(),
                        createDateField.getValue().toString()));

                String selectedIndex = relationshipBox1.getSelectionModel().getSelectedItem().toString();
                String typeIndex = typeBox.getSelectionModel().getSelectedItem().toString();

                Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
                try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {        
                    //Register new client details
                    //if (typeIndex == "Other") {
                    PreparedStatement pst = conn.prepareStatement(
                            "Insert into clients(clientname, clientemail, clientplot, "
                            + "clientresidence, clienttown, clientphone, clientcreatedate, "
                            + "collateraltype, other1, other2, serial1, serial2, serial3) values (?,?,?,?,?,?,?,?,?,?,?,?,?)");
                    other1Field.setDisable(false);
                    other2Field.setDisable(false);
                    specify1Field.setDisable(false);
                    specify2Field.setDisable(false);
                    specify3Field.setDisable(false);
                    pst.setString(1, cnameField.getText());
                    pst.setString(2, cemailField.getText());
                    pst.setString(3, cplotField.getText());
                    pst.setString(4, cresField.getText());
                    pst.setString(5, ctownField.getText());
                    pst.setString(6, cphoneField.getText());
                    pst.setString(7, createDateField.getValue().toString());
                    pst.setString(8, typeBox.getSelectionModel().getSelectedItem().toString());
                    pst.setString(9, other1Field.getText());
                    pst.setString(10, other2Field.getText());
                    pst.setString(11, specify1Field.getText());
                    pst.setString(12, specify2Field.getText());
                    pst.setString(13, specify3Field.getText());
                    pst.executeUpdate();
                    /*} else {
                    PreparedStatement pst = conn.prepareStatement(
                            "Insert into clients(clientname, clientemail, clientplot, "
                                    + "clientresidence, clienttown, clientphone, clientcreatedate,"
                                    + " collateraltype) values (?,?,?,?,?,?,?,?)");
                    pst.setString(1, cnameField.getText());
                    pst.setString(2, cemailField.getText());
                    pst.setString(3, cplotField.getText());
                    pst.setString(4, cresField.getText());
                    pst.setString(5, ctownField.getText());
                    pst.setString(6, cphoneField.getText());
                    pst.setString(7, createDateField.getValue().toString());
                    pst.setString(8, typeBox.getSelectionModel().getSelectedItem().toString());
                }*/

                    PreparedStatement pst1 = conn.prepareStatement("Select clientid from clients where clientname=?");
                    pst1.setString(1, cnameField.getText());
                    ResultSet rs = pst1.executeQuery();
                    while (rs.next()) {
                        id = Integer.parseInt(rs.getString(1));
                    }
                    //*******Initialise the client in alltrans
                    PreparedStatement pst4 = conn.prepareStatement("Insert into alltrans(amount, paidby, clientid) values(?,?,?)");
                    pst4.setDouble(1, 0);
                    pst4.setString(2, "client");
                    pst4.setInt(3, id);
                    pst4.executeUpdate();

                    PreparedStatement pst2 = conn.prepareStatement("Insert into alltrans(amount, paidby, acc) values(?,?,?)");
                    pst2.setDouble(1, 0);
                    pst2.setString(2, "placer");
                    pst2.setString(3, "disburse");
                    pst2.executeUpdate();
                    //**********
                    /*PreparedStatement pst2 = conn.prepareStatement(
                        "insert into clientloans(clientname, startdate, amount, rate, tenor, fee, insurance, clientid) values(?,?,?,?,?,?,?,?)");
                pst2.setString(1, cnameField.getText());
                pst2.setString(2, startDateField.getValue().toString());
                pst2.setString(3, amountField.getText());
                pst2.setString(4, rateField.getText());
                pst2.setString(5, tenorField.getText());
                pst2.setString(6, feeField.getText());
                pst2.setString(7, insuranceField.getText());
                pst2.setInt(8, id);
                pst2.executeUpdate();*/
                    //*****************

                    PreparedStatement pst3 = conn.prepareStatement("Insert into guarantors(guarantorname, guarantoremail, guarantorplot, guarantorresidence, guarantortown, guarantorphone, guarantorrelationship, clientid) values (?,?,?,?,?,?,?,?)");
                    pst3.setString(1, gnameField.getText());
                    pst3.setString(2, gemailField.getText());
                    pst3.setString(3, gplotField.getText());
                    pst3.setString(4, gresField.getText());
                    pst3.setString(5, gtownField.getText());
                    pst3.setString(6, gphoneField.getText());
                    pst3.setString(7, relationshipBox1.getSelectionModel().getSelectedItem().toString());
                    pst3.setInt(8, id);
                    pst3.executeUpdate();

                    conn.commit();
                    conn.close();

                    cnameField.setText("");
                    cemailField.setText("");
                    cplotField.setText("");
                    cresField.setText("");
                    ctownField.setText("");
                    cphoneField.setText("");
                    gnameField.setText("");
                    gemailField.setText("");
                    gplotField.setText("");
                    gresField.setText("");
                    gtownField.setText("");
                    gphoneField.setText("");
                    //createDateField.setValue(null);
                    //typeBox.set;
                    //relationshipBox1.setValue(null);
                    other1Field.setText("");
                    other2Field.setText("");
                    specify1Field.setText("");
                    specify2Field.setText("");
                    specify3Field.setText("");

                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.initOwner(null);
                    alert.setTitle("Creating Customer");
                    alert.setHeaderText("A Customer was registered successfully.");
                    alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
                    alert.showAndWait();
                }
            }
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Error message");
            alert.setHeaderText("Data is missing." + e.getMessage());
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
            alert.showAndWait();
        }
    }

    /*@FXML
    public void handleProposalBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.proposalForm);
    }

    @FXML
    public void handleStatusBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.proposalStatus);
    }*/
    @FXML
    public void handleStatementBtn(ActionEvent evt) {
        //searchClients.getSelectionModel().clearSelection();
        myController.setScreen(MediumCapitalApp.statementForm);
    }

    @FXML
    public void handlePrintBtn(ActionEvent evt) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Print Button");
        alert.initOwner(null);
        alert.setContentText("This button has not been coded yet.");
        alert.setGraphic(new ImageView(this.getClass().getResource("mclogo2.png").toString()));
        alert.showAndWait();
    }

    @FXML
    public void handleStartBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.indexPage);
    }

    /*@FXML
    public void handleMouseClicked(MouseEvent mc) {
        searchClients.getItems().clear();
        try {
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
    }

    @FXML
    public void handleSearchBox(ActionEvent evt) {
        int name = searchClients.getSelectionModel().getSelectedIndex();
        clientsTable.getSelectionModel().select(name, nameCol);
    }*/
    public void handleBtn(ActionEvent evt) {

    }

    protected void addCustomerMainTableModel(ActionEvent t) {
        ObservableList<CustomerMainTableModel> data = clientsTable.getItems();
        data.add(new CustomerMainTableModel(
                nameCol.getText(), emailCol.getText(), plotCol.getText(),
                resCol.getText(), townCol.getText(), phoneCol.getText(),
                dateCol.getText()
        ));
    }

    private boolean isInputValid() {
        //throw new UnsupportedOperationException("Not supported yet.");
        String errorMessage = "";
        if (cnameField.getText() == null || cnameField.getText().length() == 0) {
            errorMessage += "You have not entered the Client's name\n";
        }
        if (cemailField.getText() == null || cemailField.getText().length() == 0) {
            errorMessage += "You have not entered the Client's email\n";
        }
        if (cplotField.getText() == null || cplotField.getText().length() == 0) {
            errorMessage += "You have not entered the Client's plot number\n";
        }
        if (cresField.getText() == null || cresField.getText().length() == 0) {
            errorMessage += "You have not entered the Client's residential area\n";
        }
        if (ctownField.getText() == null || ctownField.getText().length() == 0) {
            errorMessage += "You have not entered the Client's town\n";
        }
        if (cphoneField.getText() == null || cphoneField.getText().length() == 0) {
            errorMessage += "You have not entered the Client's phone number\n";
        }
        if (gnameField.getText() == null || gnameField.getText().length() == 0) {
            errorMessage += "You have not entered the Guarantor's name\n";
        }
        if (gemailField.getText() == null || gemailField.getText().length() == 0) {
            errorMessage += "You have not entered the Guarantor's email\n";
        }
        if (gplotField.getText() == null || gplotField.getText().length() == 0) {
            errorMessage += "You have not entered the Guarantor's plot number\n";
        }
        if (gresField.getText() == null || gresField.getText().length() == 0) {
            errorMessage += "You have not entered the Guarantor's residential area\n";
        }
        if (gtownField.getText() == null || gtownField.getText().length() == 0) {
            errorMessage += "You have not entered the Guarantor's town\n";
        }
        if (gphoneField.getText() == null || gphoneField.getText().length() == 0) {
            errorMessage += "You have not entered the Guarantor's phone number\n";
        }
        /*if (createDateField.getValue() == null || createDateField.getValue().toString().length() == 0) {
            errorMessage += "You have not entered the date of subscription\n";
        }
        if (startDateField.getValue() == null || startDateField.getValue().toString().length() == 0) {
            errorMessage += "You have not entered the date of subscription\n";
        }

        if (amountField.getText() == null || amountField.getText().length() == 0) {
            errorMessage += "You have not entered the date of subscription\n";
        }
        if (rateField.getText() == null || rateField.getText().length() == 0) {
            errorMessage += "You have not entered the rate\n";
        }
        if (tenorField.getText() == null || tenorField.getText().length() == 0) {
            errorMessage += "You have not entered the tenor\n";
        }
        if (feeField.getText() == null || feeField.getText().length() == 0) {
            errorMessage += "You have not entered the fee\n";
        }
        if (insuranceField.getText() == null || insuranceField.getText().length() == 0) {
            errorMessage += "You have not entered the date of subscription\n";
        }
        /*if (other1Field.getText() == null || other1Field.getText().length() == 0) {
            errorMessage += "You have not entered the Other\n";
        }
        if (other2Field.getText() == null || other2Field.getText().length() == 0) {
            errorMessage += "You have not entered the Other\n";
        }
        if (specify1Field.getText() == null || specify1Field.getText().length() == 0) {
            errorMessage += "You have not entered the Serial number\n";
        }
        if (specify2Field.getText() == null || specify2Field.getText().length() == 0) {
            errorMessage += "You have not entered the Serial number\n";
        }
        if (specify3Field.getText() == null || specify3Field.getText().length() == 0) {
            errorMessage += "You have not entered the Serial number\n";
        }*/
        if (errorMessage.length() == 0) {
            return true;
        } else {
            Alert alert = new Alert(AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Some fields are invalid.");
            alert.setHeaderText("Enter correct data into the fields");
            alert.setContentText(errorMessage);
            alert.showAndWait();
            return false;
        }
    }

    @Override
    public void setScreenParent(ScreensController screenParent) {
        myController = screenParent;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=mukupa90")) {

                PreparedStatement preparedStatement = conn.prepareStatement("Select clientname, clientemail,"
                        + "clientplot, clientresidence, clienttown, clientphone, clientcreatedate from clients");

                ResultSet rs = preparedStatement.executeQuery();
                while (rs.next()) {
                    ObservableList<CustomerMainTableModel> data = clientsTable.getItems();
                    data.add(new CustomerMainTableModel(
                            rs.getString(1), rs.getString(2), rs.getString(3),
                            rs.getString(4), rs.getString(5), rs.getString(6),
                            rs.getString(7)));
                    //searchClients.setTooltip(new Tooltip());
                    //searchClients.getItems().addAll(rs.getString(1));
                }
            } catch (SQLException ex) {
                Logger.getLogger(CustomerMainController.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(CustomerMainController.class.getName()).log(Level.SEVERE, null, ex);
        }

        FadeTransition fade = new FadeTransition(Duration.millis(3000), pageTitle);
        fade.setFromValue(1.0);
        fade.setToValue(0.1);
        fade.setCycleCount(Timeline.INDEFINITE);
        fade.play();
    }

}
