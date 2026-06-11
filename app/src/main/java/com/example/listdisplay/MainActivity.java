package com.example.listdisplay;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    protected EditText editText;

    protected Button button;

    protected Button button2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editText = findViewById(R.id.editText);

        button = findViewById(R.id.addButton);

        button2 = findViewById(R.id.fetchButton);

        button.setOnClickListener(v -> {
            Dataholder.listData.add(editText.getText().toString().trim());
            editText.setText(" ");
        });

        button2.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FetchActivity.class);
            startActivity(intent);
        });
    }
}