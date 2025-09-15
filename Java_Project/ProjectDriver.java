
//Student: Ryan Jacob Chanson
// 08/12/2025

 
import java.util.*;
import java.io.*;


// This will help for the exceptions for the ids

class IdException extends Exception {
	public IdException(String message) {
		super(message);
	}
}


// this is the student class, it's abstract in order to hold the other student types

abstract class Student {
	protected String id;
	protected String name;

	public Student(String id, String name) throws IdException {
		if (!id.matches("[a-zA-Z]{2}\\d{4}")) {
			throw new IdException("Invalid ID format. Must be LLDDDD (e.g. ab1234).");
		}
		this.id = id;
		this.name = name;
	}

	public String getId() { return id; }
	public String getName() { return name; }

	public abstract void printInvoice();
}


// Abstract Graduate Student

abstract class GraduateStudent extends Student {
	public GraduateStudent(String id, String name) throws IdException {
		super(id, name);
	}
}


// Undergraduate Student ---------------------------------------------------------------------------//

class UndergraduateStudent extends Student {
	private boolean isFloridaResident;
	private double gpa;
	private ArrayList<Lecture> courses;

	public UndergraduateStudent(String id, String name, boolean isFloridaResident, double gpa, ArrayList<Lecture> courses) throws IdException {
		super(id, name);
		this.isFloridaResident = isFloridaResident;
		this.gpa = gpa;
		this.courses = courses;
	}

	@Override
	public void printInvoice() {
		double creditRate = isFloridaResident ? 120.25 : 120.25 * 2;
		double total = 0;

		System.out.println("VALENCE COLLEGE");
		System.out.println("ORLANDO FL 10101");
		System.out.println("---------------------");
		System.out.println("Fee Invoice Prepared for Student:");
		System.out.println(id.toUpperCase() + "-" + name.toUpperCase());
		System.out.println("1 Credit Hour = $" + creditRate);
		System.out.println("CRN CR_PREFIX CR_HOURS");

		for (Lecture lec : courses) {
			double cost = lec.getCreditHours() * creditRate;
			total += cost;
			System.out.printf("%s %s %d $ %.2f\n", lec.getCrn(), lec.getPrefix(), lec.getCreditHours(), cost);
		}

		total += 35.0;
		System.out.println("Health & id fees $ 35.00");
		System.out.println("--------------------------------------");
		System.out.printf("$ %.2f\n", total);

		if (gpa >= 3.5 && total > 500) {
			double discount = total * 0.25;
			total -= discount;
			System.out.printf("-$ %.2f\n", discount);
		}

		System.out.println("----------");
		System.out.printf("TOTAL PAYMENTS $ %.2f\n", total);
	}
}


// MS Student ---------------------------------------------------------------------------//


class MsStudent extends GraduateStudent {
	private ArrayList<Lecture> courses;

	public MsStudent(String id, String name, ArrayList<Lecture> courses) throws IdException {
		super(id, name);
		this.courses = courses;
	}

	@Override
	public void printInvoice() {
		double creditRate = 300.0;
		double total = 0;

		System.out.println("VALENCE COLLEGE");
		System.out.println("ORLANDO FL 10101");
		System.out.println("---------------------");
		System.out.println("Fee Invoice Prepared for Student:");
		System.out.println(id.toUpperCase() + "-" + name.toUpperCase());
		System.out.println("1 Credit Hour = $" + creditRate);
		System.out.println("CRN CR_PREFIX CR_HOURS");

		for (Lecture lec : courses) {
			double cost = lec.getCreditHours() * creditRate;
			total += cost;
			System.out.printf("%s %s %d $ %.2f\n", lec.getCrn(), lec.getPrefix(), lec.getCreditHours(), cost);
		}

		total += 35.0;
		System.out.println("Health & id fees $ 35.00");
		System.out.println("--------------------------------------");
		System.out.printf("TOTAL PAYMENTS $ %.2f\n", total);
	}
}


// PhD Student ---------------------------------------------------------------------------//


class PhdStudent extends GraduateStudent {
	private String advisor;
	private String researchSubject;
	private ArrayList<Lab> labs;

	public PhdStudent(String id, String name, String advisor, String researchSubject, ArrayList<Lab> labs) throws IdException {
		super(id, name);
		this.advisor = advisor;
		this.researchSubject = researchSubject;
		this.labs = labs;
	}

	@Override
	public void printInvoice() {
		double total = 0;
		double researchFee = 700;

		System.out.println("VALENCE COLLEGE");
		System.out.println("ORLANDO FL 10101");
		System.out.println("---------------------");
		System.out.println("Fee Invoice Prepared for Student:");
		System.out.println(id.toUpperCase() + "-" + name.toUpperCase());
		System.out.println();
		System.out.println(name + "'s research subject: " + researchSubject);

		if (labs.size() >= 3) {
			total = 35.0; // health fee only
		} else if (labs.size() == 2) {
			total = (researchFee / 2.0) + 35.0;
		} else {
			total = researchFee + 35.0;
		}

		System.out.println("RESEARCH");
		System.out.println(researchSubject + " $ -" + researchFee);
		System.out.println("Health & id fees $ 35.00");
		System.out.println("--------------------------------------");
		System.out.printf("Total Payments $ %.2f\n", total);
	}
}


// Main Driver ---------------------------------------------------------------------------//


public class ProjectDriver {
	private static ArrayList<Student> students = new ArrayList<>();
	private static ArrayList<Lecture> lectures = new ArrayList<>();

	public static void main(String[] args) {
		loadLectures();

		Scanner sc = new Scanner(System.in);
		while (true) {
			try {
				System.out.println("\n---------------------------------------------------");
				System.out.println("Main Menu");
				System.out.println("1 : Student Management");
				System.out.println("2 : Course Management");
				System.out.println("0 : Exit");
				System.out.print("Enter your selection: ");

				String choice = sc.nextLine().trim();

				if (choice.equals("1")) {
					studentMenu(sc);
				} else if (choice.equals("2")) {
					courseMenu(sc);
				} else if (choice.equals("0")) {
					System.out.println("Take Care!");
					break;
				} else {
					System.out.println("Invalid selection. Try again.");
				}
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	// ----------------- Student Menu -----------------//
	private static void studentMenu(Scanner sc) {
		while (true) {
			System.out.println("\nStudent Management Menu:");
			System.out.println("A - Add a Student");
			System.out.println("B - Delete a Student");
			System.out.println("C - Print Fee Invoice");
			System.out.println("D - Print List of Students");
			System.out.println("X - Back to Main Menu");
			System.out.print("Enter your selection: ");

			String choice = sc.nextLine().trim().toUpperCase();

			try {
				switch (choice) {
					case "A":
						addStudent(sc);
						break;
					case "B":
						deleteStudent(sc);
						break;
					case "C":
						printInvoice(sc);
						break;
					case "D":
						printStudentList();
						break;
					case "X":
						return;
					default:
						System.out.println("Invalid selection.");
				}
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	// ----------------- Course Menu ----------------- //
	private static void courseMenu(Scanner sc) {
		while (true) {
			System.out.println("\nCourse Management Menu:");
			System.out.println("A - Search for a class or lab");
			System.out.println("B - Delete a class");
			System.out.println("C - Add a lab to a class");
			System.out.println("X - Back to Main Menu");
			System.out.print("Enter your selection: ");

			String choice = sc.nextLine().trim().toUpperCase();

			switch (choice) {
				case "A":
					System.out.print("Enter the Class/Lab Number: ");
					String num = sc.nextLine().trim();
					searchClassOrLab(num);
					break;
				case "B":
					System.out.print("Enter the Class Number to delete: ");
					String del = sc.nextLine().trim();
					deleteClass(del);
					break;
				case "C":
					System.out.println("Feature not fully implemented yet (add lab).");
					break;
				case "X":
					return;
				default:
					System.out.println("Invalid selection.");
			}
		}
	}

	// ----------------- Student Functions ----------------- // 
	private static void addStudent(Scanner sc) throws IdException {
		System.out.print("Enter Student’s ID: ");
		String id = sc.nextLine().trim();

		for (Student s : students) {
			if (s.getId().equalsIgnoreCase(id)) {
				throw new IdException("Invalid id format or ID already exists");
			}
		}

		System.out.print("Student Type (PhD, MS or Undergrad): ");
		String type = sc.nextLine().trim().toUpperCase();

		System.out.print("Enter Student’s Name: ");
		String name = sc.nextLine().trim();

		if (type.equals("UNDERGRAD")) {
			System.out.print("Is Florida resident (true/false): ");
			boolean res = Boolean.parseBoolean(sc.nextLine().trim());

			System.out.print("Enter GPA: ");
			double gpa = Double.parseDouble(sc.nextLine().trim());

			ArrayList<Lecture> courses = new ArrayList<>();
			System.out.print("Enter course CRNs (comma separated): ");
			String[] crns = sc.nextLine().split(",");
			for (String c : crns) {
				Lecture lec = findLecture(c.trim());
				if (lec != null) courses.add(lec);
			}

			students.add(new UndergraduateStudent(id, name, res, gpa, courses));
			System.out.println("[ " + name + " ] added!");

		} else if (type.equals("MS")) {
			ArrayList<Lecture> courses = new ArrayList<>();
			System.out.print("Enter course CRNs (comma separated): ");
			String[] crns = sc.nextLine().split(",");
			for (String c : crns) {
				Lecture lec = findLecture(c.trim());
				if (lec != null) courses.add(lec);
			}

			students.add(new MsStudent(id, name, courses));
			System.out.println("[ " + name + " ] added!");

		} else if (type.equals("PHD")) {
			System.out.print("Enter Advisor: ");
			String advisor = sc.nextLine().trim();
			System.out.print("Enter Research Subject: ");
			String subject = sc.nextLine().trim();

			ArrayList<Lab> labs = new ArrayList<>();
			System.out.print("Enter lab CRNs (comma separated): ");
			String[] labCrns = sc.nextLine().split(",");
			for (String c : labCrns) {
				// Fake lab if not found
				labs.add(new Lab(c.trim(), "RMA-UNK"));
			}

			students.add(new PhdStudent(id, name, advisor, subject, labs));
			System.out.println("[ " + name + " ] added!");
		}
	}

	private static void deleteStudent(Scanner sc) {
		System.out.print("Enter Student’s ID: ");
		String id = sc.nextLine().trim();
		students.removeIf(s -> s.getId().equalsIgnoreCase(id));
		System.out.println("Student deleted if existed.");
	}

	private static void printInvoice(Scanner sc) {
		System.out.print("Enter Student’s ID: ");
		String id = sc.nextLine().trim();
		for (Student s : students) {
			if (s.getId().equalsIgnoreCase(id)) {
				s.printInvoice();
				return;
			}
		}
		System.out.println("No student found.");
	}

	private static void printStudentList() {
		System.out.println("PhD Students");
		System.out.println("------------");
		for (Student s : students) if (s instanceof PhdStudent) System.out.println("- " + s.getName());

		System.out.println("MS Students");
		System.out.println("------------");
		for (Student s : students) if (s instanceof MsStudent) System.out.println("- " + s.getName());

		System.out.println("Undergraduate Students");
		System.out.println("------------");
		for (Student s : students) if (s instanceof UndergraduateStudent) System.out.println("- " + s.getName());
	}

	// ----------------- Course Functions ----------------- //
	private static void searchClassOrLab(String num) {
		Lecture lec = findLecture(num);
		if (lec != null) {
			System.out.println("[ " + lec + " ]");
			return;
		}
		System.out.println("[ ]");
	}

	private static void deleteClass(String num) {
		Lecture lec = findLecture(num);
		if (lec != null) {
			lectures.remove(lec);
			System.out.println("[ " + lec + " ] deleted!");
		} else {
			System.out.println("No such class.");
		}
	}

	// ----------------- Helpers ----------------- //
	private static Lecture findLecture(String crn) {
		for (Lecture l : lectures) {
			if (l.getCrn().equals(crn)) return l;
		}
		return null;
	}

	private static void loadLectures() {
		try {
			Scanner scanner = new Scanner(new File("lec.txt"));
			ArrayList<Lecture> list = new ArrayList<>();
			String line = "";
			String[] lectureItems;
			Lecture lecture = null;
			boolean skipLine = false;
			boolean oneMorePass = false;

			while (scanner.hasNextLine() || oneMorePass) {
				if (!skipLine) {
					line = scanner.nextLine();
				}
				oneMorePass = false;
				lectureItems = line.split(",");

				if (lectureItems.length > 2) {
					LectureType type = LectureType.GRAD;
					if (lectureItems[3].equalsIgnoreCase("Undergraduate"))
						type = LectureType.UNDERGRAD;

					if (lectureItems[4].equalsIgnoreCase("ONLINE")) {
						skipLine = false;
						lecture = new Lecture(lectureItems[0], lectureItems[1], lectureItems[2], type, LectureMode.ONLINE,
								Integer.parseInt(lectureItems[5]));
					} else {
						LectureMode mode = LectureMode.F2F;
						if (lectureItems[4].equalsIgnoreCase("MIXED")) mode = LectureMode.MIXED;

						boolean hasLabs = lectureItems[6].equalsIgnoreCase("YES");
						if (hasLabs) {
							skipLine = true;
							ArrayList<Lab> labList = new ArrayList<>();
							while (scanner.hasNextLine()) {
								line = scanner.nextLine();
								if (line.length() > 15) {
									if (!scanner.hasNextLine()) oneMorePass = true;
									break;
								}
								String[] labItems = line.split(",");
								Lab lab = new Lab(labItems[0], labItems[1]);
								labList.add(lab);
							}
							lecture = new Lecture(lectureItems[0], lectureItems[1], lectureItems[2], type, mode, lectureItems[5], hasLabs,
									Integer.parseInt(lectureItems[7]), labList);
						} else {
							skipLine = false;
							lecture = new Lecture(lectureItems[0], lectureItems[1], lectureItems[2], type, mode, lectureItems[5], hasLabs,
									Integer.parseInt(lectureItems[7]));
						}
					}
				}
				if (lecture != null) list.add(lecture);
			}
			lectures = list;
		} catch (Exception e) {
			System.out.println("Error loading lectures: " + e.getMessage());
		}
	}
}
