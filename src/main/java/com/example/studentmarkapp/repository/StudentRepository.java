package com.example.studentmarkapp.repository;

import com.example.studentmarkapp.entity.Student;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.logging.Logger;

@ApplicationScoped
public class StudentRepository {

    @PersistenceContext(unitName = "studentmarkapp")
    private EntityManager em;

    private static final Logger LOGGER = Logger.getLogger(StudentRepository.class.getName());

    @Transactional
    public void addStudent(Student student) {
        try {
            em.persist(student);
        } catch (Exception e) {
            LOGGER.severe("Error creating student: " + e.getMessage());
        }
    }

    public Student findStudent(Long id) {
        return em.find(Student.class, id);
    }

    @Transactional
    public void updateStudent(Student student) {
        try {
            em.merge(student);
        } catch (Exception e) {
            LOGGER.severe("Error updating student: " + e.getMessage());
        }
    }

    public List<Student> findAllStudents() {
        return em.createQuery("SELECT s FROM Student s", Student.class).getResultList();
    }
}