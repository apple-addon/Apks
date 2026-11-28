package com.apple.android.music.playback.renderer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface SVAudioConsumptionObserver {
    void bufferToBeFilled(int r1);

    void endOfStream();

    void handleErrorNotification(int r1, java.lang.String r2, int r3);

    void updatePlaybackPosition(long r1);
}
