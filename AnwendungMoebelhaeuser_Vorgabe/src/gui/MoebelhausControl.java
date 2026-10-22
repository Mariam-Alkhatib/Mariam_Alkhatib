package gui;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import business.MoebelhausModel;
import business.Moebelstueck;
import javafx.stage.Stage;

public class MoebelhausControl {
	private MoebelhausView mv;
	private MoebelhausModel mm;
	
	 public MoebelhausControl(Stage primaryStage) {
		super();
		this.mv = new MoebelhausView(this, mm, primaryStage);
		this.mm = mm;
	}

	 public void nehmeMoebelstueckAuf(){
	    	try{ 
	    		mm.setMoebelstueck(new Moebelstueck(
	    			mv.getTxtName().getText(), 
	   	            mv.getTxtWohnraum().getText(),
	   	            mv.getTxtStil().getText(),
	   	            Float.parseFloat(mv.getTxtPreis().getText()),
	    		    mv.getTxtMaterialien().getText().split(";")));
	    		mv.zeigeInformationsfensterAn("Das Moebelstueck wurde aufgenommen!");
	       	}
	       	catch(Exception exc){
	       		mv.zeigeFehlermeldungsfensterAn(exc.getMessage());
	     	}
	    }
	 public void leseAusDatei(String typ){
	    	try {
	      		if("csv".equals(typ)){
	      			mm.leseAusDatei(typ);
	      	  			mv.zeigeInformationsfensterAn(
	      	  	   			"Das Moebelstueck wurde gelesen!");
	      		}
	       		else{
		   			mv.zeigeInformationsfensterAn(
		   				"Noch nicht implementiert!");
		   		}
			}
			catch(IOException exc){
				mv.zeigeFehlermeldungsfensterAn(
					"IOException beim Lesen!");
			}
			catch(Exception exc){
				mv.zeigeFehlermeldungsfensterAn(
					"Unbekannter Fehler beim Lesen!");
			}
		}
			
		public void schreibeMoebelstueckeInCsvDatei() {
			try {
				mm.schreibeMoebelstueckeInCsvDatei();
	   			mv.zeigeInformationsfensterAn(
		   			"Die Moebelstuecke wurden gespeichert!");
			}	
			catch(IOException exc){
				mv.zeigeFehlermeldungsfensterAn(
					"IOException beim Speichern!");
			}
			catch(Exception exc){
				mv.zeigeFehlermeldungsfensterAn(
					"Unbekannter Fehler beim Speichern!");
			}
		}


}
