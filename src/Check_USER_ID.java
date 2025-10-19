import com.sun.glass.ui.Application;
import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.animation.ParallelTransition;

import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.util.Duration;

public class Check_USER_ID  {

public static void check_username(TextField email_username, PasswordField password, BorderPane ls) {
  String email=email_username.getText();
  String pass=password.getText();



  connect_to_db.login(email,pass,ls);


}


  /*public void start(Stage load) throws Exception {
    Text loading =new Text("Loading...");
    loading.setStyle("-fx-background-color: #8c7d7d; -fx-background-color: black; -fx-text-fill: white; -fx-font-size: 20px; -fx-padding: 45px");
    loading.setTranslateY(-50);

    PauseTransition pause = new PauseTransition(Duration.seconds(4));
    pause.setOnFinished(event -> ());
    pause.play();
    BorderPane borderPane = new BorderPane();
    borderPane.setCenter(loading);
    Scene scene = new Scene(borderPane,400,400);
    load.setScene(scene);
    load.show();
  }*/
}
