package action;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.junit.jupiter.api.Test;

import model.Customer;

public class CustomerModifyActionTest {

    private static final String URL =
        "jdbc:mysql://localhost:65534/KIDDA_LA";

    private static final String USER = "user1";
    private static final String PASSWORD = "pass1";

    @Test
    public void testExecute() throws Exception {

        CustomerModifyAction action =
            new CustomerModifyAction();

        // 変更前の情報を取得
        Customer original = getCustomer(1);

        Customer customer = new Customer(
            1,
            "テスト顧客",
            "テストコキャク",
            "09012345678",
            "東京都テスト区"
        );

        try {
            // executeを実行
            int result = action.execute(customer);

            // 更新件数を確認
            assertEquals(1, result);

            // 更新後の情報を確認
            Customer actual = getCustomer(1);

            assertEquals("テスト顧客", actual.getCustName());
            assertEquals("テストコキャク", actual.getKana());
            assertEquals("09012345678", actual.getTel());
            assertEquals("東京都テスト区", actual.getAddress());

        } finally {
            // 元の情報に戻す
            action.execute(original);
        }
    }

    private Connection createConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private Customer getCustomer(int custId) throws Exception {

        try (Connection con = createConnection();
             PreparedStatement stmt = con.prepareStatement(
                "SELECT * FROM CUSTOMER WHERE CUSTID = ?"
             )) {

            stmt.setInt(1, custId);

            try (ResultSet rs = stmt.executeQuery()) {

                assertTrue(rs.next());

                return new Customer(
                    rs.getInt("CUSTID"),
                    rs.getString("CUSTNAME"),
                    rs.getString("KANA"),
                    rs.getString("TEL"),
                    rs.getString("ADDRESS")
                );
            }
        }
    }
}