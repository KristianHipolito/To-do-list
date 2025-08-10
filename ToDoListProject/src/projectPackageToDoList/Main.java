package projectPackageToDoList;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
	public static Scanner scan = new Scanner(System.in);

	public static void main(String[] args) {
		
		//creating array list
		ArrayList<Task> list = new ArrayList<Task>();
		int userChoice = 0;
		greeting();
		do {
			printList(list);
			printMenu();
			
			//take user choice
			userChoice = getUserOption();
			
			userOption(userChoice, list);
			
		}while(userChoice != 4);
		
	}
	
	
	public static void greeting() {
		System.out.println("Hello!\n"
				+ "You are using a to-do list application!");
	}
	
	//prints list
	public static void printList(ArrayList<Task> list) {
		System.out.println("Your list: ");
		for(int i = 0; i < list.size(); i++) {
			if(list.get(i).getCompletion() == true) {
				System.out.println( (i + 1) + " - " + list.get(i).getName() 
						+ ": complete");
			}
			else {
				System.out.println( (i + 1) + " - " + list.get(i).getName() 
						+ ": incomplete");
			}
		}
	}
	//prints menu
	public static void printMenu() {
		System.out.println("\nPick an option: \n"
				+ "1 - Add a task\n"
				+ "2 - Mark task as complete\n"
				+ "3 - Remove a task\n"
				+ "4 - Quit"
				);
	}
	//asses user choice
	public static void userOption(int userChoice, ArrayList<Task> list) {
		switch(userChoice){
			case 1:
				System.out.println("What is the task you'd like to add?");
				String taskName = scan.nextLine();
				Task t = new Task(taskName);
				list.add(t);
				break;
				
			case 2:
				System.out.println("Which task do you want to mark?");
					int userTask = -1;
					while(true) {
						userTask = getUserOption();
						try {
							list.get(userTask - 1).markCompleted();
							break;
						}
						catch(IndexOutOfBoundsException e) {
							System.out.println("Enter a valid task number:");
						}
					}
					System.out.println("Task " + userTask + " has been marked.\n");
					break;
				
			case 3:
				System.out.println("Which task would you like to remove?");
				int deleteTask = -1;
					while(true) {
						deleteTask = getUserOption();
						try {
							list.remove(deleteTask - 1);
							break;
						}
						catch(IndexOutOfBoundsException e) {
							System.out.println("Enter a valid task number:");
						}
					}
				System.out.println("Task " + deleteTask + " has been removed.\n");
				break;
				
			case 4:
				System.out.println("\nThank you for using the best to-do list application ever made!"
						+ "\nBye!");
				break;
			default:
				System.out.println("Please enter a valid option 1-4:\n");
				break;
				
		}
	}
	
	public static int getUserOption() {
		int userChoice = -1;
		while(true) {
			try {
				userChoice = scan.nextInt();
				scan.nextLine();
				return userChoice;
			}
			catch(InputMismatchException e) {
				System.out.println("Enter a valid option");
				scan.nextLine();
			}
		}
		
		
		
	}
	

}
