package com.example.hw8;

public class Song {
    public int rank;
    public String singer;
    public String music;
    public String studioAlbum;
    public String albumCover;
    public String urlVideo;

    public Song(int rank, String singer, String music, String studioAlbum, String albumCover, String urlVideo) {
        this.rank = rank;
        this.singer = singer;
        this.music = music;
        this.studioAlbum = studioAlbum;
        this.albumCover = albumCover;
        this.urlVideo = urlVideo;
    }
}
