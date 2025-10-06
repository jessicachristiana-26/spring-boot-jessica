package com.example.web_services_jessica.controller; // lokasi package tempat controller ini disimpan

import com.example.web_services_jessica.model.Course; // import model Course
import org.springframework.web.bind.annotation.*; // import semua anotasi untuk REST controller

import java.util.ArrayList; // buat pakai list dinamis
import java.util.List; // tipe data List
import java.util.Optional; // buat handle data yang bisa null

@RestController // menandakan kelas ini adalah REST controller (bisa handle request HTTP)
@RequestMapping("/courses") // semua endpoint di kelas ini bakal diawali dengan "/courses"
public class CourseController  {

    private List<Course> courses = new ArrayList<>(); // list buat nyimpen data course sementara (belum pake DB)
    private int currentId = 1; // variabel buat ngasih id otomatis ke tiap course baru

    // CREATE
    @PostMapping // endpoint untuk nambah data baru (POST)
    public Course createCourse(@RequestBody Course course) { // ambil data course dari body request
        course.setId(currentId++); // set id otomatis dan increment
        courses.add(course); // tambahkan ke list
        return course; // balikin data course yang baru dibuat
    }

    // READ ALL
    @GetMapping // endpoint GET tanpa path tambahan, artinya "/courses"
    public List<Course> getAllCourses() {
        return courses; // balikin semua data course yang ada di list
    }

    // READ BY ID (Path Variable)
    @GetMapping("/{id}") // endpoint GET dengan path variable, misal "/courses/1"
    public Course getCourseById(@PathVariable int id) { // ambil id dari path URL
        Optional<Course> course = courses.stream() // ubah list jadi stream biar bisa difilter
                .filter(c -> c.getId() == id) // cari course yang id-nya sama
                .findFirst(); // ambil satu hasil pertama
        return course.orElse(null); // kalo ketemu balikin course, kalo nggak balikin null
    }

    // READ BY PARAM
    @GetMapping("/param") // endpoint "/courses/param"
    public Course getCourseByParam(@RequestParam int id, @RequestParam String name) { // ambil data dari query param (misal ?id=1&name=Java)
        Optional<Course> course = courses.stream() // cari course di list
                .filter(c -> c.getId() == id) // filter berdasarkan id
                .findFirst(); // ambil hasil pertama
        return course.orElse(null); // kalo ada balikin course, kalo nggak balikin null
    }

    // UPDATE
    @PutMapping("/{id}") // endpoint PUT buat update data berdasarkan id
    public Course updateCourse(@PathVariable int id, @RequestBody Course updatedCourse) { // ambil id dari path dan data baru dari body
        for (Course course : courses) { // looping semua course
            if (course.getId() == id) { // kalo id nya cocok
                course.setName(updatedCourse.getName()); // update nama
                course.setDescription(updatedCourse.getDescription()); // update deskripsi
                return course; // balikin data course yang udah diupdate
            }
        }
        return null; // kalo nggak ketemu id yang dimaksud
    }

    // DELETE
    @DeleteMapping("/{id}") // endpoint DELETE buat hapus data berdasarkan id
    public String deleteCourse(@PathVariable int id) { // ambil id dari path
        boolean removed = courses.removeIf(c -> c.getId() == id); // hapus course yang id nya cocok
        return removed ? "Course deleted successfully." : "Course not found."; // kasih respon sesuai hasil
    }
}
