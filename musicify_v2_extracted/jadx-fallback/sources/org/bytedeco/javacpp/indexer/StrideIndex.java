package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class StrideIndex extends org.bytedeco.javacpp.indexer.Index {
    protected final long[] strides;

    public StrideIndex(long... r2) {
            r1 = this;
            long[] r0 = defaultStrides(r2)
            r1.<init>(r2, r0)
            return
    }

    public StrideIndex(long[] r1, long[] r2) {
            r0 = this;
            r0.<init>(r1)
            r0.strides = r2
            return
    }

    public static long[] defaultStrides(long... r7) {
            int r0 = r7.length
            long[] r0 = new long[r0]
            int r1 = r7.length
            int r1 = r1 + (-1)
            r2 = 1
            r0[r1] = r2
            int r1 = r7.length
            int r1 = r1 + (-2)
        Ld:
            if (r1 < 0) goto L1b
            int r2 = r1 + 1
            r3 = r0[r2]
            r5 = r7[r2]
            long r3 = r3 * r5
            r0[r1] = r3
            int r1 = r1 + (-1)
            goto Ld
        L1b:
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long r3) {
            r2 = this;
            long[] r2 = r2.strides
            r0 = 0
            r0 = r2[r0]
            long r3 = r3 * r0
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long r3, long r5) {
            r2 = this;
            long[] r2 = r2.strides
            r0 = 0
            r0 = r2[r0]
            long r3 = r3 * r0
            r0 = 1
            r0 = r2[r0]
            long r5 = r5 * r0
            long r5 = r5 + r3
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long r3, long r5, long r7) {
            r2 = this;
            long[] r2 = r2.strides
            r0 = 0
            r0 = r2[r0]
            long r3 = r3 * r0
            r0 = 1
            r0 = r2[r0]
            long r5 = r5 * r0
            long r5 = r5 + r3
            r3 = 2
            r2 = r2[r3]
            long r7 = r7 * r2
            long r7 = r7 + r5
            return r7
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long... r9) {
            r8 = this;
            r0 = 0
            r2 = 0
        L3:
            int r3 = r9.length
            if (r2 >= r3) goto L14
            long[] r3 = r8.strides
            int r4 = r3.length
            if (r2 >= r4) goto L14
            r4 = r9[r2]
            r6 = r3[r2]
            long r4 = r4 * r6
            long r0 = r0 + r4
            int r2 = r2 + 1
            goto L3
        L14:
            return r0
    }

    public long[] strides() {
            r0 = this;
            long[] r0 = r0.strides
            return r0
    }
}
