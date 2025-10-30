

package com.galleryapp.imageviewer;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

public class MainActivity extends AppCompatActivity {

    private Album[] albums;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    
        albums = new Album[]{
                new Album("Flowers", new int[]{
                        R.drawable.p20, R.drawable.p21, R.drawable.p22, R.drawable.p23, R.drawable.p24,
                        // ...
                }),
                new Album("Butterflies", new int[]{
                        R.drawable.p1, R.drawable.p2, R.drawable.p3, R.drawable.p4, R.drawable.p5,
                        // ...
                })
        };

        ListView listView = findViewById(R.id.listView);
        
        String[] albumNames = new String[albums.length];
        for (int i = 0; i < albums.length; i++) {
            albumNames[i] = albums[i].getName();
        }
        
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, albumNames);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(MainActivity.this, Activity2.class);
                
                intent.putExtra("image_resources", albums[position].getImageResources());
                intent.putExtra("album_title", albums[position].getName()); 
                
                startActivity(intent);
            }
        });
    }
}

