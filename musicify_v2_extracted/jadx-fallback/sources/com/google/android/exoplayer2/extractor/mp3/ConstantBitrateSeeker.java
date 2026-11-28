package com.google.android.exoplayer2.extractor.mp3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class ConstantBitrateSeeker extends com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap implements com.google.android.exoplayer2.extractor.mp3.Seeker {
    public ConstantBitrateSeeker(long r8, long r10, com.google.android.exoplayer2.extractor.MpegAudioHeader r12) {
            r7 = this;
            int r5 = r12.bitrate
            int r6 = r12.frameSize
            r0 = r7
            r1 = r8
            r3 = r10
            r0.<init>(r1, r3, r5, r6)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getDataEndPosition() {
            r2 = this;
            r0 = -1
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long r1) {
            r0 = this;
            long r0 = r0.getTimeUsAtPosition(r1)
            return r0
    }
}
