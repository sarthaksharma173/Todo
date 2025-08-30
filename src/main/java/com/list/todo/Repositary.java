package com.list.todo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Repositary extends JpaRepository<Task, Integer> {

}
