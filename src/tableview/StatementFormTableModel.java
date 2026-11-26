/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tableview;

import java.text.DecimalFormat;
import java.text.DateFormat;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 *
 * @author Chikumbi Bwalya
 */
public class StatementFormTableModel {

    private final SimpleStringProperty sDate = new SimpleStringProperty("");
    private final SimpleDoubleProperty sIntBalance = new SimpleDoubleProperty();
    private final SimpleDoubleProperty sRate = new SimpleDoubleProperty();
    private final SimpleDoubleProperty sInterest = new SimpleDoubleProperty();
    private final SimpleDoubleProperty sTotalLoan = new SimpleDoubleProperty();
    //private final SimpleDoubleProperty sProposedRepay = new SimpleDoubleProperty();
    private final SimpleDoubleProperty sActualRepay = new SimpleDoubleProperty();
    private final SimpleDoubleProperty sVariance = new SimpleDoubleProperty();
    private final SimpleDoubleProperty sClosingBalance = new SimpleDoubleProperty();
    DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");
    

    public StatementFormTableModel() {
        this("", 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    }

    public StatementFormTableModel(String sDate, double sIntBalance, double sRate, double sInterest, double sTotalLoan, double sActualRepay, double sVariance, double sClosingBalance) {
        this.setSDate(sDate);
        this.setSIntBalance(sIntBalance);
        this.setSRate(sRate);
        this.setSInterest(sInterest);
        this.setSTotalLoan(sTotalLoan);
        //this.setSProposedRepay(sProposedRepay);
        this.setSActualRepay(sActualRepay);
        this.setSVariance(sVariance);
        this.setSClosingBalance(sClosingBalance);
    }

    public String getSDate() {
        return sDate.get();
    }

    public void setSDate(String date) {
        sDate.set(date);
    }

    public String getSIntBalance() {
        return decimalFormat.format(sIntBalance.get());
    }

    public void setSIntBalance(double date1) {
        sIntBalance.set(date1);
    }
    public String getSRate() {
        return decimalFormat.format(sRate.get());
    }

    public void setSRate(double date1) {
        sRate.set(date1);
    }

    public String getSInterest() {
        return decimalFormat.format(sInterest.get());
    }

    public void setSInterest(double date1) {
        sInterest.set(date1);
    }

    public String getSTotalLoan() {
        return decimalFormat.format(sTotalLoan.get());
    }

    public void setSTotalLoan(double date1) {
        sTotalLoan.set(date1);
    }

    /*public String getSProposedRepay() {
        return decimalFormat.format(sProposedRepay.get());
    }

    public void setSProposedRepay(double date1) {
        sProposedRepay.set(date1);
    }*/

    public String getSActualRepay() {
        return decimalFormat.format(sActualRepay.get());
    }

    public void setSActualRepay(double date1) {
        sActualRepay.set(date1);
    }

    public String getSVariance() {
        return decimalFormat.format(sVariance.get());
    }

    public void setSVariance(double date1) {
        sVariance.set(date1);
    }

    public String getSClosingBalance() {
        return decimalFormat.format(sClosingBalance.get());
    }

    public void setSClosingBalance(double date1) {
        sClosingBalance.set(date1);
    }

}
