package com.javapgm;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

class crudoperationsusingstatement {
	public static void main(String[] args) throws SQLException{
		//Step 1: load and register the driver(mysql)
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Step 2: establish connection between java and mysql
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcclass","root","9704");
			System.out.println("connected successfully");
			Statement stmt = con.createStatement();
			//String sql = "alter table emplo add age int";
			//String sql = "alter table emplo(id int,dob date)";
			//String sql = "alter table Emplo drop age";
			//String sql = "alter table Emplo rename column id to sid;
			//String sql = "alter table Emplo modify id varchar(10)";
			//String sql = "Insert into Emplo values('10','2003-04-21',21),('11','2004-10-21',22)";
			//String sql = "update Emplo set id = '1000'";
			String sql = "update Emplo set id = '1' where id = '1000'";
			
			
			
			int res =stmt.executeUpdate(sql);//ddl and dml comands
			System.out.println("Excuted");
			
			
			
		}
		catch(ClassNotFoundException e){
			
			e.printStackTrace();
			
		}
		
	}

}
