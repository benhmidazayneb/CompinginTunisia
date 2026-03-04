package com.example.hellotoast;


import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
        private int mCount = 0;
        private TextView mShowCount;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        mShowCount = (TextView) findViewById(R.id.textcount);
    }
    public void showToast(View view) {
        Toast toast;
        Toast.makeText(this,"Button Toast Clicked", Toast.LENGTH_SHORT).show();
    }


    public void countUp(View view) {
      ++mCount;
      if (mShowCount != null)
          mShowCount.setText(Integer.toString(mCount));
    }
}
