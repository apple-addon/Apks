package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface SampleStream {
    int getTrack();

    boolean isReady();

    void maybeThrowError() throws java.io.IOException;

    int readData(com.google.android.exoplayer2.FormatHolder r1, com.google.android.exoplayer2.decoder.DecoderInputBuffer r2, boolean r3);

    int skipData(long r1);
}
