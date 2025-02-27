package com.example.demo.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class PlayList {
    Long playListId;
    String name;
    public String getName() {
        return name;
    }
    int currentindex=0;
    List<Song>songs=new ArrayList<>();
    public List<Song> getSongs() {
        return songs;
    }
    public PlayList(Long playListId,PlayList other) {
        this.playListId = playListId;
        this.name=other.name;
        this.songs=other.songs;
    }
    public PlayList(String name) {
        this.name=name;
    }
    public Long getPlayListId() {
        return playListId;
    }
    public List<Song> addSong(Song song) {
        songs.add(song);
        return songs;
    }
   public Song getCurrentSong()
   {
   return songs.isEmpty()?null:songs.get(currentindex);
   }
   public Song nextSong()
   {
    if(songs.isEmpty())return null;
   currentindex=(currentindex+1)%songs.size();
    return songs.get((currentindex));
   }
   public Song previousSong()
   {
    if(songs.isEmpty())return null;
    currentindex=(currentindex-1+songs.size())%songs.size();
    return songs.get(currentindex);
   }
   public List<Song> deleteSong(int songId)
   {
    songs.removeIf(song->song.getSongId()==songId);
    return songs;
   }
   
}
