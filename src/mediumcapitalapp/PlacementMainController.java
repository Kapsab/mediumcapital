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
import java.time.LocalDate;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.animation.FadeTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;
import mediumcapitalapp.MediumCapitalApp;
import tableview.PlacementMainTableModel;

/**
 * FXML Controller class
 *
 * @author HOME
 */
public class PlacementMainController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    private Button saveBtn;
    @FXML
    private ComboBox searchClients;
    @FXML
    private DatePicker dateField;
    @FXML
    private Label pageTitle;
    @FXML
    private TableView<PlacementMainTableModel> placersTable;
    @FXML
    private TableColumn<PlacementMainTableModel, String> nameCol;
    @FXML
    private TableColumn<PlacementMainTableModel, String> emailCol;
    @FXML
    private TableColumn<PlacementMainTableModel, String> plotCol;
    @FXML
    private TableColumn<PlacementMainTableModel, String> resCol;
    @FXML
    private TableColumn<PlacementMainTableModel, String> townCol;
    @FXML
    private TableColumn<PlacementMainTableModel, String> phoneCol;
    @FXML
    private TableColumn<PlacementMainTableModel, String> dateCol;
    @FXML
    private Button proposalBtn;
    @FXML
    private Button statusBtn;
    @FXML
    private Button printBtn;
    @FXML
    private Button startBtn;
    @FXML
    private Button updateBtn;

    TextField nameField = new TextField();
    TextField emailField = new TextField();
    TextField plotField = new TextField();
    TextField resField = new TextField();
    TextField townField = new TextField();
    TextField phoneField = new TextField();
    DatePicker createDateField = new DatePicker();

    @FXML
    public void handleClientBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        try {Dialog dialog = new Dialog();
        dialog.setTitle("New Loan Application Details");

        ButtonType loginButtonType = new ButtonType("Save New", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelButtonType = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().addAll(loginButtonType, cancelButtonType);

        GridPane grid = new GridPane();
        grid.setHgap(6);
        grid.setVgap(6);
        grid.setPadding(new Insets(20, 10, 10, 10));
    
        nameField.setPromptText("Customer name");
        nameField.setPrefWidth(240);
        grid.add(nameField, 1, 1);

        emailField.setPromptText("someone@email.com");
        emailField.setPrefWidth(240);
        grid.add(emailField, 1, 2);

        plotField.setPromptText("12345 NameOfRoad");
        plotField.setPrefWidth(240);
        grid.add(plotField, 1, 3);

        resField.setPromptText("Woodlands, Roma...");
        resField.setPrefWidth(240);
        grid.add(resField, 1, 4);

        townField.setPromptText("Lusaka, Ndola....");
        townField.setPrefWidth(240);
        grid.add(townField, 1, 5);

        phoneField.setPromptText("097xxxxxxx");
        phoneField.setPrefWidth(240);
        grid.add(phoneField, 1, 6);

        createDateField.setPromptText("dd/mm/yyyy");
        createDateField.setPrefWidth(240);
        createDateField.setValue(LocalDate.now());
        grid.add(createDateField, 1, 7);

        Label custLabel = new Label("New Placer Details");
        custLabel.setFont(Font.font("Comic Sans MS", 16));
        custLabel.setTextFill(Color.web("#006400"));

        grid.add(custLabel, 0, 0, 2, 1);
        grid.add(new Label("Name:"), 0, 1);
        grid.add(new Label("Email:"), 0, 2);
        grid.add(new Label("Address:"), 0, 3);
        grid.add(new Label("Phone:"), 0, 6);
        grid.add(new Label("Date:"), 0, 7);

        dialog.getDialogPane().setContent(grid);
        Platform.runLater(() -> nameField.requestFocus());
        dialog.showAndWait();

        if (isInputValid()) {
            int id = 0;
            double startRepay = 0.0;
            ObservableList<PlacementMainTableModel> clientData = placersTable.getItems();
            clientData.add(new PlacementMainTableModel(
                    nameField.getText(), emailField.getText(), plotField.getText(),
                    resField.getText(), townField.getText(), phoneField.getText(),
                    createDateField.getValue().toString()));

            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection(
                    "jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
                //Register new client details
                PreparedStatement pst = conn.prepareStatement(
                        "Insert into placers(placername, placeremail, placerplot,"
                        + " placerresidence, placertown, placerphone, placercreateddate) values (?,?,?,?,?,?,?)");
                pst.setString(1, nameField.getText());
                pst.setString(2, emailField.getText());
                pst.setString(3, plotField.getText());
                pst.setString(4, resField.getText());
                pst.setString(5, townField.getText());
                pst.setString(6, phoneField.getText());
                pst.setString(7, createDateField.getValue().toString());
                pst.executeUpdate();
                
                /*
                *   Get the created placer's id from database
                */
                PreparedStatement preparedStatement = conn.prepareStatement("Select placerid from placers where placername=?");
                preparedStatement.setString(1, nameField.getText());
                ResultSet rs = preparedStatement.executeQuery();
                while (rs.next()) {
                    id = rs.getInt(1);
                }
                //System.out.println(id);
                
                /*
                *   Initialise the created placer's amount
                */
                PreparedStatement pst2 = conn.prepareStatement("Insert into alltrans(amount, paidby, placerid) values(?,?,?)");
                pst2.setDouble(1, 0);
                pst2.setString(2, "placer");
                pst2.setInt(3, id);
                pst2.executeUpdate();
                
                PreparedStatement pst3 = conn.prepareStatement("Insert into alltrans(amount, paidby, placerid) values(?,?,?)");
                pst3.setDouble(1, 0);
                pst3.setString(2, "curplacement");
                pst3.setInt(3, id);
                pst3.executeUpdate();
                //********
                
                conn.commit();
                conn.close();
                
                nameField.setText("");
                emailField.setText("");
                plotField.setText("");
                resField.setText("");
                townField.setText("");
                phoneField.setText("");
                
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(null);
                alert.setTitle("Creating Placer");
                alert.setHeaderText("A Placer was registered successful.");
                alert.setGraphic(new ImageView(this.getClass().getResource("Icons/mclogo.png").toString()));
                alert.showAndWait();
            }
        }
        } catch(Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(null);
                alert.setTitle("Error message");
                alert.setHeaderText("Data is missing."+e.getMessage());
                alert.setGraphic(new ImageView(this.getClass().getResource("Icons/mclogo.png").toString()));
                alert.showAndWait();
        }
    }

    @FXML
    public void handleStatementBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.placementStatementForm);
    }

    @FXML
    public void handlePrintBtn(ActionEvent evt) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Print Button");
        alert.initOwner(null);
        alert.setContentText("This button has not been coded yet.");
        alert.setGraphic(new ImageView(this.getClass().getResource("Icons/mclogo2.png").toString()));
        alert.showAndWait();
    }

    @FXML
    public void handleStartBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.indexPage);
    }

    @FXML
    public void handleSearchBox(ActionEvent evt) {
        int name = searchClients.getSelectionModel().getSelectedIndex();
        placersTable.getSelectionModel().select(name, nameCol);
    }

    /*@FXML
    public void handleMouseClicked(MouseEvent mc) {
        searchClients.getItems().clear();
        try {
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

                PreparedStatement preparedStatement = conn.prepareStatement("Select placername from placers");

                ResultSet rs = preparedStatement.executeQuery();
                while (rs.next()) {

                    searchClients.getItems().addAll(rs.getString(1));
                }
            } catch (SQLException ex) {
                Logger.getLogger(PlacementMainController.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(PlacementMainController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }*/

 /*@FXML
    public void handleSaveBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {
        if (isInputValid()) {
            ObservableList<PlacementMainTableModel> placerData = placersTable.getItems();
            placerData.add(new PlacementMainTableModel(
                    nameField.getText(), emailField.getText(), plotField.getText(),
                    resField.getText(), townField.getText(), phoneField.getText(),
                    dateField.getValue().toString()));

            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            /*try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
                PreparedStatement preparedStatement = conn.prepareStatement("Insert into placers(placername, placeremail, placerplot, placerresidence, placertown, placerphone, placercreatedate) values (?,?,?,?,?,?,?)");

                preparedStatement.setString(1, nameField.getText());
                preparedStatement.setString(2, emailField.getText());
                preparedStatement.setString(3, plotField.getText());
                preparedStatement.setString(4, resField.getText());
                preparedStatement.setString(5, townField.getText());
                preparedStatement.setString(6, phoneField.getText());
                preparedStatement.setString(7, dateField.getValue().toString());
                preparedStatement.executeUpdate();

                conn.commit();
                conn.close();
                nameField.setText("");
                emailField.setText("");
                plotField.setText("");
                resField.setText("");
                townField.setText("");
                phoneField.setText("");
                dateField.setValue(null);
                nameField.setDisable(true);
                emailField.setDisable(true);
                plotField.setDisable(true);
                resField.setDisable(true);
                townField.setDisable(true);
                phoneField.setDisable(true);
                dateField.setDisable(true);
                saveBtn.setDisable(true);
            }*
        }
    }*/
    protected void addPlacementMainTableModel(ActionEvent t) {
        ObservableList<PlacementMainTableModel> data = placersTable.getItems();
        data.add(new PlacementMainTableModel(
                nameCol.getText(), emailCol.getText(), plotCol.getText(),
                resCol.getText(), townCol.getText(), phoneCol.getText(),
                dateCol.getText()
        ));
    }

    private boolean isInputValid() {
        //throw new UnsupportedOperationException("Not supported yet.");
        String errorMessage = "";
        if (nameField.getText() == null || nameField.getText().length() == 0) {
            errorMessage += "You have not entered the Placer's name\n";
        }
        if (emailField.getText() == null || emailField.getText().length() == 0) {
            errorMessage += "You have not entered the Placer's email\n";
        }
        if (plotField.getText() == null || plotField.getText().length() == 0) {
            errorMessage += "You have not entered the Placer's plot number\n";
        }
        if (resField.getText() == null || resField.getText().length() == 0) {
            errorMessage += "You have not entered the Placer's residential area\n";
        }
        if (townField.getText() == null || townField.getText().length() == 0) {
            errorMessage += "You have not entered the Placer's town\n";
        }
        if (phoneField.getText() == null || phoneField.getText().length() == 0) {
            errorMessage += "You have not entered the Placer's phone number\n";
        }
        if (createDateField.getValue() == null || createDateField.getValue().toString().length() == 0) {
            errorMessage += "You have not entered the date of subscription\n";
        }
        if (errorMessage.length() == 0) {
            return true;
        } else {
            Alert alert = new Alert(AlertType.ERROR);
            alert.initOwner(null);
            alert.setTitle("Some fields are invalid.");
            alert.setHeaderText("Enter correct data into the fields");
            alert.setGraphic(new ImageView(this.getClass().getResource("mclogo2.png").toString()));
            alert.setContentText(errorMessage);
            alert.showAndWait();
            return false;
        }
    }

    @Override
    public void setScreenParent(ScreensController screenParent) {
        myController = screenParent;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {

                PreparedStatement preparedStatement = conn.prepareStatement("Select placername, placeremail,"
                        + "placerplot, placerresidence, placertown, placerphone, placercreateddate from placers");

                ResultSet rs = preparedStatement.executeQuery();
                while (rs.next()) {
                    ObservableList<PlacementMainTableModel> data = placersTable.getItems();
                    data.add(new PlacementMainTableModel(
                            rs.getString(1), rs.getString(2), rs.getString(3),
                            rs.getString(4), rs.getString(5), rs.getString(6),
                            rs.getString(7)));
                    //searchClients.getItems().addAll(rs.getString(1));
                }
            } catch (SQLException ex) {
                Logger.getLogger(PlacementMainController.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(PlacementMainController.class.getName()).log(Level.SEVERE, null, ex);
        }

        FadeTransition fade = new FadeTransition(Duration.millis(3000), pageTitle);
        fade.setFromValue(1.0);
        fade.setToValue(0.1);
        fade.setCycleCount(Timeline.INDEFINITE);
        fade.play();
    }

}
