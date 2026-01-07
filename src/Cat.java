class Cat extends Pet {

    public Cat(String name, int age) {
        super(name, age, "Cat");
    }

    @Override
    void makeSound() {
        System.out.println(name + " says: Meow!");
    }

    @Override
    void specialAction() {
        System.out.println(name + " is climbing the sofa!");
        happinessLevel = Math.min(100, happinessLevel + 15);
        energyLevel = Math.max(0, energyLevel - 10);
    }
}
