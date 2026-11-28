package com.example.autoling;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(24, 30, 24, 30);
        root.setBackgroundColor(Color.rgb(13, 10, 25));

        TextView title = new TextView(this);
        title.setText("AUTO LING");
        title.setTextSize(32);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(Color.rgb(190, 120, 255));
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("LING TRAINING PANEL");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(13);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle);

        addButton("ULTIMATE DETECT");
        addButton("4 SWORD COMBO");
        addButton("SKILL 1 WALL JUMP");

        setContentView(root);
    }

    private void addButton(String name) {
        Button button = new Button(this);
        button.setText(name);
        button.setTextColor(Color.WHITE);
        button.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(
                Color.rgb(115, 45, 210)
            )
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                60
            );

        params.setMargins(0, 18, 0, 0);
        root.addView(button, params);

        button.setOnClickListener(v ->
            Toast.makeText(
                this,
                name + " - Practice mode",
                Toast.LENGTH_SHORT
            ).show()
        );
    }
}
