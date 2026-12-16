public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        // 1. Normal cases
        Microbe m1 = new Microbe("Nurtaza", "E.coli", 60, 1.5);
        check("normal microbe creation", m1.getName().equals("Nurtaza")
                && m1.getSpecies().equals("E.coli")
                && m1.getEnergy() == 60
                && m1.getSize() == 1.5
                && m1.getGeneration() == 1
                && m1.isAlive());

        check("normal eat increases energy", m1.eat(20) && m1.getEnergy() == 80);

        Microbe daughter = m1.divide();
        check("normal division creates gen 2 and splits energy", daughter != null
                && m1.getEnergy() == 40
                && daughter.getEnergy() == 40
                && daughter.getGeneration() == 2
                && daughter.getName().equals("Nurtaza-g2"));

        // 2. Boundary cases
        Microbe edge = new Microbe("Edge", "Coccus", 100, 0.5);
        check("boundary max energy and min size", edge.getEnergy() == 100 && edge.getSize() == 0.5);
        check("boundary metabolism for size 0.5 is 2", edge.metabolism() == 2);
        check("boundary eat caps at 100 without overflow", edge.eat(Integer.MAX_VALUE) && edge.getEnergy() == 100);

        PetriDish smallDish = new PetriDish("Small", 1);
        check("boundary dish capacity 1 allows one add and rejects second",
                smallDish.add(new Microbe("A", "S1")) && !smallDish.add(new Microbe("B", "S1")));

        // 3. Invalid cases
        Microbe bad = new Microbe("   ", "", 500, Double.NaN);
        check("invalid constructor values fall back to defaults", bad.getName().equals("microbe")
                && bad.getSpecies().equals("unknown")
                && bad.getEnergy() == 50
                && bad.getSize() == 1.0);

        check("invalid setName and setSize are rejected", !bad.setName("") && !bad.setSize(15.0));
        check("invalid eat (negative food) is rejected", !bad.eat(-10) && bad.getEnergy() == 50);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}