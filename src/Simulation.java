import jdk.swing.interop.SwingInterOpUtils;

import java.util.*;

public class Simulation {

    static boolean running = true;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the inheritance type you want to simulate (plasmid / chromosomal): ");
        String inheritanceType = in.next();

        // Initialize a population
        Population pop = new Population(
                inheritanceType,
                1000,
                50,
                0.01,
                1.0,
                50,
                25, 1.0, 0.2);

        prompt(pop);
        pop.initializePopulation();
        System.out.println("Use the following commands to change any parameters before the simulation runs->");

        while (running) {
            while (true) {
                printMetrics(pop);
                printCommands();
                String command = in.next();
                if (command.equals("play")) {
                    break;
                } else if (command.equals("quit")) {
                    running = false;
                    break;
                } else if (command.equals("maxGen")) {
                    pop.setMaxGenerations(in.nextInt());
                } else if (command.equals("mutRate")) {
                    pop.setMutationRate(in.nextDouble());
                } else if (command.equals("temp")) {
                    pop.setTemperature(in.nextDouble());
                } else if (command.equals("na")) {
                    pop.setNutrientAvailability(in.nextDouble());
                } else {
                    break;
                }
            }
            if (running) {
                runSimulation(pop, pop.getMaxGenerations());
            }
        }

        // do the command processing stuff

        System.out.println("\n=========================================");
        System.out.println("SIMULATION ENDED!! ");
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

    public static void runSimulation(Population pop, int generations) {
        for (int i = pop.getCurrGen(); i <= generations; i++) {
            System.out.println("\n=========================================");
            System.out.println("GENERATION " + pop.getCurrGen());
            System.out.println("=========================================\n");
            printMetrics(pop);
            printPopulation(pop);

            pop.nextGeneration();
        }
    }

    public static void prompt(Population pop) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the population size: ");
        pop.setPopulationSize(in.nextInt());
        System.out.print("Enter the # initial edited: ");
        pop.setNumEdited(in.nextInt());
        System.out.print("Enter the # of generations to run: ");
        pop.setMaxGenerations(in.nextInt());
    }

    public static void printMetrics(Population pop) {
        System.out.println("METRICS: SIMULATING -> " + pop.getInheritanceType() + " gene edit spread in bacterial population.\n");
        System.out.println("Population size: " + pop.getPopulationSize());
        System.out.println("Initial edited: " + pop.getInitialEdited());
        System.out.printf("Percentage Edited: %.2f%%\n", pop.calcPercentageEdited());
        System.out.printf("Average Reproduction rate: %.2f%%\n", pop.calcAverageRepRate());
        System.out.println();
        System.out.println("PARAMETERS:");
        System.out.println("Max generation to run: " + pop.getMaxGenerations());
        System.out.println("Mutation rate: " + pop.getMutationRate());
        System.out.println("Selective pressures:");
        System.out.println("Temperature (°C): " + pop.getTemperature());
        System.out.println("Nutrient Availability Index: " + pop.getNutrientAvailability());
        System.out.println();
        //System.out.println("pause");
        //System.out.println("resume");
        //System.out.println("restart");
        System.out.println(">");

        // System.out.println("TYPE \"PLAY\" TO START SIMULATION");
    }

    public static void printCommands() {
        System.out.println();
        System.out.println("COMMANDS: (Once ready, type \"play\")");
        System.out.println("maxGen [x]");
        //System.out.println("repRate [x]"); technically can't be changed because its based of other factors that automatically change it. otherwise too much variance
        System.out.println("mutRate [x]");
        System.out.println("temp [x]");
        System.out.println("na [x]");
        System.out.println("quit");
        System.out.println(">");
    }

    public static double calcPercentage(double part, double whole) {
        return part/whole * 100;
    }
}
