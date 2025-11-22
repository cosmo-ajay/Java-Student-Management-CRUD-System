package StudentManagementDriver;
import StudentManagementEntity.*;

import java.util.List;
import java.util.Scanner;

import StudentManagementService.*;
public class Driver {
	public static void main(String[] args) {
		Service service=new Service();
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("welcome to student menu");
			boolean flag=true;
			while(flag) {
				System.out.println("enter 1 to save student ");
				System.out.println("enter 2 to update student ");
				System.out.println("enter 3 to fetch student ");
				System.out.println("enter 4 to delete student ");
				System.out.println("enter 5 to  close ");
				System.out.println("enter your choice");
				int choice=sc.nextInt();
				switch(choice) {
				
					case 1:
				int save=service.save();
				if(save!=0) {
					System.out.println("data is saved");
				}
				break;
					case 2:
						int update=service.update();
						if(update!=0) {
							System.out.println("data updated");
						}
						break;
					case 3:
						List<student> list=service.fetchall();
						if(list!=null) {
							for(student Student:list) {
								System.out.println(Student.getId()+" "+Student.getName()+" "+Student.getAge());
							}
						}
						break;
					case 4:
						int delete=service.delete();
						if(delete!=0) {
							System.out.println("data deleted");
							break;
						}
					case 5:
						service.exit();
						flag=false;
						System.out.println("closed");
						break;
						default:
							System.out.println("invalid input please try again later");
							break;
				}
				
			}
		}
		}
	}


