public class Bacteria {
    private boolean edited; // true = edited, false == unedited
    private double fitness; // INDIVIDUAL reproduction probability
    private String inheritanceType; // "plasmid" or "chromosomal"
    private int age;


    // MUTATION WILL BE A LOGIC/EFFECT not an attribute b/c
    // in the simulation the mutation will be a random change in the "bacteria's genome."
    // so, it will randomly (if the mutation hits THIS bacteria) switch from edited to unedited or vice versa

    public Bacteria(boolean edited, double fitness, String inheritanceType) {
        this.edited = edited;
        this.fitness = fitness;
        this.inheritanceType = inheritanceType;
        this.age = 0;
    }

    public void switchEdited() {
        edited = !edited;
    }

    public void incrementAge() {
        age++;
    }

    public void updateFitness(double temperature, double optimalTemp, double nutrientPerBacterium) {
        // Temperature effect: linear effect for being away from optimal
        double tempEffect = 1.0 - 0.05 * Math.abs(temperature - optimalTemp);
        tempEffect = Math.max(0, tempEffect);

        // Nutrient effect
        double nutrientEffect = nutrientPerBacterium; // 0 = starving, 1 = full


        // Update fitness
        this.fitness = fitness * tempEffect * nutrientEffect;
    }

    // GETTERS
    public boolean getEdited() {
        return edited;
    }

    public double getFitness() {return fitness;}

    public int getAge() {return age;}

    public String getInheritanceType() {return inheritanceType;}
}
