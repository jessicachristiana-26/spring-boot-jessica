package com.example.web_services_jessica.controller; // package tempat file controller ini disimpan

import com.example.web_services_jessica.model.Student; // import model Student supaya bisa dipakai
import org.springframework.web.bind.annotation.*; // import semua anotasi penting buat REST API

import java.util.ArrayList; // buat pake ArrayList
import java.util.List; // tipe data List
import java.util.Optional; // buat handle data yang bisa kosong/null

@RestController // nunjukin kalau kelas ini adalah REST controller (buat handle request dan response)
@RequestMapping("/students") // semua endpoint di kelas ini diawali dengan "/students"
public class StudentController {

    private final List<Student> students = new ArrayList<>(); // list buat nyimpen data student sementara (belum pake database)
    private int currentId = 1; // variabel buat ngasih ID otomatis ke tiap student baru

    // CREATE (tambah data baru)
    @PostMapping // handle request POST ke "/students"
    public Student createStudent(@RequestBody Student student) { // ambil data student dari body request
        student.setId(currentId++); // set ID otomatis dan naikin nilainya buat student berikutnya
        students.add(student); // tambahkan student ke list
        return student; // balikin data student yang baru dibuat
    }

    // READ ALL (lihat semua data student)
    @GetMapping // handle request GET ke "/students"
    public List<Student> getAllStudents() {
        return students; // balikin semua data student yang ada di list
    }

    // READ BY ID (lihat data berdasarkan ID di path)
    @GetMapping("/{id}") // contoh endpoint: "/students/2"
    public Student getStudentById(@PathVariable int id) { // ambil ID dari path URL
        Optional<Student> student = students.stream() // ubah list jadi stream biar gampang difilter
                .filter(s -> s.getId() == id) // cari student yang ID-nya sesuai
                .findFirst(); // ambil yang pertama ketemu
        return student.orElse(null); // kalo ketemu balikin, kalo enggak ya null
    }

    // READ BY PARAM (lihat data pakai parameter di URL)
    @GetMapping("/param") // contoh: "/students/param?id=1"
    public Student getStudentByIdParam(@RequestParam int id) { // ambil ID dari query parameter
        Optional<Student> student = students.stream() // cari di list
                .filter(s -> s.getId() == id) // filter berdasarkan ID
                .findFirst(); // ambil hasil pertama
        return student.orElse(null); // balikin student kalau ada, kalau nggak null
    }

    // UPDATE (ubah data student)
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

    // DELETE (hapus data student)
    @DeleteMapping("/{id}") // handle request DELETE ke "/students/{id}"
    public String deleteStudent(@PathVariable int id) { // ambil ID dari path
        boolean removed = students.removeIf(s -> s.getId() == id); // hapus student yang ID-nya cocok
        return removed ? "Student deleted successfully." : "Student not found."; // kasih respon sesuai hasilnya
    }
}
