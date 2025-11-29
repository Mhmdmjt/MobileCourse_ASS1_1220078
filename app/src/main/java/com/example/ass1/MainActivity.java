package com.example.ass1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.SearchView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements TripAdapter.OnTripListener {

    private TripAdapter tripAdapter;
    private List<Trip> tripList;
    private SharedPreferencesHelper sharedPreferencesHelper;

    private final ActivityResultLauncher<Intent> addTripLauncher = registerForActivityResult(
        new ActivityResultContracts.StartActivityForResult(),
        result -> {
            if (result.getResultCode() == RESULT_OK) {
                tripList = sharedPreferencesHelper.getTrips();
                tripAdapter.setTripList(tripList);
            }
        });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sharedPreferencesHelper = new SharedPreferencesHelper(this);
        tripList = sharedPreferencesHelper.getTrips();

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        tripAdapter = new TripAdapter(this, tripList, this);
        recyclerView.setAdapter(tripAdapter);

        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, AddTripActivity.class);
            addTripLauncher.launch(intent);
        });

        SearchView searchView = findViewById(R.id.searchView);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText);
                return true;
            }
        });
    }

    private void filter(String text) {
        List<Trip> filteredList = new ArrayList<>();
        for (Trip item : tripList) {
            if (item.getName().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        tripAdapter.setTripList(filteredList);
    }

    @Override
    public void onEditClick(Trip trip, int position) {
        Intent intent = new Intent(this, AddTripActivity.class);
        intent.putExtra("trip", trip);
        intent.putExtra("position", position);
        addTripLauncher.launch(intent);
    }
}
