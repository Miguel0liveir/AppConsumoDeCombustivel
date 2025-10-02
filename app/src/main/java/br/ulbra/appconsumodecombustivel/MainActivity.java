package br.ulbra.appconsumodecombustivel;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etVehicleName, etLicensePlate, etDistance, etFuelConsumption, etFuelPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setupCalculateButton();
    }

    private void initializeViews() {
        etVehicleName = findViewById(R.id.etVehicleName);
        etLicensePlate = findViewById(R.id.etLicensePlate);
        etDistance = findViewById(R.id.etDistance);
        etFuelConsumption = findViewById(R.id.etFuelConsumption);
        etFuelPrice = findViewById(R.id.etFuelPrice);
    }

    private void setupCalculateButton() {
        Button btnCalculate = findViewById(R.id.btnCalculate);
        btnCalculate.setOnClickListener(v -> calculateFuelConsumption());
    }

    private void calculateFuelConsumption() {
        // TESTE SIMPLES - Remove toda validação
        try {
            String vehicleName = etVehicleName.getText().toString().trim();
            String licensePlate = etLicensePlate.getText().toString().trim().toUpperCase();
            double distance = Double.parseDouble(etDistance.getText().toString());
            double fuelConsumption = Double.parseDouble(etFuelConsumption.getText().toString());
            double fuelPrice = Double.parseDouble(etFuelPrice.getText().toString());

            double fuelNeeded = distance / fuelConsumption;
            double tripCost = fuelNeeded * fuelPrice;

            String result = String.format(Locale.getDefault(),
                    "TESTE: Combustível: %.2f L, Custo: R$ %.2f",
                    fuelNeeded, tripCost
            );

            Toast.makeText(this, result, Toast.LENGTH_LONG).show();

        } catch (Exception e) {
            Toast.makeText(this, "Erro: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}