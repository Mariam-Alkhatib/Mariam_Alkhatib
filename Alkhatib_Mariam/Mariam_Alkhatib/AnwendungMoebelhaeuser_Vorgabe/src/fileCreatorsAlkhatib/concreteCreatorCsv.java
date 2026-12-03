package fileCreatorsAlkhatib;

import java.io.IOException;

public class concreteCreatorCsv extends ReaderCreatorAlkhatib {

	@Override
	public ReaderProductAlkhatib factoryMethod() throws IOException {
		return new ConcreteproductCsv() ;
	}

}
