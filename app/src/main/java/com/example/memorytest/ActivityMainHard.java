package com.example.memorytest;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ActivityMainHard extends AppCompatActivity {

    TextView tv_p1, tv_p2, tv_highscore_p1, tv_highscore_p2;
    ImageView[] imageViews = new ImageView[20];
    Integer[] cardsArray = {101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 201, 202, 203, 204, 205, 206, 207, 208, 209, 210};
    Map<Integer, Integer> imageMap = new HashMap<>();
    int firstCard, secondCard;
    int clickedFirst, clickedSecond;
    int cardNumber = 1;
    int turn = 1;
    int player1Points = 0, player2Points = 0;
    ScoreDatabaseHelper dbHelper;
    private SoundManager soundManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_hard);
        dbHelper = new ScoreDatabaseHelper(this);
        soundManager = new SoundManager(this);

        tv_p1 = findViewById(R.id.tv_p1);
        tv_p2 = findViewById(R.id.tv_p2);
        tv_highscore_p1 = findViewById(R.id.tv_highscore_p1);
        tv_highscore_p2 = findViewById(R.id.tv_highscore_p2);
        tv_highscore_p1.setText("P1 High Score: " + dbHelper.getHighestScore("Player1"));
        tv_highscore_p2.setText("P2 High Score: " + dbHelper.getHighestScore("Player2"));

        setupImageViews();
        frontOfCardsResources();
        Collections.shuffle(Arrays.asList(cardsArray));
        tv_p1.setTextColor(Color.YELLOW);

        for (int i = 0; i < imageViews.length; i++) {
            final int card = i;
            imageViews[i].setTag(i);
            imageViews[i].setOnClickListener(v -> doStuff(imageViews[card], card));
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Release SoundManager resources
        soundManager.release();
    }

    // Method to play card flip sound effect
    private void playCardFlipSound() {
        soundManager.playCardFlipSound();
    }

    private void setupImageViews() {
        int[] ids = {R.id.iv_11, R.id.iv_12, R.id.iv_13, R.id.iv_14, R.id.iv_21, R.id.iv_22, R.id.iv_23, R.id.iv_24, R.id.iv_31, R.id.iv_32, R.id.iv_33, R.id.iv_34, R.id.iv_41, R.id.iv_42, R.id.iv_43, R.id.iv_44, R.id.iv_51, R.id.iv_52, R.id.iv_53, R.id.iv_54};
        for (int i = 0; i < imageViews.length; i++) {
            imageViews[i] = findViewById(ids[i]);
        }
    }

    private void doStuff(ImageView iv, int card) {
        // Check if the clicked card is already matched or not
        if (iv.getVisibility() != View.VISIBLE) {
            return; // Do nothing if the card is already matched
        }
        playCardFlipSound();
        // Apply flip animation
        ObjectAnimator flipOut = ObjectAnimator.ofFloat(iv, "rotationY", 0f, 90f);
        flipOut.setDuration(250);
        flipOut.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                iv.setImageResource(imageMap.get(cardsArray[card]));
                ObjectAnimator flipIn = ObjectAnimator.ofFloat(iv, "rotationY", 90f, 0f);
                flipIn.setDuration(250);
                flipIn.start();
            }
        });
        flipOut.start();

        if (cardNumber == 1) {
            firstCard = getNormalizedCard(cardsArray[card]);
            cardNumber = 2;
            clickedFirst = card;
            iv.setEnabled(false);
        } else if (cardNumber == 2) {
            secondCard = getNormalizedCard(cardsArray[card]);
            cardNumber = 1;
            clickedSecond = card;

            setAllImageViewsEnabled(false);

            new Handler().postDelayed(this::calculate, 1000);
        }
    }

    private int getNormalizedCard(int card) {
        return card > 200 ? card - 100 : card;
    }

    private void setAllImageViewsEnabled(boolean enabled) {
        for (ImageView imageView : imageViews) {
            imageView.setEnabled(enabled);
        }
    }

    private void calculate() {
        if (firstCard == secondCard) {
            imageViews[clickedFirst].setVisibility(View.INVISIBLE);
            imageViews[clickedSecond].setVisibility(View.INVISIBLE);

            if (turn == 1) {
                player1Points++;
                tv_p1.setText("P1: " + player1Points);
            } else {
                player2Points++;
                tv_p2.setText("P2: " + player2Points);
            }
        } else {
            for (ImageView imageView : imageViews) {
                imageView.setImageResource(R.drawable.ic_back);
            }

            if (turn == 1) {
                turn = 2;
                tv_p1.setTextColor(Color.WHITE);
                tv_p2.setTextColor(Color.YELLOW);
            } else {
                turn = 1;
                tv_p1.setTextColor(Color.YELLOW);
                tv_p2.setTextColor(Color.WHITE);
            }
        }

        setAllImageViewsEnabled(true);
        checkEnd();
    }

    private void checkEnd() {
        boolean gameOver = true;
        for (ImageView imageView : imageViews) {
            if (imageView.getVisibility() != View.INVISIBLE) {
                gameOver = false;
                break;
            }
        }

        if (gameOver) {
            new AlertDialog.Builder(ActivityMainHard.this)
                    .setMessage("GAME OVER!\n\nP1: " + player1Points + "\nP2: " + player2Points)
                    .setCancelable(false)
                    .setPositiveButton("NEW GAME", (dialog, which) -> {
                        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                        startActivity(intent);
                        finish();
                    })
                    .setNegativeButton("EXIT", (dialog, which) -> finish())
                    .show();

            int highestScorePlayer1 = dbHelper.getHighestScore("Player1");
            int highestScorePlayer2 = dbHelper.getHighestScore("Player2");
            if (player1Points >= highestScorePlayer1) {
                dbHelper.addOrUpdateScore("Player1", player1Points);
                highestScorePlayer1 = player1Points; // Update highest score locally
                tv_highscore_p1.setText("P1 High Score: " + highestScorePlayer1);
            }
            if (player2Points >= highestScorePlayer2) {
                dbHelper.addOrUpdateScore("Player2", player2Points);
                highestScorePlayer2 = player2Points; // Update highest score locally
                tv_highscore_p2.setText("P2 High Score: " + highestScorePlayer2);
            }
            onDestroy();
        }
    }

    private void frontOfCardsResources() {
        imageMap.put(101, R.drawable.ic_image101);
        imageMap.put(102, R.drawable.ic_image102);
        imageMap.put(103, R.drawable.ic_image103);
        imageMap.put(104, R.drawable.ic_image104);
        imageMap.put(105, R.drawable.ic_image105);
        imageMap.put(106, R.drawable.ic_image106);
        imageMap.put(107, R.drawable.ic_image107);
        imageMap.put(108, R.drawable.ic_image108);
        imageMap.put(109, R.drawable.ic_image109);
        imageMap.put(110, R.drawable.ic_image110);
        imageMap.put(201, R.drawable.ic_image201);
        imageMap.put(202, R.drawable.ic_image202);
        imageMap.put(203, R.drawable.ic_image203);
        imageMap.put(204, R.drawable.ic_image204);
        imageMap.put(205, R.drawable.ic_image205);
        imageMap.put(206, R.drawable.ic_image206);
        imageMap.put(207, R.drawable.ic_image207);
        imageMap.put(208, R.drawable.ic_image208);
        imageMap.put(209, R.drawable.ic_image209);
        imageMap.put(210, R.drawable.ic_image210);
    }
}


