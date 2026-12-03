package ownUtil;

public interface ObservableVonAlkhatib {
	abstract public void addObserver(ObserverVonAlkhatib obs);
	abstract public void removeObserver(ObserverVonAlkhatib obs);
	abstract public void notifyObserver();

}
