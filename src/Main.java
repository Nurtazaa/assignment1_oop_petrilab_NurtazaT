public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("LabDish", 20);

        Microbe invalid = new Microbe("", "E.coli", 500, -3.0);
        System.out.println("Invalid input microbe: " + invalid);
        dish.add(invalid);

        Microbe m1 = new Microbe("Nurtaza", "E.coli", 85, 1.5);
        Microbe m2 = new Microbe("Alpha", "E.coli", 60, 1.0);
        Microbe m3 = new Microbe("Beta", "Bacillus", 70, 2.0);
        Microbe m4 = new Microbe("Gamma", "Bacillus", 40, 2.5);
        Microbe m5 = new Microbe("Delta", "E.coli", 30, 3.0);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        for (int t = 1; t <= 18; t++) {
            if (t == 1 || t == 2) {
                dish.feedAll(25);
            }
            int born = dish.tick();
            System.out.println("Tick " + t + " finished, daughters added: " + born);
            dish.printReport();
            int removed = dish.removeDead();
            if (removed > 0) {
                System.out.println("Removed dead: " + removed);
            }
        }

        System.out.println("=== SUMMARY ===");
        System.out.println(dish);
        Microbe strongest = dish.strongest();
        System.out.println("Strongest: " + (strongest != null ? strongest : "none"));
        System.out.println("Average energy: " + dish.averageEnergy());
    }
}