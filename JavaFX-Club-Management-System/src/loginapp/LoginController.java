package loginapp;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class LoginController implements Initializable {
    
    public LoginModel loginModel1;
    public LoginModel1 loginModel2;
    public LoginController() throws Exception{
        loginModel1 = new LoginModel();
        loginModel2 = new LoginModel1();
    }
    @FXML
    private Label alart;
    @FXML
    private TextField username;
    @FXML
    private PasswordField password;
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        if(loginModel1.isDatabaseConnected()){
            alart.setText("Database Connected");
        }else {
            alart.setText("Database not Connected");
        }
    }
    
    @FXML
    public void adminLogin(ActionEvent event) throws Exception {
        try {
            if(loginModel1.isLogin(username.getText(), password.getText())){
                ((Node)event.getSource()).getScene().getWindow().hide();
                Stage stage = new Stage();
                FXMLLoader loader = new FXMLLoader();
                Pane root = loader.load(getClass().getResource("Admin.fxml").openStream());
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
                username.setText("");
                password.setText("");
                
                if(loginModel1.isDatabaseConnected()){
                    alart.setText("Database Connected");
                }else {
                    alart.setText("Database not Connected");
                }
            }
            else {
                alart.setText("Username & Password is not correct.");
                username.setText("");
                password.setText("");
            }
        }catch (SQLException e) {
            alart.setText("Username & Password is not correct.");
            e.printStackTrace();
        }
    }
    @FXML
    public void memberLogin(ActionEvent event) throws Exception{
        try {
            if(loginModel2.isLogin(username.getText(), password.getText())){
                ((Node)event.getSource()).getScene().getWindow().hide();
                Stage stage = new Stage();
                FXMLLoader loader = new FXMLLoader();
                Pane root = loader.load(getClass().getResource("Admin.fxml").openStream());
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
                username.setText("");
                password.setText("");
                
                if(loginModel2.isDatabaseConnected()){
                    alart.setText("Database Connected");
                }else {
                    alart.setText("Database not Connected");
                }
            }
            else {
                alart.setText("Username & Password is not correct.");
                username.setText("");
                password.setText("");
            }
        }catch (SQLException e) {
            alart.setText("Username & Password is not correct.");
            e.printStackTrace();
        }
    }
}
