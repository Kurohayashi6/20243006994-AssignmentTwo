package com.example.whackamole;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class GameActivity extends AppCompatActivity {
    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        TextView tvScore = findViewById(R.id.tv_score_text);
        TextView tvTimer = findViewById(R.id.tv_timer_text);

        ArrayList<ImageView> moleViews = new ArrayList<>();
        int[] moleIds = {
                R.id.iv_without_mole_01, R.id.iv_without_mole_02, R.id.iv_without_mole_03,
                R.id.iv_without_mole_04, R.id.iv_without_mole_05, R.id.iv_without_mole_06,
                R.id.iv_without_mole_07, R.id.iv_without_mole_08, R.id.iv_without_mole_09
        };

        for (int i = 0; i < moleIds.length; i++) {
            ImageView iv = findViewById(moleIds[i]);
            moleViews.add(iv);
            final int index = i;
            iv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    gameLogic.onMoleClicked(index);
                }
            });
        }

        gameLogic = new GameLogic(this, moleViews, tvScore, tvTimer);
        gameLogic.startGame();
    }
}