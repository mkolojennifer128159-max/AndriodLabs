package com.example.labsubmission;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.customListView);

        List<CustomListItem> itemList = new ArrayList<>();
        itemList.add(new CustomListItem("Android Studio", "Build & debug mobile apps", "IDE", android.R.drawable.ic_menu_manage));
        itemList.add(new CustomListItem("Custom Adapter", "Bind data to custom row views", "UI", android.R.drawable.ic_menu_agenda));
        itemList.add(new CustomListItem("Intents & Navigation", "Switch between screens smoothly", "Nav", android.R.drawable.ic_menu_send));
        itemList.add(new CustomListItem("Material Design", "Consistent typography & spacing", "Style", android.R.drawable.ic_menu_gallery));

        CustomListAdapter adapter = new CustomListAdapter(this, itemList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            CustomListItem clicked = itemList.get(position);
            Toast.makeText(MainActivity.this, "Selected: " + clicked.getTitle(), Toast.LENGTH_SHORT).show();
        });
    }
}
