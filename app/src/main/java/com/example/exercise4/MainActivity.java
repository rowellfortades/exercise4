package com.example.exercise4; // ⚠️ Use your actual package name

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

public class MainActivity extends AppCompatActivity {

    // Declare UI elements
    private Button btnStandard;
    private ImageButton btnImage;

    // Boolean to track current image
    private boolean isImage1 = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect the Java code with XML views
        btnStandard = findViewById(R.id.btnStandard);
        btnImage = findViewById(R.id.btnImage);

        // When "Click Me" button is clicked
        btnStandard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isImage1) {
                    // Change to second image
                    btnImage.setImageResource(R.drawable.image2);
                } else {
                    // Change back to first image
                    btnImage.setImageResource(R.drawable.image1);
                }
                // Toggle the flag
                isImage1 = !isImage1;
            }
        });
    }
}

