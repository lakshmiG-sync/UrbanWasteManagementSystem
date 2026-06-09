package com.waste.dao;
import java.sql.*;
import java.util.*;
import com.waste.bean.*;
import com.waste.util.DBUtil;
public class WasteServiceDAO {
	private static int ServiceRowID=1;
	public int generateServiceRowID() {
		return ServiceRowID++;
	}
	public boolean insertServiceRow(WasteServiceRow row) {
		try{
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps=con.prepareStatement("Insert into waste_service_tbl values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
			ps.setInt(1,row.getServiceRowID());
			ps.setString(2,row.getCitizenID());
			ps.setString(3,row.getServiceType());
			ps.setString(4,row.getWardCode());
			ps.setString(5,row.getRouteCode());
			ps.setDate(6,row.getScheduledDate());
			ps.setString(7,row.getVehicleNo());
			ps.setString(8,row.getCrewShift());
			ps.setDate(9,row.getComplaintDate());
			ps.setString(10,row.getComplaintType());
			ps.setString(11,row.getComplaintDescription());
			ps.setString(12,row.getPriorityLevel());
			ps.setString(13,row.getComplaintStatus());
			ps.setString(14,row.getClosureRemarks());
			int result =ps.executeUpdate();
			return result>0;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	public WasteServiceRow findServiceRow(int serviceRowID){
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps= con.prepareStatement("Select * from waste_service_tbl where service_row_id=?");
			ps.setInt(1, serviceRowID);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				WasteServiceRow row=new WasteServiceRow();
				row.setServiceRowID(rs.getInt(1));
				row.setCitizenID(rs.getString(2));
				row.setServiceType(rs.getString(3));
				row.setWardCode(rs.getString(4));
				row.setRouteCode(rs.getString(5));
				row.setScheduledDate(rs.getDate(6));
				row.setVehicleNo(rs.getString(7));
				row.setCrewShift(rs.getString(8));
				row.setComplaintDate(rs.getDate(9));
				row.setComplaintType(rs.getString(10));
				row.setComplaintDescription(rs.getString(11));
				row.setPriorityLevel(rs.getString(12));
				row.setComplaintStatus(rs.getString(13));
				row.setClosureRemarks(rs.getString(14));
				return row;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public ArrayList<WasteServiceRow> findComplaintsByCitizen(String citizenID){
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps=con.prepareStatement("Select * from waste_service_tbl where citizen_id =? and service_type=?");
			ps.setString(1, citizenID);
			ps.setString(2, "COMPLAINT");
			ResultSet rs=ps.executeQuery();
			ArrayList<WasteServiceRow>rows=new ArrayList<>();
			while(rs.next()) {
				WasteServiceRow row=new WasteServiceRow();
				row.setServiceRowID(rs.getInt(1));
				row.setCitizenID(rs.getString(2));
				row.setServiceType(rs.getString(3));
				row.setWardCode(rs.getString(4));
				row.setRouteCode(rs.getString(5));
				row.setScheduledDate(rs.getDate(6));
				row.setVehicleNo(rs.getString(7));
				row.setCrewShift(rs.getString(8));
				row.setComplaintDate(rs.getDate(9));
				row.setComplaintType(rs.getString(10));
				row.setComplaintDescription(rs.getString(11));
				row.setPriorityLevel(rs.getString(12));
				row.setComplaintStatus(rs.getString(13));
				row.setClosureRemarks(rs.getString(14));
				rows.add(row);
			}
			return rows;
		}catch(Exception e){
			e.printStackTrace();
		}
		return null;
	}
	public ArrayList<WasteServiceRow> findOpenComplaintsByCitizen(String citizenID){
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps=con.prepareStatement("Select * from waste_service_tbl where citizen_id = ? and (complaint_status=? OR complaint_status=?)");
			ps.setString(1, citizenID);
			ps.setString(2, "OPEN");
			ps.setString(3, "IN_PROGRESS");
			ResultSet rs=ps.executeQuery();
			ArrayList<WasteServiceRow>rows=new ArrayList<>();
			while(rs.next()) {
				WasteServiceRow row=new WasteServiceRow();
				row.setServiceRowID(rs.getInt(1));
				row.setCitizenID(rs.getString(2));
				row.setServiceType(rs.getString(3));
				row.setWardCode(rs.getString(4));
				row.setRouteCode(rs.getString(5));
				row.setScheduledDate(rs.getDate(6));
				row.setVehicleNo(rs.getString(7));
				row.setCrewShift(rs.getString(8));
				row.setComplaintDate(rs.getDate(9));
				row.setComplaintType(rs.getString(10));
				row.setComplaintDescription(rs.getString(11));
				row.setPriorityLevel(rs.getString(12));
				row.setComplaintStatus(rs.getString(13));
				row.setClosureRemarks(rs.getString(14));
				rows.add(row);
			}
			return rows;
		}catch(Exception e){
			e.printStackTrace();
		}
		return null;
	}
	public boolean updateComplaintStatusAndClosure(int serviceRowID, String newStatus, String closureRemarks) {
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps=con.prepareStatement("Update waste_service_tbl set closure_remarks=? , complaint_status=? where service_row_id=?");
			ps.setString(1, closureRemarks);
			ps.setString(2, newStatus);
			ps.setInt(3, serviceRowID);
			int res=ps.executeUpdate();
			return res>0;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}

