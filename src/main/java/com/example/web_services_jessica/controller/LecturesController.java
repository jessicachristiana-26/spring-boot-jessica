package com.example.web_services_jessica.controller; // package tempat controller ini disimpan

import com.example.web_services_jessica.model.Lectures; // import model Lectures biar bisa dipakai di sini
import org.springframework.web.bind.annotation.*; // import anotasi-anotasi penting buat REST API

import java.util.ArrayList; // buat pake ArrayList
import java.util.List; // tipe data List
import java.util.Optional; // buat handle data yang bisa kosong/null

@RestController // nunjukin kalau ini adalah REST Controller (buat handle request-response API)
@RequestMapping("/lectures") // semua endpoint di kelas ini diawali dengan "/lectures"
public class LecturesController {

    private List<Lectures> lectures = new ArrayList<>(); // list buat nyimpen data lecture sementara (belum pake database)
    private int currentId = 1; // variabel buat ngasih id unik secara otomatis ke setiap lecture baru

    // CREATE (tambah data baru)
    @PostMapping // handle request POST ke "/lectures"
    public Lectures createLecture(@RequestBody Lectures lecture) { // ambil data lecture dari body request
        lecture.setId(currentId++); // kasih id otomatis dan tambah +1 buat id selanjutnya
        lectures.add(lecture); // tambahin lecture ke list
        return lecture; // balikin data lecture yang baru dibuat
    }

    // READ ALL (lihat semua data lecture)
    @GetMapping // handle request GET ke "/lectures"
    public List<Lectures> getAllLectures() {
        return lectures; // balikin semua data lecture yang ada di list
    }

    // READ BY ID (lihat data berdasarkan id dari path URL)
    @GetMapping("/{id}") // contoh: "/lectures/2"
    public Lectures getLectureById(@PathVariable int id) { // ambil id dari URL
        Optional<Lectures> lecture = lectures.stream() // ubah list jadi stream biar gampang nyari
                .filter(l -> l.getId() == id) // cari lecture yang id nya sesuai
                .findFirst(); // ambil data pertama yang cocok
        return lecture.orElse(null); // kalo ketemu balikin datanya, kalo gak ya null
    }

    // READ BY PARAM (lihat data pakai parameter di URL)
    @GetMapping("/param") // contoh: "/lectures/param?id=1&name=Jessica"
    public Lectures getLectureByParam(@RequestParam int id, @RequestParam String name) { // ambil id & name dari parameter
        Optional<Lectures> lecture = lectures.stream() // cari lecture di list
                .filter(l -> l.getId() == id) // filter berdasarkan id
                .findFirst(); // ambil hasil pertama
        return lecture.orElse(null); // kalo ketemu balikin, kalo enggak null
    }

    // UPDATE (ubah data lecture)
    @PutMapping("/{id}") // handle PUT request, contoh: "/lectures/1"
    public Lectures updateLecture(@PathVariable int id, @RequestBody Lectures updatedLecture) { // ambil id dari URL dan data baru dari body
        for (Lectures lecture : lectures) { // looping semua data lecture
            if (lecture.getId() == id) { // kalo id cocok
                lecture.setName(updatedLecture.getName()); // ubah nama lecture
                lecture.setTopic(updatedLecture.getTopic()); // ubah topik lecture
                return lecture; // balikin data yang udah diupdate
            }
        }
        return null; // kalo gak ada id yang cocok
    }

    // DELETE (hapus data lecture)
    @DeleteMapping("/{id}") // handle DELETE request, contoh ny "/lectures/3"
    public String deleteLecture(@PathVariable int id) { // ambil id dari path URL
        boolean removed = lectures.removeIf(l -> l.getId() == id); // hapus lecture yang id nya sesuai
        return removed ? "Lecture deleted successfully." : "Lecture not found."; // kasih respon sesuai hasil
    }
}
