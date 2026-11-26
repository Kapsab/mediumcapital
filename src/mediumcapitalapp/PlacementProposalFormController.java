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
import java.time.format.DateTimeFormatter;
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
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.util.Duration;
import mediumcapitalapp.MediumCapitalApp;
import tableview.PlacementProposalFormTableModel;

/**
 * FXML Controller class
 *
 * @author HOME
 */
public class PlacementProposalFormController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    private ComboBox searchClients;
    @FXML
    private Button addItemBtn;
    @FXML
    private TextField opbField;
    @FXML
    private TextField rateField;
    @FXML
    private TextField prField;
    @FXML
    private DatePicker dateField;
    @FXML
    private Label pageTitle;
    @FXML
    private TableView<PlacementProposalFormTableModel> proposedPlacersTable;
    @FXML
    private TableColumn<PlacementProposalFormTableModel, String> dateCol;
    @FXML
    private TableColumn<PlacementProposalFormTableModel, Double> opbalanceCol;
    @FXML
    private TableColumn<PlacementProposalFormTableModel, Double> rateCol;
    @FXML
    private TableColumn<PlacementProposalFormTableModel, Double> minterestCol;
    @FXML
    private TableColumn<PlacementProposalFormTableModel, Double> totalAmountCol;
    @FXML
    private TableColumn<PlacementProposalFormTableModel, Double> miPaidCol;
    @FXML
    private TableColumn<PlacementProposalFormTableModel, Double> principlePaidCol;
    @FXML
    private TableColumn<PlacementProposalFormTableModel, Double> clbalanceCol;
    @FXML
    private TableColumn<PlacementProposalFormTableModel, Double> adAmountCol;

    @FXML
    public void handleClientBtn(ActionEvent evt) {
        searchClients.getSelectionModel().clearSelection();
        proposedPlacersTable.getItems().clear();
        myController.setScreen(MediumCapitalApp.placementMain);
    }

    @FXML
    public void handleStartBtn(ActionEvent evt) {
        searchClients.getSelectionModel().clearSelection();
        proposedPlacersTable.getItems().clear();
        myController.setScreen(MediumCapitalApp.indexPage);
    }

    @FXML
    public void handleMouseClicked(MouseEvent mc) {
        searchClients.getSelectionModel().clearSelection();
        try {
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
                PreparedStatement preparedStatement = conn.prepareStatement("Select placername from placers");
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
        dateField.setDisable(false);
        opbField.setDisable(false);
        rateField.setDisable(false);
        addItemBtn.setDisable(false);
    }

    @FXML
    public void handleAddItemBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        if (isInputValid()) {
            int id = 0;
            double interest = Double.parseDouble(opbField.getText()) * (Double.parseDouble(rateField.getText()) / 100);
            double totalLoan = Double.parseDouble(opbField.getText()) + interest;
            double clBalance = 0.00; //totalAmount + interest;

            ObservableList<PlacementProposalFormTableModel> data = proposedPlacersTable.getItems();
            data.add(new PlacementProposalFormTableModel(dateField.getValue().format(DateTimeFormatter.BASIC_ISO_DATE),
                    Double.parseDouble(opbField.getText()), Double.parseDouble(rateField.getText()),
                    interest, totalLoan, clBalance));

            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
                String myName = searchClients.getSelectionModel().getSelectedItem().toString();

                PreparedStatement pStatement = conn.prepareStatement("Select placerid from placers where placername=?");
                pStatement.setString(1, myName);
                ResultSet rs = pStatement.executeQuery();

                while (rs.next()) {
                    id = Integer.parseInt(rs.getString(1));
                }
                PreparedStatement preparedStatement = conn.prepareStatement("insert into placements(placementRepayDate, placementOpeningBalance, placementRate, placementInterest, placementTotalLoan, placementClosingBalance, placerid) values (?,?,?,?,?,?,?)");
                preparedStatement.setString(1, dateField.getValue().toString());
                preparedStatement.setString(2, opbField.getText());
                preparedStatement.setString(3, rateField.getText());
                preparedStatement.setDouble(4, interest);
                preparedStatement.setDouble(5, totalLoan);
                preparedStatement.setDouble(6, clBalance);
                preparedStatement.setInt(7, id);
                preparedStatement.executeUpdate();
                conn.commit();
                conn.close();
            }
            opbField.setText("");
            rateField.setText("");
            dateField.setValue(null);
        }
    }

    private boolean isInputValid() {
        //throw new UnsupportedOperationException("Not supported yet.");
        String errorMessage = "";
        if (dateField.getValue() == null || dateField.getValue().toString().length() == 0) {
            errorMessage += "You have not entered the Palcement date\n";
        }
        if (opbField.getText() == null || opbField.getText().length() == 0) {
            errorMessage += "You have not entered the Opening balance\n";
        }
        if (rateField.getText() == null || rateField.getText().length() == 0) {
            errorMessage += "You have not entered the Rate\n";
        }
        if (errorMessage.length() == 0) {
            return true;
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("The following fields are invalid.");
            alert.setHeaderText("Enter correct data into the fields");
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo2.png").toString()));
            alert.setContentText(errorMessage);
            alert.showAndWait();
            return false;
        }
    }

    @FXML
    public void handleCancelBtn(ActionEvent evt) {
        dateField.setUserData("");
        opbField.setText("");
        rateField.setText("");
        dateField.setDisable(true);
        opbField.setDisable(true);
        rateField.setDisable(true);
        addItemBtn.setDisable(true);
        searchClients.setValue(null);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Print Button");
        alert.initOwner(null);
        alert.setContentText("This button has not been coded yet.");
        alert.setGraphic(new ImageView(this.getClass().getResource("mclogo2.png").toString()));
        alert.showAndWait();
    }

    @Override
    public void setScreenParent(ScreensController screenParent) {
        myController = screenParent;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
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
                Logger.getLogger(PlacementProposalFormController.class
                        .getName()).log(Level.SEVERE, null, ex);

            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(PlacementProposalFormController.class
                    .getName()).log(Level.SEVERE, null, ex);
        }*/

        FadeTransition fade = new FadeTransition(Duration.millis(3000), pageTitle);
        fade.setFromValue(1.0);
        fade.setToValue(0.1);
        fade.setCycleCount(Timeline.INDEFINITE);
        fade.play();
    }

}
