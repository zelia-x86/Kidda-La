package dao;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import model.OrderDetail;

public class DeliveryConfirmDBAccessTest {

    @Test
    public void testSearchDeliveryByCustId() throws Exception {

        DeliveryConfirmDBAccess dao =
            new DeliveryConfirmDBAccess();

        ArrayList<OrderDetail> list =
            dao.searchDeliveryByCustId(1);

        assertNotNull(list);
        assertEquals(9, list.size());

        for (OrderDetail detail : list) {
            assertEquals(1, detail.getStatus());
            assertEquals(1,
                detail.getCustomer().getCustId());
        }
    }

    @Test
    public void testSearchDeliveryByCustIdNoResult()
            throws Exception {

        DeliveryConfirmDBAccess dao =
            new DeliveryConfirmDBAccess();

        ArrayList<OrderDetail> list =
            dao.searchDeliveryByCustId(5);

        assertNotNull(list);
        assertEquals(0, list.size());
    }
}
