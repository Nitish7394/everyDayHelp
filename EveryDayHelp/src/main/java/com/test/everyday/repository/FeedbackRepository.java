package com.test.everyday.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.test.everyday.entity.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, String> {
    List<Feedback> findAllByOrderByRatingDesc();
}
