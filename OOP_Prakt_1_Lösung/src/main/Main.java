package main;

import gui.AnwendungssystemControl;
import gui.GetraenkemarktAnwendungssystem;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new AnwendungssystemControl(primaryStage);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
