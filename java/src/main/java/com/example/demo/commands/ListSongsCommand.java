package com.example.demo.commands;

import java.util.List;
import com.example.demo.services.JukeBox;

public class ListSongsCommand implements ICommand {
    private final JukeBox serviceJukeBox;
    public ListSongsCommand(JukeBox serviceJukeBox)
    {
       this.serviceJukeBox=serviceJukeBox;
    }
    @Override
    public void invoke(List<String> tokens) {
        // TODO Auto-generated method stub
        serviceJukeBox.listSongs();
        
    }
    
    
}
