package com.example.demo.services;
import java.util.List;
import com.example.demo.entities.*;
import com.example.demo.repositories.*;

public class JukeBox {
    private final SongRepository songRepo;
    private final PlayListRepository playlistRepo;
    private PlayList currentPlaylist;
    private Song cSong=null;

    public JukeBox(SongRepository songRepo, PlayListRepository playlistRepo) {
        this.songRepo = songRepo;
        this.playlistRepo = playlistRepo;
    }

    public void addSong(String name, String artist, String album, String genre) {
        Song song = new Song(name, artist, genre, album);
        Song s=songRepo.addSong(song);
        System.out.println(s);
    }

    public void listSongs() {
        System.out.println(songRepo.ListAllSongs());
    }

    public void createPlaylist(String name, List<Long> songIds) {

        PlayList playlist = new PlayList(name);
        for (long id : songIds) {
            Song song = songRepo.getSongById(id);
            if (song != null) {
                playlist.addSong(song);
            }
        }
        PlayList p=playlistRepo.addPlayList(playlist);
        System.out.println("Playlist [id="+p.getPlayListId()+"]");
    }

    public void addSongToPlaylist(String playlistName, Long songId) {
        PlayList playlist = playlistRepo.getPlayListByName(playlistName);
        Song song = songRepo.getSongById(songId);

        if (playlist != null && song != null) {
            playlist.addSong(song);
            System.out.println("Playlist " +playlistName+" is revised with "+playlist.getSongs());
        } else {
            System.out.println("Error: Playlist or Song not found!");
        }
    }

    public void deleteSongFromPlaylist(String playlistName, int songId) {
        PlayList playlist = playlistRepo.getPlayListByName(playlistName);
        if (playlist != null) {
            playlist.deleteSong(songId);
            System.out.println("Playlist " +playlistName+" is revised with "+playlist.getSongs());
        } else {
            System.out.println("Playlist not found!");
        }
    }

    public void deletePlaylist(String playlistName) {
        playlistRepo.deletePlayList(playlistName);
        System.out.println("Playlist " + playlistName + " is deleted!");
    }

    public void loadPlaylist(String playlistName) {
        PlayList playlist = playlistRepo.getPlayListByName(playlistName);
        if (playlist != null) {
            currentPlaylist = playlist;
            System.out.println("Playlist " + playlistName + " is loaded!");
        } else {
            System.out.println("Playlist not found!");
        }
    }

    public void playSong() {
        if(cSong==currentPlaylist.getCurrentSong())
        {
        System.out.println(cSong+" is paused!");
        return;
        }
        if (currentPlaylist != null && currentPlaylist.getCurrentSong() != null) {
            cSong=currentPlaylist.getCurrentSong();
            System.out.println(currentPlaylist.getCurrentSong()+" is playing!");
        } else {
            System.out.println("No song to play!");
        }
    }

    public void nextSong() {
        if (currentPlaylist != null) {
            System.out.println( currentPlaylist.nextSong()+" is playing!");
        } else {
            System.out.println("No playlist loaded!");
        }
    }

    public void previousSong() {
        if (currentPlaylist != null) {
            System.out.println(currentPlaylist.previousSong()+" is playing!");
        } else {
            System.out.println("No playlist loaded!");
        }
    }

    public void stopSong() {
        System.out.println(currentPlaylist.getCurrentSong()+" is stopped!");
    }
}
//machine coding
//assessment
//java
//code
    

