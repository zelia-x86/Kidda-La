/**
 * クラス名：	DeliveryCompleteDBAccess
 * 概要　　：	配達完了DAO
 * 作成者名：
 * 作成日　：
 * 修正者名：
 * 修正日　：
 */

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeliveryCompleteDBAccess extends ControlDBAccess {

	public int completeDeliveryByCustId(int custId) throws Exception {
        String sql = "UPDATE ORDERDETAIL SET STATUS = 0 WHERE CUSTID = ? AND STATUS = 1";
        System.err.println("sql: " + sql);
        Connection con = this.createConnection();
		
		int ret = 0;

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, custId);
            ret = stmt.executeUpdate();
        } finally {
            if (con != null)
                closeConnection(con);
        }
		System.err.println("ret: " + ret);
        return ret;
	}
}
