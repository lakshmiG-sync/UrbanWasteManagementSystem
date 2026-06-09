package com.waste.service;
import java.util.*;
import com.waste.bean.*;
import com.waste.dao.*;
import com.waste.util.*;
import java.sql.Date;

public class WasteService {
	CitizenDAO Cdao=new CitizenDAO();
	WasteServiceDAO WSdao=new WasteServiceDAO();
	public Citizen viewCitizenDetails(String citizenID) throws ValidationException {	
		if(citizenID==null||Cdao.findCitizen(citizenID)==null) {
			throw new ValidationException("Citizen ID key missing");
		}
		return Cdao.findCitizen(citizenID);
	}
	public ArrayList<Citizen> viewAllCitizen(){
		return Cdao.viewAllCitizen();
	}
	public boolean registerNewCitizen(Citizen citizen)throws ValidationException {
		if(citizen.getCitizenId()==null||citizen.getFullName()==null||citizen.getHouseOrBuildingNo()==null||citizen.getStreetName()==null||citizen.getWardCode()==null||citizen.getRouteCode()==null||citizen.getMobile()==null) {
			throw new ValidationException("Citizen does not allow null values ");
		}
		String mobile=citizen.getMobile();
		if(mobile.length()!=10) {
			throw new ValidationException("Error: Moblie number must contain 10 digits");
		}
		if(Cdao.findCitizen(citizen.getCitizenId())!=null) {
			throw new ValidationException("Error: Already exist, citizen must be unique");
		}
		if(citizen.getStatus()==null) {
			citizen.setStatus("ACTIVE");
		}
		return Cdao.insertCitizen(citizen);
	}
	public boolean logScheduledVisit(String wardCode, String routeCode,Date scheduledDate, String vehicleNo, String crewShift) throws ValidationException {
        if (wardCode == null ||routeCode == null ||vehicleNo == null || crewShift == null ||  scheduledDate == null) {
            throw new ValidationException("Mandatory parameters are missing");
        }

        WasteServiceRow row = new WasteServiceRow();
        row.setServiceType("SCHEDULED_VISIT");
        row.setCitizenID(null);
        row.setWardCode(wardCode);
        row.setRouteCode(routeCode);
        row.setScheduledDate(scheduledDate);
        row.setVehicleNo(vehicleNo);
        row.setCrewShift(crewShift.toUpperCase());
        int nextId = WSdao.generateServiceRowID();
        row.setServiceRowID(nextId);
        
        return WSdao.insertServiceRow(row);
    }
	public boolean registerComplaint(String citizenID, String complaintType, String complaintDescription, String priorityLevel, Date complaintDate, Date relatedScheduledDate) throws ValidationException {
        if (citizenID == null || complaintType == null || complaintDescription == null || priorityLevel == null ||complaintDate == null) {
            throw new ValidationException("Mandatory parameters cannot be empty.");
        }
        Citizen c = Cdao.findCitizen(citizenID);
        if (c == null || c.getStatus().equalsIgnoreCase("ACTIVE")==false) {
            return false; 
        }
        if (relatedScheduledDate != null && complaintDate.before(relatedScheduledDate)) {
            throw new ValidationException("Complaint Date must be before the Scheduled Date!!");
        }
        WasteServiceRow row = new WasteServiceRow();
        row.setServiceType("COMPLAINT");
        row.setCitizenID(c.getCitizenId());
        row.setWardCode(c.getWardCode());
        row.setRouteCode(c.getRouteCode());
        row.setScheduledDate(relatedScheduledDate);
        row.setComplaintDate(complaintDate);
        row.setComplaintType(complaintType);
        row.setComplaintDescription(complaintDescription);
        row.setPriorityLevel(priorityLevel.toUpperCase());
        row.setComplaintStatus("OPEN");
        row.setClosureRemarks(null);
        row.setServiceRowID(WSdao.generateServiceRowID());
        return WSdao.insertServiceRow(row);
    }
	public boolean updateComplaintStatus(int serviceRowID, String newStatus, String closureRemarks) throws ValidationException, ComplaintStatusException {
        if (serviceRowID <= 0 || newStatus == null ) {
            throw new ValidationException("Validation failed: Missing context parameters.");
        }

        if(newStatus=="OPEN"||newStatus=="IN_PROGRESS"||newStatus=="RESOLVED"||newStatus=="CLOSED") {
        	throw new ValidationException("Validation failed: enter valid status");
        }

        WasteServiceRow row = WSdao.findServiceRow(serviceRowID);
        if (row == null || !"COMPLAINT".equalsIgnoreCase(row.getServiceType())) {
            throw new ComplaintStatusException("State Exception");
        }

        if ("CLOSED".equalsIgnoreCase(row.getComplaintStatus())) {
            throw new ComplaintStatusException("Cannot update status on closed log");
        }

        return WSdao.updateComplaintStatusAndClosure(serviceRowID, newStatus, closureRemarks);
    }	
	public List<WasteServiceRow> listComplaintsByCitizen(String citizenID) throws ValidationException {
        if (citizenID == null) {
            throw new ValidationException("Citizen Id cannot be empty.");
        }
        return WSdao.findComplaintsByCitizen(citizenID);
    }
	public boolean deactivateOrCreateCitizen(String citizenID) throws ValidationException, ActiveComplaintsExistException {
        if (citizenID == null) {
            throw new ValidationException("Citizen ID cannot be empty");
        }

        List<WasteServiceRow> rows = WSdao.findOpenComplaintsByCitizen(citizenID);
        if (!rows.isEmpty()) {
            throw new ActiveComplaintsExistException("Active Complaints exist");
        }
        return Cdao.updateCitizenStatus(citizenID,"INACTIVE");
    }
}
