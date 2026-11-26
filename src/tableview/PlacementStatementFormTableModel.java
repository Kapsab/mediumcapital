
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tableview;

import java.text.DecimalFormat;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 *
 * @author Chikumbi Bwalya
 */
public class PlacementStatementFormTableModel {

    private final SimpleStringProperty sDate = new SimpleStringProperty("");
    private final SimpleDoubleProperty sIntBalance = new SimpleDoubleProperty();
    private final SimpleDoubleProperty sAddAmount = new SimpleDoubleProperty();
    private final SimpleDoubleProperty sTotalAmount = new SimpleDoubleProperty();
    private final SimpleDoubleProperty sRate = new SimpleDoubleProperty();
    private final SimpleDoubleProperty sMInterest = new SimpleDoubleProperty();
    private final SimpleDoubleProperty sMIPaid = new SimpleDoubleProperty();
    private final SimpleDoubleProperty sPriPaid = new SimpleDoubleProperty();
    private final SimpleDoubleProperty sClosingBalance = new SimpleDoubleProperty();
    DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");

    public PlacementStatementFormTableModel() {
        this("", 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    }

    public PlacementStatementFormTableModel(String sDate, double sIntBalance, double sAddAmount, double sTotalAmount, double sRate, double sMInterest, double sMIPaid, double sPriPaid, double sClosingBalance) {
        this.setSDate(sDate);
        this.setSIntBalance(sIntBalance);
        this.setSAddAmount(sAddAmount);
        this.setSTotalAmount(sTotalAmount);
        this.setSRate(sRate);
        this.setSMInterest(sMInterest);
        this.setSMIPaid(sMIPaid);
        this.setSPriPaid(sPriPaid);
        this.setSClosingBalance(sClosingBalance);
    }

    //this.setSDate(sDate);
    public String getSIntBalance() {
        return decimalFormat.format(sIntBalance.get());
    }

    public String getSAddAmount() {
        return decimalFormat.format(sAddAmount.get());
    }

    public String getSTotalAmount() {
        return decimalFormat.format(sTotalAmount.get());
    }

    public String getSRate() {
        return decimalFormat.format(sRate.get());
    }

    public String getSMInterest() {
        return decimalFormat.format(sMInterest.get());
    }

    public String getSMIPaid() {
        return decimalFormat.format(sMIPaid.get());
    }

    public String getSPriPaid() {
        return decimalFormat.format(sPriPaid.get());
    }

    public String getSClosingBalance() {
        return decimalFormat.format(sClosingBalance.get());
    }

    public String getSDate() {
        return sDate.get();
    }

    public void setSDate(String date) {
        sDate.set(date);
    }

    public void setSIntBalance(double date1) {
        sIntBalance.set(date1);
    }

    public void setSAddAmount(double date1) {
        sAddAmount.set(date1);
    }

    public void setSTotalAmount(double date1) {
        sTotalAmount.set(date1);
    }

    public void setSRate(double date1) {
        sRate.set(date1);
    }

    public void setSMInterest(double date1) {
        sMInterest.set(date1);
    }

    public void setSMIPaid(double date1) {
        sMIPaid.set(date1);
    }

    public void setSPriPaid(double date1) {
        sPriPaid.set(date1);
    }

    public void setSClosingBalance(double date1) {
        sClosingBalance.set(date1);
    }

}
