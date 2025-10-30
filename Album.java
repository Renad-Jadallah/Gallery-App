package com.galleryapp.imageviewer;

public class Album {
    private String name;
    private int[] imageResources;

    public Album(String name, int[] imageResources) {
        this.name = name;
        this.imageResources = imageResources;
    }

    public String getName() {
        return name;
    }

    public int[] getImageResources() {
        return imageResources;
    }
}
