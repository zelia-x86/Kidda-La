package dao;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.junit.jupiter.api.Test;

import model.Customer;

public class CustomerModifyDBAccessTest {

    @Test
    public void testModifyCustomer() throws Exception {

        CustomerModifyDBAccess dao =
            new CustomerModifyDBAccess();

        ControlDBAccess db = new ControlDBAccess();

        // 変更前の顧客情報を取得
        Customer original = getCustomer(db, 1);

        // テスト用の顧客情報
        Customer customer = new Customer(
            1,
            "テスト顧客",
            "テストコキャク",
            "09012345678",
            "東京都テスト区"
        );

        try {
            // 顧客情報を変更
            int result = dao.modifyCustomer(customer);

            // 更新件数を確認
            assertEquals(1, result);

            // 更新後の情報を取得
            Customer actual = getCustomer(db, 1);

            assertEquals("テスト顧客", actual.getCustName());
            assertEquals("テストコキャク", actual.getKana());
            assertEquals("09012345678", actual.getTel());
            assertEquals("東京都テスト区", actual.getAddress());

        } finally {
            // 元の顧客情報に戻す
            dao.modifyCustomer(original);
        }
    }

    // 顧客情報を取得
    private Customer getCustomer(
            ControlDBAccess db, int custId) throws Exception {

        Connection con = db.createConnection();

        try {
            PreparedStatement stmt = con.prepareStatement(
                "SELECT * FROM CUSTOMER WHERE CUSTID = ?"
            );

            stmt.setInt(1, custId);

            ResultSet rs = stmt.executeQuery();

            assertTrue(rs.next());

            return new Customer(
                rs.getInt("CUSTID"),
                rs.getString("CUSTNAME"),
                rs.getString("KANA"),
                rs.getString("TEL"),
                rs.getString("ADDRESS")
            );

        } finally {
            db.closeConnection(con);
        }
    }
}