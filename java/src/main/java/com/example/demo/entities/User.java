package com.example.demo.entities;

public class User {
    Long userId;
    PlayList playList;

    public User(Long userId, User user) {
        this.userId = userId;
        this.playList=user.playList;
    }
    public Long getUserId() {
        return userId;
    }
    public PlayList getPlayList() {
        return playList;
    }
    
}
