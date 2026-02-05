public class ss9_2 {
    public static class Animal {
        public void sound() {
            System.out.println("Chua phat ra am thanh");
        }
    }
    public static class Dog extends Animal {
        @Override
        public void sound() {
            System.out.println("Woof Woof");
        }
    }
    public static class Cat extends Animal {
        @Override
        public void sound() {
            System.out.println("Meow Meow");
        }
    }
    public static void main(String[] args) {
        Animal myDog = new Dog();
        Animal myCat = new Cat();

        myDog.sound();
        myCat.sound();
    }
}
