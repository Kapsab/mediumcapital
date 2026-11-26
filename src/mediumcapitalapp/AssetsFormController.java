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
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import mediumcapitalapp.MediumCapitalApp;

/**
 * FXML Controller class
 *
 * @author Chikumbi Bwalya
 */
public class AssetsFormController implements Initializable, ControlledScreen {

    ScreensController myController;
    
    ComboBox assetField = new ComboBox();
    TextField rateField = new TextField();
    TextField quantityField = new TextField();
    TextField unitPriceField = new TextField();
    DatePicker createDateField = new DatePicker();
    ToggleGroup tGroup = new ToggleGroup();
    //ComboBox searchClients = new ComboBox();

    @FXML
    public void handleCreateBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        try {
            Dialog dialog = new Dialog();
            dialog.setTitle("Asset Depreciation Form");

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

            assetField.setPromptText("Select Asset");
            assetField.setPrefWidth(240);
            assetField.setEditable(true);
            grid.add(assetField, 1, 1);
                    
            quantityField.setPromptText("number of items");
            quantityField.setPrefWidth(240);
            //quantityField.setDisable(true);
            grid.add(quantityField, 1, 2);

            unitPriceField.setPromptText("");
            unitPriceField.setPrefWidth(240);
            //unitPriceField.setDisable(true);
            grid.add(unitPriceField, 1, 3);

            rateField.setPromptText("20, 30");
            rateField.setPrefWidth(240);
            //rateField.setDisable(true);
            grid.add(rateField, 1, 4);

            createDateField.setPromptText("dd/mm/yyyy");
            createDateField.setPrefWidth(240);
            //createDateField.setDisable(true);
            //createDateField.setValue(LocalDate.now());
            grid.add(createDateField, 1, 5);

            Label custLabel = new Label("New Fixed Asset Form");
            custLabel.setFont(Font.font("Comic Sans MS", 16));
            custLabel.setTextFill(Color.web("#006400"));

            grid.add(custLabel, 0, 0, 2, 1);
            grid.add(new Label("Item name:"), 0, 1);
            grid.add(new Label("Quantity:"), 0, 2);
            grid.add(new Label("Unit price:"), 0, 3);
            grid.add(new Label("Rate:"), 0, 4);
            grid.add(new Label("Purchase date:"), 0, 5);
            

            dialog.getDialogPane().setContent(grid);
            Platform.runLater(() -> assetField.requestFocus());
            dialog.showAndWait();

            //if (isInputValid()) {
            int id = 0;
            int id2 = 0;
            double total = 0, total1 = 0, total2 = 0, total3 = 0, gtotal = 0, totals = 0, ntotal = 0, tot = 0;
            String myName = null;
            String rated = null, feed = null, insured = null;

            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
                if (assetField.getValue() != null) {
                    myName = assetField.getSelectionModel().getSelectedItem().toString();
                }
                
                    //***** start STEP 1
                    /*PreparedStatement ps = conn.prepareStatement(
                            "Select sum(amount) from alltrans where acc=?");
                    ps.setString(1, "Fee");
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) {
                        total = Double.parseDouble(rs.getString(1));
                    }
                    PreparedStatement ps1 = conn.prepareStatement(
                            "Select sum(amount) from alltrans where acc=?");
                    ps1.setString(1, "Insurance");
                    ResultSet rs1 = ps1.executeQuery();
                    while (rs1.next()) {
                        total1 = Double.parseDouble(rs1.getString(1));
                    }
                    PreparedStatement ps2 = conn.prepareStatement(
                            "Select sum(amount) from alltrans where acc=?");
                    ps2.setString(1, "disburse");
                    ResultSet rs2 = ps2.executeQuery();
                    while (rs2.next()) {
                        total2 = Double.parseDouble(rs2.getString(1));
                    }
                    PreparedStatement ps5 = conn.prepareStatement(
                            "Select clientid from clients where clientname=?");
                    ps5.setString(1, myName);
                    ResultSet rs5 = ps5.executeQuery();
                    while (rs5.next()) {
                        id = Integer.parseInt(rs5.getString(1));
                    }   //***** end STEP 1

                    //***** start STEP 2
                    PreparedStatement ps3 = conn.prepareStatement(
                            "Select sum(amount) from alltrans where paidby=?");
                    ps3.setString(1, "placer");
                    ResultSet rs3 = ps3.executeQuery();
                    while (rs3.next()) {
                        total3 = Double.parseDouble(rs3.getString(1));
                    }   //***** end STEP 2

                    //*************
                    gtotal = total + total1 + total2;
                    //System.out.println(gtotal);

                    //***** start STEP 3
                    PreparedStatement ps4 = conn.prepareStatement("Insert into Operations"
                            + "(transdate, initbalance, principle, interest, description, additional) values (?,?,?,?,?,?)");

                    ps4.setString(1, createDateField.getValue().toString());
                    ps4.setDouble(2, total3);
                    ps4.setDouble(3, -Double.parseDouble(amountField.getText()));
                    ps4.setDouble(4, 0.0);
                    ps4.setString(5, tGroup.getSelectedToggle().getUserData().toString());
                    ps4.setString(6, "0.0");
                    ps4.executeUpdate();
                    //***** end STEP 3

                    //***** start STEP 4
                    PreparedStatement pst1 = conn.prepareStatement("Insert into Admins"
                            + "(transdate, initbalance, principle, interest, description) values (?,?,?,?,?)");

                    pst1.setString(1, createDateField.getValue().toString());
                    pst1.setDouble(2, -(total + total1));
                    pst1.setDouble(3, Double.parseDouble(feeField.getText())
                            + Double.parseDouble(insuranceField.getText()));    // + Double.parseDouble(amountField.getText())
                    pst1.setDouble(4, 0.0);
                    pst1.setString(5, tGroup.getSelectedToggle().getUserData().toString());
                    pst1.executeUpdate();

                    PreparedStatement pst2 = conn.prepareStatement("Insert into insurance"
                            + "(expensedate, initbalance, amount, description) values (?,?,?,?)");

                    pst2.setString(1, createDateField.getValue().toString());
                    pst2.setDouble(2, -total1);
                    pst2.setDouble(3, Double.parseDouble(insuranceField.getText()));
                    pst2.setString(4, tGroup.getSelectedToggle().getUserData().toString());
                    pst2.executeUpdate();

                    PreparedStatement pst3 = conn.prepareStatement("Insert into fees"
                            + "(expensedate, initbalance, amount, description) values (?,?,?,?)");
                    pst3.setString(1, createDateField.getValue().toString());
                    pst3.setDouble(2, -total);
                    pst3.setDouble(3, Double.parseDouble(feeField.getText()));
                    pst3.setString(4, tGroup.getSelectedToggle().getUserData().toString());
                    pst3.executeUpdate();

                    PreparedStatement pst4 = conn.prepareStatement("Insert into loans"
                            + "(loandate, initbalance, amount, description) values (?,?,?,?)");
                    pst4.setString(1, createDateField.getValue().toString());
                    pst4.setDouble(2, -gtotal);
                    pst4.setDouble(3, Double.parseDouble(feeField.getText()) + Double.parseDouble(amountField.getText()) + Double.parseDouble(insuranceField.getText()));
                    pst4.setString(4, tGroup.getSelectedToggle().getUserData().toString());
                    pst4.executeUpdate();

                    //***** insert into clientloans for statement *****
                    PreparedStatement pst9 = conn.prepareStatement("Insert into clientloans"
                            + "(clientid, clientname, rate, tenor, fee, insurance) values (?,?,?,?,?,?)");
                    pst9.setInt(1, id);
                    pst9.setString(2, myName);
                    pst9.setDouble(3, Double.parseDouble(rateField.getText()));
                    pst9.setDouble(4, Double.parseDouble(tenorField.getText()));
                    pst9.setDouble(5, Double.parseDouble(feeField.getText()));
                    pst9.setDouble(6, Double.parseDouble(insuranceField.getText()));
                    pst9.executeUpdate();
                    //*****

                    //***** end STEP 4
                    //***** start STEP 5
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
                    pst8.executeUpdate();

                    conn.commit();
                    conn.close();

                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.initOwner(null);
                    alert.setTitle("Loan Disbursement");
                    alert.setHeaderText("Loan disbursement was made successfully.");
                    alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
                    alert.showAndWait();

                    rateField.setText("");
                    quantityField.setText("");
                    unitPriceField.setText("");
                    createDateField.getEditor().clear();
                */                    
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

    @FXML
    public void handleAssetBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.assetsMain);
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
        // TODO
    }

}
