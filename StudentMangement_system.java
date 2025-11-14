package project_package;


	import java.io.BufferedReader;

	import java.io.BufferedWriter;
	import java.io.DataInputStream;
	import java.io.DataOutputStream;
	import java.io.FileInputStream;
	import java.io.FileNotFoundException;
	import java.io.FileOutputStream;
	import java.io.FileReader;
	import java.io.FileWriter;
	import java.util.ArrayList;
	import java.util.Iterator;

	class studentinfo {
		String adid;
		String fullname;
		String gender;
		String dob;
		String gmail;
		String fathername;
		String phonenumber;
		String course;
		String address;
		String idproof;

		public studentinfo(String Aidid, String Fullname, String Gender, String DOB, String Gmail, String Fathername,
				String Phonenumber, String Course, String Address, String Idproof) {
			adid = Aidid;
			fullname = Fullname;
			gender = Gender;
			dob = DOB;
			gmail = Gmail;
			fathername = Fathername;
			phonenumber = Phonenumber;
			course = Course;
			address = Address;
			idproof = Idproof;

		}

		void display() {
			System.out.println("Addmission Id : " + adid + " | Fullname: " + fullname + " | Gender : " + gender
					+"| Date  of Birth : " + dob + " | Gmail : " + gmail + " | Fathername : " + fathername
					+ " | Phone Number : " + phonenumber + " | Course : " + course + "| Address : " + address
					+ " | ID Proof : " + idproof);
		}
		String toTextLine() {
	        return adid + "," + fullname + "," + gender + "," + dob + "," + gmail + "," + fathername + ","
	                + phonenumber + "," + course + "," + address + "," + idproof;
	    }

	}

	public class StudentMangement_system {

		static ArrayList<studentinfo> Students = new ArrayList<>();
		static java.util.Scanner sc = new java.util.Scanner(System.in);
	    static String filePath = System.getProperty("user.dir") + "/Studentinfomation.txt";


//		Save data to file
		static void savetofile() {
			try {
				
				BufferedWriter bw = new BufferedWriter(new FileWriter(filePath));
				
				for (studentinfo s : Students) {
					bw.write(s.toTextLine());
					bw.newLine();
					
					
					System.out.println("Data is Stored Successfully at  : "+filePath);

				}
				bw.close();

			} catch (Exception e) {
				e.printStackTrace();
			}
		}

//		load Data from File
		static void loadfromfile() {
		    try {
		        BufferedReader br=new BufferedReader(new FileReader(filePath));
		        String line;
		        while((line =br.readLine()) !=null) {
		        	String[] data=line.split(",");
		        	if(data.length == 10) {
		        		Students.add(new studentinfo(data[0], data[1], data[2], data[3], data[4],
		        				data[5], data[6], data[7], data[8], data[9]));
		        	}
		        }
		        br.close();
		        System.out.println(" Data loaded successfully!");

	    } catch(FileNotFoundException e) {
		    	System.out.println("No data file found.Starting new record");
		    }
		    catch (Exception e) {
		        e.printStackTrace();
		    }
		}
		
//		ADD Student Details
		static void addStudent() {
			System.out.println("--------Student Details-------------------");
			System.out.print("Enter Admision Id : ");
			String adid = sc.next();
			sc.nextLine();
			System.out.print("Enter Your Full name : ");
			String fullname = sc.next();
			sc.nextLine();
			System.out.print("Enter your Gender :");
			String gender = sc.nextLine();
			System.out.print("Enter your Date of Birth :");
			String dob = sc.nextLine();
			System.out.print("Enter your Gmail :");
			String gmail = sc.nextLine();
			System.out.print("Enter your Fathernme :");
			String fathername = sc.nextLine();
			System.out.print("Enter your Phonenumber :");
			String phonenumber = sc.nextLine();
			System.out.print("Enter your Course: ");
			String course = sc.nextLine();
			System.out.print("Enter your Address :");
			String address = sc.nextLine();
			System.out.print("Enter your Id proof number like Adhaarno : ");
			String idproof = sc.nextLine();

			Students.add(
					new studentinfo(adid, fullname, gender, dob, gmail, fathername, phonenumber, course, address, idproof));
			System.out.println("Student data is added Successfully");
			savetofile();
		}

	//  Update Student
		static void updatestudent() {
			System.out.print("Enter Student Admission Id to be Updated: ");
			String adid = sc.next();
			sc.nextLine();
			for (studentinfo s : Students) {
				if (s.adid.equals(adid)) {
					System.out.println("What do you what to update?");
					System.out.println("1.Fullname");
					System.out.println("2.Date of Birth");
					System.out.println("3.Gmail");
					System.out.println("4.Phonenumber");
					System.out.println("5.Address");
					System.out.print("Select your choice");
					int c = sc.nextInt();
					sc.nextLine();
					switch (c) {
					case 1: {
						System.out.println("Enter new Name: ");
						s.fullname = sc.nextLine();
						System.out.println("Name is updated succesfully");

						break;
					}
					case 2: {
						System.out.println("Enter new DateofBirth: ");
						s.dob = sc.nextLine();
						System.out.println("Date of Birth  is updated succesfully");

						break;
					}
					case 3: {
						System.out.println("Enter new Gamil: ");
						s.gmail = sc.nextLine();
						System.out.println("Gmail is updated succesfully");

						break;
					}
					case 4: {
						System.out.println("Enter new PhoneNumber: ");
						s.phonenumber = sc.nextLine();
						System.out.println("Phone number is updated succesfully");

						break;
					}
					case 5: {
						System.out.println("Enter new Address: ");
						s.address = sc.nextLine();
						System.out.println("Address is updated succesfully");

						break;
					}
					default: {
						System.out.println("Invalid Selection");
						return;
					}
					}

					System.out.println("Upadated record");
					s.display();
					savetofile();
					return;

				} 

			}
			
			System.out.println("Student not found");
		}

//		Delete Student
		static void deletestudent() {
			System.out.println("Enter the Student Admissiion id you want to delete");
			String irt = sc.next();
			Iterator<studentinfo> it = Students.iterator();
			while (it.hasNext()) {
				studentinfo s = it.next();
				if (s.adid.equals(irt)) {
					it.remove();
					System.out.println("Student details deleted Successfully");
					savetofile();
					return;

				} 

			}
			System.out.println("Student details ot found");

		}

//		Search Student
		static void searchstudent() {
			System.out.println("Enter Student Admission Id to be search ");
			String id = sc.next();
			for (studentinfo s : Students) {
				if (s.adid.equals(id)) {
					System.out.println("Student fount");
					s.display();
					return;
				}
				
			} System.out.println("Student not found");
		}

//		Display all
		static void displayall() {
			if (Students.isEmpty()) {
				System.out.println("no students data is recored");
			} else {
				System.out.println("All Students Information are :");
				for (studentinfo s : Students) {
					s.display();
				}
			}
		}

		public static void main(String[] args) {
			loadfromfile();
			if(Students.isEmpty()) {
				Students.add(new studentinfo("448", "vyshnavi", "female", "08-08-2003", "vyshu@123", "anjaiah", "8688760914", "ECE", "nelapogula", "4536 6154 1653"));
				Students.add(new studentinfo("443", "chaitriksha", "female", "27-11-2006", "chaithu1234@gmail.com", "tinku", "990524161", "ECE", "nelluta", "4567 7653 8765"));
				Students.add(new studentinfo("431", "lavanya", "female", "09-01-2002", "puppy@345gmail.com", "anjaneyulla", "6301223671", "ECE", "hyderabad", "5678 4321 7654"));
				Students.add(new studentinfo("441", "sharadha", "female", "24-04-2003", "sharada@9875gmail.com", "abbaiah", "8241585396 ", "ECE", "hanamkonda", "54216 7642 8765"));
				Students.add(new studentinfo("409", "rani", "female", "10-10-2005", "rani@178@9875gmail.com", " Narsaiah", " 8654321786 ", "ECE", "jangaon", "6543 7651 8766"));
				savetofile();

			}
			int choice;
			do {
				System.out.println("====== Student Management System ======");
	            System.out.println("1. Add Student");
	            System.out.println("2. Update Student");
	            System.out.println("3. Delete Student");
	            System.out.println("4. Search Student");
	            System.out.println("5. Display All Students");
	            System.out.println("6. Exit");
	            System.out.print("Enter your choice: ");
	            choice = sc.nextInt();
			switch(choice) {
			case 1:{
				addStudent();
				break;
			}
			case 2:{
				updatestudent();
				break;
			}
			case 3:{
				deletestudent(); 
				break;
			}
			case 4:{
				searchstudent();
				break;
			}
			case 5:{
				displayall();
				break;
			
			}
			case 6:{
				System.out.println("Existing......");
				break;
			}
			default :{
				System.out.println("Invalid choice");
			}
			}
			}
			while(choice !=6);
			}
		}


