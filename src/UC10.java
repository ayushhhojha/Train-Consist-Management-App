import java.util.*;
import java.util.stream.*;

// TrainUnit class
class boogie {
    String name;
    int capacity;

    boogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public String toString() {
        return name + " (" + capacity + ")";
    }
}

public class UC10 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create list of train units
        List<TrainUnit> units = new ArrayList<>();
        units.add(new TrainUnit("Sleeper", 72));
        units.add(new TrainUnit("AC Chair", 54));
        units.add(new TrainUnit("First Class", 24));

        // Calculate total capacity using stream
        int totalCapacity = units.stream()
                .map(u -> u.capacity)          // extract capacity
                .reduce(0, Integer::sum);      // sum all values

        // Display result
        System.out.println("\nTotal Seating Capacity: " + totalCapacity);

        // Original list remains unchanged
        System.out.println("\nOriginal List:");
        System.out.println(units);
    }
}
