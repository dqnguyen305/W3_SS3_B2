package org.example.b2.repository;

import org.example.b2.model.Enrollment;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EnrollmentRepository {
    private final List<Enrollment> enrollments = new ArrayList<>();
    private long currentId = 1;

    public List<Enrollment> findAll() { return enrollments; }

    public Optional<Enrollment> findById(Long id) {
        return enrollments.stream().filter(e -> e.getId().equals(id)).findFirst();
    }

    public Enrollment create(Enrollment enrollment) {
        enrollment.setId(currentId++);
        enrollments.add(enrollment);
        return enrollment;
    }

    public Enrollment update(Long id, Enrollment updated) {
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getId().equals(id)) {
                updated.setId(id);
                enrollments.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean deleteById(Long id) {
        return enrollments.removeIf(e -> e.getId().equals(id));
    }
}