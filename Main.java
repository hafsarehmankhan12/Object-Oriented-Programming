
public class Main {

    // Lab Task 1: Student Class
    static class Student {
        private int studentId;
        private String name;
        private String department;
        private String email;
        private double cgpa;

        public Student(int studentId, String name,
                       String department, String email,
                       double cgpa) {
            this.studentId = studentId;
            this.name = name;
            this.department = department;
            this.email = email;
            this.cgpa = cgpa;
        }

        public void displayInfo() {
            System.out.println("Student ID: " + studentId);
            System.out.println("Name: " + name);
            System.out.println("Department: " + department);
            System.out.println("Email: " + email);
            System.out.println("CGPA: " + cgpa);
        }

        public void enrollCourse(String course) {
            System.out.println(name + " enrolled in " + course);
        }

        public void attendClass() {
            System.out.println(name + " is attending class.");
        }

        public void updateCGPA(double newCGPA) {
            cgpa = newCGPA;
        }
    }

    // ============================
    // Lab Task 2: Time Class
    static class Time {
        private int hours;
        private int minutes;
        private int seconds;

        public Time(int hours, int minutes, int seconds) {
            this.hours = hours;
            this.minutes = minutes;
            this.seconds = seconds;
            normalize();
        }

        private void normalize() {
            int totalSeconds = hours * 3600
                    + minutes * 60
                    + seconds;

            totalSeconds = ((totalSeconds % 86400) + 86400) % 86400;

            hours = totalSeconds / 3600;
            minutes = (totalSeconds % 3600) / 60;
            seconds = totalSeconds % 60;
        }

        public void displayTime() {
            System.out.printf("%02d:%02d:%02d%n",
                    hours, minutes, seconds);
        }

        public void addSeconds(int secondsToAdd) {
            seconds += secondsToAdd;
            normalize();
        }

        public void addMinutes(int minutesToAdd) {
            minutes += minutesToAdd;
            normalize();
        }

        public boolean isBefore(Time other) {
            return toSeconds() < other.toSeconds();
        }

        private int toSeconds() {
            return hours * 3600 + minutes * 60 + seconds;
        }
    }

    // ============================
    // Lab Task 3: Car Class
    static class Car {
        private String brand;
        private String model;
        private int year;
        private double speed;
        private boolean engineOn;
        public Car(String brand, String model, int year) {
            this.brand = brand;
            this.model = model;
            this.year = year;
            this.speed = 0;
            this.engineOn = false;
        }

        public void startEngine() {
            engineOn = true;
            System.out.println("Engine started.");
        }

        public void stopEngine() {
            if (speed == 0) {
                engineOn = false;
                System.out.println("Engine stopped.");
            } else {
                System.out.println("Cannot stop while moving.");
            }
        }

        public void accelerate(double amount) {
            if (engineOn) {
                speed += amount;
                System.out.println("Car accelerated.");
            } else {
                System.out.println("Start the engine first.");
            }
        }

        public void brake(double amount) {
            speed -= amount;

            if (speed < 0) {
                speed = 0;
            }

            System.out.println("Current speed: " + speed + " km/h");
        }

        public void displayInfo() {
            System.out.println("Brand: " + brand);
            System.out.println("Model: " + model);
            System.out.println("Year: " + year);
            System.out.println("Speed: " + speed + " km/h");
            System.out.println("Engine On: " + engineOn);
        }
    }

    // ============================
    // Lab Task 4: Rectangle Class
    static class Rectangle {
        private double length;
        private double width;

        public Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        public double calculateArea() {
            return length * width;
        }

        public double calculatePerimeter() {
            return 2 * (length + width);
        }

        public void displayInfo() {
            System.out.println("Length: " + length);
            System.out.println("Width: " + width);
            System.out.println("Area: " + calculateArea());
            System.out.println("Perimeter: " + calculatePerimeter());
        }

        public boolean isSquare() {
            return length == width;
        }
    }

    public static void main(String[] args) {

        System.out.println("===== LAB TASK 1: STUDENT =====");
        Student student = new Student(
                101,
                "Ali",
                "Computer Science",
                "ali@example.com",
                3.5
        );

        student.displayInfo();
        student.enrollCourse("Object-Oriented Programming");
        student.attendClass();

        System.out.println();

        System.out.println("===== LAB TASK 2: TIME =====");
        Time time = new Time(10, 30, 45);

        System.out.print("Original time: ");
        time.displayTime();

        time.addSeconds(30);

        System.out.print("After adding 30 seconds: ");
        time.displayTime();

        System.out.println();

        System.out.println("===== LAB TASK 3: CAR =====");
        Car car = new Car("Toyota", "Corolla", 2024);

        car.startEngine();
        car.accelerate(50);
        car.brake(20);
        car.stopEngine(); // Cannot stop while moving
        car.brake(30);
        car.stopEngine();

        System.out.println();

        System.out.println("===== LAB TASK 4: RECTANGLE =====");
        Rectangle rectangle = new Rectangle(10, 5);

        rectangle.displayInfo();

        System.out.println("Is square? " + rectangle.isSquare());
    }
}