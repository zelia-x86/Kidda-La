package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ControlDBAccess {
	
	protected Connection createConnection() throws Exception {
		Connection con = null;
	       try {
	    	   Class.forName("com.mysql.jdbc.Driver");
	    	   String url = "jdbc:mysql://localhost:65534/KIDDA_LA";
	    	    String user = "user1";
	    	    String password = "pass1";

	    	    con = DriverManager.getConnection(
	    	        url, user, password
	    	    );
	       }catch(SQLException e) {
	           throw new Exception("【エラー】\nDB接続処理に失敗しました！\n管理者に連絡してください。");
	       } catch (ClassNotFoundException e) {
	           throw new Exception("【エラー】\nDB接続処理に失敗しました！\n管理者に連絡してください。");
	       }
	       return con;
	}

	protected void closeConnection(Connection con)  throws Exception {
		try {
			con.close();
		}catch (SQLException e) {
            throw new Exception("【エラー】\nデータベース処理失敗しました！");
        }
	}
}
