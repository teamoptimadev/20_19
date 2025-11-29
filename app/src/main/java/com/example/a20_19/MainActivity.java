package com.example.a20_19;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText editBill, editPersons;
    Button btnSplit;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editBill = findViewById(R.id.editBill);
        editPersons = findViewById(R.id.editPersons);
        btnSplit = findViewById(R.id.btnSplit);
        textResult = findViewById(R.id.textResult);

        btnSplit.setOnClickListener(v -> {
            String billStr = editBill.getText().toString().trim();
            String personsStr = editPersons.getText().toString().trim();

            if (billStr.isEmpty() || personsStr.isEmpty()) {
                textResult.setText("Enter both values.");
                return;
            }

            double bill = Double.parseDouble(billStr);
            int persons = Integer.parseInt(personsStr);

            if (persons <= 0) {
                textResult.setText("Persons must be greater than 0.");
                return;
            }

            double perPerson = bill / persons;

            textResult.setText("Per-person amount: ₹" + String.format("%.2f", perPerson));
        });
    }
}
