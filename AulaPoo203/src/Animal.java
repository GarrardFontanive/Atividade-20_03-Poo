public class Animal {
    private String Species;

    public Animal(String species) {
        Species = species;
    }

    public String getSpecies() {
        return Species;
    }

    public void setSpecies(String species) {
        Species = species;
    }
    public class Dog extends Animal{
        public Dog(String species) {
            super(species);
        }
    }

    public class Cat extends Animal{
        public Cat(String species) {
            super(species);
        }
    }
}
