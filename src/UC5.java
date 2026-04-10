import java.util.*;

public class UC5 {

    public static void main(String[] args) {

        // Welcome message
        System.out.println("=== Train Consist Management App ===");

        // Create LinkedHashSet for train formation
        LinkedHashSet<String> train = new LinkedHashSet<>();

        // Add bogies
        train.add("Engine");
        train.add("Sleeper");
        train.add("Cargo");
        train.add("Guard");

        // Add duplicate bogie (will be ignored)
        train.add("Sleeper");

        // Display final train formation
        System.out.println("\nFinal Train Formation:");
        System.out.println(train);
    }
}
