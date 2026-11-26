/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mediumcapitalapp;

import javafx.geometry.Insets;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import mediumcapitalapp.MediumCapitalApp;

/**
 * FXML Controller class
 *
 * @author HOME
 */
public class LoginFormController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    private Button loginBtn;
    @FXML
    private Button signUpBtn;
    @FXML
    private WebView webView;
    @FXML
    private WebEngine webEngine;

    @FXML
    public void handleLoginBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {

        try {Dialog dialog = new Dialog();
        dialog.setTitle("Login Form");
        dialog.setHeaderText("Enter your username and password");

        ButtonType loginButtonType = new ButtonType("Login", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelButtonType = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().addAll(loginButtonType, cancelButtonType);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 10, 10, 10));

        TextField username = new TextField();
        username.setPromptText("Username");
        username.setPrefWidth(240);
        PasswordField password = new PasswordField();
        password.setPromptText("Password");
        password.setPrefWidth(240);
        /*Button edit = new Button("Change details");
        edit.setOnAction((ActionEvent evt1) -> {
            Dialog dialog1 = new Dialog();
            dialog1.setTitle("Sign Up Form");
            dialog1.setHeaderText("Edit your username, password and department");

            ButtonType loginBtn = new ButtonType("Submit", ButtonBar.ButtonData.OK_DONE);
            ButtonType cancelBtn = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
            dialog.getDialogPane().getButtonTypes().addAll(loginBtn, cancelBtn);

            GridPane grid1 = new GridPane();
            grid1.setHgap(10);
            grid1.setVgap(10);
            grid1.setPadding(new Insets(20, 10, 10, 10));

            TextField usernameField = new TextField();
            usernameField.setPromptText("Old Username");
            usernameField.setPrefWidth(240);
            TextField usernameField1 = new TextField();
            usernameField1.setPromptText("New Username");
            usernameField1.setPrefWidth(240);
            PasswordField passwordField = new PasswordField();
            passwordField.setPromptText("Old Password");
            passwordField.setPrefWidth(240);
            PasswordField passwordField1 = new PasswordField();
            passwordField1.setPromptText("New Password");
            passwordField1.setPrefWidth(240);
            PasswordField passwordField2 = new PasswordField();
            passwordField2.setPromptText("Confirm Password");
            passwordField2.setPrefWidth(240);
            ComboBox departBox = new ComboBox();
            departBox.setPromptText("Department");
            departBox.setPrefWidth(240);
            departBox.getItems().addAll("Admin", "Accounts", "HR Department", "Guest");

            grid.add(new Label("Username:"), 0, 0);
            grid.add(usernameField, 1, 0);
            grid.add(new Label("New Username:"), 0, 0);
            grid.add(usernameField1, 1, 1);
            grid.add(new Label("Password:"), 0, 2);
            grid.add(passwordField, 1, 2);
            grid.add(new Label("New Password:"), 0, 3);
            grid.add(passwordField, 1, 3);
            grid.add(new Label("COnfirm Password:"), 0, 4);
            grid.add(passwordField, 1, 4);
            grid.add(new Label("Department:"), 0, 5);
            grid.add(departBox, 1, 5);

            dialog.getDialogPane().setContent(grid);
            dialog.showAndWait();

            String index = null;

            try {
                Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(LoginFormController.class.getName()).log(Level.SEVERE, null, ex);
            }
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
                if (departBox.getValue() != null) {
                    index = departBox.getSelectionModel().getSelectedItem().toString();
                }
                PreparedStatement preparedStatement = conn.prepareStatement("Insert into users(username, password, department) values (?,?,?)");

                preparedStatement.setString(1, usernameField.getText());
                preparedStatement.setString(2, passwordField.getText());
                preparedStatement.setString(3, index);
                preparedStatement.executeUpdate();
            } catch (SQLException ex) {
                Logger.getLogger(LoginFormController.class.getName()).log(Level.SEVERE, null, ex);
            }
        });*/

        grid.add(new Label("Username:"), 0, 0);
        grid.add(username, 1, 0);
        grid.add(new Label("Password:"), 0, 1);
        grid.add(password, 1, 1);
        //grid.add(edit, 1, 2);

        dialog.getDialogPane().setContent(grid);
        Platform.runLater(() -> username.requestFocus());
        dialog.showAndWait();

        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            ResultSet rs;
            try (PreparedStatement preparedStatement = conn.prepareStatement("select username, password from users where username=? and password=?")) {
                preparedStatement.setString(1, username.getText());
                preparedStatement.setString(2, password.getText());
                rs = preparedStatement.executeQuery();
                if (rs.next()) {
                    //if()
                    myController.setScreen(MediumCapitalApp.indexPage);
                } else {
                    Alert alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Login Error");
                    alert.setContentText("Login wasn't successful\nTry again.");
                    alert.setGraphic(new ImageView(this.getClass().getResource("mclogo2.png").toString()));
                    alert.showAndWait();
                }
            }
            rs.close();
        }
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
    public void handleSignupBtn(ActionEvent evt) throws SQLException, ClassNotFoundException {

        try {Dialog dialog = new Dialog();
        dialog.setTitle("Sign Up Form");
        dialog.setHeaderText("Enter your username, password and department");

        ButtonType loginButtonType = new ButtonType("Sign Up", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelBtn = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().addAll(loginButtonType, cancelBtn);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 10, 10, 10));

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setPrefWidth(240);
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setPrefWidth(240);
        ComboBox departBox = new ComboBox();
        departBox.setPromptText("Department");
        departBox.setPrefWidth(240);
        departBox.getItems().addAll("Admin", "Accounts", "HR Department", "Guest");

        grid.add(new Label("Username:"), 0, 0);
        grid.add(usernameField, 1, 0);
        grid.add(new Label("Password:"), 0, 1);
        grid.add(passwordField, 1, 1);
        grid.add(new Label("Department:"), 0, 2);
        grid.add(departBox, 1, 2);

        dialog.getDialogPane().setContent(grid);
        dialog.showAndWait();

        String index = null;

        Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
        try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/MediaCapital;user=kapansa;password=kapansa")) {
            if (departBox.getValue() != null) {
                index = departBox.getSelectionModel().getSelectedItem().toString();
            }
            PreparedStatement preparedStatement = conn.prepareStatement("Insert into users(username, password, department) values (?,?,?)");

            preparedStatement.setString(1, usernameField.getText());
            preparedStatement.setString(2, passwordField.getText());
            preparedStatement.setString(3, index);
            preparedStatement.executeUpdate();
        }
        } catch(Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(null);
                alert.setTitle("Error message");
                alert.setHeaderText("Data is missing."+e.getMessage());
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
        webEngine = webView.getEngine();
        webEngine.load("http://www.mediumcapital.com");
    }

}
