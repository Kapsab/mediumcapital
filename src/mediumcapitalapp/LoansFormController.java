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
import mediumcapitalapp.MediumCapitalApp;
import tableview.LiabilitiesTableModel;

/**
 * FXML Controller class
 *
 * @author Chikumbi Bwalya
 */
public class LoansFormController implements Initializable, ControlledScreen {
    
    ScreensController myController;
    
    @FXML
    private ComboBox accountType;
    @FXML
    private Label pageTitle;
    @FXML
    private TableView<LiabilitiesTableModel> assetsTable;
    @FXML
    private TableColumn<LiabilitiesTableModel, String> dateCol;
    @FXML
    private TableColumn<LiabilitiesTableModel, Double> amountCol;
    @FXML
    private TableColumn<LiabilitiesTableModel, Double> opbalanceCol;
    @FXML
    private TableColumn<LiabilitiesTableModel, String> descriprCol;
    
    @FXML
    public void handleRefreshBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        try {assetsTable.getItems().clear();

        double amount, balance, cbalance;
        String date, desc, name;
        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

            PreparedStatement ps = conn.prepareStatement("select loandate,"
                    + "amount, initbalance, closingbalance, description, clientname from loans");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                date = rs.getString(1);
                amount = Double.parseDouble(rs.getString(2));
                balance = Double.parseDouble(rs.getString(3));
                cbalance = Double.parseDouble(rs.getString(4));
                desc = rs.getString(5);
                name = rs.getString(6);
                ObservableList<LiabilitiesTableModel> data = assetsTable.getItems();
                data.add(new LiabilitiesTableModel(date, balance, amount, cbalance, desc, name));
            }

            conn.commit();
            conn.close();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.initOwner(null);
            alert.setTitle("Assets - Bank Loans");
            alert.setHeaderText("Data collected successfully.");
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
            alert.showAndWait();
        }
        /*accountsTable.getItems().clear();
        double amount, balance;
        String date, desc;
        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            PreparedStatement ps = conn.prepareStatement("select transdate,"
                    + "amount, initbalance, description from totalloan");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                date = rs.getString(1);
                amount = Double.parseDouble(rs.getString(2));
                balance = Double.parseDouble(rs.getString(3));
                desc = rs.getString(4);
                ObservableList<LiabilitiesTableModel> data = accountsTable.getItems();
                data.add(new LiabilitiesTableModel(date, amount, balance, desc));
            }
            conn.close();
            
            Alert alert = new Alert(AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Bank Accounts - Admin");
            alert.setHeaderText("Data collected successfully.");
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
            alert.showAndWait();
        }*/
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
