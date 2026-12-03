package gui.guiWarenuebersicht;

import business.MoebelhausModel;
import javafx.stage.Stage;
import ownUtil.ObserverVonAlkhatib;

public class WarenuebersichtControl implements ObserverVonAlkhatib {	
	private WarenuebersichtView
 		warenuebersichtView;
	private MoebelhausModel moebelModel;
	public WarenuebersichtControl(Stage primaryStage){
 		this.moebelModel = MoebelhausModel.getInstance(); 		
		this.warenuebersichtView 
		 	= new WarenuebersichtView(this, primaryStage,
			moebelModel);
		this.moebelModel.addObserver(this);
	}
	@Override
	public void update() {
		warenuebersichtView.zeigeMoebelAn();
		
	}
}