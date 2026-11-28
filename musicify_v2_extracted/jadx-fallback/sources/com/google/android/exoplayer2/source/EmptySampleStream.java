package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EmptySampleStream implements com.google.android.exoplayer2.source.SampleStream {
    public EmptySampleStream() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int getTrack() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public boolean isReady() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public void maybeThrowError() throws java.io.IOException {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int readData(com.google.android.exoplayer2.FormatHolder r1, com.google.android.exoplayer2.decoder.DecoderInputBuffer r2, boolean r3) {
            r0 = this;
            r0 = 4
            r2.setFlags(r0)
            r0 = -4
            return r0
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int skipData(long r1) {
            r0 = this;
            r0 = 0
            return r0
    }
}
