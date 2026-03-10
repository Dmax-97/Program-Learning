package com.elearning.controller;

import com.elearning.model.*;
import com.elearning.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // permette chiamate dal frontend Vue
public class AppController {

    private final CourseRepository courses;
    private final LessonRepository lessons;
    private final QuizRepository quizzes;
    private final ProgressRepository progress;

    public AppController(CourseRepository courses, LessonRepository lessons,
                         QuizRepository quizzes, ProgressRepository progress) {
        this.courses = courses;
        this.lessons = lessons;
        this.quizzes = quizzes;
        this.progress = progress;
    }

    // ─── CORSI ───────────────────────────────────────────────

    // GET /api/courses → tutti i corsi
    @GetMapping("/courses")
    public List<Course> getCourses() {
        return courses.findAll();
    }

    // GET /api/courses/1 → singolo corso
    @GetMapping("/courses/{id}")
    public Course getCourse(@PathVariable Long id) {
        return courses.findById(id).orElseThrow();
    }

    // ─── LEZIONI ─────────────────────────────────────────────

    // GET /api/courses/1/lessons → lezioni del corso
    @GetMapping("/courses/{id}/lessons")
    public List<Lesson> getLessons(@PathVariable Long id) {
        return lessons.findByCourseIdOrderByOrderIndex(id);
    }

    // GET /api/lessons/5 → singola lezione
    @GetMapping("/lessons/{id}")
    public Lesson getLesson(@PathVariable Long id) {
        return lessons.findById(id).orElseThrow();
    }

    // ─── QUIZ ─────────────────────────────────────────────────

    // GET /api/courses/1/quiz → domande del quiz
    @GetMapping("/courses/{id}/quiz")
    public List<Quiz> getQuiz(@PathVariable Long id) {
        return quizzes.findByCourseId(id);
    }

    // POST /api/courses/1/quiz/submit?username=mario
    // Body: { "1": "A", "2": "C", "3": "B" }  (quizId → risposta)
    @PostMapping("/courses/{id}/quiz/submit")
    public Map<String, Object> submitQuiz(
            @PathVariable Long id,
            @RequestParam String username,
            @RequestBody Map<Long, String> answers) {

        List<Quiz> domande = quizzes.findByCourseId(id);
        int corrette = 0;

        for (Quiz q : domande) {
            String risposta = answers.get(q.getId());
            if (risposta != null && risposta.equalsIgnoreCase(q.getCorrectOption())) {
                corrette++;
            }
        }

        int totale = domande.size();
        int punteggio = totale > 0 ? (corrette * 100 / totale) : 0;
        boolean superato = punteggio >= 70;

        return Map.of(
            "punteggio", punteggio,
            "corrette", corrette,
            "totale", totale,
            "superato", superato
        );
    }

    // ─── PROGRESSI ───────────────────────────────────────────

    // POST /api/progress?username=mario&lessonId=3&courseId=1 → segna lezione completata
    @PostMapping("/progress")
    public ResponseEntity<String> completeLesson(
            @RequestParam String username,
            @RequestParam Long lessonId,
            @RequestParam Long courseId) {

        // se esiste già non la dupliciamo
        if (progress.findByUsernameAndLessonId(username, lessonId).isPresent()) {
            return ResponseEntity.ok("già completata");
        }

        progress.save(new Progress(username, lessonId, courseId));
        return ResponseEntity.ok("completata!");
    }

    // GET /api/progress?username=mario&courseId=1 → quante lezioni completate
    @GetMapping("/progress")
    public Map<String, Object> getProgress(
            @RequestParam String username,
            @RequestParam Long courseId) {

        int totale = lessons.findByCourseIdOrderByOrderIndex(courseId).size();
        long completate = progress.countByUsernameAndCourseId(username, courseId);
        int percentuale = totale > 0 ? (int)(completate * 100 / totale) : 0;

        return Map.of(
            "completate", completate,
            "totale", totale,
            "percentuale", percentuale
        );
    }

    // GET /api/progress/all?username=mario → tutte le lezioni completate
    @GetMapping("/progress/all")
    public List<Progress> getAllProgress(@RequestParam String username) {
        return progress.findByUsername(username);
    }
}
