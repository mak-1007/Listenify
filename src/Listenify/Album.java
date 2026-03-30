package Listenify;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Album {
    public String artistName;
    public String albumName;
    List<Song> songlist;
//    initialize the album var values by constructor
    public Album(String artistName,String albumName){
        this.albumName=albumName;
        this.artistName=artistName;
        this.songlist=new ArrayList<>();
    }

//    find Song in album
    public boolean findSongInAlbum(String title){
        for (Song song: songlist){
            if ((song.title).compareTo(title)==0){
                return true;
            }
        }
        return false;
    }

//    add new song in album
    public String addNewSongInAlbum(String title, double duration){
        if(findSongInAlbum(title)==true){
            return " the song is already in the album";
        }
        else{
            Song newsong=new Song(title,duration);
            songlist.add(newsong);
            return "song is add successfulyy";
        }
    }

//add new song in playlist
    public String addSongInPlaylist(int trackNo,List<Song> playlist){
        int index= trackNo-1;
        if(index>=0 && index<this.songlist.size()){
            Song song=this.songlist.get(index);
            playlist.add(song);
            return "the song is successfully addedd";
        }
        return"invalid track Number";
    }

//    add to playlist
    public String addSongToplaylist(String title, LinkedList<Song> playlist){
        for ( Song song:songlist){
            if(song.title.equals(title)){
                playlist.add(song);
            return "added successsfully";
            }
        }
        return "song does not exists ";
   }
}
