package com.elearning;

import com.elearning.model.*;
import com.elearning.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class App {

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    @Bean
    CommandLineRunner caricaDati(CourseRepository courses,
                                  LessonRepository lessons,
                                  QuizRepository quizzes) {
        return args -> {

            // Corso 1
            Course java = courses.save(new Course(
                "Java Fondamentali",
                "Impara le basi di Java: variabili, classi, OOP.",
                "Principiante"
            ));

            lessons.save(new Lesson(java.getId(), "Cos'è Java",
                "Java è un linguaggio orientato agli oggetti creato nel 1995. " +
                "Gira su qualsiasi sistema grazie alla JVM (Java Virtual Machine).", 1));

            lessons.save(new Lesson(java.getId(), "Variabili e Tipi",
                "In Java ogni variabile ha un tipo: int per numeri interi, " +
                "String per testo, boolean per vero/falso, double per decimali.", 2));

            lessons.save(new Lesson(java.getId(), "Classi e Oggetti",
                "Una classe è un modello. Un oggetto è un'istanza della classe. " +
                "Esempio: la classe 'Auto' definisce colore e velocità; " +
                "ogni auto specifica è un oggetto.", 3));

            quizzes.save(new Quiz(java.getId(),
                "Cosa significa JVM?",
                "Java Variable Manager", "Java Virtual Machine",
                "Java Version Module", "Java Verified Method", "B"));

            quizzes.save(new Quiz(java.getId(),
                "Quale tipo si usa per i numeri interi?",
                "double", "String", "int", "boolean", "C"));

            quizzes.save(new Quiz(java.getId(),
                "Cos'è un oggetto in Java?",
                "Un tipo primitivo", "Un metodo statico",
                "Un'istanza di una classe", "Un'interfaccia", "C"));

            // Corso 2
            Course vue = courses.save(new Course(
                "Vue.js 3 Basics",
                "Costruisci interfacce web reattive con Vue 3.",
                "Intermedio"
            ));

            lessons.save(new Lesson(vue.getId(), "Cos'è Vue.js",
                "Vue è un framework JavaScript per costruire UI. " +
                "È progressivo: puoi usarlo su una piccola parte della pagina " +
                "o costruire tutta l'app con esso.", 1));

            lessons.save(new Lesson(vue.getId(), "ref() e reattività",
                "ref() crea una variabile reattiva: quando cambia, " +
                "Vue aggiorna automaticamente il DOM. " +
                "Esempio: const count = ref(0) — ogni volta che count.value cambia, " +
                "la pagina si aggiorna.", 2));

            lessons.save(new Lesson(vue.getId(), "Componenti",
                "I componenti sono blocchi riutilizzabili di UI. " +
                "Ogni componente ha il suo template HTML, la sua logica JS " +
                "e il suo stile CSS. Si comunicano tramite props ed emit.", 3));

            quizzes.save(new Quiz(vue.getId(),
                "Cosa fa ref() in Vue 3?",
                "Crea un riferimento al DOM", "Crea una variabile reattiva",
                "Importa un componente", "Definisce una route", "B"));

            quizzes.save(new Quiz(vue.getId(),
                "Come si passa dati da parent a child?",
                "emit", "store", "props", "ref", "C"));

            quizzes.save(new Quiz(vue.getId(),
                "Vue Router serve per...",
                "Gestire lo stato globale", "Fare chiamate HTTP",
                "Gestire la navigazione tra pagine", "Animare i componenti", "C"));

            // Corso 3
            Course python = courses.save(new Course(
                "Python per Data Science",
                "Analizza dati e costruisci modelli con Python.",
                "Avanzato"
            ));

            lessons.save(new Lesson(python.getId(), "Cos'è Python",
                "Python è un linguaggio di programmazione creato da Guido van Rossum nel 1991. " +
                "È famoso per la sua sintassi semplice e leggibile. Non usa le parentesi graffe " +
                "come Java: usa invece l'indentazione per definire i blocchi di codice. " +
                "È il linguaggio più usato in Data Science, Machine Learning e AI.", 1));

            lessons.save(new Lesson(python.getId(), "Liste e Dizionari",
                "Le liste in Python si creano con le parentesi quadre: numeri = [1, 2, 3, 4]. " +
                "I dizionari invece usano le parentesi graffe e funzionano come una mappa chiave-valore: " +
                "persona = {'nome': 'Mario', 'età': 30}. " +
                "Entrambi sono strutture fondamentali per gestire collezioni di dati.", 2));

            lessons.save(new Lesson(python.getId(), "Matplotlib — Visualizzare i Dati",
                "Matplotlib è la libreria per creare grafici in Python. " +
                "Con plt.plot() crei un grafico a linee, con plt.bar() un grafico a barre, " +
                "con plt.scatter() un grafico a dispersione. " +
                "Visualizzare i dati è fondamentale in Data Science: un buon grafico " +
                "rivela pattern che i numeri da soli non mostrano.", 3));            

            quizzes.save(new Quiz(python.getId(),
                "Chi ha creato Python?",
                "James Gosling", "Brendan Eich",
                "Guido van Rossum", "Linus Torvalds", "C"));
            
            quizzes.save(new Quiz(python.getId(),
                "Come si crea una lista in Python?",
                "numeros = (1, 2, 3)", "numeros = {1, 2, 3}",
                "numeros = [1, 2, 3]", "numeros = <1, 2, 3>", "C"));

            quizzes.save(new Quiz(python.getId(),
                "Quale funzione di Matplotlib crea un grafico a barre?",
                "plt.plot()", "plt.scatter()",
                "plt.hist()", "plt.bar()", "D"));    

            System.out.println("✅ Dati caricati: 3 corsi, 9 lezioni, 9 quiz");
        };
    }
}
