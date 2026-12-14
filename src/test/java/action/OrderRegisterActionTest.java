package action;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import model.Customer;
import model.Item;
import model.OrderDetail;

public class OrderRegisterActionTest {

    @Test
    public void testExecute() throws Exception {

        OrderRegisterAction action =
            new OrderRegisterAction();

        Customer customer =
            new Customer(1, null, null, null, null);

        Item item =
            new Item("D001", "コーラ", "NULL", 120);

        ArrayList<OrderDetail> list = new ArrayList<>();

        list.add(new OrderDetail(
            0, customer, item, "2026-12-14", 1, null, 1
        ));

        ArrayList<OrderDetail> result = action.execute(list);

        assertNotNull(result);
        assertTrue(result.size() > 0);

        assertNotNull(list.get(0).getTax());
        assertEquals(3, list.get(0).getTax().getTaxId());
        assertEquals(0.10, list.get(0).getTax().getRate(), 0.0001);
    }
}
