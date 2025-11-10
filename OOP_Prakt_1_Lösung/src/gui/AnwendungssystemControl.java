package gui;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import business.AnwendungssystemModel;
import business.Getraenk;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import ownUtil.MeldungsfensterAnzeiger;

public class AnwendungssystemControl {
	
	private AnwendungssystemModel anwModel;
	private AnwendungssystemView anwView;
	
	public AnwendungssystemControl(Stage primaryStage) {
		this.anwModel = new AnwendungssystemModel();
		this.anwView = new AnwendungssystemView(primaryStage, this, this.anwModel);
		
	}
	
	protected void nehmeGetraenkAuf(){
    	try{ 
    		Getraenk getraenk = new Getraenk(
    			anwView.txtArtikelnummer.getText(), 
   	            Float.parseFloat(anwView.txtEinkaufspreis.getText()),
   	            Float.parseFloat(anwView.txtVerkaufspreis.getText()),
   	            anwView.txtMitAlkohol.getText(),
   	            anwView.txtBehaeltnisse.getText().split(";")
    		);	
    		anwModel.nehmeGetraenkAuf(getraenk);	
    		anwView.zeigeInformationsfensterAn("Das Getraenk wurde aufgenommen!");
       	}
       	catch(Exception exc){
       		anwView.zeigeFehlermeldungsfensterAn(exc.getMessage());
     	}
    }
	
	
    protected void zeigeGetraenkeAn(){
    	if(anwModel.getGetraenk() != null){
    		anwView.txtAnzeige.setText(
    			this.anwModel.getGetraenk().gibGetraenkZurueck(' '));
    	}
    	else{
    		anwView.zeigeInformationsfensterAn("Bisher wurde keine Getraenk aufgenommen!");
    	}
    }    
	
    
    
    
    protected void leseAusDatei(String typ){
    	try {
    		this.anwModel.leseAusDatei(typ);
		}
		catch(IOException exc){
			this.anwView.zeigeFehlermeldungsfensterAn(
				"IOException beim Lesen!");
		}
    	catch(Exception exc){
    	    this.anwView.zeigeFehlermeldungsfensterAn(
    	        "Unbekannter Fehler beim Lesen: " 
    	        + exc.getClass().getSimpleName() + " - " + exc.getMessage());
    	}

	}
		
	protected void schreibeGetraenkeInCsvDatei() {
		try {
			this.anwModel.schreibeGetraenkeInCsvDatei();
		}	
		catch(IOException exc){
			this.anwView.zeigeFehlermeldungsfensterAn(
				"IOException beim Speichern!");
		}
		catch(Exception exc){
			this.anwView.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Speichern!");
		}
	}

 
	
	
	
	

}
