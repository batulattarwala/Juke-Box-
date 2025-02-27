package com.example.demo;

import com.example.demo.commands.*;
import com.example.demo.repositories.GreetingRepository;
import com.example.demo.repositories.IGreetingRepository;
import com.example.demo.repositories.PlayListRepository;
import com.example.demo.repositories.SongRepository;
import com.example.demo.services.GreetingService;
import com.example.demo.services.JukeBox;

public class Configuration {
            // Singleton Pattern
            //create an object of Single Configuration Object
            private static Configuration instance = new Configuration();

            //make the constructor private so that this class cannot be
            //instantiated
            private Configuration(){}

            //Get the only object available
            public static Configuration getInstance(){
                return instance;
            }
            private final SongRepository songRepo=new SongRepository();
            private final PlayListRepository playlistRepo=new PlayListRepository();
    
    		// Initialize repositories
            private final IGreetingRepository greetingRepository = new GreetingRepository();
    
            // Initialize services
            private final GreetingService greetingService = new GreetingService(greetingRepository);
           private final JukeBox jukeBox=new JukeBox(songRepo, playlistRepo);
            // Initialize commands
            private final CreateGreetingCommand createGreetingCommand = new CreateGreetingCommand(greetingService);
            private final ListGreetingCommand listGreetingCommand = new ListGreetingCommand(greetingService);
            private final GetGreetingCommand  getGreetingCommand = new GetGreetingCommand(greetingService);

            // Initialize commandRegistery
            private final CommandRegistry commandRegistry = new CommandRegistry();

            // Register commands 
            private void registerCommands(){
                commandRegistry.registerCommand(CommandKeyword.CREATE_GREETING_COMMAND.getName(),createGreetingCommand);
                commandRegistry.registerCommand(CommandKeyword.LIST_GREETING_COMMAND.getName(),listGreetingCommand);
                commandRegistry.registerCommand(CommandKeyword.GET_GREETING_COMMAND.getName(),getGreetingCommand);
                commandRegistry.registerCommand(CommandKeyword.ADD_SONG_COMMAND.getName() ,new AddSongCommand(jukeBox));
                commandRegistry.registerCommand(CommandKeyword.ADD_SONG_TO_PLAYLIST_COMMAND.getName(), new AddSongToPlayListCommand(jukeBox));
            commandRegistry.registerCommand(CommandKeyword.CREATE_PLAYLIST_COMMAND.getName(), new CreatePlayListCommand(jukeBox));
            commandRegistry.registerCommand(CommandKeyword.DELETE_SONG_FROM_PlAYLIST_COMMAND.getName(), new DeleteSongFromPlayListCommand(jukeBox));
           commandRegistry.registerCommand(CommandKeyword.DELETE_PLAYLIST_COMMAND.getName(), new DeletePlayListCommand(jukeBox));
           commandRegistry.registerCommand(CommandKeyword.LOAD_PLAYLIST_COMMAND.getName(), new LoadPlayListCommand(jukeBox));
           commandRegistry.registerCommand(CommandKeyword.PLAY_SONG_COMMAND.getName(), new PlaySongCommand(jukeBox));
           commandRegistry.registerCommand(CommandKeyword.NEXT_SONG_COMMAND.getName(), new NextSongCommand(jukeBox));
            commandRegistry.registerCommand(CommandKeyword.PREVIOUS_SONG_COMMAND.getName(), new PreviousSongCommand(jukeBox));
       commandRegistry.registerCommand(CommandKeyword.STOP_SONG_COMMAND.getName(), new StopSongCommand(jukeBox));
       commandRegistry.registerCommand(CommandKeyword.LIST_SONGS_COMMAND.getName(), new ListSongsCommand(jukeBox));
    }
            public CommandRegistry getCommandRegistry(){
                registerCommands();
                return commandRegistry;
            }
}
