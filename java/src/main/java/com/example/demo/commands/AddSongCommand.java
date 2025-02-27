package com.example.demo.commands;

import java.util.List;
import com.example.demo.entities.Genre;
import com.example.demo.services.JukeBox;

public class AddSongCommand implements ICommand{
    private final JukeBox serviceJukeBox;
    public AddSongCommand(JukeBox serviceJukeBox)
    {
       this.serviceJukeBox=serviceJukeBox;
    }

    @Override
    public void invoke(List<String> tokens) {

        // TODO Auto-generated method stub
        if(tokens.size()<5)
        {
        System.out.println("Usage: ADD_SONG <name> <artist> <album> <genre>");
        return;
        }
        serviceJukeBox.addSong(tokens.get(1), tokens.get(2), tokens.get(3), tokens.get(4));
        
    }
    
}
