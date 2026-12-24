package com.example.feedback.repository;

import com.example.feedback.model.Feedback;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FeedbackRepository extends MongoRepository<Feedback, String> {

    // Spring Data builds the query from the method name
    List<Feedback> findAllByOrderByCreatedAtDesc();
}