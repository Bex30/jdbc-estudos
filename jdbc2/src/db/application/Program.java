package db.application;

import db.DB;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Program {
    static void main(String[] args) {

        Connection conn = null;
        Statement st = null;
        ResultSet rs = null;
        try{
            conn = DB.getConnection();

            st = conn.createStatement();

            rs = st.executeQuery("select * from department");

            while(rs.next()){
                System.out.println("Id: " + rs.getInt("Id") + ", Name: " + rs.getString("Name"));



            }
        }
        catch (SQLException e){
            e.getErrorCode();
        }
        finally{
            DB.closeStatment(st);
            DB.closeResultSet(rs);
            DB.closeConnection();
        }

    }
}
