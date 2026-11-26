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
public final class ProposalStatusTableModel {

    private final SimpleStringProperty psDate = new SimpleStringProperty("");
    private final SimpleStringProperty psOpeningBalance = new SimpleStringProperty("");
    private final SimpleStringProperty psRate = new SimpleStringProperty("");
    private final SimpleStringProperty psInterest = new SimpleStringProperty("");
    private final SimpleStringProperty psTotalLoan = new SimpleStringProperty("");
    private final SimpleStringProperty psProposedRepay = new SimpleStringProperty("");
    private final SimpleStringProperty psClosingBalance = new SimpleStringProperty("");
    DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");

    public ProposalStatusTableModel() {
        this("","","","","","","");
    }

    public ProposalStatusTableModel(String psDate, String psOpeningBalance, String psRate, String psInterest, String psTotalLoan, String psProposedRepay, String psClosingBalance) {
        this.setPsDate(psDate);
        this.setPsOpeningBalance(psOpeningBalance);
        this.setPsRate(psRate);
        this.setPsInterest(psInterest);
        this.setPsTotalLoan(psTotalLoan);
        this.setPsProposedRepay(psProposedRepay);
        this.setPsClosingBalance(psClosingBalance);
    }

    public String getPsDate() {
        return psDate.get();
    }

    public void setPsDate(String date) {
        psDate.set(date);
    }

    public String getPsOpeningBalance() {
        return decimalFormat.format(psOpeningBalance.get());
    }

    public void setPsOpeningBalance(String date) {
        psOpeningBalance.set(date);
    }

    public String getPsRate() {
        return decimalFormat.format(psRate.get());
    }

    public void setPsRate(String date) {
        psRate.set(date);
    }

    public String getPsInterest() {
        //return pfOpeningBalance.get() * pfRate.get()/100;
        return decimalFormat.format(psInterest.get());
    }

    public void setPsInterest(String date) {
        psInterest.set(date);
    }

    public String getPsTotalLoan() {
        //return pfOpeningBalance.get()*(1 + pfRate.get()/100);
        return decimalFormat.format(psTotalLoan.get());
    }

    public void setPsTotalLoan(String date) {
        psTotalLoan.set(date);
    }

    public String getPsProposedRepay() {
        return decimalFormat.format(psProposedRepay.get());
    }

    public void setPsProposedRepay(String date) {
        psProposedRepay.set(date);
    }

    public String getPsClosingBalance() {
        //return pfOpeningBalance.get()*(1 + pfRate.get()/100) - pfProposedRepay.get();
        return decimalFormat.format(psClosingBalance.get());
    }

    public void setPsClosingBalance(String date) {
        psClosingBalance.set(date);
    }

}
