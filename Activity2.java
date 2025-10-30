package com.galleryapp.imageviewer;

import android.os.Bundle;
import android.media.MediaPlayer;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class Activity2 extends AppCompatActivity {

    private int currentImageIndex = 0;
    private ImageView imageView;
    private int[] currentImagesArray;
    private MediaPlayer clickAudio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        imageView = findViewById(R.id.imageView);
        Button nextButton = findViewById(R.id.nextButton);
        Button previousButton = findViewById(R.id.previousButton);

        clickAudio = MediaPlayer.create(this, R.raw.audio); 

        currentImagesArray = getIntent().getIntArrayExtra("image_resources");
        
        if (currentImagesArray != null && currentImagesArray.length > 0) {
            imageView.setImageResource(currentImagesArray[currentImageIndex]);
            
            String title = getIntent().getStringExtra("album_title");
            if (title != null) {
                setTitle(title); 
            }

        } else {
            finish(); 
        }

        nextButton.setOnClickListener(v -> navigate(1));
        previousButton.setOnClickListener(v -> navigate(-1));
    }
    
    private void navigate(int direction) {
        int newIndex = currentImageIndex + direction;
        
        if (newIndex >= 0 && newIndex < currentImagesArray.length) {
            currentImageIndex = newIndex;
            imageView.setImageResource(currentImagesArray[currentImageIndex]);
            
            if (clickAudio != null) {
                clickAudio.start();
            }
        }
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (clickAudio != null) {
            clickAudio.release(); 
            clickAudio = null;
        }
    }
}
