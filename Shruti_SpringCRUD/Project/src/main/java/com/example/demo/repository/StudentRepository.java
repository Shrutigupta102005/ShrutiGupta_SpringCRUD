package com.example.demo.repository;

import com.example.demo.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    private final JdbcTemplate jdbcTemplate;

    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Student s) {
        String sql = "INSERT INTO student(name,email,course) VALUES (?,?,?)";
        jdbcTemplate.update(sql, s.getName(), s.getEmail(), s.getCourse());
    }

    public List<Student> findAll() {
        return jdbcTemplate.query("SELECT * FROM student", (rs, rowNum) -> {
            Student s = new Student();
            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setEmail(rs.getString("email"));
            s.setCourse(rs.getString("course"));
            return s;
        });
    }

    public Student findById(int id) {
        return jdbcTemplate.queryForObject(
                "SELECT * FROM student WHERE id=?",
                new Object[]{id},
                (rs, rowNum) -> {
                    Student s = new Student();
                    s.setId(rs.getInt("id"));
                    s.setName(rs.getString("name"));
                    s.setEmail(rs.getString("email"));
                    s.setCourse(rs.getString("course"));
                    return s;
                }
        );
    }

    public void update(int id, Student s) {
        jdbcTemplate.update(
                "UPDATE student SET name=?, email=?, course=? WHERE id=?",
                s.getName(), s.getEmail(), s.getCourse(), id
        );
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM student WHERE id=?", id);
    }
}