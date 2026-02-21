import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private List<Student> students = new ArrayList<>();

    // Create a new student
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        students.add(student);
        return student;
    }

    // Read all students
    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    // Read a single student
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst().orElse(null);
    }

    // Update a student
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student student) {
        Student existingStudent = getStudentById(id);
        if (existingStudent != null) {
            existingStudent.setName(student.getName());
            existingStudent.setAge(student.getAge());
            return existingStudent;
        }
        return null;
    }

    // Delete a student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        Student existingStudent = getStudentById(id);
        if (existingStudent != null) {
            students.remove(existingStudent);
            return "Student deleted successfully.";
        }
        return "Student not found.";
    }
}