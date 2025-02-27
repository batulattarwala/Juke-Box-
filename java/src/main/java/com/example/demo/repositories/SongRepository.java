package com.example.demo.repositories;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import com.example.demo.entities.*;;

public class SongRepository {
    AtomicLong id=new AtomicLong(0);
private HashMap<Long,Song>h=new HashMap<>();
    public Song addSong(Song song) {
        Song nsong=new Song (song,id.incrementAndGet());
       h.put(nsong.getSongId(),nsong);
       return nsong;
   }
   public Collection<Song>ListAllSongs()
   {
    return h.values();
   }
   public Song getSongById(Long id)
   {
   return h.get(id);
   }
}
