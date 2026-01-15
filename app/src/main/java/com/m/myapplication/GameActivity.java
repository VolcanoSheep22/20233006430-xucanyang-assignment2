package com.m.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class GameActivity extends AppCompatActivity {
    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        TextView timerText = findViewById(R.id.tv_timer_text);
        TextView scoreText = findViewById(R.id.tv_score_text);

        ArrayList<ImageView> moleViews = new ArrayList<>();
        moleViews.add(findViewById(R.id.iv_mole_01));
        moleViews.add(findViewById(R.id.iv_mole_02));
        moleViews.add(findViewById(R.id.iv_mole_03));
        moleViews.add(findViewById(R.id.iv_mole_04));
        moleViews.add(findViewById(R.id.iv_mole_05));
        moleViews.add(findViewById(R.id.iv_mole_06));
        moleViews.add(findViewById(R.id.iv_mole_07));
        moleViews.add(findViewById(R.id.iv_mole_08));
        moleViews.add(findViewById(R.id.iv_mole_09));

        gameLogic = new GameLogic(this, moleViews, scoreText, timerText);
        gameLogic.startGame();
    }

    public void endGame(int score) {
        Intent intent = new Intent(this, PlayerActivity.class);
        intent.putExtra("SCORE", score);
        startActivity(intent);
        finish();
    }
}