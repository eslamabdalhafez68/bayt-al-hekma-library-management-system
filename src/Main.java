import java.util.Scanner;

public class Main {
    static Library library = new Library();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int option = -1;

        while (option != 0) {
            System.out.println("\n1. Add item");
            System.out.println("2. Register member");
            System.out.println("3. Display items");
            System.out.println("4. Display members");
            System.out.println("5. Borrow item");
            System.out.println("6. Return item");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.next();
                continue;
            }
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    addItemMenu();
                    break;
                case 2:
                    registerMemberMenu();
                    break;
                case 3:
                    library.displayItems();
                    break;
                case 4:
                    library.displayMembers();
                    break;
                case 5:
                    borrowMenu();
                    break;
                case 6:
                    returnMenu();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Wrong option.");
            }
        }
    }

    static void addItemMenu() {
        System.out.print("Type (1-Book, 2-Magazine, 3-DVD): ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            sc.next();
            return;
        }
        int type = sc.nextInt();
        sc.nextLine();

        if (type < 1 || type > 3) {
            System.out.println("Wrong type.");
            return;
        }

        System.out.print("Item ID: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid ID.");
            sc.next();
            return;
        }
        int id = sc.nextInt();
        sc.nextLine();

        if (id <= 0) {
            System.out.println("ID must be positive.");
            return;
        }

        System.out.print("Title: ");
        String title = sc.nextLine();
        if (title.trim().isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }

        LibraryItem item = null;

        if (type == 1) {
            System.out.print("Author: ");
            String author = sc.nextLine();
            if (author.trim().isEmpty()) {
                System.out.println("Author cannot be empty.");
                return;
            }
            item = new Book(id, title, author);
        } else if (type == 2) {
            System.out.print("Issue Number: ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid issue number.");
                sc.next();
                return;
            }
            int issue = sc.nextInt();
            sc.nextLine();
            if (issue <= 0) {
                System.out.println("Issue must be positive.");
                return;
            }
            item = new Magazine(id, title, issue);
        } else if (type == 3) {
            System.out.print("Duration (minutes): ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid duration.");
                sc.next();
                return;
            }
            int duration = sc.nextInt();
            sc.nextLine();
            if (duration <= 0) {
                System.out.println("Duration must be positive.");
                return;
            }
            item = new DVD(id, title, duration);
        }

        if (library.addItem(item)) {
            System.out.println("Added: " + item.getSummary());
        }
    }

    static void registerMemberMenu() {
        System.out.print("Type (1-Student, 2-Teacher): ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            sc.next();
            return;
        }
        int type = sc.nextInt();
        sc.nextLine();

        if (type != 1 && type != 2) {
            System.out.println("Wrong type.");
            return;
        }

        System.out.print("Member ID: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid ID.");
            sc.next();
            return;
        }
        int id = sc.nextInt();
        sc.nextLine();

        if (id <= 0) {
            System.out.println("ID must be positive.");
            return;
        }

        System.out.print("Name: ");
        String name = sc.nextLine();
        if (name.trim().isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        Member member = null;

        if (type == 1) {
            System.out.print("Grade (1-12): ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid grade.");
                sc.next();
                return;
            }
            int grade = sc.nextInt();
            sc.nextLine();
            if (grade < 1 || grade > 12) {
                System.out.println("Grade must be 1 to 12.");
                return;
            }
            member = new Student(id, name, grade);
        } else {
            System.out.print("Department: ");
            String dept = sc.nextLine();
            if (dept.trim().isEmpty()) {
                System.out.println("Department cannot be empty.");
                return;
            }
            member = new Teacher(id, name, dept);
        }

        if (library.registerMember(member)) {
            System.out.println("Registered: " + member.getSummary());
        }
    }

    static void borrowMenu() {
        System.out.print("Member ID: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid ID.");
            sc.next();
            return;
        }
        int memberId = sc.nextInt();

        System.out.print("Item ID: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid ID.");
            sc.next();
            return;
        }
        int itemId = sc.nextInt();
        sc.nextLine();

        if (library.borrowItem(memberId, itemId)) {
            System.out.println("Borrowed successfully.");
        }
    }

    static void returnMenu() {
        System.out.print("Member ID: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid ID.");
            sc.next();
            return;
        }
        int memberId = sc.nextInt();

        System.out.print("Item ID: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid ID.");
            sc.next();
            return;
        }
        int itemId = sc.nextInt();

        System.out.print("Late days: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid days.");
            sc.next();
            return;
        }
        int days = sc.nextInt();
        sc.nextLine();

        double fee = library.returnItem(memberId, itemId, days);
        if (fee >= 0) {
            System.out.printf("Returned. Fee: EGP %.2f\n", fee);
        }
    }
}
