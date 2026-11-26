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
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import mediumcapitalapp.MediumCapitalApp;
import tableview.LiabilitiesTableModel;

/**
 * FXML Controller class
 *
 * @author Chikumbi Bwalya
 */
public class BankAccountsController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    private ComboBox accountType;
    @FXML
    private Label pageTitle;
    @FXML
    private TableView<LiabilitiesTableModel> accountsTable;
    @FXML
    private TableColumn<LiabilitiesTableModel, String> dateCol;
    @FXML
    private TableColumn<LiabilitiesTableModel, Double> amountCol;
    @FXML
    private TableColumn<LiabilitiesTableModel, Double> opbalanceCol;
    @FXML
    private TableColumn<LiabilitiesTableModel, String> descriprCol;

    @FXML
    public void handleStartBtn(ActionEvent evt) {
        accountsTable.getItems().clear();
        myController.setScreen(MediumCapitalApp.indexPage);
    }

    @FXML
    public void handleAdminBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        try {accountsTable.getItems().clear();
        double amount, balance, cbalance;
        String date, desc, name;
        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            PreparedStatement ps = conn.prepareStatement("select transdate,"
                    + "amount, initbalance, closingbalance, description from admins");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                date = rs.getString(1);
                amount = Double.parseDouble(rs.getString(2));
                balance = Double.parseDouble(rs.getString(3));
                cbalance = Double.parseDouble(rs.getString(4));
                desc = rs.getString(5);
                name = "banking";   //rs.getString(6);
                ObservableList<LiabilitiesTableModel> data = accountsTable.getItems();
                data.add(new LiabilitiesTableModel(date, balance, amount, cbalance, desc, name));
            }
            conn.close();
            
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Bank Accounts - Admin");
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
    public void handleOperationsBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        try {accountsTable.getItems().clear();
        double amount, balance, cbalance;
        String date, desc, name;
        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            PreparedStatement ps = conn.prepareStatement("select transdate,"
                    + "amount, initbalance, closingbalance, description from operations");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                date = rs.getString(1);
                amount = Double.parseDouble(rs.getString(2));
                balance = Double.parseDouble(rs.getString(3));
                cbalance = Double.parseDouble(rs.getString(4));
                desc = rs.getString(5);
                name = "banking";  //rs.getString(6);
                ObservableList<LiabilitiesTableModel> data = accountsTable.getItems();
                data.add(new LiabilitiesTableModel(date, balance, amount, cbalance, desc, name));
            }
            conn.close();
            
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Bank Accounts - Operations");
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
    public void handlePettyCashBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        try {accountsTable.getItems().clear();
        double amount, balance, cbalance;
        String date, desc, name;
        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            PreparedStatement ps = conn.prepareStatement("select transdate,"
                    + "amount, initbalance, closingbalance, description from pettycash");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                date = rs.getString(1);
                amount = Double.parseDouble(rs.getString(2));
                balance = Double.parseDouble(rs.getString(3));
                cbalance = Double.parseDouble(rs.getString(4));
                desc = rs.getString(5);
                name = "banking";  //rs.getString(6);
                ObservableList<LiabilitiesTableModel> data = accountsTable.getItems();
                data.add(new LiabilitiesTableModel(date, balance, amount, cbalance, desc, name));
            }
            conn.close();
            
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Bank Accounts - Petty Cash");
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
    public void handleDollarBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        try {accountsTable.getItems().clear();
        double amount, balance, cbalance;
        String date, desc, name;
        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            PreparedStatement ps = conn.prepareStatement("select transdate,"
                    + "amount, initbalance,closingbalance, description from dollar");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                date = rs.getString(1);
                amount = Double.parseDouble(rs.getString(2));
                balance = Double.parseDouble(rs.getString(3));
                cbalance = Double.parseDouble(rs.getString(4));
                desc = rs.getString(5);
                name = "banking";  //rs.getString(6);
                ObservableList<LiabilitiesTableModel> data = accountsTable.getItems();
                data.add(new LiabilitiesTableModel(date, balance, amount, cbalance, desc, name));
            }
            conn.close();
            
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Bank Accounts - Dollar");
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
    public void handleKwachaBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        try {accountsTable.getItems().clear();
        double amount, balance, cbalance;
        String date, desc, name;
        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            PreparedStatement ps = conn.prepareStatement("select transdate,"
                    + "amount, initbalance,closingbalance, description from kwacha");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                date = rs.getString(1);
                amount = Double.parseDouble(rs.getString(2));
                balance = Double.parseDouble(rs.getString(3));
                cbalance = Double.parseDouble(rs.getString(4));
                desc = rs.getString(5);
                name = "banking";  //rs.getString(6);
                ObservableList<LiabilitiesTableModel> data = accountsTable.getItems();
                data.add(new LiabilitiesTableModel(date, balance, amount, cbalance, desc, name));
            }
            conn.close();
            
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Bank Accounts - Kwacha");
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
    public void handleRandBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        try {accountsTable.getItems().clear();
        double amount, balance, cbalance;
        String date, desc, name;
        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            PreparedStatement ps = conn.prepareStatement("select transdate,"
                    + "amount, initbalance,closingbalance, description from rand");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                date = rs.getString(1);
                amount = Double.parseDouble(rs.getString(2));
                balance = Double.parseDouble(rs.getString(3));
                cbalance = Double.parseDouble(rs.getString(4));
                desc = rs.getString(5);
                name = "banking";  //rs.getString(6);
                ObservableList<LiabilitiesTableModel> data = accountsTable.getItems();
                data.add(new LiabilitiesTableModel(date, balance, amount, cbalance, desc, name));
            }
            conn.close();
            
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Bank Accounts - Rand");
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
    public void handleFinanceBtn(ActionEvent evt) {
        accountsTable.getItems().clear();
        myController.setScreen(MediumCapitalApp.financeMain);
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
