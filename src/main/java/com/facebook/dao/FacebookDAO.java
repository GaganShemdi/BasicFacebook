package com.facebook.dao;

import java.sql.*;


import java.util.ArrayList;
import java.util.List;

import com.facebook.entity.FacebookUser;
import com.facebook.utility.MySQLDatabaseConnection;


public class FacebookDAO  implements FacebookDAOInterface{

	public int createprofileDAO(FacebookUser fu){
		int i=0;
		try {
			Class.forName("com.mysql.jdbc.Driver");
		Connection	con = DriverManager.getConnection("jdbc:mysql://localhost:3306/facebookdatabase","root","Gagan@2004");
		
		PreparedStatement ps = con.prepareStatement("INSERT INTO facebookuser VALUES (?,?,?,?)");
		
		ps.setString(1, fu.getName());
		ps.setString(2, fu.getPassword());
		ps.setString(3, fu.getEmail());
		ps.setString(4, fu.getAddress());
		
		i = ps.executeUpdate();
		
		} 
		catch(Exception e) {
			e.printStackTrace();
		}
		return i;
	}

	public FacebookUser viewProfileDAO(FacebookUser fu) {
		
		FacebookUser fu1=null;
		
		try {
			
			Connection con = MySQLDatabaseConnection.getConnection();
			
			PreparedStatement ps = con.prepareStatement("SELECT * FROM facebookuser WHERE email=?");
			
			
			ps.setString(1, fu.getEmail());
			ResultSet res = ps.executeQuery();
			
			if(res.next()) {
				String name = res.getString(1);
				String password = res.getString(2);
				String email = res.getString(3);
				String address = res.getString(4);
				
				fu1=new FacebookUser();
				fu1.setName(name);
				fu1.setEmail(email);
				fu1.setPassword(password);
				fu1.setAddress(address);
			}
			
			} 
			catch(Exception e) {
				e.printStackTrace();
			}
		
		
		return fu1;
	}

	public boolean editProfileDAO(FacebookUser fu) {
		boolean b = false;
		
		try {
			Connection con = MySQLDatabaseConnection.getConnection();
			boolean ans = false;
			
			PreparedStatement ps = con.prepareStatement("UPDATE facebookuser SET name=?,password=?,address=? where email=?");
			ps.setString(1, fu.getName());
			ps.setString(2, fu.getPassword());
			ps.setString(3, fu.getAddress());
			ps.setString(4, fu.getEmail());
			
			int i = ps.executeUpdate();
			if(i>0) {
				b=true;
				
			}
			
		}catch(Exception e) {	
			e.printStackTrace();
		}
		return b;
	}
	
	public boolean editProfileAddressDAO(FacebookUser fu) {
		boolean b = false;
		
		try {
			Connection con = MySQLDatabaseConnection.getConnection();
			boolean ans = false;
			
			PreparedStatement ps = con.prepareStatement("UPDATE facebookuser SET address=? where email=?");
		
			ps.setString(1, fu.getAddress());
			ps.setString(2, fu.getEmail());
			
			int i = ps.executeUpdate();
			if(i>0) {
				b=true;
				
			}
			
		}catch(Exception e) {	
			e.printStackTrace();
		}
		return b;
	}
	
	public boolean editProfilePasswordDAO(FacebookUser fu) {
		boolean b = false;
		
		try {
			Connection con = MySQLDatabaseConnection.getConnection();
			boolean ans = false;
			
			PreparedStatement ps = con.prepareStatement("UPDATE facebookuser SET password=? where email=?");
			ps.setString(1, fu.getPassword());

			ps.setString(2, fu.getEmail());
			
			int i = ps.executeUpdate();
			if(i>0) {
				b=true;
				
			}
			
		}catch(Exception e) {	
			e.printStackTrace();
		}
		return b;
	}

	public boolean deleteProfileDAO(FacebookUser fu) {
		// TODO Auto-generated method stub
		boolean ans = false;
		
		try {
			Connection con = MySQLDatabaseConnection.getConnection();
			
			PreparedStatement ps = con.prepareStatement("DELETE FROM facebookuser WHERE email=?");
			ps.setString(1, fu.getEmail());
			
			int i=ps.executeUpdate();
			
			if(i>0) {
				ans = true;
			}
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return ans;
	}

	public List<FacebookUser> viewAllProfileDAO() {
		try {
			Connection con = MySQLDatabaseConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM facebookuser");
			ResultSet rs = ps.executeQuery();
			
			List<FacebookUser> ff = new ArrayList<FacebookUser>();
			
			while(rs.next()!=false) {
				String name = rs.getString(1);
				String password = rs.getString(2);
				String email = rs.getString(3);
				String address = rs.getString(4);
				
				FacebookUser fb = new FacebookUser();
				
				fb.setName(name);
				fb.setPassword(password);
				fb.setEmail(email);
				fb.setAddress(address);
				
				ff.add(fb);
			}
			
			return ff;
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public boolean sendFriendRequest(FacebookUser fu) {
		
		return true;
	}

	

}
