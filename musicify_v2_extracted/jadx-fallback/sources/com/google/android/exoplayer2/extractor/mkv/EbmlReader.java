package com.google.android.exoplayer2.extractor.mkv;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
interface EbmlReader {
    void init(com.google.android.exoplayer2.extractor.mkv.EbmlProcessor r1);

    boolean read(com.google.android.exoplayer2.extractor.ExtractorInput r1) throws java.io.IOException, java.lang.InterruptedException;

    void reset();
}
