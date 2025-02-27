package com.example.demo.commands;

import java.util.List;
import com.example.demo.services.JukeBox;

public class DeleteSongFromPlayListCommand implements ICommand {
    private final JukeBox serviceJukeBox;
    public DeleteSongFromPlayListCommand(JukeBox serviceJukeBox)
    {
       this.serviceJukeBox=serviceJukeBox;
    }
    @Override
    public void invoke(List<String> tokens) {
        // TODO Auto-generated method stub
        serviceJukeBox.deleteSongFromPlaylist(tokens.get(1), Integer.parseInt(tokens.get(2)));
    }
    
}
