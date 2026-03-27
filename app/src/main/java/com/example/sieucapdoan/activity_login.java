package com.example.sieucapdoan;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

public class activity_login extends AppCompatActivity {

    LinearLayout card;
    Button btnLogin;
    ProgressBar progress;
    EditText edtEmail, edtPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        View root = findViewById(R.id.rootLayout);
        card = findViewById(R.id.cardLogin);
        btnLogin = findViewById(R.id.btnLogin);
        progress = findViewById(R.id.progress);
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);

        // 🎨 Background gradient
        GradientDrawable bg = new GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                new int[]{
                        Color.parseColor("#1E3C72"),
                        Color.parseColor("#2A5298")
                });
        root.setBackground(bg);

        // 🧱 Card bo góc
        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setColor(Color.WHITE);
        cardBg.setCornerRadius(40f);
        card.setBackground(cardBg);
        card.setElevation(20f);

        // ✏️ Input style
        GradientDrawable edtBg = new GradientDrawable();
        edtBg.setColor(Color.parseColor("#F5F7FA"));
        edtBg.setCornerRadius(20f);
        edtBg.setStroke(2, Color.parseColor("#DADADA"));

        edtEmail.setBackground(edtBg);
        edtPassword.setBackground(edtBg);

        // 🔵 Button gradient
        GradientDrawable btnBg = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{
                        Color.parseColor("#36D1DC"),
                        Color.parseColor("#5B86E5")
                });
        btnBg.setCornerRadius(50f);
        btnLogin.setBackground(btnBg);

        // 🔥 Animation khi bấm
        btnLogin.setOnClickListener(v -> {

            ObjectAnimator scaleX = ObjectAnimator.ofFloat(btnLogin, "scaleX", 1f, 0.9f, 1f);
            ObjectAnimator scaleY = ObjectAnimator.ofFloat(btnLogin, "scaleY", 1f, 0.9f, 1f);

            scaleX.setDuration(200);
            scaleY.setDuration(200);

            scaleX.setInterpolator(new DecelerateInterpolator());
            scaleY.setInterpolator(new DecelerateInterpolator());

            scaleX.start();
            scaleY.start();

            // loading
            progress.setVisibility(View.VISIBLE);
            btnLogin.setEnabled(false);

            btnLogin.postDelayed(() -> {

                progress.setVisibility(View.GONE);

                startActivity(new Intent(activity_login.this, MainActivity.class));
                finish();

            }, 1500);
        });
    }
}