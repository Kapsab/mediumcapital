
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tableview;

import java.text.DecimalFormat;
import javafx.beans.property.SimpleStringProperty;

/**
 *
 * @author Chikumbi Bwalya
 */
public class LiabilitiesPlacementsTableModel {

    private final SimpleStringProperty sDate = new SimpleStringProperty("");
    private final SimpleStringProperty sNarration = new SimpleStringProperty("");
    private final SimpleStringProperty sInitBalance = new SimpleStringProperty("");
    private final SimpleStringProperty sAmount = new SimpleStringProperty("");
    private final SimpleStringProperty sClosingBalance = new SimpleStringProperty("");
    private final SimpleStringProperty sDescription = new SimpleStringProperty("");
    private final SimpleStringProperty sTransfer = new SimpleStringProperty("");
    private final SimpleStringProperty sReference = new SimpleStringProperty("");
    
    DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");

    public LiabilitiesPlacementsTableModel() {
        this("", "", "", "", "", "", "", "");
    }

    public LiabilitiesPlacementsTableModel(String sDate, String sNarration, String sInitBalance, String sAmount, String sClosingBalance, String sDescription, String sTransfer, String sReference) {
        this.setSDate(sDate);
        this.setSNarration(sNarration);
        this.setSInitBalance(sInitBalance);
        this.setSAmount(sAmount);
        this.setSClosingBalance(sClosingBalance);
        this.setSDescription(sDescription);
        this.setSTransfer(sTransfer);
        this.setSReference(sReference);
    }

    //this.setSDate(sDate);
    public String getSDate() {
        return sDate.get();
    }
    
    public void setSDate(String date) {
        sDate.set(date);
    }

    public String getSNarration() {
        return sNarration.get();
    }
    public void setSNarration(String date) {
        sNarration.set(date);
    }

    public String getSInitBalance() {
        return sInitBalance.get();
    }
    public void setSInitBalance(String date) {
        sInitBalance.set(date);
    }

    public String getSAmount() {
        return sAmount.get();
    }
    public void setSAmount(String date) {
        sAmount.set(date);
    }

    public String getSClosingBalance() {
        return sClosingBalance.get();
    }
    public void setSClosingBalance(String date) {
        sClosingBalance.set(date);
    }

    public String getSDescription() {
        return sDescription.get();
    }
    public void setSDescription(String date) {
        sDescription.set(date);
    }

    public String getSTransfer() {
        return sTransfer.get();
    }
    public void setSTransfer(String date) {
        sTransfer.set(date);
    }

    public String getSReference() {
        return sReference.get();
    }
    public void setSReference(String date) {
        sReference.set(date);
    }

}
