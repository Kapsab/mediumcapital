/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mediumcapitalapp;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import tableview.CustomerMainTableModel;

/**
 * FXML Controller class
 *
 * @author HOME
 */
public class CustomerFormController implements Initializable, ControlledScreen {

    ScreensController myController;
    
    @FXML
    private TextField nameField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField plotField;
    @FXML
    private TextField resField;
    @FXML
    private TextField townField;
    @FXML
    private TextField phoneField;
    @FXML
    private TextField dateField;
    
    private Stage dialogStage;
    private CustomerMainTableModel cmtModel;
    private boolean okClicked = false;
    
    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }
    public void setCustomer(CustomerMainTableModel cmtModel) {
        this.cmtModel = cmtModel;
        nameField.setText(cmtModel.getClientName());
        emailField.setText(cmtModel.getClientEmail());
        plotField.setText(cmtModel.getClientPlot());
        resField.setText(cmtModel.getClientRes());
        townField.setText(cmtModel.getClientTown());
        phoneField.setText(cmtModel.getClientPhone());
        dateField.setText(cmtModel.getClientDate());
    }
    public boolean isOkClicked() {
        return okClicked;
    }
    @FXML
    private void handleOk() {
        if(isInputValid()) {
            cmtModel.setClientName(nameField.getText());
            cmtModel.setClientEmail(emailField.getText());
            cmtModel.setClientPlot(plotField.getText());
            cmtModel.setClientRes(resField.getText());
            cmtModel.setClientTown(townField.getText());
            cmtModel.setClientPhone(phoneField.getText());
            cmtModel.setClientDate(dateField.getText());
            okClicked = true;
            dialogStage.close();
        }
    }
    @FXML
    private void handleCancel() {
        dialogStage.close();
    }
    private boolean isInputValid() {
        //throw new UnsupportedOperationException("Not supported yet.");
        String errorMessage = "";
        if (nameField.getText()==null||nameField.getText().length()==0) {
            errorMessage+="You have not entered the Client's name\n";
        }
        if (emailField.getText()==null||emailField.getText().length()==0) {
            errorMessage+="You have not entered the Client's email\n";
        }
        if (plotField.getText()==null||plotField.getText().length()==0) {
            errorMessage+="You have not entered the Client's plot number\n";
        }
        if (resField.getText()==null||resField.getText().length()==0) {
            errorMessage+="You have not entered the Client's residential area\n";
        }
        if (townField.getText()==null||townField.getText().length()==0) {
            errorMessage+="You have not entered the Client's town\n";
        }
        if (phoneField.getText()==null||phoneField.getText().length()==0) {
            errorMessage+="You have not entered the Client's phone number\n";
        }
        if (dateField.getText()==null||dateField.getText().length()==0) {
            errorMessage+="You have not entered the date of subscription\n";
        } /*else {
            if(!DateUtil.validDate(dateField.getText())) {
                errorMessage += "Use the format dd.mm.yyyy\n";
            }
        }*/
        if(errorMessage.length()==0) {
            return true;
        } else {
            Alert alert = new Alert(AlertType.ERROR);
            alert.initOwner(dialogStage);
            alert.setTitle("Some fields are invalid.");
            alert.setHeaderText("Enter correct data into the fields");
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
        // TODO
    }

}
