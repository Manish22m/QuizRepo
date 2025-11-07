package com.manish.QuizeApp.repository;

import com.manish.QuizeApp.model.QuestionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface QuestionRepo extends JpaRepository<QuestionEntity, Integer> {
    List<QuestionEntity> findByCategory(String category);

    @Query(value ="SELECT * FROM question q where q.category = :category ORDER BY RANDOM() LIMIT :numQ" , nativeQuery = true)
    List<QuestionEntity> findRandomQuestionByCategory(String category, int numQ);
}
