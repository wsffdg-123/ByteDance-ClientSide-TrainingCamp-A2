package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    TextView tvName, tvSign;
    LinearLayout llInfo;
    Button btnEdit;
    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageView imgPortrait = findViewById(R.id.imgPortrait);
        tvName = findViewById(R.id.tvName);
        tvSign = findViewById(R.id.tvSign);
        btnEdit = findViewById(R.id.btnEdit);

        sp = getSharedPreferences("userInfo", MODE_PRIVATE);

        // 加载已保存数据
        tvName.setText(sp.getString("name", "未设置昵称"));
        tvSign.setText(sp.getString("sign", "未设置签名"));

        // 添加点击事件并弹出 Toast
        tvName.setOnClickListener(v ->
                Toast.makeText(this, "点击了昵称：" + tvName.getText(), Toast.LENGTH_SHORT).show()
        );

        tvSign.setOnClickListener(v ->
                Toast.makeText(this, "点击了签名：" + tvSign.getText(), Toast.LENGTH_SHORT).show()
        );

        imgPortrait.setOnClickListener(v ->
                Toast.makeText(this, "点击了头像", Toast.LENGTH_SHORT).show()
        );
    }

    private void saveInfo() {
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("name", tvName.getText().toString());
        editor.putString("sign", tvSign.getText().toString());
        editor.apply();

        Toast.makeText(this, "保存成功！", Toast.LENGTH_SHORT).show();
    }
}