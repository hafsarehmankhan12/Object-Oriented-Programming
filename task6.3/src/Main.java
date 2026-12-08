//lab task 1

import java.util.Scanner;
class Person {
    String name;
    String address;
    String phone;
    String email;

    Person(String name, String address, String phone, String email) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }

    void setName(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
    }
}
class Student extends Person {
    String status;

    Student(String name, String address, String phone,
            String email, String status) {
        super(name, address, phone, email);
        this.status = status;
    }

    void display() {
        System.out.println("Student Info");
        super.display();
        System.out.println("Status: " + status);
    }
}
class Employee extends Person {
    String office;
    double salary;
    String dateHired;

    Employee(String name, String address, String phone,
             String email, String office, double salary,
             String dateHired) {

        super(name, address, phone, email);
        this.office = office;
        this.salary = salary;
        this.dateHired = dateHired;
    }

    void display() {
        System.out.println("Employee Info");
        super.display();
        System.out.println("Office: " + office);
        System.out.println("Salary: " + salary);
        System.out.println("Date Hired: " + dateHired);
    }
}

class Faculty extends Employee {
    String officeHours;
    String rank;

    Faculty(String name, String address, String phone,
            String email, String office, double salary,
            String dateHired, String officeHours, String rank) {

        super(name, address, phone, email, office, salary, dateHired);
        this.officeHours = officeHours;
        this.rank = rank;
    }

    void display() {
        System.out.println("Faculty Info");
        super.display();
        System.out.println("Office Hours: " + officeHours);
        System.out.println("Rank: " + rank);
    }
}

class Staff extends Employee {
    String title;

    Staff(String name, String address, String phone,
          String email, String office, double salary,
          String dateHired, String title) {
        super(name, address, phone, email, office, salary, dateHired);
        this.title = title;
    }
    void display() {
        System.out.println("Staff Info");
        super.display();
        System.out.println("Title: " + title);
    }
}
 class one {
    public static void main(String[] args) {

        Student s = new Student(
                "Ali", "Rawalpindi", "03001234567",
                "ali@gmail.com", "cr");

        Employee e = new Employee(
                "Ahmed", "Islamabad", "03111234567",
                "ahmed@gmail.com", "Office 1", 50000,
                "01-01-2024");

        Faculty f = new Faculty(
                "Usman", "Lahore", "03221234567",
                "usman@gmail.com", "Office 2", 80000,
                "01-02-2023", "9  - 12 ", "Professor");

        Staff st = new Staff(
                "Hassan", "Karachi", "03331234567",
                "hassan@gmail.com", "Office 3", 40000,
                "05-03-2022", "coffee boy");
        s.setName("Ali Khan");
        System.out.println("Update Student Name: " + s.getName());
        s.display();
        e.display();
        f.display();
        st.display();
    }
}
//lab task 2

class Publication {
    String title;
    double price;

    void setTitle(String title) {
        this.title = title;
    }

    String getTitle() {
        return title;
    }

    void setPrice(double price) {
        this.price = price;
    }

    double getPrice() {
        return price;
    }

    void display() {
        System.out.println("Title: " + getTitle());
        System.out.println("Price: " + getPrice());
    }
}

class Book extends Publication {
    int pageCount;

    void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    int getPageCount() {
        return pageCount;
    }

    void display() {
        System.out.println("\n Book Info");
        super.display();
        System.out.println("Page Count: " + getPageCount());
    }
}

class Tape extends Publication {
    double playingTime;

    void setPlayingTime(double playingTime) {
        this.playingTime = playingTime;
    }

    double getPlayingTime() {
        return playingTime;
    }

    void display() {
        System.out.println("\nTape Info");
        super.display();
        System.out.println("Playing Time: " + getPlayingTime() + " minutes");
    }
}

 class two {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Book b = new Book();

        System.out.println("Enter Book Details:");

        System.out.print("Enter Title: ");
        b.setTitle(input.nextLine());

        System.out.print("Enter Price: ");
        b.setPrice(input.nextDouble());

        System.out.print("Enter Page Count: ");
        b.setPageCount(input.nextInt());
        Tape t = new Tape();

        input.nextLine();

        System.out.println("\nEnter Tape Details:");

        System.out.print("Enter Title: ");
        t.setTitle(input.nextLine());

        System.out.print("Enter Price: ");
        t.setPrice(input.nextDouble());

        System.out.print("Enter Playing Time in min: ");
        t.setPlayingTime(input.nextDouble());

        b.display();
        t.display();

        input.close();
    }
}



//lab task 3
class Computer
{
    int wordsize, memorysize, storagesize, speed;

    Computer()
    {
        wordsize = 0;
        memorysize = 0;
        storagesize = 0;
        speed = 0;
    }
    Computer(int w, int m, int s, int sp)
    {
        wordsize = w;
        memorysize = m;
        storagesize = s;
        speed = sp;
    }

    void display()
    {
        System.out.println("Word Size: " + wordsize + " bits");
        System.out.println("Memory Size: " + memorysize + " MB");
        System.out.println("Storage Size: " + storagesize + " MB");
        System.out.println("Speed: " + speed + " MHz");
    }
}

class Laptop extends Computer
{
    float length, width, height, weight;
    Laptop()
    {
        super();
        length =0;
        width =0;
        height =0;
        weight = 0;
    }
    Laptop(int w, int m, int s, int sp,
           float l, float wi, float h, float wt)
    {
        super(w, m, s, sp);

        length = l;
        width = wi;
        height = h;
        weight = wt;
    }
    void display()
    {
        super.display();
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Weight: " + weight);
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Laptop l1 = new Laptop(32, 8192, 512000, 3000, 15, 10, 2, 2.5f);

        System.out.println("Laptop Info");
        l1.display();
    }
}

