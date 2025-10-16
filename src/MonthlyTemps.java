import java.util.Scanner;
public class MonthlyTemps {

	public static void main(String[] args) {
		String[] months = {
				"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"
		};
		double[] temps = {
			43.0, 57.7, 64.0, 68.7, 77.3, 84.2, 85.1, 88.9, 79.3, 75.7, 61.7, 53.7
		};
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a month or 'year': ");
		String input = scanner.nextLine().trim();
		
		if (input.equalsIgnoreCase("year")) {
			double total = 0;
			double max = temps [0];
			double min = temps [0];
			String maxMonth = months[0];
			String minMonth = months[0];
			
			for (int i = 0; i < months.length; i++) {
				System.out.println(months[i] + ": " + temps[i] + "°F");
				total += temps[i];
				if (temps[i] > max) {
					max = temps[i];
					maxMonth = months[i];
				}
				if (temps[i] < min) {
					min = temps[i];
					minMonth = months[i];
				}
			}
			
			double average = total / months.length;
			System.out.println("\nYearly Average: " + average + "°F");
			System.out.println("Highest Monthly Average: " + maxMonth + " (" + max + "°F)");
			System.out.println("Lowest Monthly Average: " + minMonth + " (" + min + "°F)");
		} else {
			boolean found = false;
			for (int i = 0; i < months.length; i++) {
				if (months[i].equalsIgnoreCase(input)) {
					System.out.println(months[i] + ": " + temps[i] + "°F");
					found = true;
					break;
				}
			}
			if (!found) {
				System.out.println("Month not recognized. Please try again.");
			}
				
		}
		
scanner.close();

	}
}
		  


			
			
		


	
