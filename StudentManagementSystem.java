package Project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.Scanner;

// Student Class (Model)
class Student {
	private int id;
	private String name;
	private int age;
	private String course;
	private double marks;

	public Student(int id, String name, int age, String course, double marks) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.course = course;
		this.marks = marks;
	}

	// Getters & Setters
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public double getMarks() {
		return marks;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}

	@Override
	public String toString() {
		return id + "\t" + name + "\t" + age + "\t" + course + "\t" + marks;
	}
}

// Main Class
public class StudentManagementSystem {

	static ArrayList<Student> students = new ArrayList<>();
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		int choice;

		do {
			System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
			System.out.println("1. Add Student");
			System.out.println("2. View All Students");
			System.out.println("3. Update Student");
			System.out.println("4. Delete Student");
			System.out.println("5. Search Student by ID");
			System.out.println("6. Sort Students by Name");
			System.out.println("7. Sort Students by Marks");
			System.out.println("8. Count Total Students");
			System.out.println("9. Exit");
			System.out.print("Enter your choice: ");

			try {
				choice = sc.nextInt();

				switch (choice) {
				case 1 -> addStudent();
				case 2 -> viewStudents();
				case 3 -> updateStudent();
				case 4 -> deleteStudent();
				case 5 -> searchStudent();
				case 6 -> sortByName();
				case 7 -> sortByMarks();
				case 8 -> countStudents();
				case 9 -> System.out.println("Thank You! Exiting...");
				default -> System.out.println("Invalid choice!");
				}

			} catch (InputMismatchException e) {
				System.out.println("Please enter a valid number!");
				sc.next(); // clear buffer
				choice = 0;
			}

		} while (choice != 9);
	}

	// Add Student
	static void addStudent() {
		try {
			System.out.print("Enter ID: ");
			int id = sc.nextInt();

			for (Student s : students) {
				if (s.getId() == id) {
					System.out.println("Student ID already exists!");
					return;
				}
			}

			sc.nextLine(); // clear buffer
			System.out.print("Enter Name: ");
			String name = sc.nextLine();

			System.out.print("Enter Age: ");
			int age = sc.nextInt();

			sc.nextLine();
			System.out.print("Enter Course: ");
			String course = sc.nextLine();

			System.out.print("Enter Marks: ");
			double marks = sc.nextDouble();

			students.add(new Student(id, name, age, course, marks));
			System.out.println("Student Added Successfully!");

		} catch (InputMismatchException e) {
			System.out.println("Invalid input! Try again.");
			sc.next();
		}
	}

	// View Students
	static void viewStudents() {
		if (students.isEmpty()) {
			System.out.println("No student records found.");
			return;
		}

		System.out.println("\nID\tName\tAge\tCourse\tMarks");
		System.out.println("--------------------------------------");
		for (Student s : students) {
			System.out.println(s);
		}
	}

	// Update Student
	static void updateStudent() {
		System.out.print("Enter Student ID to update: ");
		int id = sc.nextInt();

		for (Student s : students) {
			if (s.getId() == id) {
				sc.nextLine();
				System.out.print("Enter new Name: ");
				s.setName(sc.nextLine());

				System.out.print("Enter new Age: ");
				s.setAge(sc.nextInt());

				sc.nextLine();
				System.out.print("Enter new Course: ");
				s.setCourse(sc.nextLine());

				System.out.print("Enter new Marks: ");
				s.setMarks(sc.nextDouble());

				System.out.println("Student Updated Successfully!");
				return;
			}
		}
		System.out.println("Student not found!");
	}

	// Delete Student
	static void deleteStudent() {
		System.out.print("Enter Student ID to delete: ");
		int id = sc.nextInt();

		for (Student s : students) {
			if (s.getId() == id) {
				students.remove(s);
				System.out.println("Student Deleted Successfully!");
				return;
			}
		}
		System.out.println("Student not found!");
	}

	// Search Student
	static void searchStudent() {
		System.out.print("Enter Student ID to search: ");
		int id = sc.nextInt();

		for (Student s : students) {
			if (s.getId() == id) {
				System.out.println("\nID\tName\tAge\tCourse\tMarks");
				System.out.println(s);
				return;
			}
		}
		System.out.println("Student not found!");
	}

	// Sort by Name
	static void sortByName() {
		students.sort(Comparator.comparing(Student::getName));
		System.out.println("Students sorted by name.");
	}

	// Sort by Marks
	static void sortByMarks() {
		students.sort(Comparator.comparingDouble(Student::getMarks).reversed());
		System.out.println("Students sorted by marks (descending).");
	}

	// Count Students
	static void countStudents() {
		System.out.println("Total Students: " + students.size());
	}
}
