package services;

import models.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class FileService {

    private final String basePath = "data/";
    public final String studentFile = basePath + "students.txt";
    public final String instructorFile = basePath + "instructors.txt";
    public final String courseFile = basePath + "courses.txt";
    public final String gradesFile = basePath + "grades.txt";
    public final String surveyFile = basePath + "surveys.txt";


    // read files
    private List<String> readFile(String filePath) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + filePath);
        }
        return lines;
    }

    // write files
    private void writeFile(String filePath, List<String> lines) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing to file: " + filePath);
        }
    }

    // إضافة سطر لملف
    private void appendLineToFile(String filename, String line) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(line);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // add instructor
    public void addInstructor(Instructor instructor) {
        String line = instructor.getId() + "," + instructor.getName() + "," + instructor.getEmail() + "," + instructor.getPassword();
        appendLineToFile(instructorFile, line);
    }

    // add student
    public void addStudent(Student student) {
        String line = student.getId() + "," + student.getName() + "," + student.getEmail() + "," + student.getPassword();
        appendLineToFile(studentFile, line);
    }

    // add course
    public void addCourse(Course course) {
        String line = course.getCode() + "," + course.getName() + "," + course.getDescription() + "," +
                course.getStartDate() + "," + course.getEndDate() + "," +
                course.getDurationInDays() + "," + course.getPrice();
        appendLineToFile(courseFile, line);
    }

    // delete course
    public boolean deleteCourse(String courseCode) {
        List<String> lines = readFile(courseFile);
        List<String> updated = new ArrayList<>();
        boolean found = false;

        for (String line : lines) {
            if (line.startsWith(courseCode + ",")) {
                found = true;
            } else {
                updated.add(line);
            }
        }

        if (found) {
            writeFile(courseFile, updated);
        }

        return found;
    }

 //get student
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        for (String line : readFile(studentFile)) {
            if (line == null || line.trim().isEmpty()) continue;
            String[] parts = line.split(",");
            if (parts.length < 4) continue;
            students.add(new Student(parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim()));
        }
        return students;
    }


    //get instructor
    public List<Instructor> getAllInstructor() {
        List<Instructor> instructors = new ArrayList<>();
        for (String line : readFile(instructorFile)) {
            String[] parts = line.split(",");
            instructors.add(new Instructor(parts[0], parts[1], parts[2], parts[3]));
        }
        return instructors;
    }
    //get courses

    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        for (String line : readFile(courseFile)) {
            String[] parts = line.split(",");
            courses.add(new Course(parts[0], parts[1], parts[2], parts[3], parts[4],
                    Integer.parseInt(parts[5]), Double.parseDouble(parts[6])));
        }
        return courses;
    }

    //update student
    public boolean updateStudent(Student updatedStudent) {
        List<String> lines = readFile(studentFile);
        List<String> updated = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts[0].equals(updatedStudent.getId())) {
                updated.add(updatedStudent.toString());
            } else {
                updated.add(line);
            }
        }
        writeFile(studentFile, updated);
        return true;
    }
    //add grade
    public boolean addGrade(String studentId, String courseCode, double grade) {
        List<String> grades = readFile(gradesFile);
        grades.add(studentId + "," + courseCode + "," + grade);
        writeFile(gradesFile, grades);
        return true;
    }


    public Double getGradeForCourse(String studentId, String courseCode) {
        List<String> grades = readFile(gradesFile);
        for (String line : grades) {
            String[] parts = line.split(",");
            if (parts[0].equals(studentId) && parts[1].equals(courseCode)) {
                return Double.parseDouble(parts[2]);
            }
        }
        return null;
    }
    //student login
    public static Student loginStudent(String email, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader("data/students.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4 && parts[2].equals(email) && parts[3].equals(password)) {
                    return new Student(parts[0], parts[1], parts[2], parts[3]);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }


    //instructor login
    public static Instructor loginInstructor(String email, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader("data/instructors.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4 && parts[2].equals(email) && parts[3].equals(password)) {
                    return new Instructor(parts[0], parts[1], parts[2], parts[3]);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    public boolean deleteStudent(String studentId) {
        List<String> lines = readFile(studentFile);
        List<String> updated = new ArrayList<>();
        boolean found = false;

        for (String line : lines) {
            if (line.startsWith(studentId + ",")) {
                found = true;
            } else {
                updated.add(line);
            }
        }

        if (found) {
            writeFile(studentFile, updated);
        }

        return found;
    }
//delete instructour
    public boolean deleteInstructor(String instructorId) {
        List<String> lines = readFile(instructorFile);
        List<String> updated = new ArrayList<>();
        boolean found = false;

        for (String line : lines) {
            if (line.startsWith(instructorId + ",")) {
                found = true;
            } else {
                updated.add(line);
            }
        }

        if (found) {
            writeFile(instructorFile, updated);
        }

        return found;
    }
    //submit survey
    public boolean submitSurvey(String studentId, String courseCode, String feedback) {

        boolean courseExists = false;
        List<String> courses = readFile(courseFile);

        for (String line : courses) {
            String[] parts = line.split(",");
            if (parts.length > 0 && parts[0].equals(courseCode)) {
                courseExists = true;
                break;
            }
        }

        if (!courseExists) {
            System.out.println(" Course code not found. Please enter a valid course.");
            return courseExists;
        }


        List<String> surveys = readFile(surveyFile);


        String line = studentId + "," + courseCode + "," + feedback.replace(",", ";");

        surveys.add(line);


        writeFile(surveyFile, surveys);

        System.out.println("Thank you! Your feedback has been submitted.");
        return courseExists;
    }
    //to make sure that couse code and student id exist
    public boolean studentExists(String studentId) {
        List<String> students = readFile(studentFile);
        for (String line : students) {
            if (line.startsWith(studentId + ",")) {
                return true;
            }
        }
        return false;
    }

    public boolean courseExists(String courseCode) {
        List<String> courses = readFile(courseFile);
        for (String line : courses) {
            if (line.startsWith(courseCode + ",")) {
                return true;
            }
        }
        return false;
    }



}




