package loginapp;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class AdminController implements Initializable {

    @FXML
    private TextField id;
    @FXML
    private TextField name;
    @FXML
    private TextField username;
    @FXML
    private TextField email;
    @FXML
    private TableView<StudentData> studenttable;
    @FXML
    private TableColumn<StudentData, String> idcolumn;
    @FXML
    private TableColumn<StudentData, String> namecolumn;
    @FXML
    private TableColumn<StudentData, String> emailcolumn;
    @FXML
    private TableColumn<StudentData, String> usernamecolumn;
    
    private dbConnection dc;
    private ObservableList<StudentData>data;
    
    private String sql = "SELECT * FROM Member";
    
    public void initialize(URL url, ResourceBundle rb) {
        this.dc = new dbConnection();
    }
    @FXML
    private void loadStudentData(ActionEvent event) throws Exception{
        try {
            Connection conn = dbConnection.getConnection();
            this.data = FXCollections.observableArrayList();
            ResultSet rs = conn.createStatement().executeQuery(sql);
            while (rs.next()){
                this.data.add(new StudentData(rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4)));
                
            }
        }catch(SQLException e){
            System.err.println("Error "+e);
        }
        
        this.idcolumn.setCellValueFactory(new PropertyValueFactory<StudentData, String>("id"));
        this.namecolumn.setCellValueFactory(new PropertyValueFactory<StudentData, String>("name"));
        this.usernamecolumn.setCellValueFactory(new PropertyValueFactory<StudentData, String>("username"));
        this.emailcolumn.setCellValueFactory(new PropertyValueFactory<StudentData, String>("email"));
        
        this.studenttable.setItems(null);
        this.studenttable.setItems(this.data);
    }
    @FXML
    private void addStudent(ActionEvent event) throws Exception{
        String sqlInsert = "INSERT INTO Member(id, name, username, email) VALUES (?,?,?,?)";
        
        try {
            Connection conn = dbConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sqlInsert);
            
            stmt.setString(1, this.id.getText());
            stmt.setString(2, this.name.getText());
            stmt.setString(3, this.username.getText());
            stmt.setString(4, this.email.getText());
            
            stmt.execute();
            conn.close();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    @FXML
    private void clearFields(ActionEvent event){
        this.id.setText("");
        this.name.setText("");
        this.username.setText("");
        this.email.setText("");
    }
}
