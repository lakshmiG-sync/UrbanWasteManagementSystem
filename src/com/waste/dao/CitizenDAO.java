package com.waste.dao;
import java.sql.*;
import java.util.*;

import com.waste.bean.*;
import com.waste.util.DBUtil;
public class CitizenDAO {
	public Citizen findCitizen(String citizenID) {
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps = con.prepareStatement("Select * from citizen_tbl where citizen_id=?");
			ps.setString(1, citizenID);
			ResultSet rs=ps.executeQuery();
			while (rs.next()) {
				Citizen c =new Citizen();
				c.setCitizenId(rs.getString(1));
				c.setFullName(rs.getString(2));
				c.setHouseOrBuildingNo(rs.getString(3));
				c.setStreetName(rs.getString(4));
				c.setAreaOrLocality(rs.getString(5));;
				c.setWardCode(rs.getString(6));
				c.setRouteCode(rs.getString(7));
				c.setMobile(rs.getString(8));
				c.setEmail(rs.getString(9));
				c.setStatus(rs.getString(10));
				return c;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public ArrayList<Citizen> viewAllCitizen(){
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps= con.prepareStatement("Select * from citizen_tbl");
			ArrayList<Citizen> citizens =new ArrayList<>();
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				Citizen c =new Citizen();
				c.setCitizenId(rs.getString(1));
				c.setFullName(rs.getString(2));
				c.setHouseOrBuildingNo(rs.getString(3));
				c.setStreetName(rs.getString(4));
				c.setAreaOrLocality(rs.getString(5));;
				c.setWardCode(rs.getString(6));
				c.setRouteCode(rs.getString(7));
				c.setMobile(rs.getString(8));
				c.setEmail(rs.getString(9));
				c.setStatus(rs.getString(10));
				citizens.add(c);
			}
			return citizens;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public boolean insertCitizen(Citizen citizen) {
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps=con.prepareStatement("INSERT INTO Citizen_tbl Values (?,?,?,?,?,?,?,?,?,?)");
			ps.setString(1,citizen.getCitizenId());
			ps.setString(2,citizen.getFullName());
			ps.setString(3,citizen.getHouseOrBuildingNo());
			ps.setString(4,citizen.getStreetName());
			ps.setString(5,citizen.getAreaOrLocality());
			ps.setString(6,citizen.getWardCode());
			ps.setString(7,citizen.getRouteCode());
			ps.setString(8,citizen.getMobile());
			ps.setString(9,citizen.getEmail());
			ps.setString(10,citizen.getStatus());
			int result =ps.executeUpdate();
			return result>0;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	public boolean updateCitizenStatus(String citizenID,String status) {
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps=con.prepareStatement("Update citizen_tbl set status=? where citizen_id=?");
			ps.setString(1, status);
			ps.setString(2, citizenID);
			int result=ps.executeUpdate();
			return result>0;
			}catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	public boolean deleteCitizen(String citizenID) {
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps=con.prepareStatement("DELETE FROM citizen_tbl where citizen_id=?");
			ps.setString(1, citizenID);
			int result=ps.executeUpdate();
			return result>0;
			}catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
}
