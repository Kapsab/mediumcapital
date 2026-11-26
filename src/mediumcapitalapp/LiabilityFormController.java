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
public class LiabilityFormController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    TableView<LiabilitiesTableModel> liabilitiesTable;
    @FXML
    TableColumn<LiabilitiesTableModel, String> dateCol;
    @FXML
    TableColumn<LiabilitiesTableModel, Double> amountCol;
    @FXML
    TableColumn<LiabilitiesTableModel, Double> opbCol;
    @FXML
    TableColumn<LiabilitiesTableModel, String> descCol;
    @FXML
    Label pageTitle = new Label();

    @FXML
    public void handlePlacementBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {

        myController.setScreen(MediumCapitalApp.liabilitiesPlacement);
        /*try {
            liabilitiesTable.getItems().clear();

            double amount, balance, add;
            String date, desc;
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

                PreparedStatement ps = conn.prepareStatement("select transdate,"
                        + "principle, interest, initbalance, description from operations");
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    date = rs.getString(1);
                    amount = Double.parseDouble(rs.getString(2)) + Double.parseDouble(rs.getString(3));
                    balance = Double.parseDouble(rs.getString(4));
                    desc = rs.getString(5);
                    //add = Double.parseDouble(rs.getString(5));
                    ObservableList<LiabilitiesTableModel> data = liabilitiesTable.getItems();
                    data.add(new LiabilitiesTableModel(date, amount, balance, desc));
                }

                conn.commit();
                conn.close();
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.initOwner(null);
                alert.setTitle("Liabilities - Placement");
                alert.setHeaderText("Data collected successfully.");
                alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
                alert.showAndWait();
            }
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Error message");
            alert.setHeaderText("Data is missing." + e.getMessage());
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
            alert.showAndWait();
        }*/
    }

    @FXML
    public void handleBankLoanBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {

        try {
            liabilitiesTable.getItems().clear();

            double balance, amount;
            String date, name, desc;
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

                /*PreparedStatement ps = conn.prepareStatement("select loandate,"
                    + "clientname, initbalance, amount, description from loans");*/ //original code
                PreparedStatement ps = conn.prepareStatement("select repaydate, "
                        + "clientname, tloan, pripaid, intpaid from proposals2 ");
                //+ "where tloan=(select min(tloan) from proposals2");
                //PreparedStatement ps = conn.prepareStatement("select repaydate, "
                // + "clientname, tloan, pripaid, intpaid from proposals2 group by repaydate");//"
                //+ "where tloan=(select min(tloan) from proposals2 group by clientname");

                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    /*date = rs.getString(1);
                name = rs.getString(2);
                amount = Double.parseDouble(rs.getString(3));
                balance = Double.parseDouble(rs.getString(4));
                desc = rs.getString(5);
                ObservableList<LiabilitiesTableModel> data = liabilitiesTable.getItems();
                data.add(new LiabilitiesTableModel(date, name, balance, amount, desc));*/
                    date = rs.getString(1);
                    name = rs.getString(2);
                    amount = Double.parseDouble(rs.getString(3));
                    balance = -(Double.parseDouble(rs.getString(4)) + Double.parseDouble(rs.getString(5)));
                    desc = "kapansa";//rs.getString(5);
                    ObservableList<LiabilitiesTableModel> data = liabilitiesTable.getItems();
                    //data.add(new LiabilitiesTableModel(date, name, balance, amount,, desc));
                }

                conn.commit();
                conn.close();
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.initOwner(null);
                alert.setTitle("Liabilities - Bank Loans");
                alert.setHeaderText("Data collected successfully.");
                alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
                alert.showAndWait();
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
    public void handleProvisionBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {

        try {
            liabilitiesTable.getItems().clear();

            double amount, balance;
            String date, desc;
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

                PreparedStatement ps = conn.prepareStatement("select expensedate, amount, initbalance, description from provision");
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    date = rs.getString(1);
                    amount = Double.parseDouble(rs.getString(2));
                    balance = Double.parseDouble(rs.getString(3));
                    desc = rs.getString(4);
                    ObservableList<LiabilitiesTableModel> data = liabilitiesTable.getItems();
                    //data.add(new LiabilitiesTableModel(date, "testing", amount, balance, desc));
                }

                conn.commit();
                conn.close();
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.initOwner(null);
                alert.setTitle("Liabilities - Provision");
                alert.setHeaderText("Data collected successfully.");
                alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
                alert.showAndWait();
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
    public void handleInsuranceBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {

        try {
            liabilitiesTable.getItems().clear();

            double amount, balance, cbalance;
            String date, desc, name;
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

                PreparedStatement ps = conn.prepareStatement(
                        "select transdate, naration, initbalance, amount, closingbalance, transactiontype from insurance");
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    date = rs.getString(1);
                    name = rs.getString(2);
                    balance = Double.parseDouble(rs.getString(3));
                    amount = Double.parseDouble(rs.getString(4));
                    cbalance = Double.parseDouble(rs.getString(5));
                    desc = rs.getString(6);
                    ObservableList<LiabilitiesTableModel> data = liabilitiesTable.getItems();
                    data.add(new LiabilitiesTableModel(date, balance, amount, cbalance, name, desc));
                }

                conn.commit();
                conn.close();
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.initOwner(null);
                alert.setTitle("Liabilities - Insurance");
                alert.setHeaderText("Data collected successfully.");
                alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
                alert.showAndWait();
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
    public void handleFinanceBtn(ActionEvent evt) {

        //liabilitiesTable.getItems().clear();
        liabilitiesTable.getItems().clear();
        myController.setScreen(MediumCapitalApp.financeMain);
    }

    @FXML
    public void handleStartBtn(ActionEvent evt) {
        liabilitiesTable.getItems().clear();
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
