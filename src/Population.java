import java.sql.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Population holds an arrayList of every single bacteria in the bacterial population (each individual bacteria has their own attributes). There are also population attributes.
 *
 */

public class Population {
    int populationSize;
    int maxGenerations;
    double mutationRate;
    double reproductionProbability; // GENERAL (likely diff from bacteria's indiv attributes) 0 - 1 scale (default is 1.0 because all bacteria reproduce if no selective pressure)
    double deathRate; // probability a bacterium dies per gen
    String inheritanceType;
    int initialEdited; // cannot be changed later
    int numEdited;
    int currGen;
    int maxAge;

    //constants:
    static final double optimalTemp = 25.0;

    //selective pressure factors:
    double temperature; // in celsius
    double nutrientAvailability; // scale of 0.0-1.0 (0 = no nutrients, 1=full)

    // kind of maintains a certain carrying capacity to make it more realistic
    double totalNutrients; // total nutrient units in the environment
    double nutrientPerBacterium; // computed each generation
    double nutrientConsumptionPerBacterium = 1.0; // arbitrary unit


    //list that holds the entire population:
    List<Bacteria> population;

    //when setting a population to be another population;
    public Population(Population pop) {
        this.populationSize = pop.getPopulationSize();
        this.maxGenerations = pop.getMaxGenerations();
        this.mutationRate = pop.getMutationRate();
        this.reproductionProbability = pop.getReproductionProbability();
        this.inheritanceType = pop.getInheritanceType();
        this.initialEdited = pop.getInitialEdited();
        this.currGen = 1;
        this.deathRate = pop.getDeathRate();
        this.temperature = pop.getTemperature();
        this.nutrientAvailability = pop.getNutrientAvailability();
        this.totalNutrients = 1000.0;
        nutrientPerBacterium = Math.min(1.0, (totalNutrients / (populationSize * nutrientConsumptionPerBacterium)) * nutrientAvailability);
        this.maxAge = 10;

        // Initialize population list here
        population = new ArrayList<Bacteria>();
    }

    public Population(String inheritanceType, int populationSize, int maxGenerations, double mutationRate, double reproductionProbability,
                      int initialEdited, double temperature, double nutrientAvailability, double deathRate) {
        this.populationSize = populationSize;
        this.maxGenerations = maxGenerations;
        this.mutationRate = mutationRate;
        this.reproductionProbability = reproductionProbability;
        this.inheritanceType = inheritanceType;
        this.initialEdited = initialEdited;
        this.numEdited = initialEdited;
        this.currGen = 1;
        this.deathRate = deathRate;
        this.temperature = temperature;
        this.nutrientAvailability = nutrientAvailability;
        this.totalNutrients = 1000.0;
        this.maxAge = 10;

        nutrientPerBacterium = Math.min(1.0, (totalNutrients / (populationSize * nutrientConsumptionPerBacterium)) * nutrientAvailability);

        // Initialize population list here
        population = new ArrayList<Bacteria>();
    }

    public void reproduceAndDie() {
        List<Bacteria> nextPopulation = new ArrayList<>();

        int carryingCapacity = 1500;

        double densityFactor = 1.0 - ((double) population.size() / carryingCapacity);
        densityFactor = Math.max(0.0, densityFactor);

        if (!population.isEmpty()) {
            nutrientPerBacterium = Math.min(1.0, totalNutrients / (population.size() * nutrientConsumptionPerBacterium));
        } else {
            nutrientPerBacterium = 1.0;
        }

        double optimalTemp = 25.0; // best temperature for bacteria to thrive in degrees celsius
        double tempImpact = Math.exp(-0.01 * Math.pow(temperature - optimalTemp, 2));
        tempImpact = Math.max(0, tempImpact);

        for (Bacteria b : population) {

            double effectiveDeathRate = deathRate * (1.0 + (1.0 - nutrientPerBacterium));
            effectiveDeathRate *= 1.0 + 0.05 * Math.abs(temperature - optimalTemp);
            double fitnessBasedDeath = deathRate * (1.0 - b.getFitness()); // higher fitness makes death harder

            // 1. Death
            if (Math.random() < fitnessBasedDeath || b.getAge() == maxAge) {
                continue;
            }

            // 2. Survives
            nextPopulation.add(b);

            // 3. Reproduction
            boolean environmentAllows = Math.random() < (reproductionProbability * tempImpact);

            boolean individualAllows = Math.random() < b.getFitness();

            boolean nutrientsAllow = Math.random() < nutrientPerBacterium;

            double combinedReproductionChance =
                    reproductionProbability *
                            tempImpact *
                            b.getFitness() *
                            nutrientPerBacterium *
                            densityFactor;


            if (Math.random() < combinedReproductionChance) { // environmentAllows || individualAllows || nutrientsAllow or Math.random() < combinedReproductionChance
                if (b.getInheritanceType().equals("plasmid")) {
                    // 90% chance the plasmid is inherited
                    boolean childEdited = b.getEdited() && (Math.random() < 0.90);
                    // Slightly boost fitness for plasmid carriers
                    double childFitness = b.getFitness();
                    if (childEdited) {
                        childFitness *= 2;
                    }

                    Bacteria child = new Bacteria(childEdited, childFitness, b.getInheritanceType());
                    nextPopulation.add(child);
                } else if (b.getInheritanceType().equals("chromosomal")){
                    double childFitness = b.getFitness() * 0.95; // slower spread
                    Bacteria child = new Bacteria(b.getEdited(), childFitness, b.getInheritanceType());
                    nextPopulation.add(child);
                }
            }
        }


        population = nextPopulation;
        populationSize = population.size(); // IMPORTANT
    }

//    public void reproduceAndDie() {
//        List<Bacteria> nextPopulation = new ArrayList<>();
//
//        if (!population.isEmpty()) {
//            nutrientPerBacterium = Math.min(1.0, totalNutrients / (population.size() * nutrientConsumptionPerBacterium));
//        } else {
//            nutrientPerBacterium = 1.0;
//        }
//
//        double optimalTemp = 25.0; // best temperature for bacteria to thrive
//        double tempImpact = 1.0 - 0.05 * Math.abs(temperature - optimalTemp);
//        tempImpact = Math.max(0, tempImpact);
//
//        for (Bacteria b : population) {
//
//            double effectiveDeathRate = deathRate * (1.0 - nutrientPerBacterium);
//            effectiveDeathRate *= 1.0 + 0.05 * Math.abs(temperature - optimalTemp); // smaller temp effect
//
//            // 1. Death
//            if (Math.random() < effectiveDeathRate) {
//                continue;
//            }
//
//            nextPopulation.add(b);
//
//            // 3. Reproduction
//            boolean environmentAllows = Math.random() < (reproductionProbability * tempImpact);
//
//            boolean individualAllows = Math.random() < b.getFitness();
//
//            boolean nutrientsAllow = Math.random() < nutrientPerBacterium;
//
//
//            if (environmentAllows && individualAllows && nutrientsAllow) {
//                if (b.getInheritanceType().equals("plasmid")) {
//                    // 70% chance the plasmid is inherited
//                    boolean childEdited = b.getEdited() && (Math.random() < 0.7);
//
//                    // Slightly boost fitness for plasmid carriers
//                    double childFitness = b.getFitness();
//                    if (childEdited) {
//                        childFitness *= 1.1;
//                    }
//
//                    Bacteria child = new Bacteria(childEdited, childFitness, b.getInheritanceType());
//                    nextPopulation.add(child);
//                } else if (b.getInheritanceType().equals("chromosomal")){
//                    double childFitness = b.getFitness() * 0.90; // slower spread (lower fitness)
//                    Bacteria child = new Bacteria(b.getEdited(), childFitness, b.getInheritanceType()); // chromosomal edit always inherits
//                    nextPopulation.add(child);
//                }
//            }
//        }
//
//
//        population = nextPopulation;
//        populationSize = population.size(); // IMPORTANT
//    }



    public void updateEditedCount() {
        numEdited = 0;
        for (Bacteria b : population) {
            if (b.getEdited()) {
                numEdited++;
            }
        }
    }

    public void nextGeneration() {
        applyMutation();
        reproduceAndDie();
        updateEditedCount();

        //updating all bacterium fitness
        for (Bacteria b : population) {
            b.updateFitness(temperature, optimalTemp, nutrientPerBacterium);
            b.incrementAge();
        }

        currGen++;
    }

    public void applyMutation() {
        this.setNumEdited(0);
        for (Bacteria b : population) {
            if (Math.random() < mutationRate) {
                b.switchEdited();
            }

            if (b.getEdited()) {
                updateEditedCount();
            }
        }
    }


    public void initializePopulation() {
        population.clear();

        for (int i = 0; i < populationSize; i++) {
            boolean isEdited = i < initialEdited;
            double fitness = reproductionProbability;

            population.add(new Bacteria(isEdited, fitness, inheritanceType));
        }
    }

    public double calcAverageRepRate() {
        double sum = 0;
        for (Bacteria b : getPopulation()) {
            sum += b.getFitness();
        }
        return sum /getPopulationSize();
    }

    public void add(Bacteria bacteria) {
        population.add(bacteria);
    }


    // GETTERS:
    public int getPopulationSize() { return populationSize; }
    public void setPopulationSize(int populationSize) { this.populationSize = populationSize; }

    public int getMaxGenerations() { return maxGenerations; }
    public void setMaxGenerations(int maxGenerations) { this.maxGenerations = maxGenerations; }

    public double getMutationRate() { return mutationRate; }
    public void setMutationRate(double mutationRate) { this.mutationRate = mutationRate; }

    public double getReproductionProbability() { return reproductionProbability; }
    public void setReproductionProbability(double reproductionProbability) { this.reproductionProbability = reproductionProbability; }

    public String getInheritanceType() { return inheritanceType; }
    public void setInheritanceType(String inheritanceType) { this.inheritanceType = inheritanceType; }

    public int getInitialEdited() { return initialEdited; } // usually no setter because it cannot change

    public int getNumEdited() { return numEdited; }
    public void setNumEdited(int numEdited) { this.numEdited = numEdited; }

    public int getCurrGen() { return currGen; }
    public void setCurrGen(int currGen) { this.currGen = currGen; }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public double getNutrientAvailability() { return nutrientAvailability; }
    public void setNutrientAvailability(double nutrientAvailability) { this.nutrientAvailability = nutrientAvailability; }

    public List<Bacteria> getPopulation() { return population; }
    public void setPopulation(List<Bacteria> population) { this.population = population; }

    public double calcPercentageEdited() {
        if (populationSize == 0) {
            return 0;
        }
        return (double) numEdited / populationSize * 100;

    }

    public void setInitialEdited(int num) {
        initialEdited = num;
    }

    public double getDeathRate() {return deathRate;}


}

