package com.example.ass1;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class SharedPreferencesHelper {

    private static final String PREF_NAME = "TripPrefs";
    private static final String KEY_TRIPS = "trips";
    private SharedPreferences sharedPreferences;
    private Gson gson;

    public SharedPreferencesHelper(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void saveTrips(List<Trip> trips) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        String json = gson.toJson(trips);
        editor.putString(KEY_TRIPS, json);
        editor.apply();
    }

    public List<Trip> getTrips() {
        String json = sharedPreferences.getString(KEY_TRIPS, null);
        Type type = new TypeToken<ArrayList<Trip>>() {}.getType();
        List<Trip> trips = gson.fromJson(json, type);
        if (trips == null) {
            trips = new ArrayList<>();
        }
        return trips;
    }
}
