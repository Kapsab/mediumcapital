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
public class CustomerMainTableModel {
    private final SimpleStringProperty clientName = new SimpleStringProperty("");
    private final SimpleStringProperty clientEmail = new SimpleStringProperty("");
    private final SimpleStringProperty clientPlot = new SimpleStringProperty("");
    private final SimpleStringProperty clientRes = new SimpleStringProperty("");
    private final SimpleStringProperty clientTown = new SimpleStringProperty("");
    private final SimpleStringProperty clientPhone = new SimpleStringProperty("");
    private final SimpleStringProperty clientDate = new SimpleStringProperty("");
    DecimalFormat decimalFormat = new DecimalFormat("####-######");
    
    public CustomerMainTableModel(){
        this("","","","","","","");
    }
    public CustomerMainTableModel(String clientName, String clientEmail, String clientPlot, String clientRes, String clientTown, String clientPhone, String clientDate) {
        this.setClientName(clientName);
        this.setClientEmail(clientEmail);
        this.setClientPlot(clientPlot);
        this.setClientRes(clientRes);
        this.setClientTown(clientTown);
        this.setClientPhone(clientPhone);
        this.setClientDate(clientDate);
    }
    public String getClientName() {
        return clientName.get();
    }
    public void setClientName(String cName) {
        clientName.set(cName);
    }
    public String getClientEmail() {
        return clientEmail.get();
    }
    public void setClientEmail(String cName) {
        clientEmail.set(cName);
    }
    public String getClientPlot() {
        return clientPlot.get();
    }
    public void setClientPlot(String cName) {
        clientPlot.set(cName);
    }
    public String getClientRes() {
        return clientRes.get();
    }
    public void setClientRes(String cName) {
        clientRes.set(cName);
    }
    public String getClientTown() {
        return clientTown.get();
    }
    public void setClientTown(String cName) {
        clientTown.set(cName);
    }
    public String getClientPhone() {
        return clientPhone.get();
    }
    public void setClientPhone(String cName) {
        clientPhone.set(cName);
    }
    public String getClientDate() {
        return clientDate.get();
    }
    public void setClientDate(String cName) {
        clientDate.set(cName);
    }
    
}
