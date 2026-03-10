package com.elearning.model;

import jakarta.persistence.*;

@Entity
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long courseId;   // riferimento semplice, no @ManyToOne
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;
    
    private int orderIndex;

    public Lesson() {}

    public Lesson(Long courseId, String title, String content, int orderIndex) {
        this.courseId = courseId;
        this.title = title;
        this.content = content;
        this.orderIndex = orderIndex;
    }

    public Long getId() { return id; }
    public Long getCourseId() { return courseId; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public int getOrderIndex() { return orderIndex; }

    public void setId(Long id) { this.id = id; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    public void setTitle(String title) { this.title = title; }
    public void setContent(String content) { this.content = content; }
    public void setOrderIndex(int orderIndex) { this.orderIndex = orderIndex; }
}
