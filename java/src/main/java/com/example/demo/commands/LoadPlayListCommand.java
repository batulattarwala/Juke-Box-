package com.example.demo.commands;

import java.util.List;
import com.example.demo.services.JukeBox;

public class LoadPlayListCommand implements ICommand {
    private final JukeBox serviceJukeBox;
    public LoadPlayListCommand(JukeBox serviceJukeBox)
    {
       this.serviceJukeBox=serviceJukeBox;
    }
    @Override
    public void invoke(List<String> tokens) {
        // TODO Auto-generated method stub
        serviceJukeBox.loadPlaylist((tokens.get(1)));
    }
    
}
