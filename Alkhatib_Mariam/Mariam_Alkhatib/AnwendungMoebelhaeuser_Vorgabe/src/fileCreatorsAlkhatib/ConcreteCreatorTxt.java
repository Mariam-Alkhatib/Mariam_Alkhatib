package fileCreatorsAlkhatib;

import java.io.IOException;

public class ConcreteCreatorTxt extends ReaderCreatorAlkhatib {

	@Override
	public ReaderProductAlkhatib factoryMethod() throws IOException {
		return new ConcreteproductTxt();
	}

}
