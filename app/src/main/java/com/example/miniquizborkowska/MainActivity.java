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

import com.google.android.material.color.utilities.Score;

public class MainActivity extends AppCompatActivity {
    private TextView ScoreText;
    private Button QuizBegin;
    private Button ResetBtn;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ScoreText = findViewById(R.id.ScoreText);
        QuizBegin = findViewById(R.id.QuizBegin);
        ResetBtn = findViewById(R.id.ResetBtn);

        QuizBegin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(score > 0){
                    new AlertDialog.Builder(MainActivity.this)
                            .setMessage("Należy najpierw zresetować quiz, żeby uruchomić go ponownie!")
                            .setPositiveButton("OK", null)
                            .show();
                }else{
                    Intent Quiz = new Intent(MainActivity.this, QuizActivity.class);
                    startActivityForResult(Quiz, 1);
                }
            }
        });
        ResetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                score = 0;
                ScoreText.setText("Wynik: 0");
            }
        });
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data){
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == 1 && resultCode == RESULT_OK){
            score = data.getIntExtra("score", 0);
            ScoreText.setText("Wynik: "+ score);
        }
    }
}