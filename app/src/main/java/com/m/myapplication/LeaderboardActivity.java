package com.m.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        ArrayList<Player> topPlayers = Leaderboard.getInstance().getLeaderboard();

        if (topPlayers.size() >= 1) {
            Player p = topPlayers.get(0);
            LinearLayout layout = findViewById(R.id.layout_rank_1);
            layout.setVisibility(View.VISIBLE);

            ((ImageView)findViewById(R.id.iv_leaderboard_avatar1)).setImageDrawable(p.getPlayerAvatar());
            ((TextView)findViewById(R.id.tv_leaderboard_name1)).setText(p.getPlayerName());
            ((TextView)findViewById(R.id.tv_leaderboard_score1)).setText(String.valueOf(p.getPlayerScore()));
        }

        if (topPlayers.size() >= 2) {
            Player p = topPlayers.get(1);
            LinearLayout layout = findViewById(R.id.layout_rank_2);
            layout.setVisibility(View.VISIBLE);

            ((ImageView)findViewById(R.id.iv_leaderboard_avatar2)).setImageDrawable(p.getPlayerAvatar());
            ((TextView)findViewById(R.id.tv_leaderboard_name2)).setText(p.getPlayerName());
            ((TextView)findViewById(R.id.tv_leaderboard_score2)).setText(String.valueOf(p.getPlayerScore()));
        }

        if (topPlayers.size() >= 3) {
            Player p = topPlayers.get(2);
            LinearLayout layout = findViewById(R.id.layout_rank_3);
            layout.setVisibility(View.VISIBLE);

            ((ImageView)findViewById(R.id.iv_leaderboard_avatar3)).setImageDrawable(p.getPlayerAvatar());
            ((TextView)findViewById(R.id.tv_leaderboard_name3)).setText(p.getPlayerName());
            ((TextView)findViewById(R.id.tv_leaderboard_score3)).setText(String.valueOf(p.getPlayerScore()));
        }

        if (topPlayers.size() >= 4) {
            Player p = topPlayers.get(3);
            LinearLayout layout = findViewById(R.id.layout_rank_4);
            layout.setVisibility(View.VISIBLE);

            ((ImageView)findViewById(R.id.iv_leaderboard_avatar4)).setImageDrawable(p.getPlayerAvatar());
            ((TextView)findViewById(R.id.tv_leaderboard_name4)).setText(p.getPlayerName());
            ((TextView)findViewById(R.id.tv_leaderboard_score4)).setText(String.valueOf(p.getPlayerScore()));
        }

        if (topPlayers.size() >= 5) {
            Player p = topPlayers.get(4);
            LinearLayout layout = findViewById(R.id.layout_rank_5);
            layout.setVisibility(View.VISIBLE);

            ((ImageView)findViewById(R.id.iv_leaderboard_avatar5)).setImageDrawable(p.getPlayerAvatar());
            ((TextView)findViewById(R.id.tv_leaderboard_name5)).setText(p.getPlayerName());
            ((TextView)findViewById(R.id.tv_leaderboard_score5)).setText(String.valueOf(p.getPlayerScore()));
        }
    }
}