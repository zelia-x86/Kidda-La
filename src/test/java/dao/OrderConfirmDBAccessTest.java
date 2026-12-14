package dao;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import model.OrderDetail;

public class OrderConfirmDBAccessTest {

    @Test
    public void testSearchOrderByCustId() throws Exception {

        OrderConfirmDBAccess dao = new OrderConfirmDBAccess();

        ArrayList<OrderDetail> list =
            dao.searchOrderByCustId(1);

        assertNotNull(list);
        assertEquals(9, list.size());

        assertEquals(1L, list.get(0).getNo());
        assertEquals("2014-03-27",
            list.get(0).getOrderDate());
        assertEquals(2, list.get(0).getQuantity());
        assertEquals(1, list.get(0).getStatus());
    }

    @Test
    public void testSearchOrderByCustIdNoResult() throws Exception {

        OrderConfirmDBAccess dao = new OrderConfirmDBAccess();

        ArrayList<OrderDetail> list =
            dao.searchOrderByCustId(5);

        assertNotNull(list);
        assertEquals(0, list.size());
    }
}