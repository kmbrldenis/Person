public class Person2 {

    public static void main(String[] args) {
        Person human1;
        human1 = new Person("Kimberly", 27);

        System.out.println("Name: " + human1.name);
        System.out.println("Age: " + human1.age);

        System.out.println("Country: " + Person.country);
    }
}
