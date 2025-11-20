package loginapp;

import java.sql.*;

public class LoginModel1 {
    Connection conection;
    public LoginModel1() throws Exception {
        conection = dbConnection.getConnection();
        if(conection == null)System.exit(1);
    }
    public boolean isDatabaseConnected(){
        try {
           return !conection.isClosed();
        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }
    }
    public boolean isLogin(String user, String pass)throws Exception{
        
        PreparedStatement pr = null;
        ResultSet rs = null;
        
        String query = "select * from Member where username = ? and password = ?";
        
        try {
            pr = conection.prepareStatement(query);
            pr.setString(1,user);
            pr.setString(2,pass);
            
            rs = pr.executeQuery();
            
            if(rs.next()){
                return true;
            }
            else {
                return false;
            }
        }catch(Exception e){
            return false ;
        }
        finally {
            pr.close();
            rs.close();
        }
    }
}
