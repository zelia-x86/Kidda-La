package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class OrderDetailTest {

    // 引数ありコンストラクタとGetterのテスト
    @Test
    public void testOrderDetailConstructorAndGetter() {

        Customer customer = new Customer();
        Item item = new Item("D001", "コーラ", "NULL", 120);
        Tax tax = new Tax(1, 0.05, "2014-03-31");

        OrderDetail orderDetail = new OrderDetail(
            1, customer, item, "2014-03-27", 2, tax, 1
        );

        assertEquals(1L, orderDetail.getNo());
        assertEquals(customer, orderDetail.getCustomer());
        assertEquals(item, orderDetail.getItem());
        assertEquals("2014-03-27", orderDetail.getOrderDate());
        assertEquals(2, orderDetail.getQuantity());
        assertEquals(tax, orderDetail.getTax());
        assertEquals(1, orderDetail.getStatus());
    }

    // デフォルトコンストラクタのテスト
    @Test
    public void testDefaultConstructor() {

        OrderDetail orderDetail = new OrderDetail();

        assertEquals(0L, orderDetail.getNo());
        assertNull(orderDetail.getCustomer());
        assertNull(orderDetail.getItem());
        assertNull(orderDetail.getOrderDate());
        assertEquals(0, orderDetail.getQuantity());
        assertNull(orderDetail.getTax());
        assertEquals(0, orderDetail.getStatus());
    }

    // Setterのテスト
    @Test
    public void testSetter() {

        OrderDetail orderDetail = new OrderDetail();

        Customer customer = new Customer();
        Item item = new Item("D003", "お茶", "NULL", 120);
        Tax tax = new Tax(3, 0.10, null);

        orderDetail.setNo(12);
        orderDetail.setCustomer(customer);
        orderDetail.setItem(item);
        orderDetail.setOrderDate("2026-12-14");
        orderDetail.setQuantity(2);
        orderDetail.setTax(tax);
        orderDetail.setStatus(1);

        assertEquals(12L, orderDetail.getNo());
        assertEquals(customer, orderDetail.getCustomer());
        assertEquals(item, orderDetail.getItem());
        assertEquals("2026-12-14", orderDetail.getOrderDate());
        assertEquals(2, orderDetail.getQuantity());
        assertEquals(tax, orderDetail.getTax());
        assertEquals(1, orderDetail.getStatus());
    }
}