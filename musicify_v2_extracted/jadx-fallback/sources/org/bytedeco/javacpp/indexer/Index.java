package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Index {
    protected final long[] sizes;

    public Index(long... r1) {
            r0 = this;
            r0.<init>()
            r0.sizes = r1
            return
    }

    public static org.bytedeco.javacpp.indexer.Index create(long r1) {
            org.bytedeco.javacpp.indexer.OneIndex r0 = new org.bytedeco.javacpp.indexer.OneIndex
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.Index create(long... r1) {
            org.bytedeco.javacpp.indexer.StrideIndex r0 = new org.bytedeco.javacpp.indexer.StrideIndex
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.Index create(long[] r1, long[] r2) {
            org.bytedeco.javacpp.indexer.StrideIndex r0 = new org.bytedeco.javacpp.indexer.StrideIndex
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.Index create(long[] r6, long[] r7, long[] r8, long[] r9, long[] r10) {
            org.bytedeco.javacpp.indexer.HyperslabIndex r0 = new org.bytedeco.javacpp.indexer.HyperslabIndex
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.Index create(long[] r7, long[] r8, long[] r9, long[] r10, long[] r11, long[] r12) {
            org.bytedeco.javacpp.indexer.HyperslabIndex r0 = new org.bytedeco.javacpp.indexer.HyperslabIndex
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public long index(long r3) {
            r2 = this;
            r0 = 1
            long[] r0 = new long[r0]
            r1 = 0
            r0[r1] = r3
            long r2 = r2.index(r0)
            return r2
    }

    public long index(long r3, long r5) {
            r2 = this;
            r0 = 2
            long[] r0 = new long[r0]
            r1 = 0
            r0[r1] = r3
            r3 = 1
            r0[r3] = r5
            long r2 = r2.index(r0)
            return r2
    }

    public long index(long r3, long r5, long r7) {
            r2 = this;
            r0 = 3
            long[] r0 = new long[r0]
            r1 = 0
            r0[r1] = r3
            r3 = 1
            r0[r3] = r5
            r3 = 2
            r0[r3] = r7
            long r2 = r2.index(r0)
            return r2
    }

    public abstract long index(long... r1);

    public int rank() {
            r0 = this;
            long[] r0 = r0.sizes
            int r0 = r0.length
            return r0
    }

    public long size(int r1) {
            r0 = this;
            long[] r0 = r0.sizes
            r0 = r0[r1]
            return r0
    }

    public long[] sizes() {
            r0 = this;
            long[] r0 = r0.sizes
            return r0
    }
}
