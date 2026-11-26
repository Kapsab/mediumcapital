/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mediumcapitalapp;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.animation.FadeTransition;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.util.Duration;
import mediumcapitalapp.MediumCapitalApp;

/**
 * FXML Controller class
 *
 * @author HOME
 */
public class BankingMainController implements Initializable, ControlledScreen {

    ScreensController myController;
    
    @FXML
    Label pageTitle;
    @FXML
    private WebView webView;
    @FXML
    private WebEngine webEngine;

    @FXML
    public void handleStartBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.indexPage);
    }

    @FXML
    public void handleCustomerBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.bankingCustomer);
    }

    @FXML
    public void handlePlacementBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.bankingPlacement);
    }

    @FXML
    public void handleExpensingBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.bankingExpensing);
    }

    @FXML
    public void handleTransferBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.bankingTransfer);
        /*Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Transfer between Accounts");
        alert.setHeaderText("Work in progress");
        alert.setGraphic(new ImageView(this.getClass().getResource("mclogo2.png").toString()));
        alert.showAndWait();*/
    }

    @Override
    public void setScreenParent(ScreensController screenParent) {
        myController = screenParent;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        webEngine = webView.getEngine();
        webEngine.load("http://www.mediumcapital.com/");

        FadeTransition fade = new FadeTransition(Duration.millis(3000), pageTitle);
        fade.setFromValue(1.0);
        fade.setToValue(0.1);
        fade.setCycleCount(Timeline.INDEFINITE);
        fade.play();

    }

}
