package com.example.radiobuttongroup;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private RadioGroup radioGroup;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        radioGroup = findViewById(R.id.radioGroup);
        resultText = findViewById(R.id.resultText);
        Button submitButton = findViewById(R.id.submitButton);

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId != -1) {
                RadioButton selected = findViewById(checkedId);
                resultText.setText("Selected: " + selected.getText());
            }
        });

        submitButton.setOnClickListener(v -> {
            int selectedId = radioGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this, "Please select an option", Toast.LENGTH_SHORT).show();
            } else {
                RadioButton selected = findViewById(selectedId);
                resultText.setText("Your choice is: " + selected.getText());
                Toast.makeText(this, "You selected " + selected.getText(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
