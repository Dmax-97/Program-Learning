package com.elearning.model;

import jakarta.persistence.*;

@Entity
public class Progress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private Long lessonId;
    private Long courseId;

    public Progress() {}

    public Progress(String username, Long lessonId, Long courseId) {
        this.username = username;
        this.lessonId = lessonId;
        this.courseId = courseId;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public Long getLessonId() { return lessonId; }
    public Long getCourseId() { return courseId; }

    public void setId(Long id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setLessonId(Long lessonId) { this.lessonId = lessonId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
}
