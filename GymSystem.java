package caseStudy;
import java.util.*;
public class GymSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        gym gym = new gym();
        FileManager fm = new FileManager();
        while (true) {
            System.out.println("\n===== GYM MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Member");
            System.out.println("2. Assign Plan");
            System.out.println("3. View Members");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    member m = new member(id, name, age);
                    gym.addMember(m);
                    fm.writeToFile(id + "," + name + "," + age);
                    System.out.println("Member Added Successfully!");
                    break;
                case 2:
                    if (gym.getMembers().isEmpty()) {
                        System.out.println("No members available!");
                        break;
                    }
                    System.out.print("Enter Member ID: ");
                    int searchId = sc.nextInt();
                    member selected = null;
                    for (member mem : gym.getMembers()) {
                        if (mem.memberId == searchId) {
                            selected = mem;
                            break;
                        }
                    }

                    if (selected == null) {
                        System.out.println("Member not found!");
                        break;
                    }

                    System.out.print("Enter Goal (bulk/cut/weightloss): ");
                    String goal = sc.next();
                    plan p = new plan(101, goal);
                    System.out.print("Assign via Trainer? (yes/no): ");
                    String option = sc.next();
                    if (option.equalsIgnoreCase("yes")) {
                        trainer t = new trainer(1, "Arjun", "Fitness");
                        t.suggestPlan(selected, p);
                    } else {
                        selected.assignPlan(p, false);
                        System.out.println("Plan assigned without trainer.");
                    }

                    break;

                case 3:
                    gym.showMembers();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
 