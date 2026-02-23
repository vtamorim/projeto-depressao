package tech.buildrun.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping(path = "/tasks")
public class Apicontroller {

    private List<String> tasks = new ArrayList<>();

    private ObjectMapper objectMapper;

    public Apicontroller(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @GetMapping
    public ResponseEntity<String> listtask(){
        return ResponseEntity.ok(objectMapper.writeValueAsString(tasks));
    }
    @PostMapping
    public ResponseEntity<Void> createtaks(@RequestBody String task){
    tasks.add(task);
    return ResponseEntity.ok().build();
    }
    @DeleteMapping
    public ResponseEntity<Void> cleartasks(){
        tasks = new ArrayList<>();
        return ResponseEntity.ok().build();
    }
}

