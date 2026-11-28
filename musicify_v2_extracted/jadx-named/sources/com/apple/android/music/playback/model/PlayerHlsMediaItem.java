package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PlayerHlsMediaItem extends PlayerRadioMediaItem {
    String getKeyCertUrl(String[] strArr);

    String getKeyServerUrl(String[] strArr);

    /* JADX INFO: renamed from: id */
    String mo17001id();

    String url();
}
