package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Indexer implements java.lang.AutoCloseable {
    protected final org.bytedeco.javacpp.indexer.Index index;
    protected org.bytedeco.javacpp.indexer.Indexable indexable;

    @java.lang.Deprecated
    protected long[] sizes;

    @java.lang.Deprecated
    protected long[] strides;

    public Indexer(org.bytedeco.javacpp.indexer.Index r2) {
            r1 = this;
            r1.<init>()
            r1.index = r2
            long[] r0 = r2.sizes()
            r1.sizes = r0
            boolean r0 = r2 instanceof org.bytedeco.javacpp.indexer.StrideIndex
            if (r0 == 0) goto L17
            org.bytedeco.javacpp.indexer.StrideIndex r2 = (org.bytedeco.javacpp.indexer.StrideIndex) r2
            long[] r2 = r2.strides()
            r1.strides = r2
        L17:
            return
    }

    public Indexer(long[] r1, long[] r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r1 = org.bytedeco.javacpp.indexer.Index.create(r1, r2)
            r0.<init>(r1)
            return
    }

    public static final long checkIndex(long r2, long r4) {
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto Lb
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 >= 0) goto Lb
            return r2
        Lb:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = java.lang.Long.toString(r2)
            r4.<init>(r2)
            throw r4
    }

    @java.lang.Deprecated
    public static long[] strides(long... r0) {
            long[] r0 = org.bytedeco.javacpp.indexer.StrideIndex.defaultStrides(r0)
            return r0
    }

    public java.lang.Object array() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.nio.Buffer buffer() {
            r0 = this;
            r0 = 0
            return r0
    }

    @java.lang.Deprecated
    public long channels() {
            r3 = this;
            long[] r3 = r3.sizes
            int r0 = r3.length
            r1 = 2
            if (r0 <= r1) goto Ld
            int r0 = r3.length
            r2 = 4
            if (r0 >= r2) goto Ld
            r0 = r3[r1]
            return r0
        Ld:
            r0 = -1
            return r0
    }

    @Override // java.lang.AutoCloseable
    public void close() {
            r0 = this;
            r0.release()
            return
    }

    @java.lang.Deprecated
    public long cols() {
            r3 = this;
            long[] r3 = r3.sizes
            int r0 = r3.length
            r1 = 1
            if (r0 <= r1) goto Ld
            int r0 = r3.length
            r2 = 4
            if (r0 >= r2) goto Ld
            r0 = r3[r1]
            return r0
        Ld:
            r0 = -1
            return r0
    }

    public abstract double getDouble(long... r1);

    @java.lang.Deprecated
    public long height() {
            r2 = this;
            long[] r2 = r2.sizes
            int r0 = r2.length
            if (r0 <= 0) goto Ld
            int r0 = r2.length
            r1 = 4
            if (r0 >= r1) goto Ld
            r0 = 0
            r0 = r2[r0]
            return r0
        Ld:
            r0 = -1
            return r0
    }

    public long index(long r1) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r0 = r0.index
            long r0 = r0.index(r1)
            return r0
    }

    public long index(long r1, long r3) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r0 = r0.index
            long r0 = r0.index(r1, r3)
            return r0
    }

    public long index(long r1, long r3, long r5) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r0 = r0.index
            long r0 = r0.index(r1, r3, r5)
            return r0
    }

    public long index(long... r1) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r0 = r0.index
            long r0 = r0.index(r1)
            return r0
    }

    public org.bytedeco.javacpp.indexer.Indexable indexable() {
            r0 = this;
            org.bytedeco.javacpp.indexer.Indexable r0 = r0.indexable
            return r0
    }

    public org.bytedeco.javacpp.indexer.Indexer indexable(org.bytedeco.javacpp.indexer.Indexable r1) {
            r0 = this;
            r0.indexable = r1
            return r0
    }

    public org.bytedeco.javacpp.Pointer pointer() {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract org.bytedeco.javacpp.indexer.Indexer putDouble(long[] r1, double r2);

    public int rank() {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r0 = r0.index
            int r0 = r0.rank()
            return r0
    }

    public abstract <I extends org.bytedeco.javacpp.indexer.Indexer> I reindex(org.bytedeco.javacpp.indexer.Index r1);

    public abstract void release();

    @java.lang.Deprecated
    public long rows() {
            r2 = this;
            long[] r2 = r2.sizes
            int r0 = r2.length
            if (r0 <= 0) goto Ld
            int r0 = r2.length
            r1 = 4
            if (r0 >= r1) goto Ld
            r0 = 0
            r0 = r2[r0]
            return r0
        Ld:
            r0 = -1
            return r0
    }

    public long size(int r1) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r0 = r0.index
            long r0 = r0.size(r1)
            return r0
    }

    public long[] sizes() {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r0 = r0.index
            long[] r0 = r0.sizes()
            return r0
    }

    @java.lang.Deprecated
    public long stride(int r1) {
            r0 = this;
            long[] r0 = r0.strides
            if (r0 == 0) goto L7
            r0 = r0[r1]
            return r0
        L7:
            r0 = -1
            return r0
    }

    @java.lang.Deprecated
    public long[] strides() {
            r0 = this;
            long[] r0 = r0.strides
            return r0
    }

    public java.lang.String toString() {
            r27 = this;
            r0 = r27
            r1 = 2
            r2 = 1
            long[] r3 = r0.sizes
            int r4 = r3.length
            r5 = 0
            r6 = 1
            if (r4 <= 0) goto Lf
            r8 = r3[r5]
            goto L10
        Lf:
            r8 = r6
        L10:
            int r4 = r3.length
            if (r4 <= r2) goto L16
            r10 = r3[r2]
            goto L17
        L16:
            r10 = r6
        L17:
            int r4 = r3.length
            if (r4 <= r1) goto L1d
            r3 = r3[r1]
            goto L1e
        L1d:
            r3 = r6
        L1e:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            int r13 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r13 <= 0) goto L27
            java.lang.String r13 = "\n[ "
            goto L29
        L27:
            java.lang.String r13 = "[ "
        L29:
            r12.<init>(r13)
            r13 = r5
        L2d:
            long r14 = (long) r13
            int r16 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r16 >= 0) goto Laf
            r16 = r1
            r17 = r2
            r18 = r3
            r1 = r5
        L39:
            long r2 = (long) r1
            int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r4 >= 0) goto L92
            int r4 = (r18 > r6 ? 1 : (r18 == r6 ? 0 : -1))
            r20 = r5
            if (r4 <= 0) goto L49
            java.lang.String r5 = "("
            r12.append(r5)
        L49:
            r21 = r6
            r5 = r20
        L4d:
            long r6 = (long) r5
            int r23 = (r6 > r18 ? 1 : (r6 == r18 ? 0 : -1))
            r24 = r1
            java.lang.String r1 = ", "
            if (r23 >= 0) goto L79
            r25 = r2
            r2 = 3
            long[] r2 = new long[r2]
            r2[r20] = r14
            r2[r17] = r25
            r2[r16] = r6
            double r2 = r0.getDouble(r2)
            float r2 = (float) r2
            r12.append(r2)
            long r2 = r18 - r21
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 >= 0) goto L72
            r12.append(r1)
        L72:
            int r5 = r5 + 1
            r1 = r24
            r2 = r25
            goto L4d
        L79:
            r25 = r2
            if (r4 <= 0) goto L82
            java.lang.String r2 = ")"
            r12.append(r2)
        L82:
            long r2 = r10 - r21
            int r2 = (r25 > r2 ? 1 : (r25 == r2 ? 0 : -1))
            if (r2 >= 0) goto L8b
            r12.append(r1)
        L8b:
            int r1 = r24 + 1
            r5 = r20
            r6 = r21
            goto L39
        L92:
            r20 = r5
            r21 = r6
            long r1 = r8 - r21
            int r1 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r1 >= 0) goto La1
            java.lang.String r1 = "\n  "
            r12.append(r1)
        La1:
            int r13 = r13 + 1
            r1 = r16
            r2 = r17
            r3 = r18
            r5 = r20
            r6 = r21
            goto L2d
        Laf:
            java.lang.String r0 = " ]"
            r12.append(r0)
            java.lang.String r0 = r12.toString()
            return r0
    }

    @java.lang.Deprecated
    public long width() {
            r3 = this;
            long[] r3 = r3.sizes
            int r0 = r3.length
            r1 = 1
            if (r0 <= r1) goto Ld
            int r0 = r3.length
            r2 = 4
            if (r0 >= r2) goto Ld
            r0 = r3[r1]
            return r0
        Ld:
            r0 = -1
            return r0
    }
}
