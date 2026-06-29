package org.example.b2.service;

import org.example.b2.model.Enrollment;
import org.example.b2.repository.CourseRepository;
import org.example.b2.repository.EnrollmentRepository;
import org.example.b2.repository.InstructorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {
    private final EnrollmentRepository repo;
    private final CourseRepository courseRepo;
    private final InstructorRepository instructorRepo;

    public EnrollmentService(EnrollmentRepository repo, CourseRepository courseRepo, InstructorRepository instructorRepo) {
        this.repo = repo;
        this.courseRepo = courseRepo;
        this.instructorRepo = instructorRepo;
    }

    public List<Enrollment> getAllEnrollments() { return repo.findAll(); }

    public Enrollment getEnrollmentById(Long id) { return repo.findById(id).orElse(null); }

    public Enrollment createEnrollment(Enrollment enrollment) {
        // Validation: Kiểm tra xem khóa học và giảng viên có tồn tại thật hay không trước khi đăng ký
        if (courseRepo.findById(enrollment.getCourseId()).isEmpty() ||
                instructorRepo.findById(enrollment.getInstructorId()).isEmpty()) {
            return null;
        }
        return repo.create(enrollment);
    }

    public Enrollment updateEnrollment(Long id, Enrollment enrollment) {
        if (courseRepo.findById(enrollment.getCourseId()).isEmpty() ||
                instructorRepo.findById(enrollment.getInstructorId()).isEmpty()) {
            return null;
        }
        return repo.update(id, enrollment);
    }

    public Enrollment deleteEnrollmentById(Long id) {
        Optional<Enrollment> found = repo.findById(id);
        if (found.isPresent()) {
            repo.deleteById(id);
            return found.get();
        }
        return null;
    }
}