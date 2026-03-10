package com.elearning.repository;

import com.elearning.model.Progress;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProgressRepository extends JpaRepository<Progress, Long> {
    List<Progress> findByUsername(String username);
    List<Progress> findByUsernameAndCourseId(String username, Long courseId);
    Optional<Progress> findByUsernameAndLessonId(String username, Long lessonId);
    long countByUsernameAndCourseId(String username, Long courseId);
}
