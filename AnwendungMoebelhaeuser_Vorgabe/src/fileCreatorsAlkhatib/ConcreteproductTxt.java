package fileCreatorsAlkhatib;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteproductTxt extends ReaderProductAlkhatib {

	BufferedReader ein ;
	public ConcreteproductTxt() throws FileNotFoundException {
		 ein = new BufferedReader(new FileReader("Moebelstueck.txt"));

	}

	@Override
	public String[] leseAusDatei() throws IOException {
			String[] ergebniszeile = new String[5];
			String zeile = ein.readLine();
			int i = 0;
			while(i<ergebniszeile.length) {
				ergebniszeile[i]= zeile;
				zeile = ein.readLine();
				i++;
			}
		return ergebniszeile;
	}

	@Override
	public void schliesseDatei() throws IOException {
		ein.close();

	}

}
