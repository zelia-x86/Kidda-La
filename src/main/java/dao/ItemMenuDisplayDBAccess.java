/**
 * クラス名：	ItemMenuDisplayDBAccess
 * 概要　　：	商品情報表示DAO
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

import model.Item;

public class ItemMenuDisplayDBAccess extends ControlDBAccess {
	
	public ArrayList<Item> searchAllItem() throws Exception {

        ArrayList<Item> itemList = new ArrayList<Item>();

        String sql = "SELECT * FROM ITEM ";

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {

            // データベース接続
            con = createConnection();

            // SQL文を準備
            pstmt = con.prepareStatement(sql);

            // SQL文を実行
            rs = pstmt.executeQuery();

            // 検索結果を取得
            while (rs.next()) {

                Item item = new Item(
                    rs.getString("item_id"),
                    rs.getString("item_name"),
                    rs.getString("size"),
                    rs.getInt("price")
                );

                itemList.add(item);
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

        return itemList;
    }
}



