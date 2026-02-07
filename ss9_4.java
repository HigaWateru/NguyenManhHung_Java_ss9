class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
    void sound() {
        System.out.println("Animal is making sound");
    }
}
class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Woof Woof");
    }
    void bark() {
        System.out.println("Bark is parking");
    }
}
public class ss9_4 {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.eat();
        animal.sound();

        if(animal instanceof Dog) {
            Dog dog = (Dog) animal;
            dog.bark();
        }
    }
}
