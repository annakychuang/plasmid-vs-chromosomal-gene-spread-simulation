public class Bacteria {
    private boolean edited; // true = edited, false == unedited
    private double fitness; // INDIVIDUAL reproduction probability
    private String inheritanceType; // "plasmid" or "chromosomal"
    private int age;
    private double baseFitness;

    // MUTATION WILL BE A LOGIC/EFFECT not an attribute b/c
    // in the simulation the mutation will be a random change in the "bacteria's genome."
    // so, it will randomly (if the mutation hits THIS bacteria) switch from edited to unedited or vice versa

    public Bacteria(boolean edited, double fitness, String inheritanceType) {
        this.edited = edited;
        this.fitness = fitness;
        this.baseFitness = fitness;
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
        // Temperature effect: small penalty if away from optimal
        double tempEffect = Math.exp(-0.01 * Math.pow(temperature - optimalTemp, 2));
        tempEffect = Math.max(0.0, tempEffect); // cannot be negative

        // Nutrient effect: more nutrients → higher fitness
        double nutrientEffect = nutrientPerBacterium; // 0 = starving, 1 = ideal

        // Fitness is recalculated each generation based on baseFitness
        this.fitness = baseFitness * tempEffect * nutrientEffect;

        // Optional: slightly boost edited bacteria
        if (edited) {
            this.fitness *= 1.05; // 5% fitness boost for edited
        }

        // Clamp to [0,1] to avoid impossible probabilities
        this.fitness = Math.min(1.0, Math.max(0.0, this.fitness));
    }

    // GETTERS
    public boolean getEdited() {
        return edited;
    }

    public double getFitness() {return fitness;}

    public int getAge() {return age;}

    public String getInheritanceType() {return inheritanceType;}
}
