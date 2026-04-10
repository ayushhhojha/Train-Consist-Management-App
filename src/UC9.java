import java.util.*;
import java.util.stream.*;

// TrainUnit class
class bogie {
    String name;
    int capacity;

   bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public String toString() {
        return name + " (" + capacity + ")";
    }
}

public class UC9 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create list of train units
        List<TrainUnit> units = new ArrayList<>();
        units.add(new TrainUnit("Sleeper", 72));
        units.add(new TrainUnit("AC Chair", 54));
        units.add(new TrainUnit("Sleeper", 72));
        units.add(new TrainUnit("First Class", 24));
        units.add(new TrainUnit("AC Chair", 54));

        // Group by type (name)
        Map<String, List<TrainUnit>> groupedUnits = units.stream()
                .collect(Collectors.groupingBy(u -> u.name));

        // Display grouped result
        System.out.println("\nGrouped Train Units:");
        for (Map.Entry<String, List<TrainUnit>> entry : groupedUnits.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // Show original list unchanged
        System.out.println("\nOriginal List:");
        System.out.println(units);
    }
}