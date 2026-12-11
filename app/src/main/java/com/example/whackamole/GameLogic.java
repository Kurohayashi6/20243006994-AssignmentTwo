package com.example.whackamole;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Random;

public class GameLogic {
    private static final long MOLE_DISPLAY_TIME = 1000;
    private static final long GAME_DURATION = 30000;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;
    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private ArrayList<Mole> moles;
    private TextView scoreText;
    private TextView timerText;
    private Context context;
    private Random random;

    public GameLogic(Context context, ArrayList<ImageView> moleViews, TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreText = scoreText;
        this.timerText = timerText;
        this.currentScore = 0;
        this.timeRemaining = 30;
        this.moleHandler = new Handler();
        this.random = new Random();
        this.moles = new ArrayList<>();

        for (int i = 0; i < moleViews.size(); i++) {
            moles.add(new Mole(i, moleViews.get(i)));
        }
    }

    public void startGame() {
        currentScore = 0;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }

    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000);
                timerText.setText("Time: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                stopMoleLoop();
                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra("score", currentScore);
                context.startActivity(intent);
            }
        }.start();
    }

    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                hideMole();
                showMole(random.nextInt(9));
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
        if (gameTimer != null) gameTimer.cancel();
        hideMole();
    }

    public void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex != -1) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = -1;
        }
    }

    public void onMoleClicked(int index) {
        if (index == currentMoleIndex && moles.get(index).isVisible()) {
            currentScore++;
            updateScoreText();
            hideMole();
        }
    }

    private void updateScoreText() {
        scoreText.setText("Score: " + currentScore);
    }
}
