package tech.buildrun.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping(path = "/tasks")
public class Apicontroller {

    private List<String> tasks = new ArrayList<>();

    @GetMapping
    public ResponseEntity<List<String>> listtask(){
        return ResponseEntity.ok(tasks);
    }

    @PostMapping
    public ResponseEntity<Void> createtaks(@RequestBody String task){
        tasks.add(task);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> cleartasks(){
        tasks.clear();
        return ResponseEntity.ok().build();
    }
}
