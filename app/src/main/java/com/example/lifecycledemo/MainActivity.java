package com.example.lifecycledemo; // Giữ nguyên dòng này theo project của bạn

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log; // Đừng quên import thư viện này

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // Log.d theo đúng yêu cầu
        Log.d("Lifecycle", "Hàm onCreate được gọi");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("Lifecycle", "Hàm onStart được gọi");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("Lifecycle", "Hàm onResume được gọi");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("Lifecycle", "Hàm onPause được gọi");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("Lifecycle",1 "Hàm onStop được gọi");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d("Lifecycle", "Hàm onRestart được gọi");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("Lifecycle", "Hàm onDestroy được gọi");
    }
}