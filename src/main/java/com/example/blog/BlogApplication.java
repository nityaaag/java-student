package com.example.blog;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class BlogApplication {

    public static void main(String[] args) {
        SpringApplication.run(BlogApplication.class, args);
    }
}

@Entity
@Table(name = "students")
class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate enrollmentDate;
    private String major;
    private Double gpa;
    private Integer creditsCompleted;
    private Boolean active;

    Student() {
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public String getMajor() {
        return major;
    }

    public Double getGpa() {
        return gpa;
    }

    public Integer getCreditsCompleted() {
        return creditsCompleted;
    }

    public Boolean getActive() {
        return active;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public void setGpa(Double gpa) {
        this.gpa = gpa;
    }

    public void setCreditsCompleted(Integer creditsCompleted) {
        this.creditsCompleted = creditsCompleted;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}

interface StudentRepository extends JpaRepository<Student, Long> {
}

@Controller
@RequestMapping
class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<Student> students = studentRepository.findAll();
        model.addAttribute("students", students);
        return "home";
    }

    @GetMapping("/student-create")
    public String studentCreate(Model model) {
        Student student = new Student();
        student.setActive(true);
        model.addAttribute("student", student);
        model.addAttribute("formAction", "/student-create");
        model.addAttribute("formTitle", "Create Student");
        model.addAttribute("submitLabel", "Save Student");
        return "student-form";
    }

    @PostMapping("/student-create")
    public String createStudent(Student student) {
        studentRepository.save(student);
        return "redirect:/";
    }

    @GetMapping("/student-view/{id}")
    public String studentView(@PathVariable("id") Long id, Model model) {
        Student student = studentRepository.findById(id).orElse(null);
        if (student == null) {
            return "redirect:/";
        }
        model.addAttribute("student", student);
        return "student-view";
    }

    @GetMapping("/student-edit/{id}")
    public String studentEdit(@PathVariable("id") Long id, Model model) {
        Student student = studentRepository.findById(id).orElse(null);
        if (student == null) {
            return "redirect:/";
        }
        model.addAttribute("student", student);
        model.addAttribute("formAction", "/student-edit/" + id);
        model.addAttribute("formTitle", "Edit Student");
        model.addAttribute("submitLabel", "Update Student");
        return "student-form";
    }

    @PostMapping("/student-edit/{id}")
    public String updateStudent(@PathVariable("id") Long id, Student formStudent) {
        Student student = studentRepository.findById(id).orElse(null);
        if (student == null) {
            return "redirect:/";
        }
        student.setFirstName(formStudent.getFirstName());
        student.setLastName(formStudent.getLastName());
        student.setEmail(formStudent.getEmail());
        student.setEnrollmentDate(formStudent.getEnrollmentDate());
        student.setMajor(formStudent.getMajor());
        student.setGpa(formStudent.getGpa());
        student.setCreditsCompleted(formStudent.getCreditsCompleted());
        student.setActive(formStudent.getActive());
        studentRepository.save(student);
        return "redirect:/student-view/" + id;
    }

    @GetMapping("/student-delete/{id}")
    public String deleteStudent(@PathVariable("id") Long id) {
        Student student = studentRepository.findById(id).orElse(null);
        if (student != null) {
            studentRepository.delete(student);
        }
        return "redirect:/";
    }
}
