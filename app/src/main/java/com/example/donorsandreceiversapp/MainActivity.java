package com.example.donorsandreceiversapp;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView registryRecyclerView;
    private RegistryAdapter registryAdapter;
    private List<RegistryPerson> registryList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize RecyclerView
        registryRecyclerView = findViewById(R.id.registry_recycler_view);
        registryRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Generate dummy data
        registryList = new ArrayList<>();
        registryList.add(new RegistryPerson("Amit Kumar", "O+", "Donor", "9876543210"));
        registryList.add(new RegistryPerson("Sarah Jenkins", "A-", "Receiver", "8765432109"));
        registryList.add(new RegistryPerson("Rahul Sharma", "B+", "Donor", "7654321098"));
        registryList.add(new RegistryPerson("Priya Singh", "AB+", "Receiver", "6543210987"));
        registryList.add(new RegistryPerson("John Doe", "O-", "Donor", "5432109876"));
        registryList.add(new RegistryPerson("Anita Desai", "A+", "Receiver", "4321098765"));
        registryList.add(new RegistryPerson("Vikram Patel", "B-", "Donor", "3210987654"));

        // Setup Adapter
        registryAdapter = new RegistryAdapter(registryList);
        registryRecyclerView.setAdapter(registryAdapter);
    }
}