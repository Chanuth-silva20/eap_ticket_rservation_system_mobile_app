package com.ead.ttrs;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.ead.ttrs.managers.ContextManager;
import com.ead.ttrs.managers.LoginManager;

public class LoginActivity extends AppCompatActivity {

    private LoginManager loginManager;

    EditText txtUsername, txtPassword;
    TextView lblSignup;
    Button btnLogin;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        txtUsername = findViewById(R.id.inp_username);
        txtPassword = findViewById(R.id.inp_password);
        btnLogin = findViewById(R.id.btn_login);

        btnLogin.setOnClickListener(view -> login());
        lblSignup.setOnClickListener(view -> signup());

        ContextManager.getInstance().setApplicationContext(getApplicationContext());
        loginManager = LoginManager.getInstance();
    }

    private void login() {
        loginManager.login(
                txtUsername.getText().toString(),
                txtPassword.getText().toString(),
                () -> handleLoginSuccess(),
                error -> handleLoginFailed(error));

    }

    private void handleLoginSuccess(){
        loginManager.setLoggedInState(true);
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }

    private void handleLoginFailed(String error){
        Toast.makeText(this, error, Toast.LENGTH_LONG).show();
    }

    private void signup() {
        Intent intent = new Intent(this, SignupActivity.class);
        startActivity(intent);
    }
}