package action;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import model.OrderDetail;

public class DeliveryConfirmActionTest {

    private static final String URL =
        "jdbc:mysql://localhost:65534/KIDDA_LA";

    private static final String USER = "user1";
    private static final String PASSWORD = "pass1";

    // 検索結果がある場合
    @Test
    public void testExecute() throws Exception {

        DeliveryConfirmAction action =
            new DeliveryConfirmAction();

        int custId = 5;

        // テスト用データが存在しないことを確認
        assertEquals(0, countTestOrder());

        // CUSTID=5に未配送注文がないことを確認
        assertEquals(0, countActiveOrder(custId));

        try {
            // テスト用注文を登録
            insertTestOrder();

            // 配送確認処理
            ArrayList<OrderDetail> result =
                action.execute(custId);

            // 検索結果を確認
            assertNotNull(result);
            assertEquals(1, result.size());

            for (OrderDetail detail : result) {
                assertEquals(5,
                    detail.getCustomer().getCustId());

                assertEquals(1, detail.getStatus());
            }

        } finally {
            // テスト用データを削除
            deleteTestOrder();
        }
    }

    // 検索結果がない場合
    @Test
    public void testExecuteNoResult() throws Exception {

        DeliveryConfirmAction action =
            new DeliveryConfirmAction();

        // CUSTID=4には注文データがないことを確認
        ArrayList<OrderDetail> result =
            action.execute(4);

        assertNotNull(result);
        assertEquals(0, result.size());
    }

    // DB接続
    private Connection createConnection() throws Exception {

        return DriverManager.getConnection(
            URL, USER, PASSWORD
        );
    }

    // テスト用注文を登録
    private void insertTestOrder() throws Exception {

        try (Connection con = createConnection();
             PreparedStatement stmt = con.prepareStatement(
                "INSERT INTO ORDERDETAIL "
                + "(CUSTID, ITEMID, ORDERDATE, QUANTITY, TAXID, STATUS) "
                + "VALUES (5, 'D001', '2026-12-30', 3, 3, 1)"
             )) {

            stmt.executeUpdate();
        }
    }

    // テスト用注文の件数を確認
    private int countTestOrder() throws Exception {

        try (Connection con = createConnection();
             PreparedStatement stmt = con.prepareStatement(
                "SELECT COUNT(*) FROM ORDERDETAIL "
                + "WHERE CUSTID = 5 "
                + "AND ITEMID = 'D001' "
                + "AND ORDERDATE = '2026-12-30' "
                + "AND QUANTITY = 3 "
                + "AND TAXID = 3"
             );
             ResultSet rs = stmt.executeQuery()) {

            rs.next();
            return rs.getInt(1);
        }
    }

    // 顧客の未配送注文数を取得
    private int countActiveOrder(int custId) throws Exception {

        try (Connection con = createConnection();
             PreparedStatement stmt = con.prepareStatement(
                "SELECT COUNT(*) FROM ORDERDETAIL "
                + "WHERE CUSTID = ? AND STATUS = 1"
             )) {

            stmt.setInt(1, custId);

            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    // テスト用注文を削除
    private void deleteTestOrder() throws Exception {

        try (Connection con = createConnection();
             PreparedStatement stmt = con.prepareStatement(
                "DELETE FROM ORDERDETAIL "
                + "WHERE CUSTID = 5 "
                + "AND ITEMID = 'D001' "
                + "AND ORDERDATE = '2026-12-30' "
                + "AND QUANTITY = 3 "
                + "AND TAXID = 3"
             )) {

            stmt.executeUpdate();
        }
    }
}