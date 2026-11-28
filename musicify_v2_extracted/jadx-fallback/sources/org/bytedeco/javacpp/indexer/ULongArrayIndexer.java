package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ULongArrayIndexer extends org.bytedeco.javacpp.indexer.ULongIndexer {
    protected long[] array;

    public ULongArrayIndexer(long[] r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            org.bytedeco.javacpp.indexer.Index r0 = org.bytedeco.javacpp.indexer.Index.create(r0)
            r2.<init>(r3, r0)
            return
    }

    public ULongArrayIndexer(long[] r1, org.bytedeco.javacpp.indexer.Index r2) {
            r0 = this;
            r0.<init>(r2)
            r0.array = r1
            return
    }

    public ULongArrayIndexer(long[] r1, long... r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2)
            r0.<init>(r1, r2)
            return
    }

    public ULongArrayIndexer(long[] r1, long[] r2, long[] r3) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2, r3)
            r0.<init>(r1, r2)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ java.lang.Object array() {
            r0 = this;
            long[] r0 = r0.array()
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public long[] array() {
            r0 = this;
            long[] r0 = r0.array
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public java.math.BigInteger get(long r2) {
            r1 = this;
            long[] r0 = r1.array
            long r1 = r1.index(r2)
            int r1 = (int) r1
            r1 = r0[r1]
            java.math.BigInteger r1 = org.bytedeco.javacpp.indexer.ULongIndexer.toBigInteger(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public java.math.BigInteger get(long r2, long r4) {
            r1 = this;
            long[] r0 = r1.array
            long r1 = r1.index(r2, r4)
            int r1 = (int) r1
            r1 = r0[r1]
            java.math.BigInteger r1 = org.bytedeco.javacpp.indexer.ULongIndexer.toBigInteger(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public java.math.BigInteger get(long r2, long r4, long r6) {
            r1 = this;
            long[] r0 = r1.array
            long r1 = r1.index(r2, r4, r6)
            int r1 = (int) r1
            r1 = r0[r1]
            java.math.BigInteger r1 = org.bytedeco.javacpp.indexer.ULongIndexer.toBigInteger(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public java.math.BigInteger get(long... r2) {
            r1 = this;
            long[] r0 = r1.array
            long r1 = r1.index(r2)
            int r1 = (int) r1
            r1 = r0[r1]
            java.math.BigInteger r1 = org.bytedeco.javacpp.indexer.ULongIndexer.toBigInteger(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public org.bytedeco.javacpp.indexer.ULongIndexer get(long r6, long r8, java.math.BigInteger[] r10, int r11, int r12) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r12) goto L18
            int r1 = r11 + r0
            long[] r2 = r5.array
            long r3 = r5.index(r6, r8)
            int r3 = (int) r3
            int r3 = r3 + r0
            r2 = r2[r3]
            java.math.BigInteger r2 = org.bytedeco.javacpp.indexer.ULongIndexer.toBigInteger(r2)
            r10[r1] = r2
            int r0 = r0 + 1
            goto L1
        L18:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public org.bytedeco.javacpp.indexer.ULongIndexer get(long r6, java.math.BigInteger[] r8, int r9, int r10) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L18
            int r1 = r9 + r0
            long[] r2 = r5.array
            long r3 = r5.index(r6)
            int r3 = (int) r3
            int r3 = r3 + r0
            r2 = r2[r3]
            java.math.BigInteger r2 = org.bytedeco.javacpp.indexer.ULongIndexer.toBigInteger(r2)
            r8[r1] = r2
            int r0 = r0 + 1
            goto L1
        L18:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public org.bytedeco.javacpp.indexer.ULongIndexer get(long[] r6, java.math.BigInteger[] r7, int r8, int r9) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L18
            int r1 = r8 + r0
            long[] r2 = r5.array
            long r3 = r5.index(r6)
            int r3 = (int) r3
            int r3 = r3 + r0
            r2 = r2[r3]
            java.math.BigInteger r2 = org.bytedeco.javacpp.indexer.ULongIndexer.toBigInteger(r2)
            r7[r1] = r2
            int r0 = r0 + 1
            goto L1
        L18:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public org.bytedeco.javacpp.indexer.ULongIndexer put(long r2, long r4, long r6, java.math.BigInteger r8) {
            r1 = this;
            long[] r0 = r1.array
            long r2 = r1.index(r2, r4, r6)
            int r2 = (int) r2
            long r3 = org.bytedeco.javacpp.indexer.ULongIndexer.fromBigInteger(r8)
            r0[r2] = r3
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public org.bytedeco.javacpp.indexer.ULongIndexer put(long r2, long r4, java.math.BigInteger r6) {
            r1 = this;
            long[] r0 = r1.array
            long r2 = r1.index(r2, r4)
            int r2 = (int) r2
            long r3 = org.bytedeco.javacpp.indexer.ULongIndexer.fromBigInteger(r6)
            r0[r2] = r3
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public org.bytedeco.javacpp.indexer.ULongIndexer put(long r6, long r8, java.math.BigInteger[] r10, int r11, int r12) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r12) goto L18
            long[] r1 = r5.array
            long r2 = r5.index(r6, r8)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r11 + r0
            r3 = r10[r3]
            long r3 = org.bytedeco.javacpp.indexer.ULongIndexer.fromBigInteger(r3)
            r1[r2] = r3
            int r0 = r0 + 1
            goto L1
        L18:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public org.bytedeco.javacpp.indexer.ULongIndexer put(long r2, java.math.BigInteger r4) {
            r1 = this;
            long[] r0 = r1.array
            long r2 = r1.index(r2)
            int r2 = (int) r2
            long r3 = org.bytedeco.javacpp.indexer.ULongIndexer.fromBigInteger(r4)
            r0[r2] = r3
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public org.bytedeco.javacpp.indexer.ULongIndexer put(long r6, java.math.BigInteger[] r8, int r9, int r10) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L18
            long[] r1 = r5.array
            long r2 = r5.index(r6)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r9 + r0
            r3 = r8[r3]
            long r3 = org.bytedeco.javacpp.indexer.ULongIndexer.fromBigInteger(r3)
            r1[r2] = r3
            int r0 = r0 + 1
            goto L1
        L18:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public org.bytedeco.javacpp.indexer.ULongIndexer put(long[] r4, java.math.BigInteger r5) {
            r3 = this;
            long[] r0 = r3.array
            long r1 = r3.index(r4)
            int r4 = (int) r1
            long r1 = org.bytedeco.javacpp.indexer.ULongIndexer.fromBigInteger(r5)
            r0[r4] = r1
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public org.bytedeco.javacpp.indexer.ULongIndexer put(long[] r6, java.math.BigInteger[] r7, int r8, int r9) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L18
            long[] r1 = r5.array
            long r2 = r5.index(r6)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r8 + r0
            r3 = r7[r3]
            long r3 = org.bytedeco.javacpp.indexer.ULongIndexer.fromBigInteger(r3)
            r1[r2] = r3
            int r0 = r0 + 1
            goto L1
        L18:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer, org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer putDouble(long[] r1, double r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.ULongIndexer r0 = super.putDouble(r1, r2)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer reindex(org.bytedeco.javacpp.indexer.Index r1) {
            r0 = this;
            org.bytedeco.javacpp.indexer.ULongIndexer r0 = r0.reindex(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.ULongIndexer reindex(org.bytedeco.javacpp.indexer.Index r2) {
            r1 = this;
            org.bytedeco.javacpp.indexer.ULongArrayIndexer r0 = new org.bytedeco.javacpp.indexer.ULongArrayIndexer
            long[] r1 = r1.array
            r0.<init>(r1, r2)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
            r1 = this;
            r0 = 0
            r1.array = r0
            return
    }
}
