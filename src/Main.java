import javafx.application.Application;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main extends login_page{
    public static void main(String[] args) {
        connect_to_db conn = new connect_to_db();
        //conn.login();
        Application.launch(args);


    }}