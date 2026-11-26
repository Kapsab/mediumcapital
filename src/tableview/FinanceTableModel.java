/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tableview;

import java.text.DecimalFormatSymbols;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 *
 * @author Chikumbi Bwalya
 */
public class FinanceTableModel {

    private final SimpleStringProperty placementDate = new SimpleStringProperty("");
    private final SimpleDoubleProperty placementAmount = new SimpleDoubleProperty();
    private final SimpleDoubleProperty placementOpb = new SimpleDoubleProperty();
    private final SimpleDoubleProperty placementCb = new SimpleDoubleProperty();
    private final SimpleStringProperty placementDesc = new SimpleStringProperty("");
    private final SimpleStringProperty transType = new SimpleStringProperty("");
    DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");
    
    public FinanceTableModel() {
        this("", 0.0, 0.0, 0.0, "","");
        
    }

    public FinanceTableModel(String placementDate, Double placementOpb, Double placementAmount, Double placementCb, String placementDesc, String transType) {
        this.setPlacementDate(placementDate);
        this.setPlacementAmount(placementAmount);
        this.setPlacementOpb(placementOpb);
        this.setPlacementCb(placementCb);
        this.setPlacementDesc(placementDesc);
        this.setTransType(transType);
    }

    public String getPlacementDate() {
        return placementDate.get();
    }

    public void setPlacementDate(String cName) {
        placementDate.set(cName);
    }

    public String getPlacementAmount() {
        return decimalFormat.format(placementAmount.get());
    }

    public void setPlacementAmount(double name) {
        placementAmount.set(name);
    }

    public String getPlacementOpb() {
        return decimalFormat.format(placementOpb.get());
    }

    public void setPlacementOpb(double name) {
        placementOpb.set(name);
    }
    
    public void setPlacementCb(double name) {
        placementCb.set(name);
    }

    public String getPlacementCb() {
        return decimalFormat.format(placementAmount.get()+ placementOpb.get());
    }

    public String getPlacementDesc() {
        return placementDesc.get();
    }

    public void setPlacementDesc(String cName) {
        placementDesc.set(cName);
    }
    
    public String getTransType() {
        return transType.get();
    }

    public void setTransType(String cName) {
        transType.set(cName);
    }

}
