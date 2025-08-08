package com.example.hw8;

import android.os.Bundle;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.hw8.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;

public class MainActivity extends AppCompatActivity {
    private ListView listView;
    private ArrayList<Song> songList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.songListView);
        loadSongsFromCSV();

        SongAdapter adapter = new SongAdapter(this, songList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Song selectedSong = songList.get(position);
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("song", selectedSong);
            startActivity(intent);
        });
    }

    private void loadSongsFromCSV() {
        try {
            InputStream is = getAssets().open("top_10_billboard_2020.csv");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            String line;
            reader.readLine(); // Skip header
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                int rank = Integer.parseInt(parts[0]);
                songList.add(new Song(rank, parts[1], parts[2], parts[3], parts[4], parts[5]));
            }
            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
