package com.example.ass1;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private TextView tvName, tvDestination, tvDate, tvRisk, tvDescription, tvTransportation, tvAccommodation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvName = findViewById(R.id.tvName);
        tvDestination = findViewById(R.id.tvDestination);
        tvDate = findViewById(R.id.tvDate);
        tvRisk = findViewById(R.id.tvRisk);
        tvDescription = findViewById(R.id.tvDescription);
        tvTransportation = findViewById(R.id.tvTransportation);
        tvAccommodation = findViewById(R.id.tvAccommodation);

        Trip trip = (Trip) getIntent().getSerializableExtra("trip");

        if (trip != null) {
            tvName.setText(trip.getName());
            tvDestination.setText("Destination: " + trip.getDestination());
            tvDate.setText("Date: " + trip.getDate());
            tvRisk.setText("Risk Assessment: " + (trip.isRequiresAssessment() ? "Yes" : "No"));
            tvTransportation.setText("Transportation Included: " + (trip.isTransportationIncluded() ? "Yes" : "No"));
            tvAccommodation.setText("Accommodation Included: " + (trip.isAccommodationIncluded() ? "Yes" : "No"));
            tvDescription.setText("Description: " + trip.getDescription());
        }
    }
}
