package action;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import model.OrderDetail;

public class DeliveryConfirmActionTest {

    @Test
    public void testExecute() throws Exception {

        DeliveryConfirmAction action =
            new DeliveryConfirmAction();

        ArrayList<OrderDetail> result =
            action.execute(1);

        assertNotNull(result);
        assertEquals(9, result.size());

        for (OrderDetail detail : result) {
            assertEquals(1,
                detail.getCustomer().getCustId());
            assertEquals(1, detail.getStatus());
        }
    }

    @Test
    public void testExecuteNoResult() throws Exception {

        DeliveryConfirmAction action =
            new DeliveryConfirmAction();

        ArrayList<OrderDetail> result =
            action.execute(5);

        assertNotNull(result);
        assertEquals(0, result.size());
    }
}