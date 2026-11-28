package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CompositeSequenceableLoader implements com.google.android.exoplayer2.source.SequenceableLoader {
    protected final com.google.android.exoplayer2.source.SequenceableLoader[] loaders;

    public CompositeSequenceableLoader(com.google.android.exoplayer2.source.SequenceableLoader[] r1) {
            r0 = this;
            r0.<init>()
            r0.loaders = r1
            return
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long r18) {
            r17 = this;
            r0 = r18
            r2 = 0
            r3 = r2
        L4:
            long r4 = r17.getNextLoadPositionUs()
            r6 = -9223372036854775808
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto Lf
            return r3
        Lf:
            r8 = r17
            com.google.android.exoplayer2.source.SequenceableLoader[] r9 = r8.loaders
            int r10 = r9.length
            r11 = r2
            r12 = r11
        L16:
            if (r11 >= r10) goto L39
            r13 = r9[r11]
            long r14 = r13.getNextLoadPositionUs()
            int r16 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r16 == 0) goto L29
            int r16 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r16 > 0) goto L29
            r16 = 1
            goto L2b
        L29:
            r16 = r2
        L2b:
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L31
            if (r16 == 0) goto L36
        L31:
            boolean r13 = r13.continueLoading(r0)
            r12 = r12 | r13
        L36:
            int r11 = r11 + 1
            goto L16
        L39:
            r3 = r3 | r12
            if (r12 != 0) goto L4
            return r3
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public final long getBufferedPositionUs() {
            r10 = this;
            com.google.android.exoplayer2.source.SequenceableLoader[] r10 = r10.loaders
            int r0 = r10.length
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3 = 0
            r4 = r1
        La:
            r6 = -9223372036854775808
            if (r3 >= r0) goto L1f
            r8 = r10[r3]
            long r8 = r8.getBufferedPositionUs()
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 == 0) goto L1c
            long r4 = java.lang.Math.min(r4, r8)
        L1c:
            int r3 = r3 + 1
            goto La
        L1f:
            int r10 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r10 != 0) goto L24
            return r6
        L24:
            return r4
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public final long getNextLoadPositionUs() {
            r10 = this;
            com.google.android.exoplayer2.source.SequenceableLoader[] r10 = r10.loaders
            int r0 = r10.length
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3 = 0
            r4 = r1
        La:
            r6 = -9223372036854775808
            if (r3 >= r0) goto L1f
            r8 = r10[r3]
            long r8 = r8.getNextLoadPositionUs()
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 == 0) goto L1c
            long r4 = java.lang.Math.min(r4, r8)
        L1c:
            int r3 = r3 + 1
            goto La
        L1f:
            int r10 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r10 != 0) goto L24
            return r6
        L24:
            return r4
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
            r4 = this;
            com.google.android.exoplayer2.source.SequenceableLoader[] r4 = r4.loaders
            int r0 = r4.length
            r1 = 0
            r2 = r1
        L5:
            if (r2 >= r0) goto L14
            r3 = r4[r2]
            boolean r3 = r3.isLoading()
            if (r3 == 0) goto L11
            r4 = 1
            return r4
        L11:
            int r2 = r2 + 1
            goto L5
        L14:
            return r1
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public final void reevaluateBuffer(long r4) {
            r3 = this;
            com.google.android.exoplayer2.source.SequenceableLoader[] r3 = r3.loaders
            int r0 = r3.length
            r1 = 0
        L4:
            if (r1 >= r0) goto Le
            r2 = r3[r1]
            r2.reevaluateBuffer(r4)
            int r1 = r1 + 1
            goto L4
        Le:
            return
    }
}
