package com.apple.android.music.playback.renderer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface SVAudioConsumptionObserver {
    void bufferToBeFilled(int i10);

    void endOfStream();

    void handleErrorNotification(int i10, String str, int i11);

    void updatePlaybackPosition(long j10);
}
