import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.css.*;

public class login_page extends Application {
    public void start(Stage login) throws Exception {
        login.setTitle("To Do List");
        Text title = new Text("Login Page");
        title.setStyle("-fx-font-size: 45px; ;-fx-font-family: Rockwell");
        title.setTextAlignment(TextAlignment.CENTER);


        TextFlow textFlow = new TextFlow(title);
        textFlow.setTextAlignment(TextAlignment.CENTER);
        textFlow.setTextAlignment(TextAlignment.CENTER);
        TextField email_username = new TextField();
        PasswordField password = new PasswordField();


        Label password_label = new Label("password");
        Label User_name = new Label("Username");

        HBox hBox1 = new HBox();
        HBox hBox2 = new HBox();
        hBox2.setAlignment(Pos.CENTER);
        hBox1.setAlignment(Pos.CENTER);
        hBox1.setSpacing(10);
        hBox2.setSpacing(10);


        hBox1.getChildren().addAll(User_name, email_username);
        hBox2.getChildren().addAll(password_label, password);


        VBox vBox = new VBox();
        VBox vBox1 = new VBox();
        vBox1.getChildren().add(textFlow);

        vBox.setSpacing(10);
        vBox.setAlignment(Pos.CENTER);
        vBox1.setAlignment(Pos.TOP_CENTER);
        Button login_button = new Button("Login");
        vBox.getChildren().addAll(hBox1, hBox2, login_button);


        BorderPane borderPane = new BorderPane();
        borderPane.setStyle("-fx-background-color: #8181d3;-fx-padding: 50px");


        borderPane.setTop(vBox1);
        borderPane.setCenter(vBox);


        borderPane.autosize();


        Scene scene = new Scene(borderPane, 400, 250);

        textFlow.prefWidthProperty().bind(scene.widthProperty());
        login.setScene(scene);
        //scene.getStylesheets().add(getClass().getResource(" style.css").toExternalForm());
        login.show();
        ActionEvent x = new ActionEvent();
        login_button.setOnAction(event -> Check_USER_ID.check_username(email_username, password,borderPane));
    }
}
