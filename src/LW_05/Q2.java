package LW_05;

import java.util.ArrayList;

abstract class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public abstract void displayInfo();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Lecturer extends Person {
    private String position;
    private Department department;
    private ArrayList<Course> coursesTeaching;

    public Lecturer(String name, String position, Department department) {
        super(name);
        this.position = position;
        this.department = department;
        this.coursesTeaching = new ArrayList<>();
    }

    public void displayInfo() {
        System.out.println("Lecturer Name: " + getName());
        System.out.println("Position: " + position);
        if (department != null) {
            System.out.println("Department: " + department.getName());
        }
        listCoursesTeaching();
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public void displayDepartmentInfo() {
        if (department != null) {
            department.displayInfo();
        }
    }

    public void addCourse(Course course) {
        coursesTeaching.add(course);
    }

    public void removeCourse(Course course) {
        coursesTeaching.remove(course);
    }

    public void listCoursesTeaching() {
        if (coursesTeaching.isEmpty()) {
            System.out.println("No courses teaching currently.");
        } else {
            System.out.println("Courses Teaching:");
            for (Course c : coursesTeaching) {
                System.out.println("- " + c.getName());
            }
        }
    }
}

class Student extends Person {
    private String studentID;
    private String year;
    private Degree degree;
    private ArrayList<Course> coursesEnrolled;

    public Student(String name, String studentID, String year, Degree degree) {
        super(name);
        this.studentID = studentID;
        this.year = year;
        this.degree = degree;
        this.coursesEnrolled = new ArrayList<>();
    }

    public void displayInfo() {
        System.out.println("Student Name: " + getName());
        System.out.println("Student ID: " + studentID);
        System.out.println("Year: " + year);
        if (degree != null) {
            System.out.println("Degree: " + degree.getName());
        }
        listCoursesEnrolled();
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public void registerDegree(Degree degree) {
        this.degree = degree;
    }

    public void displayDegreeInfo() {
        if (degree != null) {
            degree.displayInfo();
        }
    }

    public void enrollCourse(Course course) {
        coursesEnrolled.add(course);
    }

    public void unenrollCourse(Course course) {
        coursesEnrolled.remove(course);
    }

    public void listCoursesEnrolled() {
        if (coursesEnrolled.isEmpty()) {
            System.out.println("No courses enrolled currently.");
        } else {
            System.out.println("Courses Enrolled:");
            for (Course c : coursesEnrolled) {
                System.out.println("- " + c.getName());
            }
        }
    }
}

class Degree {
    private String name;
    private Integer numberOfStudents;
    private ArrayList<Course> coursesOffering;

    public Degree(String name, Integer numberOfStudents) {
        this.name = name;
        this.numberOfStudents = numberOfStudents;
        this.coursesOffering = new ArrayList<>();
    }

    public void displayInfo() {
        System.out.println("Degree Name: " + name);
        System.out.println("Number of Students: " + numberOfStudents);
        listCoursesOffering();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getNumberOfStudents() {
        return numberOfStudents;
    }

    public void setNumberOfStudents(Integer numberOfStudents) {
        this.numberOfStudents = numberOfStudents;
    }

    public void offerCourse(Course course) {
        coursesOffering.add(course);
    }

    public void withdrawCourse(Course course) {
        coursesOffering.remove(course);
    }

    public void listCoursesOffering() {
        if (coursesOffering.isEmpty()) {
            System.out.println("No courses offered currently.");
        } else {
            System.out.println("Courses Offered:");
            for (Course c : coursesOffering) {
                System.out.println("- " + c.getName());
            }
        }
    }
}

class Department {
    private String name;
    private Lecturer departmentHead;
    private ArrayList<Course> coursesOffering;
    private ArrayList<Lecturer> lecturersBelongsTo;

    public Department(String name) {
        this.name = name;
        this.coursesOffering = new ArrayList<>();
        this.lecturersBelongsTo = new ArrayList<>();
    }

    public void displayInfo() {
        System.out.println("Department Name: " + name);
        if (departmentHead != null) {
            System.out.println("Department Head: " + departmentHead.getName());
        }
        listCoursesOffering();
        listLecturers();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void appointDepartmentHead(Lecturer lecturer) {
        this.departmentHead = lecturer;
    }

    public void displayDepartmentHeadInfo() {
        if (departmentHead != null) {
            departmentHead.displayInfo();
        }
    }

    public void offerCourse(Course course) {
        coursesOffering.add(course);
    }

    public void withdrawCourse(Course course) {
        coursesOffering.remove(course);
    }

    public void addLecturer(Lecturer lecturer) {
        lecturersBelongsTo.add(lecturer);
    }

    public void removeLecturer(Lecturer lecturer) {
        lecturersBelongsTo.remove(lecturer);
    }

    public void listCoursesOffering() {
        if (coursesOffering.isEmpty()) {
            System.out.println("No courses offered by department currently.");
        } else {
            System.out.println("Department Courses:");
            for (Course c : coursesOffering) {
                System.out.println("- " + c.getName());
            }
        }
    }

    public void listLecturers() {
        if (lecturersBelongsTo.isEmpty()) {
            System.out.println("No lecturers in department currently.");
        } else {
            System.out.println("Department Lecturers:");
            for (Lecturer l : lecturersBelongsTo) {
                System.out.println("- " + l.getName());
            }
        }
    }
}

class Course {
    private String name;
    private String enrollType;
    private Integer numberOfStudentsEnrolled;
    private Lecturer lecturerInCharge;
    private Degree degreeBelongsTo;

    public Course(String name, String enrollType, Integer numberOfStudentsEnrolled) {
        this.name = name;
        this.enrollType = enrollType;
        this.numberOfStudentsEnrolled = numberOfStudentsEnrolled;
    }

    public void displayInfo() {
        System.out.println("Course Name: " + name);
        System.out.println("Enroll Type: " + enrollType);
        System.out.println("Number of Students Enrolled: " + numberOfStudentsEnrolled);
        if (lecturerInCharge != null) {
            System.out.println("Lecturer In Charge: " + lecturerInCharge.getName());
        }
        if (degreeBelongsTo != null) {
            System.out.println("Degree Belongs To: " + degreeBelongsTo.getName());
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEnrollType() {
        return enrollType;
    }

    public void setEnrollType(String enrollType) {
        this.enrollType = enrollType;
    }

    public Integer getNumberOfStudentsEnrolled() {
        return numberOfStudentsEnrolled;
    }

    public void setNumberOfStudentsEnrolled(Integer numberOfStudentsEnrolled) {
        this.numberOfStudentsEnrolled = numberOfStudentsEnrolled;
    }

    public void addLecturerInCharge(Lecturer lecturer) {
        this.lecturerInCharge = lecturer;
    }

    public void removeLecturerInCharge() {
        this.lecturerInCharge = null;
    }

    public void addDegreeBelongsTo(Degree degree) {
        this.degreeBelongsTo = degree;
    }

    public void removeDegreeBelongsTo() {
        this.degreeBelongsTo = null;
    }
}

public class Q2 {
    public static void main(String[] args) {
        Department softwareEng = new Department("Software Engineering");
        Degree computerScience = new Degree("Computer Science", 200);
        Course oop = new Course("Object-Oriented Programming", "Mandatory", 100);

        Lecturer lecturer1 = new Lecturer("Dr. Smith", "Senior Lecturer", softwareEng);
        Student student1 = new Student("Alice", "S123", "2nd Year", computerScience);

        softwareEng.appointDepartmentHead(lecturer1);
        softwareEng.addLecturer(lecturer1);
        softwareEng.offerCourse(oop);

        computerScience.offerCourse(oop);

        lecturer1.addCourse(oop);
        oop.addLecturerInCharge(lecturer1);
        oop.addDegreeBelongsTo(computerScience);

        student1.enrollCourse(oop);

        lecturer1.displayInfo();
        System.out.println();
        student1.displayInfo();
        System.out.println();
        softwareEng.displayInfo();
        System.out.println();
        oop.displayInfo();
        System.out.println();
        computerScience.displayInfo();
    }
}
