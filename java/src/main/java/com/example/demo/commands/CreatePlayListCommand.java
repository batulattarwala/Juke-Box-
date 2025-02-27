package com.example.demo.commands;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import com.example.demo.services.JukeBox;

public class CreatePlayListCommand implements ICommand {
    private final JukeBox serviceJukeBox;
    public CreatePlayListCommand(JukeBox serviceJukeBox)
    {
       this.serviceJukeBox=serviceJukeBox;
    }
    @Override
    public void invoke(List<String> tokens) {
        List<Long> songIds=new ArrayList<>();
        songIds = tokens.subList(2, tokens.size()).stream()
                    .map(Long::parseLong)
                    .collect(Collectors.toList());
        // TODO Auto-generated method stub
        serviceJukeBox.createPlaylist(tokens.get(1), songIds);
    }
    
}
