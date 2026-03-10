package com.elearning.model;

import jakarta.persistence.*;

@Entity
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long courseId;
    private String question;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String correctOption; // "A", "B", "C", "D"

    public Quiz() {}

    public Quiz(Long courseId, String question,
                String optionA, String optionB, String optionC, String optionD,
                String correctOption) {
        this.courseId = courseId;
        this.question = question;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctOption = correctOption;
    }

    public Long getId() { return id; }
    public Long getCourseId() { return courseId; }
    public String getQuestion() { return question; }
    public String getOptionA() { return optionA; }
    public String getOptionB() { return optionB; }
    public String getOptionC() { return optionC; }
    public String getOptionD() { return optionD; }
    public String getCorrectOption() { return correctOption; }

    public void setId(Long id) { this.id = id; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    public void setQuestion(String question) { this.question = question; }
    public void setOptionA(String v) { this.optionA = v; }
    public void setOptionB(String v) { this.optionB = v; }
    public void setOptionC(String v) { this.optionC = v; }
    public void setOptionD(String v) { this.optionD = v; }
    public void setCorrectOption(String v) { this.correctOption = v; }
}
