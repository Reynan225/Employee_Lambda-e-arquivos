package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.function.Function;

import entities.Employee;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter full file path: ");
		String path = sc.nextLine();

		try (BufferedReader br = new BufferedReader(new FileReader(path))) {

			List<Employee> emp = new ArrayList<>();
			
			Function<String, String> clearString = x -> x.replace("/", "").replace("\"", "").trim();
			// a função é pra reuso;	
			
			String line = br.readLine();
			
			while (line != null) {
				
				String[] filders = line.split(",");
								
				String name = clearString.apply(filders[0]);
				String email = clearString.apply(filders[1]);
				Double salary = Double.parseDouble(clearString.apply(filders[2]));
				

				emp.add(new Employee(name, email, salary));
				
				line = br.readLine();
			}
			
			System.out.print("Enter salary: ");
			Double salary = sc.nextDouble();
			
			System.out.println("Email of people whose salary is more than: " + salary);
			ListPeopleBySalary(salary, emp);
			
			System.out.print("\nEnter the initial letter to add salaries: ");
			Character initial = sc.next().toUpperCase().charAt(0);
					
			System.out.printf("Sum of salary of people whose name starts with '%c': %.2f", initial, sumSalaryByInitialOfName(initial, emp));
		
		
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		} finally {
			sc.close();
		}
		
	}

	public static void ListPeopleBySalary(Double salary, List<Employee> emp) {
		
	emp.stream().filter(e -> e.getSalary() > salary)
				.map(e -> e.getEmail()).forEach(System.out :: println);
			
	}
	
	public static double sumSalaryByInitialOfName(Character initial, List<Employee> emp) {
		
		double total = emp.stream().filter(n -> n.getName().charAt(0) == initial)
				.map(s -> s.getSalary()).reduce(0.0, Double :: sum);
		
		return total;
	}
	
}
