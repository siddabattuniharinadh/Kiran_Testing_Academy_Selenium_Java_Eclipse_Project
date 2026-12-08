package com.selenium.pack5;
public class Java2_OOPS 
{
	public static void main(String[] args) 
	{
		System.out.println("Starting Java OOPS walkthrough. Follow each step to see what the program is doing.");
		demonstrateClassAndObject();
		demonstrateBanking();
		demonstrateEmployeePolymorphism();
		demonstrateVehiclePolymorphismAndComposition();
		demonstrateRelationships();
		System.out.println("\nWalkthrough complete.");
	}
	private static void demonstrateClassAndObject() 
	{
		System.out.println("\n=== OOP CONCEPT: Class, object, constructor, and method ===");
		System.out.println("A class is a blueprint. Each 'new Book(...)' below creates a separate object.");
		Book firstBook = new Book("Java Basics");
		Book secondBook = new Book("Object Thinking");
		System.out.println("Now call the same instance method on both objects; each object uses its own title.");
		firstBook.printTitle();
		secondBook.printTitle();
	}
	private static void demonstrateBanking() 
	{
		System.out.println("\n=== OOP CONCEPT: Constructor and encapsulation ===");
		System.out.println("The constructor sets the account's starting data when the object is created.");
		BankAccount account = new BankAccount("Maya", 100.00);
		System.out.println("Encapsulation: balance is private, so change it through deposit() and withdraw().");
		account.deposit(25.00);
		account.withdraw(40.00);
		System.out.println("Read the private balance through getBalance(), rather than accessing the field directly.");
		System.out.println(account);
		System.out.println("Balance through getter: " + account.getBalance());
	}
	private static void demonstrateEmployeePolymorphism() 
	{
		System.out.println("\n=== OOP CONCEPT: Inheritance, abstraction, and runtime polymorphism ===");
		System.out.println("SalariedEmployee extends Employee, so it inherits the shared employee data and behavior.");
		System.out.println("The Employee reference can point to a SalariedEmployee object.");
		Employee employee = new SalariedEmployee("Asha", 101, 5000.00);
		System.out.println("Calling printPay() uses the overridden calculatePay() for the actual object type.");
		employee.printPay();
		System.out.println("HourlyEmployee also extends Employee, but provides its own calculatePay() implementation.");
		System.out.println("The same Employee reference type now points to an HourlyEmployee object.");
		Employee hourlyEmployee = new HourlyEmployee("Noah", 102, 20.00, 10);
		hourlyEmployee.printPay();
		System.out.println("Both child objects increment the shared static employee count in Employee.");
		System.out.println("Employees created: " + Employee.getEmployeeCount());
	}
	private static void demonstrateVehiclePolymorphismAndComposition() 
	{
		System.out.println("\n=== OOP CONCEPT: Interface, polymorphism, and composition ===");
		System.out.println("Car and Bicycle implement Vehicle, so both promise to provide move().");
		Vehicle[] vehicles = { new Car("City car"), new Bicycle("Road bicycle") };
		for (Vehicle vehicle : vehicles) 
		{
			System.out.println("The Vehicle reference contains a " + vehicle.getClass().getSimpleName()
					+ "; Java calls that class's move() implementation.");
			vehicle.move();
		}
		System.out.println("Composition: Car creates and owns its Engine component, then asks it to start.");
		Car car = new Car("Family car");
		car.startEngine();
	}
	private static void demonstrateRelationships() 
	{
		System.out.println("\n=== OOP CONCEPT: Aggregation and association ===");
		System.out.println("Create Employee and Department independently, then add the existing employee to the department.");
		Employee employee = new SalariedEmployee("Lina", 103, 4200.00);
		Department department = new Department("Quality Engineering");
		System.out.println("Aggregation: Department stores a reference to an Employee object created outside it.");
		department.add(employee);
		department.printMembers();
		System.out.println("Association: Mentor uses the Employee reference to perform a mentoring interaction.");
		Mentor mentor = new Mentor("Ravi");
		mentor.mentor(employee);
	}
	private static class Book 
	{
		private final String title;
		private Book(String title) 
		{
			System.out.println("CONSTRUCTOR: Book(String) runs automatically when 'new Book(title)' is used.");
			this.title = title;
			System.out.println("CONSTRUCTOR ACTION: 'this.title = title' stores the argument in this object's field.");
		}
		private void printTitle() 
		{
			System.out.println("INSTANCE METHOD: printTitle() reads the title field belonging to this Book object.");
			System.out.println("Book: " + title);
		}
	}
	private static class BankAccount 
	{
		private final String owner;
		private double balance;
		private BankAccount(String owner, double openingBalance) 
		{
			System.out.println("CONSTRUCTOR: BankAccount(...) runs once when a new account is created.");
			this.owner = owner;
			this.balance = openingBalance;
			System.out.println("CONSTRUCTOR ACTION: initialize this account's owner and opening balance.");
		}
		private double getBalance() 
		{
			System.out.println("getBalance(): returning the private balance without exposing direct field access.");
			return balance;
		}
		private void deposit(double amount) 
		{
			System.out.println("deposit(): requested amount=" + amount + ", current balance=" + balance + ".");
			if (amount <= 0) 
			{
				throw new IllegalArgumentException("Deposit must be positive");
			}
			balance += amount;
			System.out.println("deposit(): updated balance=" + balance + ".");
		}
		private void withdraw(double amount) 
		{
			System.out.println("withdraw(): requested amount=" + amount + ", current balance=" + balance + ".");
			if (amount <= 0 || amount > balance) 
			{
				throw new IllegalArgumentException("Invalid withdrawal amount");
			}
			balance -= amount;
			System.out.println("withdraw(): updated balance=" + balance + ".");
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
			System.out.println("PARENT CONSTRUCTOR: Employee(...) runs for every Employee subclass object.");
			this.name = name;
			this.employeeId = employeeId;
			employeeCount++;
			System.out.println("INHERITANCE: the child constructor called super(...), so shared Employee fields are initialized.");
			System.out.println("Employee base data initialized for " + name + " (ID " + employeeId
					+ "); employee count is now " + employeeCount + ".");
		}
		protected String getName() 
		{
			return name;
		}
		public abstract double calculatePay();
		public void printPay() 
		{
			System.out.println("POLYMORPHISM: Employee.printPay() calls calculatePay(); Java selects the child's override.");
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
			System.out.println("CHILD CONSTRUCTOR: SalariedEmployee extends Employee; super(...) initialized parent data first.");
			this.monthlySalary = monthlySalary;
			System.out.println("CONSTRUCTOR ACTION: store the salary field specific to SalariedEmployee.");
		}
		@Override
		public double calculatePay() 
		{
			System.out.println("METHOD OVERRIDE: SalariedEmployee calculates pay by returning its monthly salary.");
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
			System.out.println("CHILD CONSTRUCTOR: HourlyEmployee extends Employee; super(...) initialized parent data first.");
			this.hourlyRate = hourlyRate;
			this.hoursWorked = hoursWorked;
			System.out.println("CONSTRUCTOR ACTION: store hourly rate and hours, which are specific to HourlyEmployee.");
		}
		@Override
		public double calculatePay() 
		{
			System.out.println("METHOD OVERRIDE: HourlyEmployee calculates pay as hourly rate multiplied by hours worked.");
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
			System.out.println("COMPOSITION: Engine.start() runs on the Engine object owned by Car.");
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
			System.out.println("CONSTRUCTOR + COMPOSITION: created " + name + " and a new Engine it owns.");
		}
		@Override
		public void move() 
		{
			System.out.println("INTERFACE IMPLEMENTATION: Car provides its own version of Vehicle.move().");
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
			System.out.println("CONSTRUCTOR: initialized Bicycle name to " + name + ".");
		}
		@Override
		public void move() 
		{
			System.out.println("INTERFACE IMPLEMENTATION: Bicycle provides its own version of Vehicle.move().");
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
			System.out.println("CONSTRUCTOR: created Department named " + name + ".");
		}
		private void add(Employee employee) 
		{
			System.out.println("AGGREGATION ACTION: Department stores a reference to " + employee.getName() + ".");
			members.add(employee);
		}
		private void printMembers() 
		{
			System.out.println("Department.printMembers(): reading the employee reference stored in the list.");
			System.out.println(name + " includes " + members.get(0).getName());
		}
	}
	private static class Mentor 
	{
		private final String name;
		private Mentor(String name) 
		{
			this.name = name;
			System.out.println("CONSTRUCTOR: created Mentor named " + name + ".");
		}
		private void mentor(Employee employee) 
		{
			System.out.println("ASSOCIATION ACTION: Mentor uses " + employee.getName() + "'s reference for this interaction.");
			System.out.println(name + " mentors " + employee.getName());
		}
	}
}