package com.ead.ttrs;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class SignupActivity extends AppCompatActivity {

    EditText txtFirstname, txtLastname, txtMobile, txtUsername, txtPassword;
    TextView lblLogin;
    Button btnSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        txtFirstname = findViewById(R.id.inp_firstname);
        txtLastname = findViewById(R.id.inp_lastname);
        txtUsername = findViewById(R.id.inp_username);
        txtPassword = findViewById(R.id.inp_password);
        lblLogin = findViewById(R.id.lbl_login);
        btnSignup = findViewById(R.id.btn_singup);

        btnSignup.setOnClickListener(view -> signup());
        lblLogin.setOnClickListener(view -> login());
    }

    private void signup() {
    }

    private void login() {
        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
    }

}