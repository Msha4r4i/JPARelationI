package com.example.jparelationi.Controller;

import com.example.jparelationi.Api.Api;
import com.example.jparelationi.Model.Teacher;
import com.example.jparelationi.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllTeacher(){
        return ResponseEntity.status(200).body(teacherService.getAllTeacher());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addTeacher(@Valid @RequestBody Teacher teacher){
        teacherService.addTeacher(teacher);
        return ResponseEntity.status(200).body(new Api("done"));
    }
    @PutMapping("/up/{id}")
    public ResponseEntity<?> upTeacher(@PathVariable Integer id , @Valid @RequestBody Teacher teacher){
        teacherService.upTeacher(id, teacher);
        return ResponseEntity.status(200).body(new Api("done"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable Integer id){
        teacherService.deleteTeacher(id);
        return ResponseEntity.status(200).body(new Api("deleted"));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getTeacherDetails(@PathVariable Integer id){
        return ResponseEntity.status(200).body(teacherService.getTeacherId(id));
    }

}
