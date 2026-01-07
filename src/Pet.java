abstract class Pet {
    protected String name;
    protected int age;
    protected int hungerLevel;
    protected int happinessLevel;
    protected int healthLevel;
    protected int energyLevel;
    protected String species;

    public Pet(String name, int age, String species) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.hungerLevel = 50;
        this.happinessLevel = 50;
        this.healthLevel = 80;
        this.energyLevel = 70;
    }

    // Common concrete methods
    public void eat() {
        hungerLevel = Math.max(0, hungerLevel - 20);
        energyLevel = Math.min(100, energyLevel + 10);
        System.out.println(name + " is eating. Hunger now: " + hungerLevel);
    }

    public void sleep() {
        energyLevel = 100;
        hungerLevel = Math.min(100, hungerLevel + 10);
        System.out.println(name + " is sleeping. Energy restored!");
    }

    public void play() {
        happinessLevel = Math.min(100, happinessLevel + 15);
        energyLevel = Math.max(0, energyLevel - 10);
        hungerLevel = Math.min(100, hungerLevel + 10);
        System.out.println(name + " is playing and looks happier!");
    }

    // Abstract methods
    abstract void makeSound();

    abstract void specialAction();

    public void showStatus() {
        System.out.println("----- " + species + " Status -----");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Hunger: " + hungerLevel);
        System.out.println("Happiness: " + happinessLevel);
        System.out.println("Health: " + healthLevel);
        System.out.println("Energy: " + energyLevel);
        System.out.println("-----------------------------");
    }
}
