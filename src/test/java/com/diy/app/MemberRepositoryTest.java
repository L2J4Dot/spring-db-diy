package com.diy.app;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.sql.*;

import static com.diy.common.ConnectionConst.*;
import static org.junit.jupiter.api.Assertions.*;

public class MemberRepositoryTest {

    private final MemberRepository memberRepository = new MemberRepository();
    private Connection connection = null;

    @BeforeEach
    public void setUp() throws SQLException {
        connection = DriverManager.getConnection(JDBC_URL, JDBC_USER_NAME, JDBC_PASSWORD);
    }

    @AfterEach
    public void tearDown() throws SQLException {
        connection.close();
    }

    @Test
    @DisplayName("Member 저장 테스트")
    public void save() throws SQLException {
        //given
        Member member = new Member("MemberA", 10000);
        //when
        memberRepository.save(connection, member);
        //then
        Member findMember = memberRepository.findById(connection, member.getMemberId());
        assertNotNull(findMember);
        assertEquals(member.getMemberId(), findMember.getMemberId());
        assertEquals(member.getMoney(), findMember.getMoney());
    }

    @Test
    @DisplayName("Member 조회 테스트")
    public void findById() throws SQLException {
        //given
        Member member = new Member("MemberA", 10000);
        memberRepository.save(connection, member);
        //when
        Member findMember = memberRepository.findById(connection, member.getMemberId());
        //then
        assertNotNull(findMember);
        assertEquals(member.getMemberId(), findMember.getMemberId());
        assertEquals(member.getMoney(), findMember.getMoney());
    }

    @Test
    @DisplayName("Member 미조회 테스트")
    public void findById_notFound() throws SQLException {
        //given
        Member member = new Member("MemberA", 10000);
        memberRepository.save(connection, member);
        //when
        Member findMember = memberRepository.findById(connection, "MemberB");
        //then
        assertNull(findMember);
    }

    @Test
    @DisplayName("Member 업데이트 테스트")
    public void update() throws SQLException {
        //given
        Member member = new Member("MemberA", 10000);
        memberRepository.save(connection, member);
        //when
        memberRepository.update(connection, member.getMemberId(), 20000);
        //then
        Member findMember = memberRepository.findById(connection, member.getMemberId());
        assertNotNull(findMember);
        assertEquals(20000, findMember.getMoney());
    }

    @Test
    @DisplayName("Member 삭제 테스트")
    public void delete() throws SQLException {
        //given
        Member member = new Member("MemberA", 10000);
        memberRepository.save(connection, member);
        //when
        memberRepository.delete(connection, member.getMemberId());
        //then
        assertNull(memberRepository.findById(connection, member.getMemberId()));
    }
}
