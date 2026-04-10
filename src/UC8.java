import java.util.*;
import java.util.stream.*;

// TrainUnit class (generic name)
class TrainUnit {
    String name;
    int capacity;

    TrainUnit(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public String toString() {
        return name + " - Capacity: " + capacity;
    }
}

public class UC8 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create list of train units
        List<TrainUnit> units = new ArrayList<>();
        units.add(new TrainUnit("Sleeper", 72));
        units.add(new TrainUnit("AC Chair", 54));
        units.add(new TrainUnit("First Class", 24));

        // Filter units with capacity > 60
        List<TrainUnit> filteredUnits = units.stream()
                .filter(u -> u.capacity > 60)
                .collect(Collectors.toList());

        // Display filtered units
        System.out.println("\nFiltered Units (Capacity > 60):");
        for (TrainUnit u : filteredUnits) {
            System.out.println(u);
        }

        // Original list remains unchanged
        System.out.println("\nOriginal Unit List:");
        for (TrainUnit u : units) {
            System.out.println(u);
        }
    }
}