package com.example.hw8;

public class DetailActivity extends AppCompatActivity {
    private ImageView albumCover;
    private TextView infoText;
    private Button openVideoBtn;
    private Song song;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        albumCover = findViewById(R.id.albumCoverDetail);
        infoText = findViewById(R.id.songDetails);
        openVideoBtn = findViewById(R.id.openVideoButton);

        song = (Song) getIntent().getSerializableExtra("song");

        if (song != null) {
            Picasso.get().load(song.albumCover).into(albumCover);
            infoText.setText(
                    "Rank: " + song.rank + "\n" +
                            "Singer: " + song.singer + "\n" +
                            "Song: " + song.music + "\n" +
                            "Studio Album: " + song.studioAlbum + "\n" +
                            "URL: " + song.urlVideo
            );

            openVideoBtn.setOnClickListener(v -> {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(song.urlVideo));
                startActivity(browserIntent);
            });
        }
    }
}
