package com.duygutoplu.lab5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Result screen shown after reaching the exit room. Offers "Play again"
 * (a fresh maze) and "Main menu".
 */
public class DoneActivity extends AppCompatActivity {

    public static final String EXTRA_STEPS = "steps";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_done);

        int steps = getIntent().getIntExtra(EXTRA_STEPS, 0);
        ((TextView) findViewById(R.id.doneSteps)).setText(getString(R.string.done_steps, steps));

        findViewById(R.id.againButton).setOnClickListener(v -> {
            startActivity(new Intent(this, PlayActivity.class));
            finish();
        });
        findViewById(R.id.menuButton).setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }
}
