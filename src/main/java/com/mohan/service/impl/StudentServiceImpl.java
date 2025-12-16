package com.mohan.service.impl;

import com.mohan.model.Student;
import com.mohan.service.StudentService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class StudentServiceImpl implements StudentService {

    private final Map<Long, Student> store=new ConcurrentHashMap<>();

    @Override
    public Student create(Student student) {
        store.put(student.getId(),student);
        return student;
    }

    @Override
    public Student getById(Long id) {
        Student std= store.get(id);
        if (std==null){
            throw new RuntimeException("Student not found with id "+id);
        }

        return std;
    }

    @Override
    public List<Student> getAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Student update(Long id, Student student) {
       if (!store.containsKey(id)){
           throw new RuntimeException("Student not found");
       }

       student.setId(id);
       store.put(id, student);

       return student;
    }

    @Override
    public void delete(Long id) {
        if (store.remove(id) == null) {
            throw new RuntimeException("Student not found");
        }
    }
}
