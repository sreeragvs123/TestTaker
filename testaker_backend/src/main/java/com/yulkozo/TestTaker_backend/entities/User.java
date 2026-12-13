package com.yulkozo.TestTaker_backend.entities;

import com.yulkozo.TestTaker_backend.entities.enums.Role;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("users")
class User {
    @Id
    String id;
    String name;
    String email;       // make unique
    String passwordHash;
    Role role;          // TEACHER or STUDENT
}