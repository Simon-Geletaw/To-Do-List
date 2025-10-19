import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Text;

import java.sql.*;

public class connect_to_db {
    public static void login(String username, String password, BorderPane ls){
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "us_pd";
        String pass = "12131945";
        String query = "select id_user from us_email_pd where username = ? and password_hash = ?";
        String query_email="select * from us_email_pd where id_user = ?";
        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(url, user, pass);
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int id=rs.getInt("id_user");
                PreparedStatement stmt1 = conn.prepareStatement(query_email);
                stmt1.setInt(1, id);
                ResultSet rs1 = stmt1.executeQuery();
                if(rs1.next()){
                String email=rs1.getString("email");
                Text text1=new Text();
                text1.setText("Welcome "+email);
                ls.getChildren().clear();
                text1.setStyle("-fx-font-size:50px");
                ls.setCenter(text1);}
                else{
                    Text text1=new Text("User Name or Password not Correct");
                    text1.setStyle("-fx-font-size:15px");
                    text1.s
                    ls.setBottom(text1);
                }





            }
            else {
                Text text1=new Text("User Name or Password not Correct");
                text1.setStyle("-fx-font-size:15px");
                ls.setBottom(text1);
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

}