package com.example.demo.commands;

import java.util.List;
import com.example.demo.services.JukeBox;

public class NextSongCommand implements ICommand {
    private final JukeBox serviceJukeBox;
    public NextSongCommand(JukeBox serviceJukeBox)
    {
       this.serviceJukeBox=serviceJukeBox;
    }
    @Override
    public void invoke(List<String> tokens) {
        serviceJukeBox.nextSong();
        // TODO Auto-generated method stub
        
    }
    
}
