package com.list.todo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/")
public class Controller {
    @Autowired
    private TodoService service;
    @PostMapping("/task")
    public ResponseEntity<Task>  addTask(@RequestBody Task task) {
        System.out.println(task);
       Task a= service.add(task);
        return new ResponseEntity<>(a,HttpStatus.CREATED)  ;

    }

    @GetMapping("/task")
    public List<Task> getAllTasks() {
        return service.getall();
    }
    @PutMapping("/task")
    public ResponseEntity<Task> update(@RequestBody Task task){
        Task b=service.update(task);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @DeleteMapping("/task/{id}")
    public void delete(@PathVariable int id){
         service.delete(id);
    }
@PostMapping ("/file")
    public ResponseEntity<Task> addfile(@RequestParam("file") MultipartFile file){
try{

    Task savetask=service.addfile(file);
    return new ResponseEntity<>(savetask,HttpStatus.CREATED);
} catch (Exception e) {
    throw new RuntimeException("file upload fail",e);

}
}




}
