/**
 * クラス名：	TaxSearchDBAccess
 * 概要　　：	消費税検索DAO
 * 作成者名：
 * 作成日　：
 * 修正者名：
 * 修正日　：
 */

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Objects;

import model.Tax;

public class TaxSearchDBAccess extends ControlDBAccess {

	public Tax searchCurrentTax() throws Exception {
        String sql = "SELECT * FROM TAX WHERE ENDDATE IS NULL OR NOT (ENDDATE <= CURRENT_DATE);";
		System.err.println("sql: "+ sql);
        Connection con = this.createConnection();
		Tax tax = null;

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

			if (rs.next())
				tax = new Tax(
				rs.getInt("TAXID"),
				rs.getDouble("RATE"),
				Objects.toString(rs.getDate("ENDDATE"), null)
				);
        } finally {
            if (con != null)
                closeConnection(con);
        }
		return tax;
	}
}
