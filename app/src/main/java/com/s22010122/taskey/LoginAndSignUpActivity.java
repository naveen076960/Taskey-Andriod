package com.s22010122.taskey1;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class LoginAndSignUpActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_and_sign_up);

        Button button = findViewById(R.id.btn_gologin);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to LoginActivity activity
                Intent intent = new Intent(LoginAndSignUpActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        // Find the TextView for sign up
        TextView signUpTextView = findViewById(R.id.signup);
        signUpTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to Sign.java screen
                Intent intent = new Intent(LoginAndSignUpActivity.this, SignupActivity.class);
                startActivity(intent);
            }
        });
    }
}
