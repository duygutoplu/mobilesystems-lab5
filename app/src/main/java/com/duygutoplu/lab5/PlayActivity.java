package com.duygutoplu.lab5;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

/**
 * The room screen. A single screen re-drawn from the {@link MazeGame} model
 * whenever the player moves, so it behaves as if every room were its own page.
 * The four direction buttons are tinted green when that door is open (and in
 * bounds) and grey otherwise, so illegal moves cannot be made. Stepping onto
 * the exit room (value 0) opens {@link DoneActivity}.
 */
public class PlayActivity extends AppCompatActivity {

    private MazeGame game;

    private TextView coords;
    private TextView value;
    private TextView steps;
    private TextView map;
    private Button left, right, up, down;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_play);

        game = new MazeGame();

        coords = findViewById(R.id.coords);
        value = findViewById(R.id.value);
        steps = findViewById(R.id.steps);
        map = findViewById(R.id.map);
        left = findViewById(R.id.left);
        right = findViewById(R.id.right);
        up = findViewById(R.id.up);
        down = findViewById(R.id.down);

        left.setOnClickListener(v -> attempt(MazeGame.Dir.LEFT_DIR));
        right.setOnClickListener(v -> attempt(MazeGame.Dir.RIGHT_DIR));
        up.setOnClickListener(v -> attempt(MazeGame.Dir.UP_DIR));
        down.setOnClickListener(v -> attempt(MazeGame.Dir.DOWN_DIR));

        if (state != null) {
            game.restore(state.getInt("row"), state.getInt("col"),
                    state.getInt("steps"), state.getIntArray("seen"));
        }
        draw();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle out) {
        super.onSaveInstanceState(out);
        out.putInt("row", game.row());
        out.putInt("col", game.col());
        out.putInt("steps", game.steps());
        out.putIntArray("seen", game.snapshotVisited());
    }

    private void attempt(MazeGame.Dir dir) {
        MazeGame.Step result = game.go(dir);
        if (result == MazeGame.Step.EXIT) {
            Intent intent = new Intent(this, DoneActivity.class);
            intent.putExtra(DoneActivity.EXTRA_STEPS, game.steps());
            startActivity(intent);
            finish();
            return;
        }
        draw();
    }

    private void draw() {
        coords.setText(getString(R.string.coords, game.row(), game.col()));
        value.setText(getString(R.string.value, game.valueHere()));
        steps.setText(getString(R.string.steps, game.steps()));
        map.setText(drawMap());
        tint(left, MazeGame.Dir.LEFT_DIR);
        tint(right, MazeGame.Dir.RIGHT_DIR);
        tint(up, MazeGame.Dir.UP_DIR);
        tint(down, MazeGame.Dir.DOWN_DIR);
    }

    private void tint(Button button, MazeGame.Dir dir) {
        boolean open = game.canGo(dir);
        button.setEnabled(open);
        button.setBackgroundTintList(ColorStateList.valueOf(
                getColor(open ? R.color.open : R.color.shut)));
    }

    /** Bonus map: [x] current, [.] visited, [ ] unknown. */
    private String drawMap() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < game.rows(); r++) {
            for (int c = 0; c < game.cols(); c++) {
                if (game.isPlayer(r, c)) {
                    sb.append("[x]");
                } else if (game.visited(r, c)) {
                    sb.append("[.]");
                } else {
                    sb.append("[ ]");
                }
            }
            if (r < game.rows() - 1) {
                sb.append('\n');
            }
        }
        return sb.toString();
    }
}
