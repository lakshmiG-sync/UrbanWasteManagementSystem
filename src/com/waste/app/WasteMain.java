package com.waste.app;
import java.util.*;
import com.waste.bean.Citizen;
import com.waste.bean.WasteServiceRow;
import com.waste.service.WasteService;
import com.waste.util.DBUtil;
import com.waste.util.ValidationException;
import java.sql.Date;
public class WasteMain { 
	private static WasteService service = new WasteService(); 
	public static void main(String[] args) { 
		Scanner sc = new Scanner(System.in); 
		System.out.println("--- Urban Waste Management Console ---");  
		while(true) {
			System.out.println("---Console menu---");
			System.out.println("1. Register Citizen");
			System.out.println("2. View Citizen");
			System.out.println("3. Log Scheduled Visit");
			System.out.println("4. Register Complaint");
			System.out.println("5. Update Complaint Status");
			System.out.println("6. List Complaints by Citizen");
			System.out.println("7. Deactivate/Remote Citizen");
			System.out.println("8. Exit Application");
			System.out.print("Select an option (1-8):");
			int choice = sc.nextInt();
			sc.nextLine();
			try {
				switch(choice) {
				case 1:
					System.out.println("---Register new Citizen---");
					Citizen c=new Citizen();
					System.out.print("Enter Unique Citizen ID:");
					c.setCitizenId(sc.nextLine());
					System.out.print("Enter Full Name:");
					c.setFullName(sc.nextLine());
					System.out.println("Enter House / Building No:");
					c.setHouseOrBuildingNo(sc.nextLine());
					System.out.println("Enter Street Name:");
					c.setStreetName(sc.nextLine());
					System.out.print("Enter Area / Locality:");
                    c.setAreaOrLocality(sc.nextLine());
                    System.out.print("Enter Ward Code:");
                    c.setWardCode(sc.nextLine());
                    System.out.print("Enter Route Code:");
                    c.setRouteCode(sc.nextLine());
                    System.out.print("Enter Mobile Number:");
                    c.setMobile(sc.nextLine());
                    System.out.print("Enter Email Address:");
                    c.setEmail(sc.nextLine());
                    c.setStatus("ACTIVE");
                    boolean res=service.registerNewCitizen(c);
                    if(res) {
                    	System.out.println("Registration Successfully completed!! ");
                    }else {
                    	System.out.println("Registration failed!!");
                    }
                    break;
				case 2:
					System.out.println("---View Citizen---");
					System.out.println("a. find by citizen id");
					System.out.println("b. list all citizen");
					String ch=sc.nextLine();
					if(ch.equals("a")) {
						System.out.print("Enter Citizen ID: ");
                        String Id = sc.nextLine();
                        Citizen citizen = service.viewCitizenDetails(Id);
                        if (citizen == null) {
                            System.out.println("Citizen cannot be null");
                        } else {
                            System.out.println("CITIZEN ID: "+citizen.getCitizenId()+"\nFULL NAME: "+citizen.getFullName()+"\nHOUSE / BUILDING NO: "+citizen.getHouseOrBuildingNo()+"\nSTREET NAME: "+citizen.getStreetName()+"\nLOCALITY BLOCK: "+citizen.getAreaOrLocality()+ "\nWARD CODE: "+citizen.getWardCode()+"\nROUTE CODE: "+citizen.getRouteCode()+ "\nMOBILE NO: "+citizen.getMobile()+"\nSTATUS: "+citizen.getStatus());
                        }
					}
					if(ch.equals("b")) {
						List<Citizen> citizens = service.viewAllCitizen();
                        if (citizens.isEmpty()) {
                            System.out.println("No citizens have registered");
                        } else {
                            for (Citizen ct : citizens) {
                                System.out.println("CITIZEN ID"+ct.getCitizenId()+"\nFULL NAME"+ct.getFullName()+"\nHOUSE / BUILDING NO"+ct.getHouseOrBuildingNo()+"\nSTREET NAME:"+ct.getStreetName()+"\nLOCALITY BLOCK"+ct.getAreaOrLocality()+ "\nWARD CODE"+ct.getWardCode()+"\nROUTE CODE"+ct.getRouteCode()+ "\nMOBILE NO"+ct.getMobile()+"\nSTATUS"+ct.getStatus());
                            }
                        }
					}
					break;
				case 3:
					System.out.println("\n--- Log Scheduled Visit ---");
                    System.out.print("Enter Ward Code:");
                    String ward = sc.nextLine();
                    System.out.print("Enter Route Code:");
                    String route = sc.nextLine();
                    System.out.print("Enter Scheduled Date:");
                    Date schedDate = Date.valueOf(sc.nextLine());
                    System.out.print("Enter Vehicle Number:");
                    String vehicle = sc.nextLine();
                    System.out.print("Enter Crew Shift(MORNING/AFTERNOON):");
                    String shift = sc.nextLine();

                    boolean result = service.logScheduledVisit(ward, route, schedDate, vehicle, shift);
                    if(result) {
                    	System.out.println("Registration Successfully completed!! ");
                    }else {
                    	System.out.println("Registration failed!!");
                    }
                    break;
				case 4:
					System.out.println("\n--- Register Complaint ---");
                    System.out.print("Enter Citizen ID:");
                    String compCitId = sc.nextLine();
                    System.out.print("Enter Complaint type:");
                    String compType = sc.nextLine();
                    System.out.print("Enter complaint description:");
                    String compDesc = sc.nextLine();
                    System.out.print("Enter Priority Level:");
                    String priority = sc.nextLine();
                    System.out.print("Enter Complaint Date: ");
                    Date compDate = Date.valueOf(sc.nextLine().trim());
                    System.out.print("Enter Related Scheduled date:");
                    String rawSchedDate = sc.nextLine().trim();
                    Date relatedSched = rawSchedDate.isEmpty() ? null : Date.valueOf(rawSchedDate);

                    boolean compResult = service.registerComplaint(compCitId, compType, compDesc, priority, compDate, relatedSched);
                    if(compResult) {
                    	System.out.println("Successfully completed!! ");
                    }else {
                    	System.out.println("failed!!");
                    }
                    break;
				case 5:
					System.out.println("\n--- Update Complaint Status ---");
                    System.out.print("Enter Service Row ID: ");
                    int rowID = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter New Status(OPEN/CLOSED/IN_PROGRESS/RESOLVED) : ");
                    String nextState = sc.nextLine().trim();
                    System.out.print("Enter Closure Remarks: ");
                    String remarks = sc.nextLine().trim();

                    boolean stateResult = service.updateComplaintStatus(rowID, nextState, remarks);
                    if(stateResult) {
                    	System.out.println("Successfully completed!! ");
                    }else {
                    	System.out.println("failed!!");
                    }break;

                case 6:
                    System.out.println("---List Complaints by Citizen ---");
                    System.out.print("Enter Citizen ID: ");
                    String Id = sc.nextLine();
                    
                    List<WasteServiceRow> rows = service.listComplaintsByCitizen(Id);
                    if (rows.isEmpty()) {
                        System.out.println("No complaints registered under this citizen record.");
                    } else {
                    	for (WasteServiceRow row : rows) {
                            System.out.println("ServiceID: "+row.getServiceRowID()+"\nComplaint type: "+row.getComplaintType()+"\nPriority level: "+row.getPriorityLevel()+"\nComplaint Date: "+row.getComplaintDate()+"\nComplaint description: "+row.getComplaintDescription()+ "\nStatus: "+row.getComplaintStatus());
                        }
                    }
                    break;

                case 7:
                    System.out.println("\n--- Deactivate/ Remote Citizen---");
                    System.out.print("Enter Citizen ID : ");
                    String id = sc.nextLine();
                    boolean deactivateResult = service.deactivateOrCreateCitizen(id);
                    if(deactivateResult) {
                    	System.out.println("Successfully completed!! ");
                    }else {
                    	System.out.println("failed!!");
                    }
                    break;
                case 8:
                    System.out.println("\nClosing the terminal..");
                    DBUtil.con.close();
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Please choose between (1-8)");
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
	} 
}