import java.util.Scanner;

public class Main{

    // Display all function
    public static void displayAll(Student[] students) {
        System.out.println("We have " + Student.getStudentCount() + " Students");
        for(int i = 0 ; i < students.length ; i++) {
            students[i].displayInfo();
        }
    }

    // Search by ID function
    public static void searchById(Student[] students, int id) {
        boolean found = false;
        for(int i = 0 ; i < students.length ; i++) {
            if(students[i] != null && id == students[i].getId()) {
                students[i].displayInfo();
                found = true;
                break;
            }
        }
        if(!found) {
            studentNotFound();
        }
    }

    // Highest Average function
    public static void highestAverage(Student[] students) {
        Student topStudent = students[0];
        for(int i = 0 ; i < students.length ; i++) {
            if(topStudent.getAverage() < students[i].getAverage()) {
                topStudent = students[i];
            }
        }
        System.out.println("Top Student is : " );
        topStudent.displayInfo();
        System.out.println("==================================");
    }

    // Upgrade Grades function
    public static void upgradeGrades(Student[] students, Scanner scan, int id) {
        boolean found = false;
        for(int i = 0 ; i < students.length ; i++) {
            if(students[i] != null && id == students[i].getId()) {
                double mathGrade;
                double scienceGrade;
                do {
                    System.out.println("Enter the new Math Grade : ");
                    mathGrade = scan.nextDouble();
                    students[i].setMathGrade(mathGrade);
                } while (mathGrade < 0 || mathGrade > 100);
                do {
                    System.out.println("Enter the new Science Grade : ");
                    scienceGrade = scan.nextDouble();
                    students[i].setScienceGrade(scienceGrade);
                }while (scienceGrade < 0 || scienceGrade > 100);
                System.out.println("");
                System.out.println("Grade updated successfully!.");
                System.out.println("==================================");
                found = true;
                break;
            }
        }
        if(!found) {
            studentNotFound();
        }
    }

    // Display Pass Student
    public static void displayPassedStudent(Student[] students) {
        boolean found = false;
        for(int i = 0 ; i < students.length ; i++) {
            if(students[i].getAverage() >= 60) {
                students[i].displayInfo();
                found = true;
            }
        }
        if(!found) {
            System.out.println("No students passed");
            System.out.println("==================================");
        }
    }

    // calculate pass/fail student
    public static void calPassFailStudent(Student[] students) {
        int numOfPassStudents = 0;
        int numOfFailStudents = 0;
        for(int i = 0 ; i < students.length ; i++) {
            if(students[i].getStatus().equals("Passed")) {
                numOfPassStudents ++;
            } else if (students[i].getStatus().equals("Failed")) {
                numOfFailStudents ++;
            }
        }
        System.out.println("Number of passed Students : " + numOfPassStudents);
        System.out.println("Number of Faild Students : " + numOfFailStudents);
        System.out.println("==================================");
    }

    // Arrange students Descendingly
    public static void arrangeDesc(Student[] students) {
        for(int i = 0 ; i < students.length - 1 ; i++) {
            for(int j = 0 ; j < students.length - 1 - i ; j++) {
                if(students[j].getAverage() < students[j+1].getAverage()) {
                    Student s = students[j];
                    students[j] = students[j+1];
                    students[j+1] = s;
                }
            }
        }
        for(int i = 0 ; i < students.length ; i++) {

            System.out.println(students[i].getName() + " : " + students[i].getAverage());
        }
        System.out.println("==================================");
    }

    // print Student not found
    public static void studentNotFound() {
        System.out.println("Student not found!.");
        System.out.println("==================================");
    }
    public static void main(String[] args) {


        Scanner scan = new Scanner(System.in);
        int numberOfStudent;
        do{
            System.out.println("Enter the number of student : ");
            numberOfStudent = scan.nextInt();
            if(numberOfStudent <= 0) {
                System.out.println("Invalid Input!");
            }
        }while(numberOfStudent <= 0);

        Student [] students= new Student[numberOfStudent];

        // fill the data of students
        System.out.println("==Enter the data of students==");
        for(int i = 0 ; i < students.length ; i++) {
            System.out.println("===========================");
            System.out.println("Student number :" + (i+1));
            int id;
            boolean exist;
            double mathGrade;
            double scienceGrade;
            do {
                exist = false;
                System.out.println("");
                System.out.println("ID: ");
                id = scan.nextInt();
                scan.nextLine();
                for(int j = 0 ; j < i ; j ++) {
                    if(students[j].getId() == id){
                        exist = true;
                        System.out.println("This ID is used before, please enter another ID.");
                        break;
                    }
                }
            } while(exist);
            System.out.println("Name: ");
            String name = scan.nextLine();
            do {
                System.out.println("Math Grade: ");
                mathGrade = scan.nextDouble();
                if(mathGrade < 0 || mathGrade > 100) {
                    System.out.println("Invalid Input!, the Grade must be between 0 and 100");
                }
            } while (mathGrade < 0 || mathGrade > 100);
            do{
                System.out.println("Science Grade: ");
                scienceGrade = scan.nextDouble();
                if(scienceGrade < 0 || scienceGrade > 100) {
                    System.out.println("Invalid Input!, the Grade must be between 0 and 100");
                }
            } while (scienceGrade < 0 || scienceGrade > 100);
            students[i] = new Student(id, name, mathGrade, scienceGrade);
        }
        int option;
        do {
            System.out.println("1. Display all");
            System.out.println("2. Search by ID");
            System.out.println("3. Update grades");
            System.out.println("4. Highest average");
            System.out.println("5. Display passed student");
            System.out.println("6. Pass/fail totals");
            System.out.println("7. Display students sorted from highest to lowest average");
            System.out.println("0. Exit");
            option = scan.nextInt();
            switch (option) {
                case 1 -> {displayAll(students);}
                case 2 -> {
                    System.out.println("Enter the ID : ");
                    searchById(students, scan.nextInt());
                }
                case 3 -> {
                    System.out.println("Enter the ID : ");
                    int id = scan.nextInt();
                    upgradeGrades(students, scan, id);
                }
                case 4 -> {highestAverage(students);}
                case 5 -> {displayPassedStudent(students);}
                case 6 -> {calPassFailStudent(students);}
                case 7 -> {arrangeDesc(students);}
                case 0 -> {
                    System.out.println("Good bye!");
                }
            }
        } while (option != 0);
    }
}
