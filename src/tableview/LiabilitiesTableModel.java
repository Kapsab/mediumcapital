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
public class LiabilitiesTableModel {

    private final SimpleStringProperty placementDate = new SimpleStringProperty("");
    private final SimpleDoubleProperty placementAmount = new SimpleDoubleProperty();
    private final SimpleDoubleProperty placementOpb = new SimpleDoubleProperty();
    private final SimpleDoubleProperty placementCb = new SimpleDoubleProperty();
    private final SimpleStringProperty placementNaration = new SimpleStringProperty("");
    private final SimpleStringProperty placementDesc = new SimpleStringProperty("");
    DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");
    
    public LiabilitiesTableModel() {
        this("", 0.0, 0.0, 0.0, "", "");
        //this.df = NumberFormat.getCurrencyInstance(Locale.UK);
    }

    public LiabilitiesTableModel(String placementDate, Double placementOpb, Double placementAmount, Double placementCb, String placementNaration, String placementDesc) {
        this.setPlacementDate(placementDate);
        this.setPlacementAmount(placementAmount);
        this.setPlacementOpb(placementOpb);
        this.setPlacementCb(placementCb);
        this.setPlacementNaration(placementNaration);
        this.setPlacementDesc(placementDesc);
    }

    public String getPlacementDate() {
        return placementDate.get();
    }

    public void setPlacementDate(String cName) {
        placementDate.set(cName);
    }
    
    public String getPlacementNaration() {
        return placementNaration.get();
    }
    
    public void setPlacementNaration(String cName) {
        placementNaration.set(cName);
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

    public String getPlacementCb() {
        return decimalFormat.format(placementCb.get());
    }
    
    public void setPlacementCb(double name) {
        placementCb.set(name);
    }

    public String getPlacementDesc() {
        return placementDesc.get();
    }

    public void setPlacementDesc(String cName) {
        placementDesc.set(cName);
    }

}
