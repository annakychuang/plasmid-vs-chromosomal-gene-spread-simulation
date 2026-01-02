public class Testing {
    public static void main(String[] args) {
        Population pop = new Population(
                "plasmid", // or "chromosomal" to test separately
                20,        // small population
                10,        // few generations
                0.01,      // mutation rate
                1.0,       // reproduction probability
                5,         // initially edited
                25, 1.0, 0.2
        );

        pop.initializePopulation();
        Simulation.runSimulation(pop, pop.getMaxGenerations());
    }


}
