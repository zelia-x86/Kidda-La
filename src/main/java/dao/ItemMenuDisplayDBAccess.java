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
        String sql = "SELECT * FROM ITEM;";
        ArrayList<Item> itemList = new ArrayList<>();

        Connection con = this.createConnection();

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Item item = new Item(
                    rs.getString("ITEMID"),
                    rs.getString("ITEMNAME"),
                    rs.getString("SIZE"),
                    rs.getInt("PRICE")
                );

                itemList.add(item);
            }
        } finally {
            if (con != null)
                closeConnection(con);
        }

        return itemList;
    }
}



