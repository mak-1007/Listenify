package Listenify;

import Listenify.Album;
import Listenify.Song;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

public class Main {

    // list that stores all albums
    public static List<Album> albums = new ArrayList<>();

    public static void main(String[] args) {

        // create first album
        Album album1 = new Album("Old Hindi Songs", "Arijit Singh");

        // add songs to album
        album1.addNewSongInAlbum("Pathaan", 4.5);
        album1.addNewSongInAlbum("Naina", 5.0);
        album1.addNewSongInAlbum("Channa Mereya", 4.0);

        // create second album
        Album album2 = new Album("New Songs", "Prateek Kuhad");

        album2.addNewSongInAlbum("Kasoor", 4.5);
        album2.addNewSongInAlbum("Baarishein", 4.5);

        // add albums to album list
        albums.add(album1);
        albums.add(album2);

        // playlist (linked list)
        LinkedList<Song> playList = new LinkedList<>();

        // adding songs to playlist
        album1.addSongInPlaylist(1, playList);
        album1.addSongInPlaylist(2, playList);
        album2.addSongToplaylist("Kasoor", playList);
        album2.addSongToplaylist("Baarishein", playList);

        // start playlist player
        play(playList);
    }

    // method to play songs
    public static void play(LinkedList<Song> playList) {

        // iterator for moving forward/backward
        ListIterator<Song> listIterator = playList.listIterator();

        // check if playlist empty
        if (playList.size() == 0) {
            System.out.println("Playlist is empty");
            return;
        }

        Scanner sc = new Scanner(System.in);

        // print menu
        printMenu();

        // play first song
        System.out.println("Now playing " + listIterator.next());

        boolean forward = true;
        boolean quit = false;

        while (!quit) {

            int choice = sc.nextInt();

            switch (choice) {

                // quit
                case 0:
                    quit = true;
                    break;

                // next song
                case 1:

                    if (!forward) {
                        listIterator.next();
                        forward = true;
                    }

                    if (listIterator.hasNext()) {
                        System.out.println(listIterator.next());
                    } else {
                        System.out.println("Reached end of playlist");
                        forward = false;
                    }
                    break;

                // previous song
                case 2:

                    if (forward) {
                        listIterator.previous();
                        forward = false;
                    }

                    if (listIterator.hasPrevious()) {
                        System.out.println(listIterator.previous());
                    } else {
                        System.out.println("At the beginning of playlist");
                        forward = true;
                    }
                    break;

                // replay current song
                case 3:

                    if (forward) {
                        if (listIterator.hasPrevious()) {
                            System.out.println(listIterator.previous());
                            forward = false;
                        }
                    } else {
                        if (listIterator.hasNext()) {
                            System.out.println(listIterator.next());
                            forward = true;
                        }
                    }
                    break;

                // print all songs
                case 4:
                    printAllSongs(playList);
                    break;

                // show menu again
                case 5:
                    printMenu();
                    break;

                // delete current song
                case 6:

                    if (playList.size() > 0) {

                        listIterator.remove();

                        if (listIterator.hasNext()) {
                            System.out.println("Now playing " + listIterator.next());
                        }

                        else if (listIterator.hasPrevious()) {
                            System.out.println("Now playing " + listIterator.previous());
                        }

                    } else {
                        System.out.println("Playlist already empty");
                    }
                    break;
                default: System.out.println("invalid number");
                    break;
            }
        }
    }

    // print menu options
    private static void printMenu() {

        System.out.println("Available options:");
        System.out.println("0 - Quit");
        System.out.println("1 - Next song");
        System.out.println("2 - Previous song");
        System.out.println("3 - Replay current song");
        System.out.println("4 - Show playlist");
        System.out.println("5 - Show menu");
        System.out.println("6 - Delete current song");
    }

    // print all songs in playlist
    private static void printAllSongs(LinkedList<Song> songs) {

        for (Song song : songs) {
            System.out.println(song);
        }
    }
}