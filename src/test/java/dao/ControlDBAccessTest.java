package dao;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;

import org.junit.jupiter.api.Test;

public class ControlDBAccessTest {

    // データベース接続のテスト
    @Test
    public void testCreateConnection() throws Exception {

        ControlDBAccess dao = new ControlDBAccess();

        Connection con = dao.createConnection();

        try {
            assertNotNull(con);
            assertFalse(con.isClosed());
        } finally {
            if (con != null && !con.isClosed()) {
                dao.closeConnection(con);
            }
        }
    }

    // データベース切断のテスト
    @Test
    public void testCloseConnection() throws Exception {

        ControlDBAccess dao = new ControlDBAccess();

        Connection con = dao.createConnection();

        assertNotNull(con);

        dao.closeConnection(con);

        assertTrue(con.isClosed());
    }
}
