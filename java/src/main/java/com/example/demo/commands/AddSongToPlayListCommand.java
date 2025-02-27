package com.example.demo.commands;

import java.util.List;
import com.example.demo.services.JukeBox;

public class AddSongToPlayListCommand implements ICommand {
    private final JukeBox serviceJukeBox;
    public AddSongToPlayListCommand(JukeBox serviceJukeBox)
    {
       this.serviceJukeBox=serviceJukeBox;
    }
    @Override
    public void invoke(List<String> tokens) {
        // TODO Auto-generated method stub
       serviceJukeBox.addSongToPlaylist(tokens.get(1),Long.valueOf(tokens.get(2))); 
    }
    
}
