package com.example.enrollment_service.service;

import com.example.enrollment_service.dto.EnrollmentRequest;
import com.example.enrollment_service.entity.Enrollment;
import com.example.enrollment_service.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;

    @Override
    public Enrollment enroll(EnrollmentRequest request) {
        boolean alreadyEnrolled = enrollmentRepository
                .findByStudentIdAndCourseId(request.getStudentId(), request.getCourseId())
                .isPresent();

        if (alreadyEnrolled) {
            throw new RuntimeException("Student already enrolled in this course.");
        }

        Enrollment enrollment = Enrollment.builder()
                .studentId(request.getStudentId())
                .courseId(request.getCourseId())
                .enrollmentDate(String.valueOf(LocalDate.now()))
                .build();

        return enrollmentRepository.save(enrollment);
    }

    @Override
    public List<Enrollment> getEnrollmentsByStudent(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    @Override
    public List<Enrollment> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }

    @Override
    public boolean isEnrolled(Long studentId, Long courseId) {
        return enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId).isPresent();
    }

    @Override
    public boolean unenroll(Long studentId, Long courseId) {
        return enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId)
                .map(enrollment -> {
                    enrollmentRepository.delete(enrollment);
                    return true;
                })
                .orElse(false);
    }
}
