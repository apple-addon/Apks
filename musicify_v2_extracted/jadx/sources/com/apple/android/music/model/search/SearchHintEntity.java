package com.apple.android.music.model.search;

import com.apple.android.music.mediaapi.models.internals.Relationship;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public enum SearchHintEntity {
    PEOPLE("user"),
    USER_PLAYLIST("userPlaylist"),
    ARTIST("musicalArtist"),
    ALBUM(Relationship.ALBUM_RELATIONSHIP_KEY),
    SONG(Relationship.SONG_RELATIONSHIP_KEY),
    PLAYLIST("musicPlaylist"),
    SEARCH_GENRE("musicGenre"),
    EPISODE("tvEpisode"),
    LYRICS(Relationship.SONG_RELATIONSHIP_KEY);

    private final String hintKey;

    SearchHintEntity(String str) {
        this.hintKey = str;
    }

    public String getKey() {
        return this.hintKey;
    }
}
