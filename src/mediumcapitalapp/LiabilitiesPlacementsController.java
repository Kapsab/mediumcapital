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
import java.util.ResourceBundle;
import javafx.animation.FadeTransition;
import javafx.animation.Timeline;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import mediumcapitalapp.MediumCapitalApp;
import tableview.LiabilitiesPlacementsTableModel;

/**
 * FXML Controller class
 *
 * @author Chikumbi Bwalya
 */
public class LiabilitiesPlacementsController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    private Label pageTitle;
    @FXML
    private TableView<LiabilitiesPlacementsTableModel> statementPlacersTable;
    
    @FXML
    public void handleViewBtn(ActionEvent evt) {
        try {
            statementPlacersTable.getItems().clear();

            //double amount, balance, cbalance;
            String date, desc, name, transtype, refr, amount, balance, cbalance;
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

                PreparedStatement ps = conn.prepareStatement("select transdate,"
                        + "narration, initbalance, additional, closingbalance, description, "
                        + "transactiontype, reference from operations");
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    date = rs.getString(1);
                    name = rs.getString(2);
                    balance = rs.getString(3);
                    amount = rs.getString(4);
                    cbalance = rs.getString(5);
                    desc = rs.getString(6);
                    transtype = rs.getString(7);
                    refr = rs.getString(8);
                    ObservableList<LiabilitiesPlacementsTableModel> data = statementPlacersTable.getItems();
                    data.add(new LiabilitiesPlacementsTableModel(date, name, balance, amount, cbalance, desc, transtype, refr));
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
        }
    }

    @FXML
    private void handleClientBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.liabilityForm);
    }

    @FXML
    private void handleStartBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.indexPage);
    }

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
