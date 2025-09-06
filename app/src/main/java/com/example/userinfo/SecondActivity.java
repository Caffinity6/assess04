package com.example.userinfo;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class SecondActivity extends AppCompatActivity {

    TextView tvGreeting, tvAge;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvGreeting = findViewById(R.id.tvGreeting);
        tvAge = findViewById(R.id.tvAge);
        btnBack = findViewById(R.id.btnBack);

        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        String birthdate = intent.getStringExtra("birthdate");
        String gender = intent.getStringExtra("gender");

        String title = gender.equalsIgnoreCase("Female") ? "Ms. " : "Mr. ";
        tvGreeting.setText("Hi " + title + name);

        int age = calculateAge(birthdate);
        tvAge.setText("Your Age is: " + age);

        btnBack.setOnClickListener(v -> {
            Intent backIntent = new Intent(SecondActivity.this, MainActivity.class);
            startActivity(backIntent);
        });
    }

    private int calculateAge(String birthdate) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
            Date dob = sdf.parse(birthdate);
            Calendar dobCal = Calendar.getInstance();
            dobCal.setTime(dob);

            Calendar today = Calendar.getInstance();
            int age = today.get(Calendar.YEAR) - dobCal.get(Calendar.YEAR);
            if (today.get(Calendar.DAY_OF_YEAR) < dobCal.get(Calendar.DAY_OF_YEAR)) {
                age--;
            }
            return age;
        } catch (Exception e) {
            return 0; // if error in date format
        }
    }
}