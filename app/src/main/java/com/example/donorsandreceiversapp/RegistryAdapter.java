package com.example.donorsandreceiversapp;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RegistryAdapter extends RecyclerView.Adapter<RegistryAdapter.ViewHolder> {

    private List<RegistryPerson> registryList;

    public RegistryAdapter(List<RegistryPerson> registryList) {
        this.registryList = registryList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_registry, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RegistryPerson person = registryList.get(position);
        
        holder.textName.setText(person.getName());
        holder.textBloodGroup.setText(person.getBloodGroup());
        holder.textContact.setText("Contact: " + person.getContactNumber());
        holder.textType.setText(person.getType());

        // Visual distinction logic based on Donor/Receiver
        if ("Donor".equalsIgnoreCase(person.getType())) {
            holder.textType.setTextColor(Color.parseColor("#4CAF50")); // Green
        } else if ("Receiver".equalsIgnoreCase(person.getType())) {
            holder.textType.setTextColor(Color.parseColor("#F44336")); // Red
        } else {
            holder.textType.setTextColor(Color.BLACK); // Default
        }
    }

    @Override
    public int getItemCount() {
        return registryList != null ? registryList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textName, textBloodGroup, textContact, textType;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textName = itemView.findViewById(R.id.text_name);
            textBloodGroup = itemView.findViewById(R.id.text_blood_group);
            textContact = itemView.findViewById(R.id.text_contact);
            textType = itemView.findViewById(R.id.text_type);
        }
    }
}