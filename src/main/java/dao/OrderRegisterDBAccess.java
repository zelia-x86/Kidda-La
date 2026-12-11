/**
 * クラス名：	OrderRegisterDBAccess
 * 概要　　：	注文情報登録DAO
 * 作成者名：
 * 作成日　：
 * 修正者名：
 * 修正日　：
 */

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.Customer;
import model.Item;
import model.OrderDetail;
import model.Tax;

public class OrderRegisterDBAccess extends ControlDBAccess {

	public void registerOrder(ArrayList<OrderDetail> orderDetailList) throws Exception {

		ArrayList<OrderDetail> registerOrderList = new ArrayList<>();
		
		String sql = "SELECT * FROM ORDERDETAIL WHERE NO = ?";

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {

            // データベース接続
            con = createConnection();

            // SQL文を準備
            pstmt = con.prepareStatement(sql);
            
            pstmt.setLong(1, no);

            // SQL文を実行
            rs = pstmt.executeQuery();
           
            // 検索結果を取得
            while (rs.next()) {
            	
            		//CUSTIDを取得
                Customer customer = new Customer();
                customer.setCustId(rs.getInt("CUSTID"));
                //ITEMIDを取得
                Item item = new Item();
                item.setItemId(rs.getString("ITEMID"));
                //TAXIDを取得
                Tax tax = new Tax();
                tax.setTaxId(rs.getInt("TAXID"));

                OrderDetail registerorderList = new OrderDetail(
                		rs.getLong("NO"),
                	    customer,
                	    item,
                	    rs.getString("ORDERDATE"),
                	    rs.getInt("QUANTITY"),
                	    tax,
                	    rs.getInt("STATUS")

                );

                orderDetailList.add(registerorderList);
            }

        } finally {

            // リソースを解放
            if (rs != null) {
                rs.close();
            }

            if (pstmt != null) {
                pstmt.close();
            }

            if (con != null) {
                closeConnection(con);
            }
        }

        return registerOrderList;
   
	}
}
