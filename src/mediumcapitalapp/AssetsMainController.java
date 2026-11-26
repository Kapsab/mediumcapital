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
import mediumcapitalapp.MediumCapitalApp;

/**
 * FXML Controller class
 *
 * @author Chikumbi Bwalya
 */
public class AssetsMainController implements Initializable, ControlledScreen {
    
    ScreensController myController;
    
    @FXML
    public void handleLoanBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.loansForm);
    }
    
    @FXML
    public void handleFixedBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.assetsForm);
    }
    
    @FXML
    public void handleFinanceBtn(ActionEvent evt) {
        myController.setScreen(MediumCapitalApp.financeMain);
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
        // TODO
    }
    
}
