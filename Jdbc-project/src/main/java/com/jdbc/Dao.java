package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Dao {
    private static Connection con;
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/mvc?user=root&password=8948");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public int insertData(Info info) throws SQLException {
		PreparedStatement ps=con.prepareStatement("insert into info2 values(?,?,?)");
		ps.setLong(1, info.getId());
		ps.setString(2,info.getName());
		ps.setLong(3,info.getContact());
		
		return ps.executeUpdate();
	}
	public ResultSet featch() throws SQLException {
		// TODO Auto-generated method stub
		PreparedStatement ps=con.prepareStatement("select * from info2");
		
		return ps.executeQuery();
	}
	public ResultSet featchById(long i) throws SQLException {
		// TODO Auto-generated method stub
		PreparedStatement ps=con.prepareStatement("select * from info2 where id=?");
		ps.setLong(1, i);
		return ps.executeQuery();
	}
	public int updateById(Info info1) throws SQLException {
		// TODO Auto-generated method stub
		PreparedStatement ps=con.prepareStatement("update info2 set name=?,contact=? where id=?");
		ps.setLong(1, info1.getId());
		return ps.executeUpdate();
	}
	public int delete(long dId) throws SQLException {
		// TODO Auto-generated method stub
		PreparedStatement ps=con.prepareStatement("delete from info2 where id=?");
		ps.setLong(1, dId);
		return ps.executeUpdate();
	}
	
}
