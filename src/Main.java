import java.util.*;

class Coach {
    String id;
    String type;

    Coach(String id, String type) {
        this.id = id;
        this.type = type;
    }

    public String toString() {
        return id + " - " + type;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Coach> train = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Add Coach");
            System.out.println("2. Remove Coach");
            System.out.println("3. View Train");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Coach ID: ");
                String id = sc.next();

                System.out.print("Enter Type (AC/Sleeper): ");
                String type = sc.next();

                train.add(new Coach(id, type));
                System.out.println("Coach added!");
            }

            else if (choice == 2) {
                System.out.print("Enter Coach ID to remove: ");
                String id = sc.next();

                boolean found = false;

                for (int i = 0; i < train.size(); i++) {
                    if (train.get(i).id.equals(id)) {
                        train.remove(i);
                        found = true;
                        System.out.println("Coach removed!");
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Coach not found!");
                }
            }

            else if (choice == 3) {
                if (train.isEmpty()) {
                    System.out.println("No coaches in train.");
                } else {
                    for (Coach c : train) {
                        System.out.println(c);
                    }
                }
            }

            else if (choice == 4) {
                System.out.println("Exiting...");
                break;
            }

            else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
