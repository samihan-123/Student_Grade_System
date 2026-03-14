package com.grade;

import java.util.Scanner;

// ═══════════════════════════════════════════════════════════════
//  STUDENT GRADE MANAGEMENT SYSTEM
//  Concepts Used:
//  - if, if-else, if-else-if
//  - switch
//  - while, do-while, for, for-each
//  - break, continue, return
// ═══════════════════════════════════════════════════════════════

public class main {

	// ── ANSI Color Codes ──────────────────────────────────────
	static final String RESET = "\u001B[0m";
	static final String RED = "\u001B[31m";
	static final String GREEN = "\u001B[32m";
	static final String YELLOW = "\u001B[33m";
	static final String BLUE = "\u001B[34m";
	static final String PURPLE = "\u001B[35m";
	static final String CYAN = "\u001B[36m";
	static final String BOLD = "\u001B[1m";

	static Scanner sc = new Scanner(System.in);

	// ── Student Data Arrays (no ArrayList - only arrays) ──────
	static String[] names = new String[100];
	static int[] ids = new int[100];
	static double[] maths = new double[100];
	static double[] science = new double[100];
	static double[] english = new double[100];
	static double[] history = new double[100];
	static double[] computer = new double[100];
	static double[] totalMarks = new double[100];
	static double[] percentage = new double[100];
	static String[] grades = new String[100];
	static String[] remarks = new String[100];
	static int count = 0; // total students
	static int nextId = 1; // auto increment ID

	// ── Subject Names ─────────────────────────────────────────
	static String[] subjects = { "Maths", "Science", "English", "History", "Computer" };

	// ═════════════════════════════════════════════════════════
	// MAIN METHOD
	// ═════════════════════════════════════════════════════════
	public static void main(String[] args) {

		printBanner();

		// ── while loop: keeps menu running until user exits ───
		boolean running = true;

		while (running) {

			printMenu();

			int choice = getIntInput("  Enter your choice: ", 0, 7);

			// ── switch: navigate to correct feature ───────────
			switch (choice) {
			case 1:
				addStudent();
				break;
			case 2:
				viewAllStudents();
				break;
			case 3:
				searchStudent();
				break;
			case 4:
				updateStudent();
				break;
			case 5:
				deleteStudent();
				break;
			case 6:
				showToppers();
				break;
			case 7:
				showStatistics();
				break;
			case 0:
				print("\n  Goodbye! Thanks For Visiting!\n", GREEN);
				running = false; // exit while loop
				break;
			default:
				print("  Invalid choice!\n", RED);
			}
		}

		sc.close();
	}

	// ═════════════════════════════════════════════════════════
	// FEATURE 1 — ADD STUDENT
	// Concepts: for loop, if-else, do-while (validation)
	// ═════════════════════════════════════════════════════════
	public static void addStudent() {

		printHeader("ADD NEW STUDENT");

		// ── if: check if array is full ────────────────────────
		if (count >= 100) {
			print("  Cannot add more than 100 students!\n", RED);
			pressEnter();
			return; // return: exit method early
		}

		String name = getStringInput("  Enter Student Name : ");

		// ── Store marks in local array ────────────────────────
		double[] marks = new double[5];

		System.out.println(YELLOW + "\n  Enter marks (0 to 100) for each subject:\n" + RESET);

		// ── for loop: get marks for all 5 subjects ────────────
		for (int i = 0; i < subjects.length; i++) {
			marks[i] = getDoubleInput("    " + subjects[i] + " : ", 0, 100);
		}

		// ── Store in parallel arrays ──────────────────────────
		ids[count] = nextId;
		names[count] = name;
		maths[count] = marks[0];
		science[count] = marks[1];
		english[count] = marks[2];
		history[count] = marks[3];
		computer[count] = marks[4];

		// ── Calculate total and percentage ────────────────────
		totalMarks[count] = marks[0] + marks[1] + marks[2] + marks[3] + marks[4];
		percentage[count] = totalMarks[count] / 5.0;

		// ── if-else-if: calculate grade ───────────────────────
		grades[count] = calculateGrade(percentage[count]);
		remarks[count] = calculateRemark(percentage[count]);

		count++; // increase student count
		nextId++; // increase ID counter

		print("\n  Student Added Successfully!\n", GREEN);
		displayStudentCard(count - 1);
		pressEnter();
	}

	// ═════════════════════════════════════════════════════════
	// FEATURE 2 — VIEW ALL STUDENTS
	// Concepts: for loop, if-else, continue
	// ═════════════════════════════════════════════════════════
	public static void viewAllStudents() {

		printHeader("ALL STUDENTS");

		// ── if: check if no students ──────────────────────────
		if (count == 0) {
			print("  No students found! Add students first.\n", RED);
			pressEnter();
			return;
		}

		// ── Table Header ──────────────────────────────────────
		System.out.println(CYAN + BOLD);
		System.out.println("  +------+----------------------+--------+----------+-------+");
		System.out.println("  |  ID  |  Name                | Total  |    %     | Grade |");
		System.out.println("  +------+----------------------+--------+----------+-------+");
		System.out.print(RESET);

		// ── for loop: display each student row ────────────────
		for (int i = 0; i < count; i++) {

			// ── continue: skip deleted/empty entries ──────────
			if (names[i] == null || names[i].equals("")) {
				continue;
			}

			// ── if-else-if: color based on grade ──────────────
			String color;
			if (grades[i].equals("A+") || grades[i].equals("A")) {
				color = GREEN;
			} else if (grades[i].equals("B") || grades[i].equals("C")) {
				color = YELLOW;
			} else if (grades[i].equals("D") || grades[i].equals("E")) {
				color = PURPLE;
			} else {
				color = RED;
			}

			System.out.printf("  | %-4d | %-20s | %6.1f | %7.2f%% | " + color + "%-5s" + RESET + " |\n", ids[i],
					names[i], totalMarks[i], percentage[i], grades[i]);
		}

		System.out.println(CYAN + "  +------+----------------------+--------+----------+-------+" + RESET);
		System.out.println(YELLOW + "  Total Students: " + count + RESET);
		pressEnter();
	}

	// ═════════════════════════════════════════════════════════
	// FEATURE 3 — SEARCH STUDENT
	// Concepts: while loop, for loop, if-else, break
	// ═════════════════════════════════════════════════════════
	public static void searchStudent() {

		printHeader("SEARCH STUDENT");

		if (count == 0) {
			print("  No students found!\n", RED);
			pressEnter();
			return;
		}

		System.out.println(YELLOW + "  Search by:" + RESET);
		System.out.println("   1. Student ID");
		System.out.println("   2. Student Name");
		int choice = getIntInput("  Enter choice: ", 1, 2);

		int foundIndex = -1; // -1 means not found

		// ── switch: choose search type ────────────────────────
		switch (choice) {

		case 1:
			int searchId = getIntInput("  Enter Student ID: ", 1, 99999);

			// ── for loop + break: stop when found ─────────
			for (int i = 0; i < count; i++) {
				if (ids[i] == searchId) {
					foundIndex = i;
					break; // break: no need to check further
				}
			}
			break;

		case 2:
			String searchName = getStringInput("  Enter Student Name: ");

			// ── for loop + break: search by name ──────────
			for (int i = 0; i < count; i++) {
				if (names[i] != null && names[i].equalsIgnoreCase(searchName)) {
					foundIndex = i;
					break; // break: found, stop loop
				}
			}
			break;
		}

		// ── if-else: show result or error ─────────────────────
		if (foundIndex != -1) {
			print("\n  Student Found!\n", GREEN);
			displayStudentCard(foundIndex);
		} else {
			print("\n  Student not found!\n", RED);
		}

		pressEnter();
	}

	// ═════════════════════════════════════════════════════════
	// FEATURE 4 — UPDATE STUDENT
	// Concepts: for loop, switch, if-else, break
	// ═════════════════════════════════════════════════════════
	public static void updateStudent() {

		printHeader("UPDATE STUDENT");

		if (count == 0) {
			print("  No students found!\n", RED);
			pressEnter();
			return;
		}

		int id = getIntInput("  Enter Student ID to update: ", 1, 99999);
		int foundIndex = findIndexById(id);

		// ── if-else: student found or not ─────────────────────
		if (foundIndex == -1) {
			print("  Student not found!\n", RED);
			pressEnter();
			return;
		}

		print("  Found: " + names[foundIndex] + "\n", GREEN);

		System.out.println(YELLOW + "\n  What to update?" + RESET);
		System.out.println("   1. Name only");
		System.out.println("   2. Marks only");
		System.out.println("   3. Both Name and Marks");

		int choice = getIntInput("  Enter choice: ", 1, 3);

		// ── switch: handle update type ────────────────────────
		switch (choice) {

		case 1:
			names[foundIndex] = getStringInput("  Enter new name: ");
			break;

		case 2:
			updateMarks(foundIndex);
			break;

		case 3:
			names[foundIndex] = getStringInput("  Enter new name: ");
			updateMarks(foundIndex);
			break;
		}

		// ── Recalculate after update ──────────────────────────
		totalMarks[foundIndex] = maths[foundIndex] + science[foundIndex] + english[foundIndex] + history[foundIndex]
				+ computer[foundIndex];
		percentage[foundIndex] = totalMarks[foundIndex] / 5.0;
		grades[foundIndex] = calculateGrade(percentage[foundIndex]);
		remarks[foundIndex] = calculateRemark(percentage[foundIndex]);

		print("\n  Student updated successfully!\n", GREEN);
		displayStudentCard(foundIndex);
		pressEnter();
	}

	// ── Helper: update marks using for loop ───────────────────
	static void updateMarks(int index) {
		double[] marks = new double[5];
		System.out.println(YELLOW + "\n  Enter new marks:" + RESET);

		// ── for loop: get all 5 subject marks ─────────────────
		for (int i = 0; i < subjects.length; i++) {
			marks[i] = getDoubleInput("    " + subjects[i] + " : ", 0, 100);
		}

		maths[index] = marks[0];
		science[index] = marks[1];
		english[index] = marks[2];
		history[index] = marks[3];
		computer[index] = marks[4];
	}

	// ═════════════════════════════════════════════════════════
	// FEATURE 5 — DELETE STUDENT
	// Concepts: for loop, if-else, switch
	// ═════════════════════════════════════════════════════════
	public static void deleteStudent() {

		printHeader("DELETE STUDENT");

		if (count == 0) {
			print("  No students found!\n", RED);
			pressEnter();
			return;
		}

		int id = getIntInput("  Enter Student ID to delete: ", 1, 99999);
		int foundIndex = findIndexById(id);

		if (foundIndex == -1) {
			print("  Student not found!\n", RED);
			pressEnter();
			return;
		}

		System.out.println(YELLOW + "  Delete student: " + names[foundIndex] + " ?" + RESET);
		System.out.println("   1. Yes   2. No");
		int confirm = getIntInput("  Choice: ", 1, 2);

		// ── if-else: confirm deletion ─────────────────────────
		if (confirm == 1) {

			// ── for loop: shift array left after deletion ─────
			for (int i = foundIndex; i < count - 1; i++) {
				ids[i] = ids[i + 1];
				names[i] = names[i + 1];
				maths[i] = maths[i + 1];
				science[i] = science[i + 1];
				english[i] = english[i + 1];
				history[i] = history[i + 1];
				computer[i] = computer[i + 1];
				totalMarks[i] = totalMarks[i + 1];
				percentage[i] = percentage[i + 1];
				grades[i] = grades[i + 1];
				remarks[i] = remarks[i + 1];
			}

			count--; // decrease count
			print("  Student deleted successfully!\n", GREEN);

		} else {
			print("  Delete cancelled.\n", YELLOW);
		}

		pressEnter();
	}

	// ═════════════════════════════════════════════════════════
	// FEATURE 6 — SHOW TOPPERS
	// Concepts: for loop, for-each, if-else, switch
	// ═════════════════════════════════════════════════════════
	public static void showToppers() {

		printHeader("TOPPERS LIST");

		if (count == 0) {
			print("  No students found!\n", RED);
			pressEnter();
			return;
		}

		// ── Find topper and lowest using for loop ─────────────
		int topperIndex = 0;
		int lowestIndex = 0;

		for (int i = 1; i < count; i++) {
			if (percentage[i] > percentage[topperIndex]) {
				topperIndex = i;
			}
			if (percentage[i] < percentage[lowestIndex]) {
				lowestIndex = i;
			}
		}

		// ── Count grade distribution using for loop + switch ──
		int aPlus = 0, a = 0, b = 0, c = 0, d = 0, e = 0, f = 0;

		for (int i = 0; i < count; i++) {

			// ── switch: count each grade ───────────────────────
			switch (grades[i]) {
			case "A+":
				aPlus++;
				break;
			case "A":
				a++;
				break;
			case "B":
				b++;
				break;
			case "C":
				c++;
				break;
			case "D":
				d++;
				break;
			case "E":
				e++;
				break;
			case "F":
				f++;
				break;
			}
		}

		// ── Display Topper ────────────────────────────────────
		System.out.println(GREEN + BOLD + "\n  TOP SCORER" + RESET);
		displayStudentCard(topperIndex);

		// ── Display Lowest ────────────────────────────────────
		System.out.println(RED + BOLD + "\n  LOWEST SCORER" + RESET);
		displayStudentCard(lowestIndex);

		// ── Grade Distribution Bar Chart ──────────────────────
		System.out.println(YELLOW + BOLD + "\n  GRADE DISTRIBUTION\n" + RESET);
		System.out.println(CYAN + "  +--------+---------+----------------------------+" + RESET);
		System.out.println(CYAN + "  | Grade  | Count   | Bar Chart                  |" + RESET);
		System.out.println(CYAN + "  +--------+---------+----------------------------+" + RESET);

		// ── for-each on grade labels array ────────────────────
		String[] gradeLabels = { "A+", "A", "B", "C", "D", "E", "F" };
		int[] gradeCounts = { aPlus, a, b, c, d, e, f };

		for (int i = 0; i < gradeLabels.length; i++) {
			printGradeBar(gradeLabels[i], gradeCounts[i]);
		}

		System.out.println(CYAN + "  +--------+---------+----------------------------+" + RESET);
		pressEnter();
	}

	// ═════════════════════════════════════════════════════════
	// FEATURE 7 — SHOW STATISTICS
	// Concepts: for loop, for-each, if-else
	// ═════════════════════════════════════════════════════════
	public static void showStatistics() {

		printHeader("CLASS STATISTICS");

		if (count == 0) {
			print("  No students found!\n", RED);
			pressEnter();
			return;
		}

		// ── for loop: calculate class stats ───────────────────
		double totalPercent = 0;
		int passCount = 0;
		int failCount = 0;
		double highest = percentage[0];
		double lowest = percentage[0];

		for (int i = 0; i < count; i++) {
			totalPercent += percentage[i];

			// ── if-else: count pass and fail ──────────────────
			if (percentage[i] >= 40) {
				passCount++;
			} else {
				failCount++;
			}

			// ── if: update highest ────────────────────────────
			if (percentage[i] > highest)
				highest = percentage[i];
			if (percentage[i] < lowest)
				lowest = percentage[i];
		}

		double avgPercent = totalPercent / count;

		// ── Subject-wise totals using for loop ────────────────
		double mathTotal = 0, sciTotal = 0, engTotal = 0, hisTotal = 0, comTotal = 0;

		for (int i = 0; i < count; i++) {
			mathTotal += maths[i];
			sciTotal += science[i];
			engTotal += english[i];
			hisTotal += history[i];
			comTotal += computer[i];
		}

		double[] subjectAvgs = { mathTotal / count, sciTotal / count, engTotal / count, hisTotal / count,
				comTotal / count };

		// ── Display Statistics ────────────────────────────────
		System.out.println(CYAN + "  +------------------------------------------+" + RESET);
		System.out.printf("  |  %-22s : %-14d  |\n", "Total Students", count);
		System.out.printf("  |  %-22s : %-13.2f%%  |\n", "Class Average", avgPercent);
		System.out.printf("  |  %-22s : %-13.2f%%  |\n", "Highest Percentage", highest);
		System.out.printf("  |  %-22s : %-13.2f%%  |\n", "Lowest Percentage", lowest);
		System.out.printf(GREEN + "  |  %-22s : %-14d  |\n" + RESET, "Pass Count", passCount);
		System.out.printf(RED + "  |  %-22s : %-14d  |\n" + RESET, "Fail Count", failCount);
		System.out.println(CYAN + "  +------------------------------------------+");
		System.out.println("  |       SUBJECT-WISE AVERAGE               |");
		System.out.println("  +------------------------------------------+" + RESET);

		// ── for loop: display each subject average ────────────
		for (int i = 0; i < subjects.length; i++) {
			String bar = getProgressBar(subjectAvgs[i]);
			System.out.printf("  |  %-10s : %5.1f  %s  |\n", subjects[i], subjectAvgs[i], bar);
		}

		System.out.println(CYAN + "  +------------------------------------------+" + RESET);
		pressEnter();
	}

	// ═════════════════════════════════════════════════════════
	// GRADE CALCULATION
	// Concepts: if-else-if
	// ═════════════════════════════════════════════════════════
	static String calculateGrade(double pct) {
		// ── if-else-if ladder ─────────────────────────────────
		if (pct >= 90)
			return "A+";
		else if (pct >= 80)
			return "A";
		else if (pct >= 70)
			return "B";
		else if (pct >= 60)
			return "C";
		else if (pct >= 50)
			return "D";
		else if (pct >= 40)
			return "E";
		else
			return "F";
	}

	static String calculateRemark(double pct) {
		// ── if-else-if ladder ─────────────────────────────────
		if (pct >= 90)
			return "Outstanding!";
		else if (pct >= 80)
			return "Excellent!";
		else if (pct >= 70)
			return "Very Good!";
		else if (pct >= 60)
			return "Good";
		else if (pct >= 50)
			return "Average";
		else if (pct >= 40)
			return "Below Average";
		else
			return "Fail";
	}

	// ═════════════════════════════════════════════════════════
	// DISPLAY STUDENT CARD
	// Concepts: for loop, if-else
	// ═════════════════════════════════════════════════════════
	static void displayStudentCard(int i) {

		double[] marks = { maths[i], science[i], english[i], history[i], computer[i] };

		// ── if-else-if: grade color ───────────────────────────
		String gradeColor;
		if (grades[i].equals("A+") || grades[i].equals("A")) {
			gradeColor = GREEN;
		} else if (grades[i].equals("B") || grades[i].equals("C")) {
			gradeColor = YELLOW;
		} else {
			gradeColor = RED;
		}

		System.out.println(CYAN + "\n  +------------------------------------------+");
		System.out.printf("  |  Student ID  : %-25d |\n", ids[i]);
		System.out.printf("  |  Name        : %-25s |\n", names[i]);
		System.out.println("  +------------------------------------------+");
		System.out.println("  |  Subject          Marks     Status       |");
		System.out.println("  +------------------------------------------+" + RESET);

		// ── for loop: display each subject and marks ──────────
		for (int j = 0; j < subjects.length; j++) {

			// ── if-else: pass or fail per subject ─────────────
			String status;
			if (marks[j] >= 40) {
				status = GREEN + "Pass" + RESET;
			} else {
				status = RED + "Fail" + RESET;
			}

			System.out.printf("  |  %-12s      %5.1f      %-18s|\n", subjects[j], marks[j], status);
		}

		System.out.println(CYAN + "  +------------------------------------------+");
		System.out.printf("  |  Total Marks : %-25.1f |\n", totalMarks[i]);
		System.out.printf("  |  Percentage  : %-24.2f%%|\n", percentage[i]);
		System.out.printf(gradeColor + "  |  Grade       : %-25s |\n" + RESET, grades[i]);
		System.out.printf("  |  Remark      : %-25s |\n", remarks[i]);
		System.out.println(CYAN + "  +------------------------------------------+" + RESET);
	}

	// ═════════════════════════════════════════════════════════
	// INPUT VALIDATION METHODS
	// Concepts: do-while, if-else
	// ═════════════════════════════════════════════════════════

	// ── do-while: keeps asking until valid int given ──────────
	static int getIntInput(String prompt, int min, int max) {
		int value;
		do {
			System.out.print(CYAN + prompt + RESET);
			try {
				value = Integer.parseInt(sc.nextLine().trim());
				// ── if: valid range check ──────────────────────
				if (value >= min && value <= max) {
					return value;
				} else {
					print("  Enter number between " + min + " and " + max + "\n", RED);
				}
			} catch (NumberFormatException e) {
				print("  Invalid input! Enter a number.\n", RED);
			}
		} while (true); // do-while: retry on invalid input
	}

	// ── do-while: keeps asking until valid double given ───────
	static double getDoubleInput(String prompt, double min, double max) {
		double value;
		do {
			System.out.print(CYAN + prompt + RESET);
			try {
				value = Double.parseDouble(sc.nextLine().trim());
				if (value >= min && value <= max) {
					return value;
				} else {
					print("  Enter marks between " + min + " and " + max + "\n", RED);
				}
			} catch (NumberFormatException e) {
				print("  Invalid input! Enter a number.\n", RED);
			}
		} while (true);
	}

	// ── do-while: keeps asking until non-empty string given ───
	static String getStringInput(String prompt) {
		String input;
		do {
			System.out.print(CYAN + prompt + RESET);
			input = sc.nextLine().trim();
			// ── if: empty check ───────────────────────────────
			if (!input.isEmpty()) {
				return input;
			} else {
				print("  Input cannot be empty!\n", RED);
			}
		} while (true);
	}

	// ═════════════════════════════════════════════════════════
	// HELPER METHODS
	// ═════════════════════════════════════════════════════════

	// ── for loop: find student index by ID ───────────────────
	static int findIndexById(int id) {
		for (int i = 0; i < count; i++) {
			if (ids[i] == id) {
				return i; // return: found, exit immediately
			}
		}
		return -1; // return: not found
	}

	// ── for loop: build progress bar string ──────────────────
	static String getProgressBar(double value) {
		int filled = (int) (value / 10);
		String bar = "";
		for (int i = 0; i < 10; i++) {
			// ── if-else: filled or empty block ────────────────
			if (i < filled) {
				bar = bar + GREEN + "" + RESET;
			} else {
				bar = bar + "";
			}
		}
		return bar;
	}

	// ── for loop: build grade bar ─────────────────────────────
	static void printGradeBar(String grade, int gradeCount) {
		String bar = "";
		for (int i = 0; i < gradeCount; i++) {
			bar = bar + "";
		}
		System.out.printf("  | %-6s | %-7d | %-26s |\n", grade, gradeCount, bar);
	}

	// ── Print colored header ──────────────────────────────────
	static void printHeader(String title) {
		System.out.println();
		System.out.println(PURPLE + BOLD + "  ============================================");
		System.out.println("    " + title);
		System.out.println("  ============================================" + RESET);
		System.out.println();
	}

	// ── Print colored text ────────────────────────────────────
	static void print(String text, String color) {
		System.out.print(color + text + RESET);
	}

	// ── Press enter to continue ───────────────────────────────
	static void pressEnter() {
		System.out.print(YELLOW + "\n  Press Enter to continue..." + RESET);
		sc.nextLine();
	}

	// ── Banner ────────────────────────────────────────────────
	static void printBanner() {
		System.out.println(CYAN + BOLD);
		System.out.println("  +==========================================+");
		System.out.println("  |   STUDENT GRADE MANAGEMENT SYSTEM       |");
		System.out.println("  |        Console Based Java Project        |");
		System.out.println("  |    Using Core Java Concepts Only         |");
		System.out.println("  +==========================================+");
		System.out.println(RESET);
	}

	// ── Menu ──────────────────────────────────────────────────
	static void printMenu() {
		System.out.println(YELLOW + BOLD);
		System.out.println("  +----------------------------------+");
		System.out.println("  |          MAIN MENU               |");
		System.out.println("  +----------------------------------+");
		System.out.println("  |  1.  Add Student                 |");
		System.out.println("  |  2.  View All Students           |");
		System.out.println("  |  3.  Search Student              |");
		System.out.println("  |  4.  Update Student              |");
		System.out.println("  |  5.  Delete Student              |");
		System.out.println("  |  6.  Show Toppers                |");
		System.out.println("  |  7.  Show Statistics             |");
		System.out.println("  |  0.  Exit                        |");
		System.out.println("  +----------------------------------+");
		System.out.print(RESET);
	}
}