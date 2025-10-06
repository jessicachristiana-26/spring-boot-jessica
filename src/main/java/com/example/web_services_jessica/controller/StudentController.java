package com.example.web_services_jessica.controller;

import com.example.web_services_jessica.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final List<Student> students = new ArrayList<>();
    private int currentId = 1;

    // CREATE
    @PostMapping // handle request POST ke "/students"
    public Student createStudent(@RequestBody Student student) { // ambil data student dari body request
        student.setId(currentId++); // set ID otomatis dan naikin nilainya buat student berikutnya
        students.add(student); // tambahkan student ke list
        return student; // balikin data student yang baru dibuat
    }

    // READ ALL
    @GetMapping // handle request GET ke "/students"
    public List<Student> getAllStudents() {
        return students; // balikin semua data student yang ada di list
    }

    // READ BY ID
    @GetMapping("/{id}") // contoh endpoint: "/students/2"
    public Student getStudentById(@PathVariable int id) { // ambil ID dari path URL
        Optional<Student> student = students.stream() // ubah list jadi stream biar gampang difilter
                .filter(s -> s.getId() == id) // cari student yang ID-nya sesuai
                .findFirst(); // ambil yang pertama ketemu
        return student.orElse(null); // kalo ketemu balikin, kalo enggak ya null
    }

    // READ BY PARAM
    @GetMapping("/param") // contoh: "/students/param?id=1"
    public Student getStudentByIdParam(@RequestParam int id) { // ambil ID dari query parameter
        Optional<Student> student = students.stream() // cari di list
                .filter(s -> s.getId() == id) // filter berdasarkan ID
                .findFirst(); // ambil hasil pertama
        return student.orElse(null); // balikin student kalau ada, kalau nggak null
    }

    // UPDATE
    @PutMapping("/{id}") // handle request PUT ke "/students/{id}"
    public Student updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) { // ambil ID dari path dan data baru dari body
        for (Student student : students) { // looping semua student yang ada di list
            if (student.getId() == id) { // kalo ID cocok
                student.setName(updatedStudent.getName()); // ubah nama student
                student.setAge(updatedStudent.getAge()); // ubah umur student
                return student; // balikin data student yang udah diupdate
            }
        }
        return null; // kalo gak ada ID yang cocok
    }

    // DELETE
    @DeleteMapping("/{id}") // handle request DELETE ke "/students/{id}"
    public String deleteStudent(@PathVariable int id) { // ambil ID dari path
        boolean removed = students.removeIf(s -> s.getId() == id); // hapus student yang ID-nya cocok
        return removed ? "Student deleted successfully." : "Student not found."; // kasih respon sesuai hasilnya
    }
}
