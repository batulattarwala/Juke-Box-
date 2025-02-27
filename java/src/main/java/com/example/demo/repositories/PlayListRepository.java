package com.example.demo.repositories;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
import com.example.demo.entities.*;
public class PlayListRepository {
  AtomicLong id=new AtomicLong(0);
    HashMap<String,PlayList>h=new HashMap<>();
    public PlayList getPlayListByName(String name)
    {
     return h.get(name);
    }
  public void deletePlayList(String name)
  {
    h.remove(name);
  }
 public PlayList addPlayList(PlayList playList)
 {
    PlayList nPlayList=new PlayList(id.incrementAndGet(),playList);
    h.put(nPlayList.getName(),nPlayList);
    return nPlayList;
 }
    
}
