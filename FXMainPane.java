


import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

/**
 * This panel is the basic panel, inside which other panels are placed.  
 * Before beginning to implement, design the structure of your GUI in order to 
 * understand what panels go inside which ones, and what buttons or other components
 * go in which panels.  
 * @author ralexander
 *
 */
//make the main panel's layout be a VBox
public class FXMainPane extends VBox {

	private Button helloButton;
	private Button howdyButton;
	private Button chineseButton;
	private Button japaneseButton;
	private Button clearButton;
	private Button exitButton;

	private Label feedbackLabel;
	private TextField feedbackTextField;

	private HBox buttonBox;
	private HBox feedbackBox;
	
	private DataManager manager;
	/**
	 * The MainPanel constructor sets up the entire GUI in this approach.  Remember to
	 * wait to add a component to its containing component until the container has
	 * been created.  This is the only constraint on the order in which the following 
	 * statements appear.
	 */
	FXMainPane() {
		helloButton = new Button("Hello");
		howdyButton = new Button("Howdy");
		chineseButton = new Button("Chinese");
		// Just for fun, Japanese! Since I am learning it
		japaneseButton = new Button("Japanese");
		clearButton = new Button("Clear");
		exitButton = new Button("Exit");
		feedbackLabel = new Label("Feedback:");
		feedbackTextField = new TextField();
		buttonBox = new HBox();
		feedbackBox = new HBox();
		
		//student Task #4:
		//  instantiate the DataManager instance
		manager = new DataManager();
		//  set margins and set alignment of the components
		Insets inset = new Insets(10);
		
		HBox.setMargin(helloButton, inset);
		HBox.setMargin(howdyButton, inset);
		HBox.setMargin(chineseButton, inset);
		HBox.setMargin(japaneseButton, inset);
		HBox.setMargin(clearButton, inset);
		HBox.setMargin(exitButton, inset);

		HBox.setMargin(feedbackLabel, inset);
		HBox.setMargin(feedbackTextField, inset);
		
		buttonBox.setAlignment(Pos.CENTER);
		feedbackBox.setAlignment(Pos.CENTER);
		
		setAlignment(Pos.CENTER);
		
		ButtonHandler handler = new ButtonHandler();

		helloButton.setOnAction(handler);
		howdyButton.setOnAction(handler);
		chineseButton.setOnAction(handler);
		japaneseButton.setOnAction(handler);
		clearButton.setOnAction(handler);
		exitButton.setOnAction(handler);
		
		buttonBox.getChildren().addAll(
			    helloButton,
			    howdyButton,
			    chineseButton,
			    japaneseButton,
			    clearButton,
			    exitButton
			);

		feedbackBox.getChildren().addAll(
			    feedbackLabel,
			    feedbackTextField
			);

		getChildren().addAll(
			    buttonBox,
			    feedbackBox
			);
		
	}
	
	//Task #4:
	//  create a private inner class to handle the button clicks
	private class ButtonHandler implements EventHandler<ActionEvent> {

	    @Override
	    public void handle(ActionEvent event) {

	        Object source = event.getTarget();

	        if (source == helloButton) {
	            feedbackTextField.setText(manager.getHello());
	        }
	        else if (source == howdyButton) {
	            feedbackTextField.setText(manager.getHowdy());
	        }
	        else if (source == chineseButton) {
	            feedbackTextField.setText(manager.getChinese());
	        }
	        else if (source == japaneseButton) {
	        	feedbackTextField.setText(manager.getJapanese());
	        }
	        else if (source == clearButton) {
	            feedbackTextField.setText("");
	        }
	        else if (source == exitButton) {
	            Platform.exit();
	            System.exit(0);
	        }

	    }

	}
}
	
