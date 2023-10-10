package com.ead.ttrs;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TrainAdapter extends RecyclerView.Adapter <TrainAdapter.MyViewHolder> {

    private final Context context;
    private final Activity activity;
    private final ArrayList train_name;
    private final ArrayList start_station;
    private final ArrayList end_station;
    private final ArrayList arrival_time;
    private final ArrayList departure_time;

    TrainAdapter(Activity activity,
                Context context,
                ArrayList train_name,
                ArrayList start_station,
                ArrayList end_station,
                ArrayList arrival_time,
                ArrayList departure_time
    ) {

        Log.d("workflow","ItemAdapter Constructor Called");
        this.activity=activity;
        this.context=context;
        this.train_name=train_name;
        this.start_station=start_station;
        this.end_station=end_station;
        this.arrival_time=arrival_time;
        this.departure_time=departure_time;
    }

    @NonNull
    @Override
    public TrainAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull TrainAdapter.MyViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 0;
    }

    static class MyViewHolder extends RecyclerView.ViewHolder{

        Button btn_reserve;
        TextView txt_trainName, txt_startStation, txt_endStation, txt_arrivalTime, txt_departureTime;
        LinearLayout mainLayout;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            txt_trainName=itemView.findViewById(R.id.txt_train_name);
            txt_startStation=itemView.findViewById(R.id.txt_from);
            txt_endStation=itemView.findViewById(R.id.txt_to);
            txt_arrivalTime=itemView.findViewById(R.id.txt_arr_time);
            txt_departureTime=itemView.findViewById(R.id.txt_dep_time);
            //mainLayout = itemView.findViewById(R.id.mainLayout);
            btn_reserve=itemView.findViewById(R.id.btn_reserve);

        }



    }
}
