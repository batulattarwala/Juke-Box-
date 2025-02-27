package com.example.demo.entities;

import java.util.concurrent.atomic.AtomicLong;

public class Song {
    private String name;
   public String getName() {
        return name;
    }
private Long songId;
   private String artist; 
   private String  genre;
   public String getGenre() {
    return genre;
}
private String album; 
    public String getArtist() {
    return artist;
}
    
    public String getAlbum() {
        return album;
    }
    
    public Song(String artist, String album, String genre,String name) {
        this.artist = artist;
        this.album = album;
        this.genre = genre;
        this.name=name;
    }
    public Song(Song song ,Long songId)
    {
    this.songId=songId;
    this.album=song.album;
    this.artist=song.artist;
    this.genre=song.genre;
    this.name=song.name;
    }
    public long getSongId() {
    return songId;
    
}
public String toString()
{
    return "Song [id="+songId+"]";
}
}
    
    

