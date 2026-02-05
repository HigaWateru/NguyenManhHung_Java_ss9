public class ss9_1 {
    public static class Person {
        String name;
        int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        public String toString() {
            return "Person (name='" + name + "', age=" + age + ")";
        }
    }
    public static class Student extends Person {
        String studentId;
        double scoreAvg;

        public Student(String studentId, String name, int age, double scoreAvg) {
            super(name, age);
            this.studentId = studentId;
            this.scoreAvg = scoreAvg;
        }
        public String toString() {
            return "Student (studentId='" + studentId + "', name='" + name + "', age=" + age + ", scoreAvg=" + scoreAvg + ")";
        }
    }
    public static void main(String[] args) {
        Person person = new Person("Nguyen Van A", 30);
        Student student = new Student("SV001", "Nguyen Van B", 20, 8.8);

        System.out.println(person);
        System.out.println(student);
    }
}
