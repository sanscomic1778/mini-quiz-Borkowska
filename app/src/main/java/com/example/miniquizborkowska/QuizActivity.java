package com.example.miniquizborkowska;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizActivity extends AppCompatActivity {
    private TextView questionText;
    private  TextView scoreText;
    private Button A, B, C;
    private List<Question> questionList;
    private int currentQuestion = 0;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        questionText = findViewById(R.id.Question);
        scoreText = findViewById(R.id.CurrentScore);
        A = findViewById(R.id.AnswA);
        B = findViewById(R.id.AnswB);
        C = findViewById(R.id.AnswC);
        loadQuestions();
        showQuestion();

        View.OnClickListener listener = v -> {
            Button click = (Button) v;
            Question q = questionList.get(currentQuestion);
            if(click.getText().toString().equals(q.getCorrect())){
                score++;
            }
            currentQuestion++;
            if(currentQuestion<5){
                showQuestion();
                scoreText.setText("Wynik: " + score);
            } else {
                finishQuiz();
            }
        };
        A.setOnClickListener(listener);
        B.setOnClickListener(listener);
        C.setOnClickListener(listener);
    }
    private void loadQuestions(){
        questionList = new ArrayList<>();
        questionList.add(new Question("Kierujesz pojazdem osobowym z przyczepą, jadąc autostradą. Jakiej prędkości nie wolno Ci przekroczyć?", "80 km/h", "100 km/h", "90 km/h", "80 km/h"));
        questionList.add(new Question("Czy stan i ładunek pojazdu są czynnikami które należy uwzględniać podczas dobierania prędkości jazdy?", "Tak", "Tak, ale tylko jeżeli kierujesz samochodem ciężarowym", "Tak, ale tylko w przypadku oblodzonej nawierzchni jezdni", "Tak"));
        questionList.add(new Question("Czy prowadząc pojazd silnikowy z przyczepą w strefie zamieszkania masz prawo jechać z prędkością 30 km/h?", "Tak, ale tylko po zmroku", "Tak", "Nie", "Nie"));
        questionList.add(new Question("Jaki wpływ ma prędkość jazdy na kąt widzenia kierującego samochodem osobowym?", "Wraz ze wzrostem prędkości kąt widzenia jest większy", "Wraz ze wzrostem prędkości kąt widzenia jest mniejszy", "Nie ma żadnego wpływu", "Wraz ze wzrostem prędkości kąt widzenia jest mniejszy"));
        questionList.add(new Question("Jaki czynnik powoduje zmniejszenie pola widzenia kierującego pojazdem?", "Duża prędkość jazdy", "Dobra przejrzystość powietrza", "Zbyt mała prędkość", "Duża prędkość jazdy"));
        questionList.add(new Question("Jak duży odstęp od poprzedzającego pojazdu należy utrzymywać, kierując samochodem osobowym poza obszarem zabudowanym w tunelu o długości 600 metrów?", "Nie mniejszy niż 50 metrów", "Nie mniejszy niż 40 metrów", "Nie mniejszy niż 30 metrów", "Nie mniejszy niż 50 metrów"));
        questionList.add(new Question("Który z czynników ma bezpośredni wpływ na długość drogi zatrzymania samochodu osobowego?", "Czas reakcji kierującego pojazdem", "Masa pasażerów", "Masa pojazdu", "Czas reakcji kierującego pojazdem"));
        questionList.add(new Question("Jaki odstęp należy zachować wyprzedzając motocyklistę?", "Bezpieczny, mniejszy niż 1 metr", "Każdy odstęp, ale bezpieczny", "Nie mniejszy niż 1 metr", "Nie mniejszy niż 1 metr"));
        questionList.add(new Question("Czy prędkość przy jakiej doszło do wypadku ma wpływ na jego skutki?", "Nie", "Tak, ale tylko przy czołowym zderzeniu", "Tak", "Tak"));
        questionList.add(new Question("Który bieg jest właściwy do rozpoczęcia jazdy samochodem osobowym na suchej nawierzchni?", "Drugi", "Pierwszy", "Ten, na którym jazda została zakończona", "Pierwszy"));
        Collections.shuffle(questionList);
        questionList = questionList.subList(0,5);
    }
    private void showQuestion(){
        Question q = questionList.get(currentQuestion);
        questionText.setText(q.getQuestion());
        A.setText(q.getA());
        B.setText(q.getB());
        C.setText(q.getC());
    }
    private void finishQuiz(){
        new AlertDialog.Builder(this)
                .setTitle("Podsumowanie Quizu")
                .setMessage("Twój wynik to: " + score + "/5")
                .setPositiveButton("OK", (d, w)->{
                    Intent resultIntent = new Intent();
                    resultIntent.putExtra("score", score);
                    setResult(RESULT_OK, resultIntent);
                    finish();
                })
                .show();
    }
}