/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mediumcapitalapp;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import mediumcapitalapp.MediumCapitalApp;

/**
 * FXML Controller class
 *
 * @author HOME
 */
public class IndexPageController implements Initializable, ControlledScreen {

    ScreensController myController;

    @FXML
    private Button crmBtn;
    @FXML
    private Button bankBtn;
    @FXML
    private Button placementBtn;
    @FXML
    private Button financeBtn;
    @FXML
    private Button hrBtn;
    @FXML
    private Button auditBtn;
    @FXML
    private Button creditBtn;
    @FXML
    private WebView webView;
    @FXML
    private WebEngine webEngine;

    @Override
    public void setScreenParent(ScreensController screenParent) {
        myController = screenParent;
    }
    
    @FXML
    public void handleCrmBtn(ActionEvent t) {
        myController.setScreen(MediumCapitalApp.customerMain);
    }
    
    @FXML
    public void handleBankBtn(ActionEvent t) {
        myController.setScreen(MediumCapitalApp.bankingMain);
    }
    
    @FXML
    public void handlePlacementBtn(ActionEvent t) {
        myController.setScreen(MediumCapitalApp.placementMain);
    }
    @FXML
    public void handleFinanceBtn(ActionEvent t) {
        myController.setScreen(MediumCapitalApp.financeMain);
    }
    @FXML
    public void handleHRMBtn(ActionEvent t) {
        //myController.setScreen(MediumCapitalApp.placementMain);
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("New Window to");
        alert.setHeaderText("Work in progress");
        alert.setContentText("This operationis not yet ready.\nIt will be implemented soon.");
        alert.setGraphic(new ImageView(this.getClass().getResource("Icons/mclogo2.png").toString()));
        alert.showAndWait();
    }
    @FXML
    public void handleAuditBtn(ActionEvent t) {
        //myController.setScreen(MediumCapitalApp.placementMain);
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("New Window to");
        alert.setHeaderText("Work in progress");
        alert.setContentText("This operationis not yet ready.\nIt will be implemented soon.");
        alert.showAndWait();
    }
    @FXML
    public void handleCreditBtn(ActionEvent t) {
        //myController.setScreen(MediumCapitalApp.placementMain);
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("New Window to");
        alert.setHeaderText("Work in progress");
        alert.setContentText("This operationis not yet ready.\nIt will be implemented soon.");
        alert.setGraphic(new ImageView(this.getClass().getResource("Icons/mclogo2.png").toString()));
        alert.showAndWait();
    }
    @FXML
    public void handleLegalBtn(ActionEvent t) {
        //myController.setScreen(MediumCapitalApp.placementMain);
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("New Window to");
        alert.setHeaderText("Work in progress");
        alert.setContentText("This operationis not yet ready.\nIt will be implemented soon.");
        alert.setGraphic(new ImageView(this.getClass().getResource("Icons/mclogo2.png").toString()));
        alert.showAndWait();
    }
    @FXML
    public void handleReportBtn(ActionEvent t) {
        //myController.setScreen(MediumCapitalApp.placementMain);
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("New Window to");
        alert.setHeaderText("Work in progress");
        alert.setContentText("This operationis not yet ready.\nIt will be implemented soon.");
        alert.setGraphic(new ImageView(this.getClass().getResource("Icons/mclogo2.png").toString()));
        alert.showAndWait();
    }
    
    @FXML
    public void handleLogoutBtn(ActionEvent t) {
        myController.setScreen(MediumCapitalApp.loginForm);
    }
        
    @FXML
    /*public void handleTreeRoot(MouseEvent t) {
        String a = tree;
        System.out.println(a);
    }*/

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        webEngine = webView.getEngine();
        webEngine.load("http://www.unza.zm/");
    }

}
