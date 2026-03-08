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
                0.005,
                1.0,
                50,
                25, 1.0, 0.2);

        prompt(pop);
        pop.initializePopulation();
        System.out.println("Use the following commands to change any parameters before the simulation runs->");

        //play(pop); // for visual simulation


        // logging data (only prints results of the mean values of each asset after running the same scenario n# times) --> probably 1000 times?
        playLogData(100, pop);


        //keep this
        System.out.println("\n=========================================");
        System.out.println("SIMULATION ENDED!! ");
    }

    public static void playLogData(int runs, Population templatePop) {

        Scanner in = new Scanner(System.in);
        while (true) {
            printMetricsAndParameters(templatePop);
            printCommands();
            String command = in.next();
            if (command.equals("play")) {
                break;
            } else if (command.equals("quit")) {
                running = false;
                break;
            } else if (command.equals("maxGen")) {
                templatePop.setMaxGenerations(in.nextInt());
            } else if (command.equals("mutRate")) {
                templatePop.setMutationRate(in.nextDouble());
            } else if (command.equals("temp")) {
                templatePop.setTemperature(in.nextDouble());
            } else if (command.equals("na")) {
                templatePop.setNutrientAvailability(in.nextDouble());
            } else {
                break;
            }
        }

        ArrayList<Double> finalPercents = new ArrayList<>();
        ArrayList<Integer> fixationTimes = new ArrayList<>();
        ArrayList<Integer> endingPopSizes = new ArrayList<>();
        int extinctionCount = 0;
        int fixationCount = 0;

        for (int i = 0; i < runs; i++) {
            Population pop = new Population(templatePop);
            pop.initializePopulation();

            int fixationGen = runSimulationForLogData(pop, pop.getMaxGenerations());
            double finalPercent = pop.calcPercentageEdited();

            //tracking ending pop size
            endingPopSizes.add(pop.getPopulationSize());
            if (pop.getPopulationSize() == 0) {
                extinctionCount++;
            }

            finalPercents.add(finalPercent);

            // fixation check (when numEdited is approx 100% of pop)
            if (finalPercent >= 90.0) {
                fixationCount++;
                fixationTimes.add(fixationGen);
            }
        }

        // mean
        double sum = 0;
        for (double p : finalPercents) {
            sum += p;
        }
        double mean = sum / finalPercents.size();

        // standard deviation -> gives insights on reliability of genetic edits (how predictable the outcome is)
        double varianceSum = 0;
        for (double p : finalPercents) {
            varianceSum += Math.pow(p - mean, 2);
        }
        double stdDev = Math.sqrt(varianceSum / finalPercents.size());

        // fixation rate -> what percentage of tests come out to be 100% edited (gene completely wins over what percentage of the time?)
        double fixationRate = (double) fixationCount / runs * 100.0;

        //avg time to fixation -> how effective is this method in general?
        double avgFixTime = -1;
        if (!fixationTimes.isEmpty()) {
            int timeSum = 0;
            for (int t : fixationTimes) timeSum += t;
            avgFixTime = (double) timeSum / fixationTimes.size();
        }

        //avg ending population size
        double popSum = 0;
        for (int s : endingPopSizes) {
            popSum += s;
        }
        double avgEndingPop = popSum / endingPopSizes.size();

        // printing result data
        System.out.println("==========================================");
        System.out.println("RESULTS AFTER " + runs + " RUNS:");
        System.out.printf("Mean final %% edited: %.3f%%\n", mean);
        System.out.printf("Standard deviation: %.3f\n", stdDev);
        System.out.printf("Fixation rate: %.3f%%\n", fixationRate);
        if (avgFixTime >= 0) {
            System.out.printf("Avg generations to fixation: %.2f\n", avgFixTime);
        } else {
            System.out.println("No fixation events observed.");
        }
        System.out.println("Extinction runs: " + extinctionCount);
        System.out.printf("Average ending population size: %.2f\n", avgEndingPop);
        System.out.println("==========================================\n");
    }

    public static void play(Population pop) {
        Scanner in = new Scanner(System.in);
        while (running) {
            while (true) {
                printMetricsAndParameters(pop);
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
                System.out.println("\n=========================================");
                System.out.println("END OF RUN");
                System.out.println("=========================================\n");
            }
        }

        // do the command processing stuff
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

    public static int runSimulationForLogData(Population pop, int generations) {
        for (int i = pop.getCurrGen(); i <= generations; i++) {
            pop.nextGeneration();
            if (pop.calcPercentageEdited() >= 90.0) {
                return i; // fixation reached and returns the value
            }
        }
        return -1;
    }

    public static void runSimulation(Population pop, int generations) {
        for (int i = pop.getCurrGen(); i <= generations; i++) {
            System.out.println("\n=========================================");
            System.out.println("GENERATION " + pop.getCurrGen());
            System.out.println("=========================================\n");
            printOnlyMetrics(pop);
            printPopulation(pop);

            pop.nextGeneration();
        }
    }

    public static void prompt(Population pop) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the population size: ");
        pop.setPopulationSize(in.nextInt());
        System.out.print("Enter the # initial edited: ");
        int edited = in.nextInt();
        pop.setNumEdited(edited);
        pop.setInitialEdited(edited);

        System.out.print("Enter the # of generations to run: ");
        pop.setMaxGenerations(in.nextInt());
    }

    public static void printOnlyMetrics(Population pop) {
        System.out.println("METRICS: SIMULATING -> " + pop.getInheritanceType() + " gene edit spread in bacterial population.\n");
        System.out.println("Population size: " + pop.getPopulationSize());
        System.out.println("Initial edited: " + pop.getInitialEdited());
        System.out.printf("Percentage Edited: %.3f%%\n", pop.calcPercentageEdited());
        System.out.printf("Average Reproduction rate: %.3f%%\n", pop.calcAverageRepRate());
        System.out.println();
    }

    public static void printMetricsAndParameters(Population pop) {
        System.out.println("METRICS: SIMULATING -> " + pop.getInheritanceType() + " gene edit spread in bacterial population.\n");
        System.out.println("Population size: " + pop.getPopulationSize());
        System.out.println("Initial edited: " + pop.getInitialEdited());
        System.out.printf("Percentage Edited: %.3f%%\n", pop.calcPercentageEdited());
        System.out.printf("Average Reproduction rate: %.3f%%\n", pop.calcAverageRepRate());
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
