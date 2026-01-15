package com.m.myapplication;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class PlayerActivity extends AppCompatActivity {
    private int finalScore;
    private EditText etPlayerName;
    private RadioGroup rgAvatar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        finalScore = getIntent().getIntExtra("SCORE", 0);
        TextView tvScore = findViewById(R.id.tv_playerscore);
        tvScore.setText("Score: " + finalScore);

        etPlayerName = findViewById(R.id.et_playername);
        rgAvatar = findViewById(R.id.rg_avatar);
    }

    public void onClickSubmit(View view) {
        String name = etPlayerName.getText().toString();
        if (name.isEmpty()) name = "Unknown";

        int selectedId = rgAvatar.getCheckedRadioButtonId();
        Drawable avatar = null;

        if (selectedId == R.id.rb_blue) {
            avatar = ContextCompat.getDrawable(this, R.drawable.img_blue_mole);
        } else if (selectedId == R.id.rb_orange) {
            avatar = ContextCompat.getDrawable(this, R.drawable.img_orange_mole);
        } else if (selectedId == R.id.rb_green) {
            avatar = ContextCompat.getDrawable(this, R.drawable.img_green_mole);
        } else if (selectedId == R.id.rb_purple) {
            avatar = ContextCompat.getDrawable(this, R.drawable.img_purple_mole);
        } else if (selectedId == R.id.rb_pink) {
            avatar = ContextCompat.getDrawable(this, R.drawable.img_pink_mole);
        } else {
            avatar = ContextCompat.getDrawable(this, R.drawable.img_grey_mole);
        }

        Player newPlayer = new Player(name, avatar, finalScore);
        Leaderboard.getInstance().updateLeaderboard(newPlayer);

        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);
    }
}