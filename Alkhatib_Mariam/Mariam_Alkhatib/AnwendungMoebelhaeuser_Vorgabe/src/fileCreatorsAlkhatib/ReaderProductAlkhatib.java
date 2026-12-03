package fileCreatorsAlkhatib;

import java.io.IOException;

public abstract class ReaderProductAlkhatib {
	public abstract String[] leseAusDatei() throws IOException;
	public abstract void schliesseDatei() throws IOException;
}
