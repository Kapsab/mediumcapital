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
public class PlacementMainTableModel {
    private final SimpleStringProperty placerName = new SimpleStringProperty("");
    private final SimpleStringProperty placerEmail = new SimpleStringProperty("");
    private final SimpleStringProperty placerPlot = new SimpleStringProperty("");
    private final SimpleStringProperty placerRes = new SimpleStringProperty("");
    private final SimpleStringProperty placerTown = new SimpleStringProperty("");
    private final SimpleStringProperty placerPhone = new SimpleStringProperty("");
    private final SimpleStringProperty placerDate = new SimpleStringProperty("");
     DecimalFormat decimalFormat = new DecimalFormat("####-######");
    
    public PlacementMainTableModel(){
        this("","","","","","","");
    }
    public PlacementMainTableModel(String placerName, String placerEmail, String placerPlot, String placerRes, String placerTown, String placerPhone, String placerDate) {
        this.setPlacerName(placerName);
        this.setPlacerEmail(placerEmail);
        this.setPlacerPlot(placerPlot);
        this.setPlacerRes(placerRes);
        this.setPlacerTown(placerTown);
        this.setPlacerPhone(placerPhone);
        this.setPlacerDate(placerDate);
    }
    public String getPlacerName() {
        return placerName.get();
    }
    public void setPlacerName(String cName) {
        placerName.set(cName);
    }
    public String getPlacerEmail() {
        return placerEmail.get();
    }
    public void setPlacerEmail(String cName) {
        placerEmail.set(cName);
    }
    public String getPlacerPlot() {
        return placerPlot.get();
    }
    public void setPlacerPlot(String cName) {
        placerPlot.set(cName);
    }
    public String getPlacerRes() {
        return placerRes.get();
    }
    public void setPlacerRes(String cName) {
        placerRes.set(cName);
    }
    public String getPlacerTown() {
        return placerTown.get();
    }
    public void setPlacerTown(String cName) {
        placerTown.set(cName);
    }
    public String getPlacerPhone() {
        return placerPhone.get();
    }
    public void setPlacerPhone(String cName) {
        placerPhone.set(cName);
    }
    public String getPlacerDate() {
        return placerDate.get();
    }
    public void setPlacerDate(String cName) {
        placerDate.set(cName);
    }
    
}
