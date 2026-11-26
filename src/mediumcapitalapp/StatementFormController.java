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
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.animation.FadeTransition;
import javafx.animation.Timeline;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.util.Duration;
import mediumcapitalapp.MediumCapitalApp;
import tableview.StatementFormTableModel;

/**
 * FXML Controller class
 *
 * @author HOME
 */
public class StatementFormController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    private Label pageTitle;
    @FXML
    private ComboBox searchClients;
    @FXML
    private TableView<StatementFormTableModel> statementClientsTable;
    @FXML
    private TableColumn<StatementFormTableModel, String> dateCol;
    @FXML
    private TableColumn<StatementFormTableModel, String> opbalanceCol;
    @FXML
    private TableColumn<StatementFormTableModel, String> rateCol;
    @FXML
    private TableColumn<StatementFormTableModel, String> interestCol;
    @FXML
    private TableColumn<StatementFormTableModel, String> totalLoanCol;
    @FXML
    private TableColumn<StatementFormTableModel, String> pRepayCol;
    @FXML
    private TableColumn<StatementFormTableModel, String> aRepayCol;
    @FXML
    private TableColumn<StatementFormTableModel, Double> varianceCol;
    @FXML
    private TableColumn<StatementFormTableModel, Double> clbalanceCol;

    @FXML
    public void handleClientBtn(ActionEvent evt) {
        try {
            searchClients.getSelectionModel().clearSelection();
            statementClientsTable.getItems().clear();
            myController.setScreen(MediumCapitalApp.customerMain);
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.initOwner(null);
            alert.setTitle("Loading New Screen");
            alert.setContentText("A new screen was not loaded");
            alert.showAndWait();
        }
    }

    @FXML
    public void handleStartBtn(ActionEvent evt) {
        searchClients.getSelectionModel().clearSelection();
        statementClientsTable.getItems().clear();
        myController.setScreen(MediumCapitalApp.indexPage);
    }

    public void handleViewBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        int id = 0;
        int bal = 0;
        //double insuranceD = 0, feeD = 0, rateD = 0, interest = 0, totalLoan = 0, clbalance = 0, variance;
        String col1, col2, col3, col4, col5, col6, col7, col8, col9;
        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            String myName = searchClients.getSelectionModel().getSelectedItem().toString();
            PreparedStatement pState = conn.prepareStatement(
                    "Select clientid from clients where clientname=?");
            pState.setString(1, myName);
            ResultSet rs = pState.executeQuery();
            while(rs.next()) {
                id = Integer.parseInt(rs.getString(1));
            }

            PreparedStatement pst = conn.prepareStatement("Select repaydate, initbalance, rate, interest, tloan, intpaid, pripaid, closingbalance from proposals2 where clientid=?");
            pst.setInt(1, id);
            ResultSet rs2 = pst.executeQuery();
            while (rs2.next()) {
                //id = rs2.getString(1);
                col1 = rs2.getString(1);
                col2 = rs2.getString(2);
                col3 = rs2.getString(3);
                col4 = rs2.getString(4);
                col5 = rs2.getString(5);
                col6 = rs2.getString(6);
                col7 = rs2.getString(7);
                col8 = rs2.getString(8);
                //col9 = rs2.getString(9);

                
                ObservableList<StatementFormTableModel> data = statementClientsTable.getItems();
                data.add(new StatementFormTableModel(col1, Double.parseDouble(col2),
                        Double.parseDouble(col3), Double.parseDouble(col4), Double.parseDouble(col5),
                        Double.parseDouble(col6), Double.parseDouble(col7), Double.parseDouble(col8))); //, Double.parseDouble(col9)));  //variance, clbalance));
            }
            //}
            //} catch (Exception e) {
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.initOwner(null);
            alert.setTitle("View Statement");
            //alert.setHeaderText("Missing Information");
            alert.setContentText("Data was collectd successfully");
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo2.png").toString()));
            alert.showAndWait();
            //}
        }
    }

    @FXML
    public void handleMouseClicked(MouseEvent mc) {
        searchClients.getItems().clear();
        statementClientsTable.getItems().clear();
        try {
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
                PreparedStatement preparedStatement = conn.prepareStatement("Select clientname from clients");
                ResultSet rs = preparedStatement.executeQuery();
                while (rs.next()) {
                    searchClients.getItems().addAll(rs.getString(1));

                }
            } catch (SQLException ex) {
                Logger.getLogger(StatementFormController.class
                        .getName()).log(Level.SEVERE, null, ex);

            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(StatementFormController.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void setScreenParent(ScreensController screenParent) {
        myController = screenParent;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        searchClients.getSelectionModel().clearSelection();
        statementClientsTable.getItems().clear();
        try {
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://"
                    + "localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

                PreparedStatement preparedStatement = conn.prepareStatement("Select clientname from clients");

                ResultSet rs = preparedStatement.executeQuery();
                while (rs.next()) {
                    searchClients.getItems().addAll(rs.getString(1));

                }
            } catch (SQLException ex) {
                Logger.getLogger(StatementFormController.class
                        .getName()).log(Level.SEVERE, null, ex);

            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(StatementFormController.class
                    .getName()).log(Level.SEVERE, null, ex);
        }

        FadeTransition fade = new FadeTransition(Duration.millis(3000), pageTitle);
        fade.setFromValue(1.0);
        fade.setToValue(0.1);
        fade.setCycleCount(Timeline.INDEFINITE);
        fade.play();
    }

}
