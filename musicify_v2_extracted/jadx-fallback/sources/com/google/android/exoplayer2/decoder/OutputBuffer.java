package com.google.android.exoplayer2.decoder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class OutputBuffer extends com.google.android.exoplayer2.decoder.Buffer {
    public int skippedOutputBufferCount;
    public long timeUs;

    public OutputBuffer() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract void release();
}
