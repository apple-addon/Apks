package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PlayerRadioMediaItem extends PlayerMediaItem {

    /* JADX INFO: compiled from: MusicApp */
    public enum StreamType {
        HLS,
        M3U,
        PLS,
        Shoutcast,
        Other
    }

    PlayerMediaItem getMediaItem(String[] strArr);

    PlayerMediaItem getStoreItem();

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    StreamType getStreamType();

    boolean isExplicitStation();
}
