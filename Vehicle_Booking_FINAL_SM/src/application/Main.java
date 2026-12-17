package application;
	
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

 
//A TableView (or equivalent records display) to show saved service bookings • A status label to display success, validation, and error messages


//^[0-9]{3,3}([-\s]?)[0-9]{3,3}\1[0-9]{4,4}$
public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			BorderPane root = new BorderPane();
			Scene scene = new Scene(root,400,400);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

			
			String[] serviceOptions = {"Oil Change", "Tire Service", "Brake Inspection", "General Maintenance"};
			
			Label customerId_label = new Label("customer id:");
			TextField customerId_input = new TextField();
			Label customerName_label = new Label("customer name:");
			TextField customerName_input = new TextField();
			Label customerPhone_label = new Label("contact phone number:");
			TextField customerPhone_input = new TextField();
			Label vehicleRegistration_label = new Label("licence plate:");
			TextField vehicleRegistration_input = new TextField();
			Label vehicleMakeModel_label = new Label("make/model:");
			TextField vehicleMakeModel_input = new TextField();
			Label appointmentService_label = new Label("service:");
			ComboBox appointmentService_input = new ComboBox(FXCollections.observableArrayList(serviceOptions));
			Label appointmentDate_label = new Label("appointment:");
			DatePicker appointmentDate_input = new DatePicker();
			Label appointmentTime_label = new Label("customer id:");
			TextField appointmentTime_input = new TextField();
			Button bookService = new Button();
			Button viewBookings = new Button();
			VBox tempForm = new VBox(
					customerId_label, customerId_input, customerName_label, customerName_input,
					customerPhone_label, customerPhone_input, vehicleRegistration_label, vehicleRegistration_input,
					vehicleMakeModel_label, vehicleMakeModel_input, appointmentService_label, appointmentService_input,
					appointmentDate_label, appointmentDate_input, appointmentTime_label, appointmentTime_input
					);
			GridPane bookingDisplay = new GridPane();
			Button refreshBookings = new Button("refresh booking history");
			refreshBookings.setOnAction(e -> {
				bookingDisplay.getChildren().clear();
				bookingDisplay.addRow(1, new Text("booking id"), new Text("customer name"), new Text("contact number"), new Text("vehicle plate"), new Text("vehicle model"), new Text("service"), new Text("appointment date"), new Text("appointment time"));
				
			});
			
			primaryStage.setScene(new Scene(tempForm));
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
