package business;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Vector;

import fileCreatorsAlkhatib.ConcreteCreatorTxt;
import fileCreatorsAlkhatib.ReaderCreatorAlkhatib;
import fileCreatorsAlkhatib.ReaderProductAlkhatib;
import fileCreatorsAlkhatib.concreteCreatorCsv;
import ownUtil.ObservableVonAlkhatib;
import ownUtil.ObserverVonAlkhatib;

public class MoebelhausModel implements ObservableVonAlkhatib {
	  private Moebelstueck moebelstueck;
	  private static MoebelhausModel st;
	  private Vector<ObserverVonAlkhatib> ob = new Vector<ObserverVonAlkhatib>();
	  
	  public Moebelstueck getMoebelstueck() {
		return moebelstueck;
	}

	  public void setMoebelstueck(Moebelstueck moebelstueck) {
		  this.moebelstueck = moebelstueck;
		  notifyObserver();
	  }
	  

	  private MoebelhausModel() {
		super();
	}
	  public static MoebelhausModel getInstance() {
		  if(st == null) {
			  st = new MoebelhausModel();
		  }
		  return st;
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
	      			  notifyObserver();

		}
			
		public void schreibeMoebelstueckeInCsvDatei() throws IOException {
			
				BufferedWriter aus 
					= new BufferedWriter(new FileWriter("MoebelstueckeAusgabe.csv", true));
				aus.write(moebelstueck.gibMoebelstueckZurueck(';'));
				aus.close();
	   		
		}

		@Override
		public void addObserver(ObserverVonAlkhatib obs) {
			ob.add(obs);
			
		}

		@Override
		public void removeObserver(ObserverVonAlkhatib obs) {
			ob.removeElement(obs);
			
		}

		@Override
		public void notifyObserver() {
			for (ObserverVonAlkhatib observer : ob) {
				observer.update();
			}
			
		}
}
