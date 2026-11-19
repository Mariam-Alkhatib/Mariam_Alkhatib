package business;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import fileCreatorsAlkhatib.ConcreteCreatorTxt;
import fileCreatorsAlkhatib.ReaderCreatorAlkhatib;
import fileCreatorsAlkhatib.ReaderProductAlkhatib;
import fileCreatorsAlkhatib.concreteCreatorCsv;

public class MoebelhausModel {
	  private Moebelstueck moebelstueck;
	  
	  public Moebelstueck getMoebelstueck() {
		return moebelstueck;
	}

	  public void setMoebelstueck(Moebelstueck moebelstueck) {
		  this.moebelstueck = moebelstueck;
	  }
	  

	  public MoebelhausModel() {
		super();
	}

	 public void leseAusDatei(String typ) throws IOException{
		 ReaderCreatorAlkhatib c;
	    	if(typ.equals("csv")) {
	    		c= new concreteCreatorCsv();
	    	}else {
	    		c= new ConcreteCreatorTxt();
	    	}
	      	ReaderProductAlkhatib p = c.factoryMethod();
	      			String[] zeile = p.leseAusDatei();
	      			this.moebelstueck = new Moebelstueck(zeile[0], 
	      				zeile[1], 
	      				zeile[2], 
	      				Float.parseFloat(zeile[3]), 
	      				zeile[4].split("_"));
	      				p.schliesseDatei();
	      	  			
		}
			
		public void schreibeMoebelstueckeInCsvDatei() throws IOException {
			
				BufferedWriter aus 
					= new BufferedWriter(new FileWriter("MoebelstueckeAusgabe.csv", true));
				aus.write(moebelstueck.gibMoebelstueckZurueck(';'));
				aus.close();
	   		
		}
}
