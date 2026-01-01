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

    // GETTERS
    public boolean getEdited() {
        return edited;
    }

    public double getFitness() {return fitness;}

    public int getAge() {return age;}
}
