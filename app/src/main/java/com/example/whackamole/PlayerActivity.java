package com.example.whackamole;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class PlayerActivity extends AppCompatActivity {
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        TextView tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        finalScore = getIntent().getIntExtra("score", 0);
        tv_playerscore.setText("Score: " + finalScore);
    }

    public void onclickSubmit(View view) {
        String name = et_playername.getText().toString().trim();
        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedId = rg_avatar.getCheckedRadioButtonId();
        String avatarColor = "grey";
        if (selectedId == R.id.rb_blue) avatarColor = "blue";
        else if (selectedId == R.id.rb_orange) avatarColor = "orange";
        else if (selectedId == R.id.rb_green) avatarColor = "green";
        else if (selectedId == R.id.rb_purple) avatarColor = "purple";
        else if (selectedId == R.id.rb_pink) avatarColor = "pink";

        Leaderboard.getInstance().updateLeaderboard(new Player(name, avatarColor, finalScore));
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}