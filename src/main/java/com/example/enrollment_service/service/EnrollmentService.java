package com.example.enrollment_service.service;

import com.example.enrollment_service.dto.EnrollmentRequest;
import com.example.enrollment_service.entity.Enrollment;

import java.util.List;

public interface EnrollmentService {
    Enrollment enroll(EnrollmentRequest request);
    List<Enrollment> getEnrollmentsByStudent(Long studentId);
    List<Enrollment> getEnrollmentsByCourse(Long courseId);
    boolean isEnrolled(Long studentId, Long courseId);
    boolean unenroll(Long studentId, Long courseId);
}
