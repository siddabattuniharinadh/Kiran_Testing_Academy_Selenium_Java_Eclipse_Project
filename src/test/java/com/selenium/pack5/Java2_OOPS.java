package com.selenium.pack5;
public class Java2_OOPS 
{
	public static void main(String[] args) 
	{
		demonstrateClassAndObject();
		demonstrateBanking();
		demonstrateEmployeePolymorphism();
		demonstrateVehiclePolymorphismAndComposition();
		demonstrateRelationships();
	}
	private static void demonstrateClassAndObject() 
	{
		System.out.println("=== Class and object ===");
		Book firstBook = new Book("Java Basics");
		Book secondBook = new Book("Object Thinking");
		firstBook.printTitle();
		secondBook.printTitle();
	}
	private static void demonstrateBanking() 
	{
		System.out.println("\n=== Encapsulation and constructor ===");
		BankAccount account = new BankAccount("Maya", 100.00);
		account.deposit(25.00);
		account.withdraw(40.00);
		System.out.println(account);
		System.out.println("Balance through getter: " + account.getBalance());
	}
	private static void demonstrateEmployeePolymorphism() 
	{
		System.out.println("\n=== Inheritance and runtime polymorphism ===");
		Employee employee = new SalariedEmployee("Asha", 101, 5000.00);
		employee.printPay();
		Employee hourlyEmployee = new HourlyEmployee("Noah", 102, 20.00, 10);
		hourlyEmployee.printPay();
		System.out.println("Employees created: " + Employee.getEmployeeCount());
	}
	private static void demonstrateVehiclePolymorphismAndComposition() 
	{
		System.out.println("\n=== Interface, abstraction, and composition ===");
		Vehicle[] vehicles = { new Car("City car"), new Bicycle("Road bicycle") };
		for (Vehicle vehicle : vehicles) 
		{
			vehicle.move();
		}
		Car car = new Car("Family car");
		car.startEngine();
	}
	private static void demonstrateRelationships() 
	{
		System.out.println("\n=== Aggregation and association ===");
		Employee employee = new SalariedEmployee("Lina", 103, 4200.00);
		Department department = new Department("Quality Engineering");
		department.add(employee);
		department.printMembers();
		Mentor mentor = new Mentor("Ravi");
		mentor.mentor(employee);
	}
	private static class Book 
	{
		private final String title;
		private Book(String title) 
		{
			this.title = title;
		}
		private void printTitle() 
		{
			System.out.println("Book: " + title);
		}
	}
	private static class BankAccount 
	{
		private final String owner;
		private double balance;
		private BankAccount(String owner, double openingBalance) 
		{
			this.owner = owner;
			this.balance = openingBalance;
		}
		private double getBalance() 
		{
			return balance;
		}
		private void deposit(double amount) 
		{
			if (amount <= 0) 
			{
				throw new IllegalArgumentException("Deposit must be positive");
			}
			balance += amount;
		}
		private void withdraw(double amount) 
		{
			if (amount <= 0 || amount > balance) 
			{
				throw new IllegalArgumentException("Invalid withdrawal amount");
			}
			balance -= amount;
		}
		@Override
		public String toString() 
		{
			return "Account for " + owner + ", balance=" + balance;
		}
	}
	private abstract static class Employee 
	{
		private static int employeeCount;
		private final String name;
		private final int employeeId;
		private Employee(String name, int employeeId) 
		{
			this.name = name;
			this.employeeId = employeeId;
			employeeCount++;
		}
		protected String getName() 
		{
			return name;
		}
		public abstract double calculatePay();
		public void printPay() 
		{
			System.out.println(name + " (ID " + employeeId + ") pay: " + calculatePay());
		}
		public static int getEmployeeCount() 
		{
			return employeeCount;
		}
	}
	private static class SalariedEmployee extends Employee 
	{
		private final double monthlySalary;
		private SalariedEmployee(String name, int employeeId, double monthlySalary) 
		{
			super(name, employeeId);
			this.monthlySalary = monthlySalary;
		}
		@Override
		public double calculatePay() 
		{
			return monthlySalary;
		}
	}
	private static class HourlyEmployee extends Employee 
	{
		private final double hourlyRate;
		private final int hoursWorked;
		private HourlyEmployee(String name, int employeeId, double hourlyRate, int hoursWorked) 
		{
			super(name, employeeId);
			this.hourlyRate = hourlyRate;
			this.hoursWorked = hoursWorked;
		}
		@Override
		public double calculatePay() 
		{
			return hourlyRate * hoursWorked;
		}
	}
	private interface Vehicle 
	{
		void move();
	}
	private static class Engine 
	{
		private void start() 
		{
			System.out.println("Engine started");
		}
	}
	private static class Car implements Vehicle 
	{
		private final String name;
		private final Engine engine;
		private Car(String name) 
		{
			this.name = name;
			this.engine = new Engine();
		}
		@Override
		public void move() 
		{
			System.out.println(name + " drives on the road");
		}
		private void startEngine() 
		{
			engine.start();
		}
	}
	private static class Bicycle implements Vehicle 
	{
		private final String name;
		private Bicycle(String name) 
		{
			this.name = name;
		}
		@Override
		public void move() 
		{
			System.out.println(name + " rolls when pedaled");
		}
	}
	private static class Department 
	{
		private final String name;
		private final java.util.List<Employee> members = new java.util.ArrayList<Employee>();
		private Department(String name) 
		{
			this.name = name;
		}
		private void add(Employee employee) 
		{
			members.add(employee);
		}
		private void printMembers() 
		{
			System.out.println(name + " includes " + members.get(0).getName());
		}
	}
	private static class Mentor 
	{
		private final String name;
		private Mentor(String name) 
		{
			this.name = name;
		}
		private void mentor(Employee employee) 
		{
			System.out.println(name + " mentors " + employee.getName());
		}
	}
}