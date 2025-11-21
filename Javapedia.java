import java.util.Scanner;

public class Javapedia {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("\n**********Javapedia**********");
        System.out.println("How many historical figures will you register?");
        //Task 1 – Ask the user: how many historical figures will you register?
        //       – Store the value.
       	int hmfigures = Integer.parseInt(scan.nextLine()); 
        //Task 2 – Create a 2D array with a variable number of rows, and 3 values per row.         
        String[][] database = new String[hmfigures][3];
	
	scan.nextLine();

	for(int i = 0; i < database.length; i++) {
		System.out.println("\nFigure " + (i+1));
		System.out.print("\tName: ");
		database[i][0] = scan.nextLine();
		System.out.print("\tDate of birth: ");
		database[i][1] = scan.nextLine();
		System.out.print("\tOccupation: ");
		database[i][2] = scan.nextLine();
		
	}
       	System.out.println("These are the values that you stored: ");	 
	print2DArray(database);

        System.out.print("\nWho do you want information on? ");  
	
	String person = scan.nextLine();

	for (int j = 0; j < database.length; j++) {
		if (person.equals(database[j][0])) {
			System.out.println("\tName: " + database[j][0]);
			System.out.println("\tDate of birth: " + database[j][1]);
			System.out.println("\tOccupation: " + database[j][2]);
		}
		System.out.print("\n");
	}

        scan.close();
    }

public static void print2DArray (String[][] array) {
	for (int i = 0; i < array.length; i++) {
		for(int j = 0; j < array[i].length; j++) {
			System.out.print(array[i][j] + " ");
		}
		System.out.print("\n");
	}
		
}

}
