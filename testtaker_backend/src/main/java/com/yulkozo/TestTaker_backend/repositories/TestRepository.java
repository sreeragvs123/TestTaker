package com.yulkozo.TestTaker_backend.repositories;

public interface TestRepository extends MongoRepository<Test, String> {
    List<Test> findByTeacherId(String teacherId);
}