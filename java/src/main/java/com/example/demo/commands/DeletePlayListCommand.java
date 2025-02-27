package com.example.demo.commands;

import java.util.List;
import com.example.demo.services.JukeBox;

public class DeletePlayListCommand implements ICommand {
    private final JukeBox serviceJukeBox;
    public DeletePlayListCommand(JukeBox serviceJukeBox)
    {
       this.serviceJukeBox=serviceJukeBox;
    }
    @Override
    public void invoke(List<String> tokens) {
        // TODO Auto-generated method stub
        serviceJukeBox.deletePlaylist(tokens.get(1));
    }
    
}
