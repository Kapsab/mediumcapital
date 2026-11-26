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
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.util.Duration;
import mediumcapitalapp.MediumCapitalApp;
import tableview.PlacementStatementFormTableModel;
//import tableview.StatementFormTableModel;

/**
 * FXML Controller class
 *
 * @author HOME
 */
public class PlacementStatementFormController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    private Label pageTitle;
    @FXML
    private ComboBox searchClients;
    @FXML
    private TableView<PlacementStatementFormTableModel> statementPlacersTable;
    @FXML
    private TableColumn<PlacementStatementFormTableModel, String> dateCol;
    @FXML
    private TableColumn<PlacementStatementFormTableModel, String> intbalanceCol;
    @FXML
    private TableColumn<PlacementStatementFormTableModel, String> rateCol;
    @FXML
    private TableColumn<PlacementStatementFormTableModel, String> interestCol;
    @FXML
    private TableColumn<PlacementStatementFormTableModel, String> totalLoanCol;
    @FXML
    private TableColumn<PlacementStatementFormTableModel, String> pRepayCol;
    @FXML
    private TableColumn<PlacementStatementFormTableModel, String> aRepayCol;
    @FXML
    private TableColumn<PlacementStatementFormTableModel, String> varianceCol;
    @FXML
    private TableColumn<PlacementStatementFormTableModel, String> clbalanceCol;

    @FXML
    public void handleClientBtn(ActionEvent evt) {
        try {
            searchClients.getItems().clear();
            statementPlacersTable.getItems().clear();
            myController.setScreen(MediumCapitalApp.placementMain);
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.initOwner(null);
            alert.setTitle("Loading New Screen");
            alert.setContentText("A new screen was not loaded\n" + e.getMessage());
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo2.png").toString()));
            alert.showAndWait();
        }
    }

    @FXML
    public void handleStartBtn(ActionEvent evt) {
        searchClients.getItems().clear();
        statementPlacersTable.getItems().clear();
        myController.setScreen(MediumCapitalApp.indexPage);
    }

    @FXML
    public void handleMouseClicked(MouseEvent mc) {
        searchClients.getItems().clear();
        statementPlacersTable.getItems().clear();
        try {
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://"
                    + "localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

                PreparedStatement preparedStatement = conn.prepareStatement("Select placername from placers");

                ResultSet rs = preparedStatement.executeQuery();
                while (rs.next()) {
                    searchClients.getItems().addAll(rs.getString(1));
                }
            } catch (SQLException ex) {
                Logger.getLogger(PlacementStatementFormController.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(PlacementStatementFormController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @FXML
    public void handleSearchBox(ActionEvent evt) throws SQLException, ClassNotFoundException {
        int id = 0;
        String col1, col2, col3, col4, col5, col6, col7, col8, col9;
        
        ObservableList<PlacementStatementFormTableModel> data1 = statementPlacersTable.getItems();
        data1.clear();

        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

            String myName = searchClients.getSelectionModel().getSelectedItem().toString();

            PreparedStatement pst = conn.prepareStatement("Select placerid from placers where placername=?");
            pst.setString(1, myName);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                id = Integer.parseInt(rs.getString(1));
            }

            PreparedStatement pst1 = conn.prepareStatement(
                    "Select transdate, initbalance, amount, totalamount, rate, "
                            + "minterest, mipaid, mppaid, closingbalance from placerstatememt where placerid=?");
            pst1.setInt(1, id);
            ResultSet rs1 = pst1.executeQuery();
            
            while (rs1.next()) {

                col1 = rs1.getString(1);
                col2 = rs1.getString(2);
                col3 = rs1.getString(3);
                col4 = rs1.getString(4);
                col5 = rs1.getString(5);
                col6 = rs1.getString(6);
                col7 = rs1.getString(7);
                col8 = rs1.getString(8);
                col9 = rs1.getString(9);
                //col10 = rs1.getString(10);

                /*while (rs1.next()) {
                    col7 = rs1.getString(1);
                    double variance = Double.parseDouble(col6) - Double.parseDouble(col7);
                    double clbalance = Double.parseDouble(col7) - Double.parseDouble(col5);*/
                ObservableList<PlacementStatementFormTableModel> data = statementPlacersTable.getItems();
                data.add(new PlacementStatementFormTableModel(col1, Double.parseDouble(col2),
                        Double.parseDouble(col3), Double.parseDouble(col4),
                        Double.parseDouble(col5), Double.parseDouble(col6),
                        Double.parseDouble(col7), Double.parseDouble(col8),
                        Double.parseDouble(col9)));    //variance, clbalance));
                //conn.close();

                //}
            }
            conn.close();
            
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Creating Placement");
            alert.setHeaderText("Data was collected successful.");
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
            alert.showAndWait();
        }
    }

    @Override
    public void setScreenParent(ScreensController screenParent) {
        myController = screenParent;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        searchClients.getItems().clear();
        statementPlacersTable.getItems().clear();
        /*try {
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://"
                    + "localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

                PreparedStatement preparedStatement = conn.prepareStatement("Select placername from placers");

                ResultSet rs = preparedStatement.executeQuery();
                while (rs.next()) {
                    searchClients.getItems().addAll(rs.getString(1));
                }
            } catch (SQLException ex) {
                Logger.getLogger(PlacementStatementFormController.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(PlacementStatementFormController.class.getName()).log(Level.SEVERE, null, ex);
        }*/

        FadeTransition fade = new FadeTransition(Duration.millis(3000), pageTitle);
        fade.setFromValue(1.0);
        fade.setToValue(0.1);
        fade.setCycleCount(Timeline.INDEFINITE);
        fade.play();
    }

}
