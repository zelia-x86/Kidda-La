/**
 * クラス名：	CustomerModifyDBAccess
 * 概要　　：	顧客情報変更DAO
 * 作成者名：
 * 作成日　：
 * 修正者名：
 * 修正日　：
 */

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import model.Customer;

public class CustomerModifyDBAccess extends ControlDBAccess {

	public int modifyCustomer(Customer customer) throws Exception {
        String sql = """
            UPDATE CUSTOMER
				SET CUSTNAME = ?,
					KANA = ?,
					TEL = ?,
					ADDRESS = ?
				WHERE CUSTID = ?
        """;
        System.err.println("sql: " + sql);
        Connection con = this.createConnection();
		
		int ret = 0;

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, customer.getCustName());
			stmt.setString(2, customer.getKana());
			stmt.setString(3, customer.getTel());
			stmt.setString(4, customer.getAddress());
			stmt.setInt(5, customer.getCustId());

			ret = stmt.executeUpdate();
        } finally {
            if (con != null)
                closeConnection(con);
        }
        return ret;
	}
}
