/**
 * クラス名：	OrderInputDisplayDBAccess
 * 概要　　：	注文情報入力画面表示DAO
 * 作成者名：
 * 作成日　：
 * 修正者名：
 * 修正日　：
 */

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Customer;

public class OrderInputDisplayDBAccess extends ControlDBAccess {

	public Customer searchCustomerById(int custId) throws Exception {
		String sql = "SELECT * FROM CUSTOMER WHERE CUSTID = ?";
		Connection con = this.createConnection();
		Customer customer = null;

		try {
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setInt(1, custId);
			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {				
                customer = new Customer(
                    rs.getInt("CUSTID"),
                    rs.getString("CUSTNAME"),
                    rs.getString("KANA"),
                    rs.getString("TEL"),
                    rs.getString("ADDRESS")
                );
			}
		} catch (SQLException e) {
			throw new Exception("顧客情報検索処理に失敗しました！管理者に連絡してください。");
		} finally {
            if (con != null)
				closeConnection(con);
        }

		return customer;
	}
}
