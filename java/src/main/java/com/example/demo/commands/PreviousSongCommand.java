package com.example.demo.commands;

import java.util.List;
import com.example.demo.services.JukeBox;

public class PreviousSongCommand implements ICommand {
    private final JukeBox serviceJukeBox;
    public PreviousSongCommand(JukeBox serviceJukeBox)
    {
       this.serviceJukeBox=serviceJukeBox;
    }
    
    @Override
    public void invoke(List<String> tokens) {
        // TODO Auto-generated method stub
        serviceJukeBox.previousSong();
    }
    
    
}
