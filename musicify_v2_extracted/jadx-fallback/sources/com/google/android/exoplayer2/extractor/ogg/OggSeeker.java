package com.google.android.exoplayer2.extractor.ogg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
interface OggSeeker {
    com.google.android.exoplayer2.extractor.SeekMap createSeekMap();

    long read(com.google.android.exoplayer2.extractor.ExtractorInput r1) throws java.io.IOException, java.lang.InterruptedException;

    void startSeek(long r1);
}
