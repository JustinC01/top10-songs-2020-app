package com.example.hw8;

public class SongAdapter extends ArrayAdapter<Song> {
    public SongAdapter(Context context, List<Song> songs) {
        super(context, 0, songs);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Song song = getItem(position);
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_song, parent, false);
        }

        TextView songTitle = convertView.findViewById(R.id.songTitle);
        ImageView albumCover = convertView.findViewById(R.id.albumCoverImage);

        songTitle.setText(song.music);
        Picasso.get().load(song.albumCover).into(albumCover);

        return convertView;
    }
}
