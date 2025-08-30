package com.list.todo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service


public class TodoService {
   @Autowired
    private Repositary repo;


   public Task add(Task task){
       System.out.println(task);
       return repo.save(task);

   }


   public List<Task> getall(){
       return repo.findAll();
   }

    public Task update(Task task) {
       return repo.save(task);
    }


    public void delete(int id) {
        repo.deleteById(id);
    }


    public Task addfile(MultipartFile file) throws IOException {
        Task task = new Task();
        task.setData(file.getBytes());
        task.setTask("Task with uploaded file");
        return repo.save(task);
    }
}
