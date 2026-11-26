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
public class PlacementProposalFormTableModel {

    private final SimpleStringProperty pfDate = new SimpleStringProperty("");
    private final SimpleDoubleProperty pfOpeningBalance = new SimpleDoubleProperty();
    private final SimpleDoubleProperty pfRate = new SimpleDoubleProperty();
    private final SimpleDoubleProperty pfInterest = new SimpleDoubleProperty();
    private final SimpleDoubleProperty pfTotalLoan = new SimpleDoubleProperty();
    private final SimpleDoubleProperty pfClosingBalance = new SimpleDoubleProperty();
    DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");

    public PlacementProposalFormTableModel() {
        this("", 0.0, 0.0, 0.0, 0.0, 0.0);
    }

    public PlacementProposalFormTableModel(String pfDate, double pfOpeningBalance, double pfRate, double pfInterest, double pfTotalLoan, double pfClosingBalance) {
        this.setPfDate(pfDate);
        this.setPfOpeningBalance(pfOpeningBalance);
        this.setPfRate(pfRate);
        this.setPfInterest(pfInterest);
        this.setPfTotalLoan(pfTotalLoan);
        this.setPfClosingBalance(pfClosingBalance);
    }

    public String getPfDate() {
        return pfDate.get();
    }

    public void setPfDate(String date) {
        pfDate.set(date);
    }

    public String getPfOpeningBalance() {
        return decimalFormat.format(pfOpeningBalance.get());
    }

    public void setPfOpeningBalance(double date1) {
        pfOpeningBalance.set(date1);
    }

    public String getPfRate() {
        return decimalFormat.format(pfRate.get());
    }

    public void setPfRate(double date1) {
        pfRate.set(date1);
    }

    public String getPfInterest() {
        return decimalFormat.format(pfInterest.get());
    }

    public void setPfInterest(double date1) {
        pfInterest.set(date1);
    }

    public String getPfTotalLoan() {
        return decimalFormat.format(pfTotalLoan.get());
    }

    public void setPfTotalLoan(double date1) {
        pfTotalLoan.set(date1);
    }

    public String getPfClosingBalance() {
        return decimalFormat.format(pfClosingBalance.get());
    }

    public void setPfClosingBalance(double date1) {
        pfClosingBalance.set(date1);
    }

}
