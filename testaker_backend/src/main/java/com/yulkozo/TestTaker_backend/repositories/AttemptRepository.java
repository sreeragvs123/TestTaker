package com.yulkozo.TestTaker_backend.repositories;

public interface AttemptRepository extends MongoRepository<Attempt, String> {
    List<Attempt> findByStudentId(String studentId);
}