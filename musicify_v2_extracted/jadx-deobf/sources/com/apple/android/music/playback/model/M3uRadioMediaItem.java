package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class M3uRadioMediaItem extends RadioMediaItem {
    public M3uRadioMediaItem(PlayerRadioStation playerRadioStation) {
        super(playerRadioStation);
        setStreamType(PlayerRadioMediaItem.StreamType.M3U);
    }
}
