package com.diy.framework.jdbc;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.sql.*;

import static com.diy.common.ConnectionConst.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConnectionPracticeTest {
    @Test
    @DisplayName("커넥션을 얻고 회원 저장하고 조회하고 자원을 정리한다")
    void insertAndFind() throws SQLException {
        Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER_NAME, JDBC_PASSWORD);
        String insertSql = "INSERT INTO member(member_id,money) VALUES (?,?)";
        String selectSql = "SELECT * FROM member WHERE member_id = ?";
        PreparedStatement insertStatement = null;
        PreparedStatement queryStatement = null;
        ResultSet resultSet = null;
        String memberId = "memberA";
        int money = 10000;

        try {
            insertStatement = connection.prepareStatement(insertSql);
            insertStatement.setString(1, memberId);
            insertStatement.setInt(2, money);
            insertStatement.executeUpdate();

            queryStatement = connection.prepareStatement(selectSql);
            queryStatement.setString(1, memberId);
            resultSet = queryStatement.executeQuery();

            assertTrue(resultSet.next());
            assertEquals(memberId, resultSet.getString("member_id"));
            assertEquals(money, resultSet.getInt("money"));
            System.out.println("Money : " + resultSet.getInt("money"));
        } finally {
            if (resultSet != null) resultSet.close();
            if (queryStatement != null) queryStatement.close();
            if (insertStatement != null) insertStatement.close();
            connection.close();
        }
    }
}
