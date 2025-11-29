package com.example.ass1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class AddTripActivity extends AppCompatActivity {

    private EditText etName, etDestination, etDescription;
    private DatePicker dpDate;
    private RadioGroup rgRisk;
    private RadioButton rbYes, rbNo;
    private CheckBox cbTransportation;
    private Switch swAccommodation;
    private Button btnSave;

    private SharedPreferencesHelper sharedPreferencesHelper;
    private Trip existingTrip;
    private int tripPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_trip);

        sharedPreferencesHelper = new SharedPreferencesHelper(this);

        etName = findViewById(R.id.etName);
        etDestination = findViewById(R.id.etDestination);
        dpDate = findViewById(R.id.dpDate);
        rgRisk = findViewById(R.id.rgRisk);
        rbYes = findViewById(R.id.rbYes);
        rbNo = findViewById(R.id.rbNo);
        cbTransportation = findViewById(R.id.cbTransportation);
        swAccommodation = findViewById(R.id.swAccommodation);
        etDescription = findViewById(R.id.etDescription);
        btnSave = findViewById(R.id.btnSave);

        if (getIntent().hasExtra("trip")) {
            existingTrip = (Trip) getIntent().getSerializableExtra("trip");
            tripPosition = getIntent().getIntExtra("position", -1);
            etName.setText(existingTrip.getName());
            etDestination.setText(existingTrip.getDestination());
            etDescription.setText(existingTrip.getDescription());
            if (existingTrip.isRequiresAssessment()) {
                rbYes.setChecked(true);
            } else {
                rbNo.setChecked(true);
            }
            cbTransportation.setChecked(existingTrip.isTransportationIncluded());
            swAccommodation.setChecked(existingTrip.isAccommodationIncluded());
        }

        btnSave.setOnClickListener(v -> saveTrip());
    }

    private void saveTrip() {
        String name = etName.getText().toString();
        String destination = etDestination.getText().toString();
        int day = dpDate.getDayOfMonth();
        int month = dpDate.getMonth();
        int year = dpDate.getYear();
        String date = day + "/" + (month + 1) + "/" + year;
        boolean requiresAssessment = rbYes.isChecked();
        String description = etDescription.getText().toString();
        boolean transportationIncluded = cbTransportation.isChecked();
        boolean accommodationIncluded = swAccommodation.isChecked();

        if (name.isEmpty() || destination.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Trip trip = new Trip(name, destination, date, requiresAssessment, description, transportationIncluded, accommodationIncluded);
        List<Trip> trips = sharedPreferencesHelper.getTrips();

        if (existingTrip != null && tripPosition != -1) {
            trips.set(tripPosition, trip);
        } else {
            trips.add(trip);
        }

        sharedPreferencesHelper.saveTrips(trips);

        setResult(RESULT_OK);
        finish();
    }
}
