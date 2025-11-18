package com.example.temuskill;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class CekEmailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cekemail);

        EditText code1 = findViewById(R.id.code1);
        EditText code2 = findViewById(R.id.code2);
        EditText code3 = findViewById(R.id.code3);
        EditText code4 = findViewById(R.id.code4);

        // move focus automatically
        addTextWatcher(code1, code2);
        addTextWatcher(code2, code3);
        addTextWatcher(code3, code4);

        Button btnVerif = findViewById(R.id.btnVerif);
        btnVerif.setOnClickListener( v -> {
            Intent intent = new Intent(this, PassChangedActivity.class);
            startActivity(intent);
        });
    }

    private void addTextWatcher(EditText current, EditText next) {
        current.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // when user types something (length == 1)
                if (s.length() == 1) {
                    next.requestFocus(); // go to next box
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
}