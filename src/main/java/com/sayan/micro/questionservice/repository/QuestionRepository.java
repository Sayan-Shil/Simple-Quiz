package com.sayan.micro.questionservice.repository;

import com.sayan.micro.questionservice.entities.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question,Long> {
    List<Question> findByQuizId(Long id);
}
