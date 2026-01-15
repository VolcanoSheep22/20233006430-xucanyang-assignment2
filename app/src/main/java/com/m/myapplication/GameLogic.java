package com.m.myapplication;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Random;

public class GameLogic {
    private final long MOLE_DISPLAY_TIME = 1000;
    private final long GAME_DURATION = 30000;

    private int currentScore;
    private int currentMoleIndex;
    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private Random random;
    private ArrayList<Mole> moles;
    private TextView scoreTextView;
    private TextView timerTextView;
    private boolean isGameRunning;
    private Context context;

    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.moles = new ArrayList<>();
        this.random = new Random();
        this.moleHandler = new Handler();

        for (int i = 0; i < moleViews.size(); i++) {
            moles.add(new Mole(i, moleViews.get(i)));
        }
    }

    public void startGame() {
        currentScore = 0;
        isGameRunning = true;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }

    private void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timerTextView.setText("Timer: " + millisUntilFinished / 1000);
            }

            @Override
            public void onFinish() {
                stopMoleLoop();
                isGameRunning = false;
                timerTextView.setText("Timer: 0");
                ((GameActivity)context).endGame(currentScore);
            }
        }.start();
    }

    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) return;

                hideMole();
                int index = random.nextInt(moles.size());
                showMole(index);
                currentMoleIndex = index;

                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
        hideMole();
    }

    public void showMole(int index) {
        Mole mole = moles.get(index);
        mole.setVisible(true);
        mole.getImageView().setImageResource(R.drawable.img_with_mole);

        mole.getImageView().setOnClickListener(v -> {
            if (isGameRunning && mole.isVisible()) {
                currentScore++;
                updateScoreText();
                hideMole();

                mole.getImageView().setOnClickListener(null);
            }
        });
    }

    private void hideMole() {
        for (Mole mole : moles) {
            if (mole.isVisible()) {
                mole.setVisible(false);
                mole.getImageView().setImageResource(R.drawable.img_without_mole);
                mole.getImageView().setOnClickListener(null);
            }
        }
    }

    private void updateScoreText() {
        scoreTextView.setText("Score: " + currentScore);
    }
}