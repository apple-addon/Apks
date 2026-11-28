package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DummyTrackOutput implements com.google.android.exoplayer2.extractor.TrackOutput {
    public DummyTrackOutput() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    public void format(com.google.android.exoplayer2.Format r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    public int sampleData(com.google.android.exoplayer2.extractor.ExtractorInput r1, int r2, boolean r3) throws java.io.IOException, java.lang.InterruptedException {
            r0 = this;
            int r0 = r1.skip(r2)
            r1 = -1
            if (r0 != r1) goto L10
            if (r3 == 0) goto La
            return r1
        La:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        L10:
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    public void sampleData(com.google.android.exoplayer2.util.ParsableByteArray r1, int r2) {
            r0 = this;
            r1.skipBytes(r2)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    public void sampleMetadata(long r1, int r3, int r4, int r5, com.google.android.exoplayer2.extractor.TrackOutput.CryptoData r6) {
            r0 = this;
            return
    }
}
