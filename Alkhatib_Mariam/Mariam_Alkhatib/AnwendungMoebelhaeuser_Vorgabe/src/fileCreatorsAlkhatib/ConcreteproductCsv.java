package fileCreatorsAlkhatib;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteproductCsv extends ReaderProductAlkhatib {
	BufferedReader ein ;
	public ConcreteproductCsv() throws FileNotFoundException {
		 ein = new BufferedReader(new FileReader("Moebelstueck.csv"));

	}

	@Override
	public String[] leseAusDatei() throws IOException {
			String[] zeile = ein.readLine().split(";");
		return zeile;
	}

	@Override
	public void schliesseDatei() throws IOException {
		ein.close();

	}

}
