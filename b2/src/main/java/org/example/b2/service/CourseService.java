package org.example.b2.service;

import org.example.b2.model.Course;
import org.example.b2.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private final CourseRepository repo;

    public CourseService(CourseRepository repo) { this.repo = repo; }

    public List<Course> getAllCourses() { return repo.findAll(); }

    public Course getCourseById(Long id) { return repo.findById(id).orElse(null); }

    public Course createCourse(Course course) { return repo.create(course); }

    public Course updateCourse(Long id, Course course) { return repo.update(id, course); }

    public Course deleteCourseById(Long id) {
        Optional<Course> found = repo.findById(id);
        if (found.isPresent()) {
            repo.deleteById(id);
            return found.get();
        }
        return null;
    }
}