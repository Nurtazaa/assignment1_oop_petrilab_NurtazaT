import java.util.Locale;

public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        if (label == null || label.isBlank()) {
            this.label = "dish";
        } else {
            this.label = label;
        }

        int validCapacity;
        if (capacity >= 1 && capacity <= 100) {
            validCapacity = capacity;
        } else {
            validCapacity = 10;
        }

        this.slots = new Microbe[validCapacity];
        this.count = 0;
        this.tickNumber = 0;
    }

    public String getLabel() {
        return label;
    }

    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }

    public int getCapacity() {
        return slots.length;
    }

    public boolean add(Microbe m) {
        if (m == null || count >= slots.length) {
            return false;
        }
        slots[count] = m;
        count++;
        return true;
    }

    public Microbe get(int index) {
        if (index >= 0 && index < count) {
            return slots[index];
        }
        return null;
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    public int tick() {
        tickNumber++;
        int before = count;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        int addedDaughters = 0;
        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();
            if (daughter != null) {
                if (add(daughter)) {
                    addedDaughters++;
                }
            }
        }

        return addedDaughters;
    }

    public int countAlive() {
        int aliveCount = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }
        return aliveCount;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            Microbe current = slots[i];
            if (current.isAlive()) {
                if (best == null || current.getEnergy() > best.getEnergy()) {
                    best = current;
                }
            }
        }
        return best;
    }

    public double averageEnergy() {
        int aliveCount = 0;
        int sumEnergy = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
                sumEnergy += slots[i].getEnergy();
            }
        }
        if (aliveCount == 0) {
            return 0.0;
        }
        return (double) sumEnergy / aliveCount;
    }

    public int removeDead() {
        int writeIndex = 0;
        int removed = 0;

        for (int readIndex = 0; readIndex < count; readIndex++) {
            Microbe current = slots[readIndex];
            if (current.isAlive()) {
                slots[writeIndex] = current;
                writeIndex++;
            } else {
                removed++;
            }
        }

        for (int i = writeIndex; i < count; i++) {
            slots[i] = null;
        }

        count = writeIndex;
        return removed;
    }

    public void printReport() {
        System.out.println(label + " | tick " + tickNumber
                + " | alive: " + countAlive()
                + " | count: " + count
                + " | capacity: " + slots.length);
        for (int i = 0; i < count; i++) {
            System.out.println("  " + slots[i]);
        }
    }

    @Override
    public String toString() {
        String avgFormatted = String.format(Locale.US, "%.1f", averageEnergy());
        return label + ": " + count + "/" + slots.length + " microbes, "
                + countAlive() + " alive, avg energy " + avgFormatted;
    }
}
