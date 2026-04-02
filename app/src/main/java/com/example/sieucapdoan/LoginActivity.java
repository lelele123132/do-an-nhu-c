package com.example.sieucapdoan;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.MotionEvent;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {

    EditText email, password;
    Button btnLogin, btnGoRegister;
    ProgressBar progressBar;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        btnLogin = findViewById(R.id.btnLogin);
        btnGoRegister = findViewById(R.id.btnGoRegister);

        // 🔥 thêm loading (nhớ thêm ProgressBar trong XML nếu muốn dùng)
        progressBar = new ProgressBar(this);
        progressBar.setVisibility(ProgressBar.GONE);

        mAuth = FirebaseAuth.getInstance();

        // ✨ Hiệu ứng nhấn (scale)
        setButtonEffect(btnLogin);
        setButtonEffect(btnGoRegister);

        // 🔐 LOGIN
        btnLogin.setOnClickListener(v -> {

            String userEmail = email.getText().toString().trim();
            String userPass = password.getText().toString().trim();

            if (userEmail.isEmpty() || userPass.isEmpty()) {
                Toast.makeText(this, "Nhập đầy đủ", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(userEmail).matches()) {
                Toast.makeText(this, "Email không hợp lệ", Toast.LENGTH_SHORT).show();
                return;
            }

            // 🔥 hiệu ứng loading
            btnLogin.setEnabled(false);
            btnLogin.setAlpha(0.7f);
            btnLogin.setText("Đang đăng nhập...");

            mAuth.signInWithEmailAndPassword(userEmail, userPass)
                    .addOnCompleteListener(task -> {

                        // reset UI
                        btnLogin.setEnabled(true);
                        btnLogin.setAlpha(1f);
                        btnLogin.setText("Đăng nhập");

                        if (task.isSuccessful()) {
                            Toast.makeText(this, "Login OK 😎", Toast.LENGTH_SHORT).show();
                            goMain();
                        } else {
                            Toast.makeText(this, "Sai tài khoản hoặc mật khẩu", Toast.LENGTH_LONG).show();
                        }
                    });
        });

        // 👉 chuyển sang đăng ký
        btnGoRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class))
        );
    }

    // ✨ hiệu ứng nhấn nút (scale mượt)
    private void setButtonEffect(Button btn) {
        btn.setOnTouchListener((v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).start();
                    break;
                case MotionEvent.ACTION_UP:
                case MotionEvent.ACTION_CANCEL:
                    v.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                    break;
            }
            return false;
        });
    }

    private void goMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}