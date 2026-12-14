/**
 * クラス名：	ItemMenuDisplayAction
 * 概要　　：	商品情報表示アクション
 * 作成者名：
 * 作成日　：
 * 修正者名：
 * 修正日　：
 */

package action;

import dao.ItemMenuDisplayDBAccess;
import model.OrderControlUtility;

public class ItemMenuDisplayAction {

	public String[][] execute()  throws Exception {
		ItemMenuDisplayDBAccess daoAccess = new ItemMenuDisplayDBAccess();
		return OrderControlUtility.itemToArray(daoAccess.searchAllItem());
	}
}
