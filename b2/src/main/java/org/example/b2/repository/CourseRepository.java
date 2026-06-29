package org.example.b2.repository;

import org.example.b2.model.Course;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepository {
    private final List<Course> courses = new ArrayList<>();
    private long currentId = 1;

    public List<Course> findAll() { return courses; }

    public Optional<Course> findById(Long id) {
        return courses.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public Course create(Course course) {
        course.setId(currentId++);
        courses.add(course);
        return course;
    }

    public Course update(Long id, Course updated) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                updated.setId(id);
                courses.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean deleteById(Long id) {
        return courses.removeIf(c -> c.getId().equals(id));
    }
}