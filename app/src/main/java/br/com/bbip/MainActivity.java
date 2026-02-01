package br.com.bbip;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextOldValue, editTextNewValue;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textPercentChangeResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextOldValue = findViewById(R.id.editTextOldValue);
        editTextNewValue = findViewById(R.id.editTextNewValue);
        btnCalculate = findViewById(R.id.btnCalculatePercentChange);
        btnCopy = findViewById(R.id.btnCopyPercentChange);
        btnShare = findViewById(R.id.btnSharePercentChange);
        btnReset = findViewById(R.id.btnResetPercentChange);
        resultCard = findViewById(R.id.resultCardPercentChange);
        textPercentChangeResult = findViewById(R.id.textPercentChangeResult);

        resultCard.setVisibility(View.VISIBLE);
        textPercentChangeResult.setText("Change % will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculatePercentChange();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculatePercentChange() {
        String oldStr = editTextOldValue.getText().toString().trim();
        String newStr = editTextNewValue.getText().toString().trim();

        if (oldStr.isEmpty() || newStr.isEmpty()) {
            Toast.makeText(this, "Enter old and new value.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double oldVal = Double.parseDouble(oldStr);
            double newVal = Double.parseDouble(newStr);

            if (oldVal == 0) {
                resultText = "Old value cannot be zero.";
            } else {
                double change = ((newVal - oldVal) / Math.abs(oldVal)) * 100.0;
                resultText = String.format("Percent change: %.2f%%\nOld: %.2f\nNew: %.2f", change, oldVal, newVal);
            }
            textPercentChangeResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("PercentChange Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextOldValue.setText("");
        editTextNewValue.setText("");
        resultText = "";
        textPercentChangeResult.setText("Change % will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}