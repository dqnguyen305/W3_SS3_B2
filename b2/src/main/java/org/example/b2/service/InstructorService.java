package org.example.b2.service;

import org.example.b2.model.Instructor;
import org.example.b2.repository.InstructorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class InstructorService {
    private final InstructorRepository repo;

    public InstructorService(InstructorRepository repo) { this.repo = repo; }

    public List<Instructor> getAllInstructors() { return repo.findAll(); }

    public Instructor getInstructorById(Long id) { return repo.findById(id).orElse(null); }

    public Instructor createInstructor(Instructor instructor) { return repo.create(instructor); }

    public Instructor updateInstructor(Long id, Instructor instructor) { return repo.update(id, instructor); }

    public Instructor deleteInstructorById(Long id) {
        Optional<Instructor> found = repo.findById(id);
        if (found.isPresent()) {
            repo.deleteById(id);
            return found.get();
        }
        return null;
    }
}