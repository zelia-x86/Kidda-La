package action;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.junit.jupiter.api.Test;

public class DeliveryCompleteActionTest {

    private static final String URL =
        "jdbc:mysql://localhost:65534/KIDDA_LA";

    private static final String USER = "user1";
    private static final String PASSWORD = "pass1";

    @Test
    public void testExecute() throws Exception {

        DeliveryCompleteAction action =
            new DeliveryCompleteAction();

        // テスト用データを登録
        insertTestOrder();

        try {
            // executeを実行
            int result = action.execute(1);

            // 更新件数を確認
            assertEquals(1, result);

            // STATUSを確認
            assertEquals(0, getStatus());

        } finally {
            deleteTestOrder();
        }
    }

    private Connection createConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private void insertTestOrder() throws Exception {

        try (Connection con = createConnection();
             PreparedStatement stmt = con.prepareStatement(
                "INSERT INTO ORDERDETAIL "
                + "(CUSTID, ITEMID, ORDERDATE, QUANTITY, TAXID, STATUS) "
                + "VALUES (1, 'D001', '2026-12-28', 3, 3, 1)"
             )) {

            stmt.executeUpdate();
        }
    }

    private int getStatus() throws Exception {

        try (Connection con = createConnection();
             PreparedStatement stmt = con.prepareStatement(
                "SELECT STATUS FROM ORDERDETAIL "
                + "WHERE CUSTID = 1 "
                + "AND ITEMID = 'D001' "
                + "AND ORDERDATE = '2026-12-28' "
                + "AND QUANTITY = 3 "
                + "AND TAXID = 3"
             );
             ResultSet rs = stmt.executeQuery()) {

            assertTrue(rs.next());

            return rs.getInt("STATUS");
        }
    }

    private void deleteTestOrder() throws Exception {

        try (Connection con = createConnection();
             PreparedStatement stmt = con.prepareStatement(
                "DELETE FROM ORDERDETAIL "
                + "WHERE CUSTID = 1 "
                + "AND ITEMID = 'D001' "
                + "AND ORDERDATE = '2026-12-28' "
                + "AND QUANTITY = 3 "
                + "AND TAXID = 3"
             )) {

            stmt.executeUpdate();
        }
    }
}