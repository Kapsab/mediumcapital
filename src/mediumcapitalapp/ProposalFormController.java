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
import javafx.geometry.Pos;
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
import tableview.ProposalFormTableModel;

/**
 * FXML Controller class
 *
 * @author HOME
 */
public class ProposalFormController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    private ComboBox searchClients;
    @FXML
    private Button addItemBtn;
    @FXML
    private Button cancelBtn;
    @FXML
    private TextField balanceField;
    @FXML
    private TextField prField;
    @FXML
    private DatePicker dateField;
    @FXML
    private Label pageTitle;
    @FXML
    private Label loanLabel;
    @FXML
    private TableView<ProposalFormTableModel> proposedClientsTable;
    @FXML
    private TableColumn<ProposalFormTableModel, String> dateCol;
    @FXML
    private TableColumn<ProposalFormTableModel, Double> opbalanceCol;
    @FXML
    private TableColumn<ProposalFormTableModel, Double> rateCol;
    @FXML
    private TableColumn<ProposalFormTableModel, Double> interestCol;
    @FXML
    private TableColumn<ProposalFormTableModel, Double> totalLoanCol;
    @FXML
    private TableColumn<ProposalFormTableModel, Double> pRepayCol;
    @FXML
    private TableColumn<ProposalFormTableModel, Double> clbalanceCol;

    ComboBox nameBox = new ComboBox();

    @FXML
    public void handleClientBtn(ActionEvent evt) {
        prField.setDisable(true);
        //balanceField.setDisable(true);
        dateField.setDisable(true);
        addItemBtn.setDisable(true);
        cancelBtn.setDisable(true);
        loanLabel.setText("");
        searchClients.getSelectionModel().clearSelection();
        proposedClientsTable.getItems().clear();
        myController.setScreen(MediumCapitalApp.customerMain);
    }

    @FXML
    public void handleStartBtn(ActionEvent evt) {
        prField.setDisable(true);
        //balanceField.setDisable(true);
        dateField.setDisable(true);
        addItemBtn.setDisable(true);
        cancelBtn.setDisable(true);
        loanLabel.setText("");
        proposedClientsTable.getItems().clear();
        searchClients.getSelectionModel().clearSelection();
        myController.setScreen(MediumCapitalApp.indexPage);
    }
 
    @FXML
    public void handleSearchBox(ActionEvent evt) throws ClassNotFoundException, SQLException {
        String myName = null;
        prField.setDisable(false);
        //balanceField.setDisable(false);
        dateField.setDisable(false);
        addItemBtn.setDisable(false);
        cancelBtn.setDisable(false);
        //Use the name appearing in the combobox
        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            try {   //SOURCE OF THE ERROR
                if(searchClients.getValue() != null) {
                    myName = searchClients.getSelectionModel().getSelectedItem().toString();
                }

                PreparedStatement pStatement = conn.prepareStatement(
                        "Select amount from clientloans where clientname=?");
                pStatement.setString(1, myName);
                ResultSet rs1 = pStatement.executeQuery();
                while (rs1.next()) {
                    double opb = rs1.getDouble(1);
                    loanLabel.setAlignment(Pos.CENTER_RIGHT);
                    loanLabel.setText("Loan Amount is: " + String.valueOf(opb));
                    //balanceField.setPromptText(String.valueOf(opb));
                }
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.initOwner(null);
                alert.setTitle("Missing Information");
                alert.setHeaderText("Missing Information");
                alert.setGraphic(new ImageView(this.getClass().getResource("mclogo2.png").toString()));
                alert.setContentText(e.getMessage());
                alert.showAndWait();
            }
        }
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

    @FXML
    public void handleAddItemBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        if (isInputValid()) {
            int id = 0;
            int bal = 0;
            String myName = null;
            double insuranceD = 0, feeD = 0, rateD = 0, interest = 0, totalLoan = 0, clbalance = 0;
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
                //if(searchClients.getValue() != null) {
                    myName = searchClients.getSelectionModel().getSelectedItem().toString();
                //}
                PreparedStatement pst = conn.prepareStatement(
                        "Select clientid, rate, fee, insurance  from clientloans where clientname=?");
                pst.setString(1, myName);
                ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    id = Integer.parseInt(rs.getString(1));
                    PreparedStatement pst1 = conn.prepareStatement("select proposalcurrentbalance from transactions where clientid=?");
                    pst1.setInt(1, id);
                    ResultSet rs1 = pst1.executeQuery();
                    while (rs1.next()) {
                        bal = rs1.getInt(1);
                    }
                    //System.out.println(bal);
                    rateD = rs.getDouble(2);
                    feeD = rs.getDouble(3);
                    insuranceD = rs.getDouble(4);
                }
                interest = bal * rateD / 100;
                totalLoan = bal + interest + feeD + insuranceD;
                clbalance = totalLoan - Double.parseDouble(prField.getText());
                //balanceField.setPromptText(String.valueOf(clbalance));
                PreparedStatement ps = conn.prepareStatement("insert into proposals2"
                        + "(repayDate, initbalance, rate, fee, insurance,"
                        + "repayment, clientid) values (?,?,?,?,?,?,?)");
                ps.setString(1, dateField.getValue().format(DateTimeFormatter.ISO_DATE));
                ps.setDouble(2, bal);
                ps.setDouble(3, rateD);
                ps.setDouble(4, feeD);
                ps.setDouble(5, insuranceD);
                ps.setDouble(6, Double.parseDouble(prField.getText()));
                ps.setInt(7, id);
                ps.executeUpdate();

                PreparedStatement pp = conn.prepareStatement("update transactions set proposalcurrentbalance=? where clientid=?");
                pp.setDouble(1, clbalance);
                pp.setInt(2, id);
                pp.executeUpdate();

                conn.commit();
                conn.close();
            }
            //System.out.println(balanceField.getText());
            ObservableList<ProposalFormTableModel> data = proposedClientsTable.getItems();
            data.add(new ProposalFormTableModel(
                    dateField.getValue().format(DateTimeFormatter.ISO_DATE),
                    bal,
                    rateD, interest, totalLoan, Double.parseDouble(prField.getText()), clbalance));
            prField.setText("");
            //balanceField.setText("");
            loanLabel.setText("");
            dateField.setValue(null);

        }
    }

    @FXML
    public void handleCancelBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        double initbalance = 0;
        int id = 0;
        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            String myName = searchClients.getSelectionModel().getSelectedItem().toString();
            PreparedStatement pst = conn.prepareStatement(
                    "Select clientid, amount from clientloans where clientname=?");
            pst.setString(1, myName);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                id = Integer.parseInt(rs.getString(1));
                initbalance = rs.getDouble(2);
                loanLabel.setAlignment(Pos.CENTER_RIGHT);
                loanLabel.setText("Loan Amount is: " + String.valueOf(initbalance));
            }
            System.out.println(id);
            System.out.println("Init balance: " + initbalance);
            PreparedStatement pp = conn.prepareStatement("update transactions set currentbalance=? where clientid=?");
            pp.setDouble(1, initbalance);
            pp.setInt(2, id);
            pp.executeUpdate();

            conn.commit();
            conn.close();

        }
    }

    private boolean isInputValid() {
        String errorMessage = "";
        if (dateField.getValue() == null || dateField.getValue().toString().length() == 0) {
            errorMessage += "You have not entered the Proposal date\n";
        }
        if (prField.getText() == null || prField.getText().length() == 0) {
            errorMessage += "You have not entered the Proposed Repayment\n";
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

    protected void addPoposalFormTableModel(ActionEvent t) {
        ObservableList<ProposalFormTableModel> data = proposedClientsTable.getItems();
        data.add(new ProposalFormTableModel(
                dateCol.getText(), Double.parseDouble(opbalanceCol.getText()), Double.parseDouble(rateCol.getText()),
                Double.parseDouble(interestCol.getText()), Double.parseDouble(totalLoanCol.getText()),
                Double.parseDouble(pRepayCol.getText()), Double.parseDouble(clbalanceCol.getText())));
    }

    @Override
    public void setScreenParent(ScreensController screenParent) {
        myController = screenParent;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        //searchClients.getSelectionModel().clearSelection(0);
        //proposedClientsTable.getItems().clear();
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
