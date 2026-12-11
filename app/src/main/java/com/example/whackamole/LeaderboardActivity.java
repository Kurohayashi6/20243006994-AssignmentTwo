package com.example.whackamole;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

public class LeaderboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        int[] avatarIds = {R.id.iv_leaderboard_avatar1, R.id.iv_leaderboard_avatar2, R.id.iv_leaderboard_avatar3, R.id.iv_leaderboard_avatar4, R.id.iv_leaderboard_avatar5};
        int[] nameIds = {R.id.tv_leaderboard_name1, R.id.tv_leaderboard_name2, R.id.tv_leaderboard_name3, R.id.tv_leaderboard_name4, R.id.tv_leaderboard_name5};
        int[] scoreIds = {R.id.tv_leaderboard_score1, R.id.tv_leaderboard_score2, R.id.tv_leaderboard_score3, R.id.tv_leaderboard_score4, R.id.tv_leaderboard_score5};

        List<Player> players = Leaderboard.getInstance().getLeaderboard();

        for (int i = 0; i < 5; i++) {
            ImageView ivAvatar = findViewById(avatarIds[i]);
            TextView tvName = findViewById(nameIds[i]);
            TextView tvScore = findViewById(scoreIds[i]);

            if (i < players.size()) {
                Player p = players.get(i);
                tvName.setText(p.getPlayerName() + " scored:");
                tvScore.setText(String.valueOf(p.getPlayerScore()));
                switch (p.getPlayerAvatar()) {
                    case "blue": ivAvatar.setImageResource(R.drawable.img_blue_mole); break;
                    case "orange": ivAvatar.setImageResource(R.drawable.img_orange_mole); break;
                    case "green": ivAvatar.setImageResource(R.drawable.img_green_mole); break;
                    case "purple": ivAvatar.setImageResource(R.drawable.img_purple_mole); break;
                    case "pink": ivAvatar.setImageResource(R.drawable.img_pink_mole); break;
                    default: ivAvatar.setImageResource(R.drawable.img_grey_mole); break;
                }
            } else {
                tvName.setText("");
                tvScore.setText("");
            }
        }
    }
}