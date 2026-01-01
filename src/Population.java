import java.util.ArrayList;
import java.util.List;

/**
 * Population holds an arrayList of every single bacteria in the bacterial population (each individual bacteria has their own attributes). There are also population attributes.
 */

public class Population {
    int populationSize;
    int maxGenerations;
    double mutationRate;
    double reproductionProbability; // GENERAL (likely diff from bacteria's indiv attributes) 0 - 1 scale (default is 1.0 because all bacteria reproduce if no selective pressure)
    String inheritanceType;
    int initialEdited; // cannot be changed later
    int numEdited;
    int currGen;

    //selective pressure factors:
    double temperature; // in celsius
    double nutrientAvailability; // scale of 0.0-1.0 (0 = no nutrients, 1=full)

    //list that holds the entire population:
    List<Bacteria> population;

    public Population(String inheritanceType, int populationSize, int maxGenerations, double mutationRate, double reproductionProbability,
                      int initialEdited, double temperature, double nutrientAvailability) {
        this.populationSize = populationSize;
        this.maxGenerations = maxGenerations;
        this.mutationRate = mutationRate;
        this.reproductionProbability = reproductionProbability;
        this.inheritanceType = inheritanceType;
        this.initialEdited = initialEdited;
        this.numEdited = initialEdited;
        this.currGen = 1;
        this.temperature = temperature;
        this.nutrientAvailability = nutrientAvailability;
        // Initialize population list here

        population = new ArrayList<Bacteria>();
    }

    public void applyMutation() {
        numEdited = 0;
        for (Bacteria b : population) {
            if (Math.random() < mutationRate) {
                b.switchEdited();
            }

            if (b.getEdited()) {
                numEdited++;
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
        return (double) numEdited / populationSize * 100;
    }

}
