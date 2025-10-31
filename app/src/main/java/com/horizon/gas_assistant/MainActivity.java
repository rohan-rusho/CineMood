package com.horizon.gas_assistant;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText inputUserName;
    private Spinner spinnerMood;
    private AppCompatButton btnSuggestMovie, btnCopyCineMood, btnShareCineMood, btnResetCineMood;
    private CardView resultCardCineMood;
    private TextView textCineMoodResult;
    private String cineMoodResultText = "";

    private final String[] happyMovies = {
            "The Pursuit of Happyness",
            "Paddington 2",
            "Singin’ in the Rain",
            "School of Rock",
            "Amélie"
    };
    private final String[] sadMovies = {
            "The Fault in Our Stars",
            "Schindler's List",
            "Grave of the Fireflies",
            "Manchester by the Sea",
            "A Silent Voice"
    };
    private final String[] romanticMovies = {
            "La La Land",
            "Pride & Prejudice",
            "The Notebook",
            "Before Sunrise",
            "Eternal Sunshine of the Spotless Mind"
    };
    private final String[] thrillingMovies = {
            "Inception",
            "Mad Max: Fury Road",
            "The Dark Knight",
            "Parasite",
            "Gone Girl"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputUserName = findViewById(R.id.inputUserName);
        spinnerMood = findViewById(R.id.spinnerMood);
        btnSuggestMovie = findViewById(R.id.btnSuggestMovie);
        btnCopyCineMood = findViewById(R.id.btnCopyCineMood);
        btnShareCineMood = findViewById(R.id.btnShareCineMood);
        btnResetCineMood = findViewById(R.id.btnResetCineMood);
        resultCardCineMood = findViewById(R.id.resultCardCineMood);
        textCineMoodResult = findViewById(R.id.textCineMoodResult);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"Happy", "Sad", "Romantic", "Thrilling"});
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMood.setAdapter(adapter);

        btnSuggestMovie.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                suggestMovie();
            }
        });

        btnCopyCineMood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyCineMoodResult();
            }
        });

        btnShareCineMood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareCineMoodResult();
            }
        });

        btnResetCineMood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });

        btnCopyCineMood.setVisibility(View.GONE);
        btnShareCineMood.setVisibility(View.GONE);
        resultCardCineMood.setVisibility(View.GONE);
    }

    private void suggestMovie() {
        String name = inputUserName.getText().toString().trim();
        String mood = spinnerMood.getSelectedItem().toString();

        String selectedMovie = "";
        Random rand = new Random();
        switch (mood) {
            case "Happy":
                selectedMovie = happyMovies[rand.nextInt(happyMovies.length)];
                break;
            case "Sad":
                selectedMovie = sadMovies[rand.nextInt(sadMovies.length)];
                break;
            case "Romantic":
                selectedMovie = romanticMovies[rand.nextInt(romanticMovies.length)];
                break;
            case "Thrilling":
                selectedMovie = thrillingMovies[rand.nextInt(thrillingMovies.length)];
                break;
            default:
                selectedMovie = "No suggestion available.";
        }

        if (name.isEmpty()) name = "Friend";
        cineMoodResultText = String.format("%s, here are the suggestions:\n\n%s", name, selectedMovie);

        textCineMoodResult.setText(cineMoodResultText);
        resultCardCineMood.setVisibility(View.VISIBLE);
        btnCopyCineMood.setVisibility(View.VISIBLE);
        btnShareCineMood.setVisibility(View.VISIBLE);
    }

    private void copyCineMoodResult() {
        if (!cineMoodResultText.isEmpty()) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("CineMood Suggestion", cineMoodResultText);
            clipboard.setPrimaryClip(clip);
            showToast("Suggestion copied to clipboard");
        }
    }

    private void shareCineMoodResult() {
        if (!cineMoodResultText.isEmpty()) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, cineMoodResultText);
            startActivity(Intent.createChooser(shareIntent, "Share Movie Suggestion"));
        }
    }

    private void resetAll() {
        inputUserName.setText("");
        spinnerMood.setSelection(0);
        resultCardCineMood.setVisibility(View.GONE);
        btnCopyCineMood.setVisibility(View.GONE);
        btnShareCineMood.setVisibility(View.GONE);
        cineMoodResultText = "";
    }

    private void showToast(String msg) {
        android.widget.Toast.makeText(this, msg, android.widget.Toast.LENGTH_SHORT).show();
    }
}