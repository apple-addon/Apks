package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ShoutcastRadioMediaItem extends RadioMediaItem {
    public ShoutcastRadioMediaItem(PlayerRadioStation playerRadioStation) {
        super(playerRadioStation);
        setStreamType(PlayerRadioMediaItem.StreamType.Shoutcast);
    }
}
