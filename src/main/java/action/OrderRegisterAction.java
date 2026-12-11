/**
 * クラス名：	OrderRegisterAction
 * 概要　　：	注文情報登録アクション
 * 作成者名：	大倉
 * 作成日　：	20XX/06/20
 * 修正者名：
 * 修正日　：
 */
package action;
import java.util.ArrayList;

import dao.OrderConfirmDBAccess;
import dao.OrderRegisterDBAccess;
import dao.TaxSearchDBAccess;
import model.OrderDetail;
import model.Tax;
public class OrderRegisterAction {
    public ArrayList<OrderDetail> execute(ArrayList<OrderDetail> orderDetailList) throws Exception {
        OrderRegisterDBAccess daoRegister = new OrderRegisterDBAccess();
        OrderConfirmDBAccess daoConfirm = new OrderConfirmDBAccess();
        TaxSearchDBAccess daoTax = new TaxSearchDBAccess();
        Tax tax = daoTax.searchCurrentTax();
        int custId = orderDetailList.get(0).getCustomer().getCustId();
        for (OrderDetail orderDetail: orderDetailList) {
            orderDetail.setTax(tax);
        }
        daoRegister.registerOrder(orderDetailList);
        return daoConfirm.searchOrderByCustId(custId);
    }
}
