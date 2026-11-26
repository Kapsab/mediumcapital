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
import tableview.ProposalStatusTableModel;

/**
 * FXML Controller class
 *
 * @author Chikumbi Bwalya
 */
public class ProposalStatusController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    private ComboBox searchClients;
    @FXML
    private Label pageTitle;
    @FXML
    private Label loanLabel;
    @FXML
    private TableView<ProposalStatusTableModel> proposedClientsTable;
    @FXML
    private TableColumn<ProposalStatusTableModel, String> dateCol;
    @FXML
    private TableColumn<ProposalStatusTableModel, String> opbalanceCol;
    @FXML
    private TableColumn<ProposalStatusTableModel, String> rateCol;
    @FXML
    private TableColumn<ProposalStatusTableModel, String> interestCol;
    @FXML
    private TableColumn<ProposalStatusTableModel, String> totalLoanCol;
    @FXML
    private TableColumn<ProposalStatusTableModel, String> pRepayCol;
    @FXML
    private TableColumn<ProposalStatusTableModel, String> clbalanceCol;

    @FXML
    public void handleClientBtn(ActionEvent evt) {
        try {
            searchClients.setValue(null);
            proposedClientsTable.getItems().clear();
            myController.setScreen(MediumCapitalApp.customerMain);
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.initOwner(null);
            alert.setTitle("Loading New Screen");
            alert.setContentText("A new screen was not loaded");
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo2.png").toString()));
            alert.showAndWait();
        }
    }

    @FXML
    public void handleStartBtn(ActionEvent evt) {
        try {
            searchClients.getSelectionModel().clearSelection();
            proposedClientsTable.getItems().clear();
            myController.setScreen(MediumCapitalApp.indexPage);
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.initOwner(null);
            alert.setTitle("Loading New Screen");
            alert.setContentText("A new screen was not loaded");
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo2.png").toString()));
            alert.showAndWait();
        }
    }

    @FXML
    public void handleSearchBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        int id = 0;
        String myName = null;
        String dte = null, opb = null, ret = null, intr = null, tlon = null, rep = null, clb = null;

        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            if (searchClients.getValue() != null) {
                myName = searchClients.getSelectionModel().getSelectedItem().toString();
            }
            PreparedStatement pStatement = conn.prepareStatement("Select clientid from clients where clientname=?");
            pStatement.setString(1, myName);
            ResultSet rs2 = pStatement.executeQuery();
            while (rs2.next()) {
                id = Integer.parseInt(rs2.getString(1));
            }
            PreparedStatement pst = conn.prepareStatement("Select repaydate,"
                    + "initbalance, rate, interest, tloan, repayment, closingbalance from proposals2 where clientid=?");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                dte = rs.getString(1);
                opb = rs.getString(2);
                ret = rs.getString(3);
                intr = rs.getString(4);
                tlon = rs.getString(5);
                rep = rs.getString(6);
                clb = rs.getString(7);

                ObservableList<ProposalStatusTableModel> data = proposedClientsTable.getItems();
                data.add(new ProposalStatusTableModel(dte, opb, ret, intr, tlon, rep, clb));
            }
            conn.close();
        }
    }

    @FXML
    public void handlePrintBtn(ActionEvent evt) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Print Button");
        alert.initOwner(null);
        alert.setContentText("This button has not been coded yet.");
        alert.setGraphic(new ImageView(this.getClass().getResource("mclogo2.png").toString()));
        alert.showAndWait();
        /*int index=0;
        try {
            TablePosition pos = (TablePosition) proposedClientsTable.getSelectionModel().getSelectedCells().get(0);
            index = pos.getRow();
            String selected = proposedClientsTable.getItems().get(index).toString();
            selected = selected.substring(1, selected.indexOf(","));
            System.out.println(selected);
        } catch (Exception ex) {
            System.out.println(index);
        }*/
    }

    @FXML
    public void handleMouseClicked(MouseEvent mc) {
        searchClients.getItems().clear();
        proposedClientsTable.getItems().clear();
        try {
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
                PreparedStatement preparedStatement = conn.prepareStatement("Select clientname from clients");
                ResultSet rs = preparedStatement.executeQuery();

                while (rs.next()) {
                    searchClients.getItems().addAll(rs.getString(1));
                }

            } catch (SQLException ex) {
                Logger.getLogger(ProposalFormController.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ProposalFormController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    protected void addPoposalStatusTableModel(ActionEvent t) {
        ObservableList<ProposalStatusTableModel> data = proposedClientsTable.getItems();
        data.add(new ProposalStatusTableModel(
                dateCol.getText(), opbalanceCol.getText(), rateCol.getText(),
                interestCol.getText(), totalLoanCol.getText(),
                pRepayCol.getText(), clbalanceCol.getText()));
    }

    @Override
    public void setScreenParent(ScreensController screenParent) {
        myController = screenParent;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        //searchClients.getSelectionModel().clearSelection(0);
        proposedClientsTable.getItems().clear();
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
                Logger.getLogger(ProposalFormController.class
                        .getName()).log(Level.SEVERE, null, ex);

            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ProposalFormController.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
        FadeTransition fade = new FadeTransition(Duration.millis(3000), pageTitle);
        fade.setFromValue(1.0);
        fade.setToValue(0.1);
        fade.setCycleCount(Timeline.INDEFINITE);
        fade.play();
    }

}
