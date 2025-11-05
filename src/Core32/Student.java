package Core32;

public class Student {
    public void showFullName(String pFullName) {
        System.out.println(" Full name: " + pFullName);
    }

    public void showInfo(int age, String address, String country) {
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
        System.out.println("Country: " + country);
    }

    //1.viet method truyen vao firstname, lastname va in
    public void showName(String firstName, String lastName) {
        System.out.println("firstName: " + firstName);
        System.out.println("lastName: " + lastName);
    }

    //2.viet method truyen vao firstname, lastname va in ra fullname
    public void showDetailName(String firstName, String lastName) {
//      System.out.println("Detail Name: " + firstName + lastName);
        String fullName = firstName + " " + lastName;
        System.out.println("Full Name: " + fullName);
    }

}
