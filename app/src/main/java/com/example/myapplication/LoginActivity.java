package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {

    EditText etUser, etPass;
    Button btnLogin, btnWeChat, btnApple;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = new DBHelper(this);

        etUser = findViewById(R.id.etUsername);
        etPass = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnWeChat = findViewById(R.id.btnWeChat);
        btnApple = findViewById(R.id.btnApple);

        btnLogin.setOnClickListener(v -> checkLogin());
        btnWeChat.setOnClickListener(v -> Toast.makeText(this, "点击了微信登录", Toast.LENGTH_SHORT).show());
        btnApple.setOnClickListener(v -> Toast.makeText(this, "点击了 Apple 登录", Toast.LENGTH_SHORT).show());
    }

    private void checkLogin() {
        String username = etUser.getText().toString();
        String password = etPass.getText().toString();

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT * FROM user WHERE username=? AND password=?",
                new String[]{username, password});

        if (c.moveToFirst()) {
            Toast.makeText(this, "登录成功！", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
        } else {
            Toast.makeText(this, "账号或密码错误！", Toast.LENGTH_SHORT).show();
        }
        c.close();
    }
}

