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
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.animation.FadeTransition;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.util.Duration;
import tableview.BankingPlacementTableModel;

/**
 * FXML Controller class
 *
 * @author Chikumbi Bwalya
 */
public class BankingPlacementController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    private Button startBtn;
    @FXML
    private Label pageTitle;
    @FXML
    private TableView<BankingPlacementTableModel> clientsTable;
    @FXML
    private TableColumn<BankingPlacementTableModel, String> dateCol;
    @FXML
    private TableColumn<BankingPlacementTableModel, Double> opbalanceCol;
    @FXML
    private TableColumn<BankingPlacementTableModel, Double> rateCol;
    @FXML
    private TableColumn<BankingPlacementTableModel, Double> interestCol;
    @FXML
    private TableColumn<BankingPlacementTableModel, Double> totalLoanCol;
    @FXML
    private TableColumn<BankingPlacementTableModel, Double> loanInterest;
    @FXML
    private TableColumn<BankingPlacementTableModel, Double> principleCol;
    @FXML
    private TableColumn<BankingPlacementTableModel, Double> clbalanceCol;
    @FXML
    WebView webView;
    @FXML
    WebEngine webEngine;
    TextField opbalanceField = new TextField();
    TextField rateField = new TextField();
    TextField interestField = new TextField();
    TextField loanInterestField = new TextField();
    TextField additionalField = new TextField();
    TextField loanField = new TextField();
    TextField principleField = new TextField();
    RadioButton firstBtn = new RadioButton();
    RadioButton nextBtn = new RadioButton();
    RadioButton chequeBtn = new RadioButton();
    RadioButton moneyBtn = new RadioButton();
    RadioButton transferBtn = new RadioButton();
    DatePicker createDateField = new DatePicker();
    ToggleGroup tGroup = new ToggleGroup();
    ToggleGroup tGroup1 = new ToggleGroup();
    ComboBox searchClients = new ComboBox();

    DecimalFormat df = new DecimalFormat("#,##0.00");
    TextFormatter tf;

    @FXML
    public void handlePlacementBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        try {
            Dialog dialog = new Dialog();
            dialog.setTitle("New Placement Details");

            ButtonType loginButtonType = new ButtonType("Place", ButtonData.OK_DONE);
            ButtonType cancelBtn = new ButtonType("Cancel", ButtonData.CANCEL_CLOSE);
            dialog.getDialogPane().getButtonTypes().addAll(loginButtonType, cancelBtn);

            GridPane grid = new GridPane();
            grid.setHgap(6);
            grid.setVgap(6);
            grid.setPadding(new Insets(20, 10, 10, 10));

            HBox hbox = new HBox();
            hbox.setSpacing(20);
            HBox hbox1 = new HBox();
            hbox1.setSpacing(20);

            firstBtn.setText("Initial Placement");
            firstBtn.setUserData("Initial Placement");
            firstBtn.setToggleGroup(tGroup1);
            firstBtn.setOnAction((ActionEvent evt1) -> {
                loanInterestField.setText(String.valueOf(0.0));
                principleField.setText(String.valueOf(0.0));
                additionalField.setText("");
                loanInterestField.setStyle("-fx-text-fill: rgb(180, 0, 0)");
                additionalField.setStyle("-fx-text-fill: rgb(0, 0, 0)");
                principleField.setStyle("-fx-text-fill: rgb(180, 0, 0)");
                rateField.setStyle("-fx-text-fill: rgb(0, 0, 0)");
                //searchClients.setStyle("-fx-border-color: rgb(0, 180, 0)");
            });

            nextBtn.setText("Next placement");
            nextBtn.setUserData("Next Placement");
            nextBtn.setToggleGroup(tGroup1);
            nextBtn.setOnAction((ActionEvent evt1) -> {
                loanInterestField.setText("");
                loanInterestField.setStyle("-fx-text-fill: rgb(0, 0, 0)");
                principleField.setText("");
                principleField.setStyle("-fx-text-fill: rgb(0, 0, 0)");
                additionalField.setText(String.valueOf(0.0));
                additionalField.setStyle("-fx-text-fill: rgb(180, 0, 0)");
                rateField.setStyle("-fx-text-fill: rgb(0, 0, 0)");
            });

            searchClients.setPromptText("Search Placers");
            searchClients.setPrefWidth(240);
            //searchClients.setStyle("-fx-border-color: rgb(0, 180, 0)");
            grid.add(searchClients, 1, 2);
            searchClients.setOnMouseClicked((MouseEvent me) -> {
                try {
                    searchClients.getItems().clear();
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
            });

            principleField.setPromptText("Enter principle");
            principleField.setPrefWidth(240);
            grid.add(principleField, 1, 3);

            loanInterestField.setPromptText("Enter interest");
            loanInterestField.setPrefWidth(240);
            grid.add(loanInterestField, 1, 4);

            additionalField.setPromptText("Enter Additional amount");
            additionalField.setPrefWidth(240);
            grid.add(additionalField, 1, 5);

            rateField.setPromptText("Percentage");
            rateField.setPrefWidth(240);
            grid.add(rateField, 1, 6);

            createDateField.setPromptText("dd/mm/yyyy");
            createDateField.setPrefWidth(240);
            createDateField.setValue(LocalDate.now());
            grid.add(createDateField, 1, 7);

            moneyBtn.setText("Cash");
            moneyBtn.setUserData("Cash");
            moneyBtn.setToggleGroup(tGroup);
            chequeBtn.setText("Cheque");
            chequeBtn.setUserData("Cheque");
            chequeBtn.setToggleGroup(tGroup);
            transferBtn.setText("Transfer");
            transferBtn.setUserData("Transfer");
            transferBtn.setToggleGroup(tGroup);

            Label custLabel = new Label("New Placer Placements");
            custLabel.setFont(Font.font("Comic Sans MS", 16));
            custLabel.setTextFill(Color.web("#006400"));

            grid.add(hbox1, 1, 1, 2, 1);
            hbox1.getChildren().addAll(firstBtn, nextBtn);
            grid.add(custLabel, 0, 0, 2, 1);
            grid.add(new Label("Placement:"), 0, 1);
            grid.add(new Label("Placer name:"), 0, 2);
            grid.add(new Label("Principle paid:"), 0, 3);
            grid.add(new Label("Interest paid:"), 0, 4);
            grid.add(new Label("Additional paid:"), 0, 5);
            grid.add(new Label("Rate:"), 0, 6);
            grid.add(new Label("Pay. Date:"), 0, 7);
            grid.add(new Label("Payment as:"), 0, 8);
            grid.add(hbox, 1, 8, 2, 1);
            hbox.getChildren().addAll(moneyBtn, chequeBtn, transferBtn);

            dialog.getDialogPane().setContent(grid);
            //Platform.runLater(() -> firstBtn.requestFocus());
            dialog.showAndWait();

            //if (isInputValid()) {
            int id = 0;
            double total = 0, totals = 0;
            double zero = 0;
            String myName = null;
            String choice = null;
            if(tGroup1.getSelectedToggle() != null) {
                choice = tGroup1.getSelectedToggle().getUserData().toString();
            }

            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
                if (searchClients.getValue() != null) {
                    myName = searchClients.getSelectionModel().getSelectedItem().toString();
                }
                //System.out.println(choice);
                if (choice == "Initial Placement") {
                    PreparedStatement ps = conn.prepareStatement(
                            "Select placerid from placers where placername=?");
                    ps.setString(1, myName);
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) {
                        id = Integer.parseInt(rs.getString(1));
                    }

                    PreparedStatement ps1 = conn.prepareStatement("Select sum(amount) from alltrans where paidby=? and placerid=?");
                    ps1.setString(1, "placer");
                    ps1.setInt(2, id);
                    ResultSet rs1 = ps1.executeQuery();
                    while (rs1.next()) {
                        total = Double.parseDouble(rs1.getString(1));
                    }

                    PreparedStatement pst = conn.prepareStatement("Insert into operations"
                            + "(transdate, placerid, initbalance, principle, interest, "
                            + "additional, narration, description, transactiontype, reference) values (?,?,?,?,?,?,?,?,?,?)");

                    pst.setString(1, createDateField.getValue().toString());
                    pst.setInt(2, id);
                    pst.setDouble(3, total);
                    pst.setDouble(4, zero);//principleField.getText());
                    pst.setDouble(5, zero);//loanInterestField.getText());
                    pst.setString(6, additionalField.getText());
                    pst.setString(7, myName);
                    pst.setString(8, tGroup.getSelectedToggle().getUserData().toString());    ///////////////*************
                    pst.setString(9, tGroup.getSelectedToggle().getUserData().toString());
                    pst.setString(10, tGroup.getSelectedToggle().getUserData().toString());   ///////////////*************
                    pst.executeUpdate();

                    PreparedStatement ps3 = conn.prepareStatement("Select amount from alltrans where paidby=? and placerid=?");
                    ps3.setString(1, "curplacement");
                    ps3.setInt(2, id);
                    ResultSet rs3 = ps3.executeQuery();
                    while (rs3.next()) {
                        totals = Double.parseDouble(rs3.getString(1));
                    }

                    PreparedStatement pst1 = conn.prepareStatement("Insert into placerstatememt"
                            + "(transdate, placerid, initbalance, mppaid, mipaid, amount, rate) values (?,?,?,?,?,?,?)");

                    pst1.setString(1, createDateField.getValue().toString());
                    pst1.setInt(2, id);
                    pst1.setDouble(3, totals);
                    pst1.setDouble(4, zero);//principleField.getText());
                    pst1.setDouble(5, zero);//loanInterestField.getText());
                    pst1.setString(6, additionalField.getText());
                    pst1.setString(7, rateField.getText());
                    pst1.executeUpdate();

                    //*******
                    total = Double.parseDouble(principleField.getText()) + Double.parseDouble(loanInterestField.getText());
                    totals = (totals + Double.parseDouble(additionalField.getText())) * (1 + Double.parseDouble(rateField.getText()) / 100) - ((Double.parseDouble(principleField.getText()) + Double.parseDouble(loanInterestField.getText())));
                    System.out.println(total + "\t" + totals); 

                    PreparedStatement pst2 = conn.prepareStatement("Insert into alltrans(amount, paidby, placerid) values(?,?,?)");
                    pst2.setDouble(1, total);
                    pst2.setString(2, "placer");
                    pst2.setInt(3, id);
                    pst2.executeUpdate();
                    //***** insert the additional column
                    PreparedStatement pst3 = conn.prepareStatement("Insert into alltrans(amount, paidby, placerid) values(?,?,?)");
                    pst3.setString(1, additionalField.getText());
                    pst3.setString(2, "placer");
                    pst3.setInt(3, id);
                    pst3.executeUpdate();

                    PreparedStatement pst4 = conn.prepareStatement("update alltrans set amount=? where placerid=? and paidby=?");
                    pst4.setDouble(1, totals);
                    pst4.setInt(2, id);
                    pst4.setString(3, "curplacement");
                    pst4.executeUpdate();

                    conn.commit();
                    conn.close();

                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.initOwner(null);
                    alert.setTitle("Creating Placement");
                    alert.setHeaderText("A Placement was made successful.");
                    alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
                    alert.showAndWait();

                } else if(choice == "Next Placement") {
                    PreparedStatement ps = conn.prepareStatement(
                            "Select placerid from placers where placername=?");
                    ps.setString(1, myName);
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) {
                        id = Integer.parseInt(rs.getString(1));
                    }

                    PreparedStatement ps1 = conn.prepareStatement("Select sum(amount) from alltrans where paidby=? and placerid=?");
                    ps1.setString(1, "placer");
                    ps1.setInt(2, id);
                    ResultSet rs1 = ps1.executeQuery();
                    while (rs1.next()) {
                        total = Double.parseDouble(rs1.getString(1));
                    }

                    PreparedStatement pst = conn.prepareStatement("Insert into operations"
                            + "(transdate, placerid, initbalance, principle, interest, "
                            + "additional, narration, description, transactiontype, reference) values (?,?,?,?,?,?,?,?,?,?)");

                    pst.setString(1, createDateField.getValue().toString());
                    pst.setInt(2, id);
                    pst.setDouble(3, total);
                    pst.setString(4, principleField.getText());
                    pst.setString(5, loanInterestField.getText());
                    pst.setString(6, additionalField.getText());
                    pst.setString(7, myName);
                    pst.setString(8, "ggg");
                    pst.setString(9, tGroup.getSelectedToggle().getUserData().toString());
                    pst.setString(10, "hhh");
                    pst.executeUpdate();

                    PreparedStatement ps3 = conn.prepareStatement("Select amount from alltrans where paidby=? and placerid=?");
                    ps3.setString(1, "curplacement");
                    ps3.setInt(2, id);
                    ResultSet rs3 = ps3.executeQuery();
                    while (rs3.next()) {
                        totals = Double.parseDouble(rs3.getString(1));
                    }

                    PreparedStatement pst1 = conn.prepareStatement("Insert into placerstatememt"
                            + "(transdate, placerid, initbalance, mppaid, mipaid, amount, rate) values (?,?,?,?,?,?,?)");

                    pst1.setString(1, createDateField.getValue().toString());
                    pst1.setInt(2, id);
                    pst1.setDouble(3, totals);
                    pst1.setString(4, principleField.getText());
                    pst1.setString(5, loanInterestField.getText());
                    pst1.setString(6, "0");//additionalField.getText());
                    pst1.setString(7, rateField.getText());
                    pst1.executeUpdate();

                    //*******
                    total = Double.parseDouble(principleField.getText()) + Double.parseDouble(loanInterestField.getText());
                    totals = (totals + Double.parseDouble(additionalField.getText())) * (1 + Double.parseDouble(rateField.getText()) / 100) - ((Double.parseDouble(principleField.getText()) + Double.parseDouble(loanInterestField.getText())));
                    //System.out.println(total + "\t" + totals); 

                    PreparedStatement pst2 = conn.prepareStatement("Insert into alltrans(amount, paidby, placerid) values(?,?,?)");
                    pst2.setDouble(1, total);
                    pst2.setString(2, "placer");
                    pst2.setInt(3, id);
                    pst2.executeUpdate();
                    //***** insert the additional column
                    PreparedStatement pst3 = conn.prepareStatement("Insert into alltrans(amount, paidby, placerid) values(?,?,?)");
                    pst3.setString(1, "0");//additionalField.getText());
                    pst3.setString(2, "placer");
                    pst3.setInt(3, id);
                    pst3.executeUpdate();

                    PreparedStatement pst4 = conn.prepareStatement("update alltrans set amount=? where placerid=? and paidby=?");
                    pst4.setDouble(1, totals);
                    pst4.setInt(2, id);
                    pst4.setString(3, "curplacement");
                    pst4.executeUpdate();

                    conn.commit();
                    conn.close();

                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.initOwner(null);
                    alert.setTitle("Creating Placement");
                    alert.setHeaderText("A Placement was made successful.");
                    alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
                    alert.showAndWait();
                }
                // Clear the textfields and radio buttons
                loanInterestField.setText("");
                principleField.setText("");
                additionalField.setText("");
                rateField.setText("");
                //tGroup1.getSelectedToggle().setSelected(false);
                searchClients.setValue(null);
            }
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Error message");
            alert.setHeaderText("Data is missing.\n" + e.getMessage());
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo.png").toString()));
            alert.showAndWait();
        }
    }

    @FXML
    public void handleMouseClicked(MouseEvent evt
    ) {

    }

    private boolean isInputValid() {
        //throw new UnsupportedOperationException("Not supported yet.");
        String errorMessage = "";
        if (principleField.getText() == null || principleField.getText().length() == 0) {
            errorMessage += "You have not entered the Placer's principle\n";
        }
        if (loanInterestField.getText() == null || loanInterestField.getText().length() == 0) {
            errorMessage += "You have not entered the Placer's interest\n";
        }
        if (createDateField.getValue() == null || createDateField.getValue().toString().length() == 0) {
            errorMessage += "You have not entered the Payment date\n";
        }
        if (additionalField.getText() == null || additionalField.getText().length() == 0) {
            errorMessage += "You have not entered the Placer's additional amount\n";
        }
        if (errorMessage.length() == 0) {
            return true;
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Some fields are invalid.");
            alert.setHeaderText("Enter correct data into the fields");
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo2.png").toString()));
            alert.setContentText(errorMessage);
            alert.showAndWait();
            return false;
        }
    }

    @FXML
    public void handlePrintBtn(ActionEvent evt) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Printing Button");
        alert.setHeaderText("Work in progress");
        alert.setContentText("This button will be enabled soon.");
        alert.showAndWait();
    }

    @FXML
    public void handleBankingBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.bankingMain);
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
        webEngine = webView.getEngine();
        webEngine.load("http://www.mediumcapital.com");

        FadeTransition fade = new FadeTransition(Duration.millis(3000), pageTitle);
        fade.setFromValue(1.0);
        fade.setToValue(0.1);
        fade.setCycleCount(Timeline.INDEFINITE);
        fade.play();
    }
}
