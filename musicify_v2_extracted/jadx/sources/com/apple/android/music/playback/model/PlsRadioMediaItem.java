package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlsRadioMediaItem extends RadioMediaItem {
    public PlsRadioMediaItem(PlayerRadioStation playerRadioStation) {
        super(playerRadioStation);
        setStreamType(PlayerRadioMediaItem.StreamType.PLS);
    }
}
