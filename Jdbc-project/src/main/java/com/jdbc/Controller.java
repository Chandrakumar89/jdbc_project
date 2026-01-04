package com.jdbc;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class Controller {
	private static Dao dao=new Dao();
	public static void main(String[] args) throws SQLException {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter 1 to add the data");
		System.out.println("Enter 2 to fetch the data");
		System.out.println("Enter 3 to fetch the data by id");
		System.out.println("Enter 4 to update data");
		System.out.println("Enter 5 to delete the data");
		
		int choice=sc.nextInt();
		
		switch(choice) {
		case 1:
			//add the data
			System.out.println("Enter the id");
			long id=sc.nextLong();
			System.out.println("Enter the name");
			sc.nextLine();
			String name=sc.nextLine();
			System.out.println("Enter the contact");
			long contact=sc.nextLong();
			
			Info info=new Info();
			info.setId(id);
			info.setName(name);
			info.setContact(contact);
			
			int i=dao.insertData(info);
			
			if(i>0) {
				System.out.println("sucess");
			}
			else {
				System.out.println("somthing wrong");
			}
			break;
		case 2:
			//fetch the data
		try{
			ResultSet rs=dao.featch();
			if(rs!=null) {
				while(rs.next()) {
					System.out.println("---------------------------------------");
					System.out.println("Id :"+rs.getLong("id"));
					System.out.println("Id :"+rs.getString("name"));
					System.out.println("Id :"+rs.getLong("contact"));
				}
			}
			else {
				System.out.println("invalide value");
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
			break;
		case 3:
			//fetch by id
			System.out.println("Enter the id");
			long i1=sc.nextLong();
			ResultSet rs=dao.featchById(i1);
			if(rs.next()){
				System.out.println("---------------------------------------");
				System.out.println("Id :"+rs.getLong("id"));
				System.out.println("Id :"+rs.getString("name"));
				System.out.println("Id :"+rs.getLong("contact"));
			}
			else {
				System.out.println("Somthing wrong");
			}
			break;
		case 4:
			//update the data
			System.out.println("Enter the your id");
			long uid=sc.nextLong();
			System.out.println("Enter the name");
			sc.nextLine();
			String uname=sc.nextLine();
			System.out.println("Enter the contact");
			long ucontact=sc.nextLong();
			
			Info info1=new Info();
			info1.setId(uid);
			info1.setName(uname);
			info1.setContact(ucontact);
			
			int j=dao.updateById(info1);
			if(j>0) {
				System.out.println("sucess");
			}
			else {
				System.out.println("somthing wrong");
			}
			break;
		case 5:
			//delete the data
			System.out.println("Enter the delete id");
			long dId=sc.nextLong();
			int d=dao.delete(dId);
			break;
		}
	}

}
