package com.example.ass1;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.ViewHolder> {

    private Context context;
    private List<Trip> tripList;
    private SharedPreferencesHelper sharedPreferencesHelper;
    private OnTripListener onTripListener;

    public interface OnTripListener {
        void onEditClick(Trip trip, int position);
    }

    public TripAdapter(Context context, List<Trip> tripList, OnTripListener onTripListener) {
        this.context = context;
        this.tripList = tripList;
        this.sharedPreferencesHelper = new SharedPreferencesHelper(context);
        this.onTripListener = onTripListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.trip_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Trip trip = tripList.get(position);
        holder.tvName.setText(trip.getName());
        holder.tvDestination.setText(trip.getDestination());
        holder.tvDate.setText(trip.getDate());

        holder.btnDelete.setOnClickListener(v -> {
            tripList.remove(position);
            sharedPreferencesHelper.saveTrips(tripList);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, tripList.size());
        });

        holder.btnEdit.setOnClickListener(v -> {
            if (onTripListener != null) {
                onTripListener.onEditClick(trip, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return tripList.size();
    }

    public void setTripList(List<Trip> tripList) {
        this.tripList = tripList;
        notifyDataSetChanged();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDestination, tvDate;
        Button btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvDestination = itemView.findViewById(R.id.tvDestination);
            tvDate = itemView.findViewById(R.id.tvDate);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        Trip clickedTrip = tripList.get(position);
                        Intent intent = new Intent(context, DetailActivity.class);
                        intent.putExtra("trip", clickedTrip);
                        context.startActivity(intent);
                    }
                }
            });
        }
    }
}
