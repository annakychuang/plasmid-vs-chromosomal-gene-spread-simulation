import jdk.swing.interop.SwingInterOpUtils;

import java.util.*;

public class Simulation {


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the inheritance type you want to simulate (plasmid / chromosomal): ");
        String inheritanceType = in.next();

        // Initialize a population
        Population pop = new Population(
                inheritanceType,
                1000,
                50,
                0.01,
                1.0,
                50,
                25, 1.0);

        printMetrics(pop);

//        pop.initializePopulation();
//
//        System.out.println();
//
//        printPopulation(pop);

        pop.initializePopulation();
        printPopulation(pop);

        pop.applyMutation();
        System.out.println("\nAFTER MUTATION:\n");
        printPopulation(pop);
        printMetrics(pop);


    }

    public static void printPopulation(Population pop) {
        List<Bacteria> population = pop.getPopulation();
        int total = population.size();
        int maxColumns = 50; // adjust this to fit your window width
        int columns = Math.min(total, maxColumns); // number of columns
        int rows = (int) Math.ceil((double) total / columns);

        for (int i = 0; i < total; i++) {
            Bacteria b = population.get(i);
            System.out.print(b.getEdited() ? "1 " : "0 ");

            // Newline at the end of each row
            if ((i + 1) % columns == 0) {
                System.out.println();
            }
        }

        // Optional: final newline if last row is incomplete
        if (total % columns != 0) {
            System.out.println();
        }
    }



    public static void printMetrics(Population pop) {
        System.out.println("METRICS: SIMULATING -> " + pop.getInheritanceType() + " gene edit spread in bacterial population.\n");
        System.out.println("1 -> has edit; 0 -> unedited");
        System.out.println("Population size: " + pop.getPopulationSize());
        System.out.println("Initial edited: " + pop.getInitialEdited());
        System.out.println("Current Gen #: " + pop.getCurrGen());
        System.out.printf("Percentage Edited: %.2f%%\n", pop.calcPercentageEdited());
        System.out.println();
        System.out.println("ADJUSTABLE PARAMETERS:");
        System.out.println("Max generation to run: " + pop.getMaxGenerations());
        System.out.println("Reproduction rate: " + pop.getReproductionProbability());
        System.out.println("Mutation rate: " + pop.getMutationRate());
        System.out.println("Selective pressures:");
        System.out.println("Temperature (°C): " + pop.getTemperature());
        System.out.println("Nutrient Availability Index: " + pop.getNutrientAvailability());
        System.out.println();
        System.out.println("COMMANDS: you MUST pause the simulation before changing any parameters");
        System.out.println("maxGen [x]");
        System.out.println("repRate [x]");
        System.out.println("mutRate [x]");
        System.out.println("temp [x]");
        System.out.println("na [x]");
        System.out.println("pause");
        System.out.println("resume");
        System.out.println("restart");
        System.out.println(">");

        System.out.println("TYPE \"PLAY\" TO START SIMULATION");
    }


    public static double calcPercentage(double part, double whole) {
        return part/whole * 100;
    }
}
