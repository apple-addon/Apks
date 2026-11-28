package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface ExtractorOutput {
    void endTracks();

    void seekMap(com.google.android.exoplayer2.extractor.SeekMap r1);

    com.google.android.exoplayer2.extractor.TrackOutput track(int r1, int r2);
}
