package org.example.b2.repository;

import org.example.b2.model.Instructor;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class InstructorRepository {
    private final List<Instructor> instructors = new ArrayList<>();
    private long currentId = 1;

    public List<Instructor> findAll() { return instructors; }

    public Optional<Instructor> findById(Long id) {
        return instructors.stream().filter(i -> i.getId().equals(id)).findFirst();
    }

    public Instructor create(Instructor instructor) {
        instructor.setId(currentId++);
        instructors.add(instructor);
        return instructor;
    }

    public Instructor update(Long id, Instructor updated) {
        for (int i = 0; i < instructors.size(); i++) {
            if (instructors.get(i).getId().equals(id)) {
                updated.setId(id);
                instructors.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean deleteById(Long id) {
        return instructors.removeIf(i -> i.getId().equals(id));
    }
}