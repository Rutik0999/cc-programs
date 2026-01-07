class Dog extends Pet {

    public Dog(String name, int age) {
        super(name, age, "Dog");
    }

    @Override
    void makeSound() {
        System.out.println(name + " says: Woof Woof!");
    }

    @Override
    void specialAction() {
        System.out.println(name + " is fetching the ball!");
        happinessLevel = Math.min(100, happinessLevel + 20);
        energyLevel = Math.max(0, energyLevel - 15);
    }
}
