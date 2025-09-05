package com.example.tugaspam2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class Activity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.helloText), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    Bundle rabbit = getIntent().getExtras();

    String fullName="";
    String firstName = rabbit.getString("fName");
    String lastName = rabbit.getString("lName");
    if (firstName.isEmpty() && lastName.isEmpty()){
        fullName += "guest";
    }
    else {
        fullName = firstName + " " + lastName;
    }

    TextView hello = findViewById(R.id.greetings);
    hello.setText("hi, " + fullName);

    }
}