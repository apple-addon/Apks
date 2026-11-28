package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ULongIndexer extends org.bytedeco.javacpp.indexer.Indexer {
    public static final int VALUE_BYTES = 8;


    public ULongIndexer(org.bytedeco.javacpp.indexer.Index r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public ULongIndexer(long[] r1, long[] r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static org.bytedeco.javacpp.indexer.ULongIndexer create(java.nio.LongBuffer r1) {
            org.bytedeco.javacpp.indexer.ULongBufferIndexer r0 = new org.bytedeco.javacpp.indexer.ULongBufferIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ULongIndexer create(java.nio.LongBuffer r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.ULongBufferIndexer r0 = new org.bytedeco.javacpp.indexer.ULongBufferIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ULongIndexer create(java.nio.LongBuffer r1, long... r2) {
            org.bytedeco.javacpp.indexer.ULongBufferIndexer r0 = new org.bytedeco.javacpp.indexer.ULongBufferIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ULongIndexer create(java.nio.LongBuffer r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.ULongBufferIndexer r0 = new org.bytedeco.javacpp.indexer.ULongBufferIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ULongIndexer create(org.bytedeco.javacpp.LongPointer r1) {
            org.bytedeco.javacpp.indexer.ULongRawIndexer r0 = new org.bytedeco.javacpp.indexer.ULongRawIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ULongIndexer create(org.bytedeco.javacpp.LongPointer r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.ULongRawIndexer r0 = new org.bytedeco.javacpp.indexer.ULongRawIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ULongIndexer create(org.bytedeco.javacpp.LongPointer r6, org.bytedeco.javacpp.indexer.Index r7, boolean r8) {
            if (r8 == 0) goto L18
            org.bytedeco.javacpp.indexer.Raw r8 = org.bytedeco.javacpp.indexer.Raw.getInstance()
            if (r8 == 0) goto Le
            org.bytedeco.javacpp.indexer.ULongRawIndexer r8 = new org.bytedeco.javacpp.indexer.ULongRawIndexer
            r8.<init>(r6, r7)
            return r8
        Le:
            org.bytedeco.javacpp.indexer.ULongBufferIndexer r8 = new org.bytedeco.javacpp.indexer.ULongBufferIndexer
            java.nio.LongBuffer r6 = r6.asBuffer()
            r8.<init>(r6, r7)
            return r8
        L18:
            long r4 = r6.position()
            long r0 = r6.limit()
            long r0 = r0 - r4
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r0 = java.lang.Math.min(r0, r2)
            int r8 = (int) r0
            long[] r1 = new long[r8]
            r6.get(r1)
            org.bytedeco.javacpp.indexer.ULongIndexer$1 r0 = new org.bytedeco.javacpp.indexer.ULongIndexer$1
            r3 = r6
            r2 = r7
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ULongIndexer create(org.bytedeco.javacpp.LongPointer r1, long... r2) {
            org.bytedeco.javacpp.indexer.ULongRawIndexer r0 = new org.bytedeco.javacpp.indexer.ULongRawIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ULongIndexer create(org.bytedeco.javacpp.LongPointer r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.ULongRawIndexer r0 = new org.bytedeco.javacpp.indexer.ULongRawIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ULongIndexer create(org.bytedeco.javacpp.LongPointer r0, long[] r1, long[] r2, boolean r3) {
            org.bytedeco.javacpp.indexer.Index r1 = org.bytedeco.javacpp.indexer.Index.create(r1, r2)
            org.bytedeco.javacpp.indexer.ULongIndexer r0 = create(r0, r1, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ULongIndexer create(long[] r1) {
            org.bytedeco.javacpp.indexer.ULongArrayIndexer r0 = new org.bytedeco.javacpp.indexer.ULongArrayIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ULongIndexer create(long[] r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.ULongArrayIndexer r0 = new org.bytedeco.javacpp.indexer.ULongArrayIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ULongIndexer create(long[] r1, long... r2) {
            org.bytedeco.javacpp.indexer.ULongArrayIndexer r0 = new org.bytedeco.javacpp.indexer.ULongArrayIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ULongIndexer create(long[] r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.ULongArrayIndexer r0 = new org.bytedeco.javacpp.indexer.ULongArrayIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static long fromBigInteger(java.math.BigInteger r2) {
            long r0 = r2.longValue()
            return r0
    }

    public static java.math.BigInteger toBigInteger(long r3) {
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r0 = r0 & r3
            java.math.BigInteger r0 = java.math.BigInteger.valueOf(r0)
            r1 = 0
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 >= 0) goto L17
            r3 = 63
            java.math.BigInteger r3 = r0.setBit(r3)
            return r3
        L17:
            return r0
    }

    public abstract java.math.BigInteger get(long r1);

    public abstract java.math.BigInteger get(long r1, long r3);

    public abstract java.math.BigInteger get(long r1, long r3, long r5);

    public abstract java.math.BigInteger get(long... r1);

    public org.bytedeco.javacpp.indexer.ULongIndexer get(long r9, long r11, java.math.BigInteger[] r13) {
            r8 = this;
            int r7 = r13.length
            r6 = 0
            r0 = r8
            r1 = r9
            r3 = r11
            r5 = r13
            org.bytedeco.javacpp.indexer.ULongIndexer r8 = r0.get(r1, r3, r5, r6, r7)
            return r8
    }

    public abstract org.bytedeco.javacpp.indexer.ULongIndexer get(long r1, long r3, java.math.BigInteger[] r5, int r6, int r7);

    public org.bytedeco.javacpp.indexer.ULongIndexer get(long r7, java.math.BigInteger[] r9) {
            r6 = this;
            int r5 = r9.length
            r4 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            org.bytedeco.javacpp.indexer.ULongIndexer r6 = r0.get(r1, r3, r4, r5)
            return r6
    }

    public abstract org.bytedeco.javacpp.indexer.ULongIndexer get(long r1, java.math.BigInteger[] r3, int r4, int r5);

    public org.bytedeco.javacpp.indexer.ULongIndexer get(long[] r3, java.math.BigInteger[] r4) {
            r2 = this;
            int r0 = r4.length
            r1 = 0
            org.bytedeco.javacpp.indexer.ULongIndexer r2 = r2.get(r3, r4, r1, r0)
            return r2
    }

    public abstract org.bytedeco.javacpp.indexer.ULongIndexer get(long[] r1, java.math.BigInteger[] r2, int r3, int r4);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... r1) {
            r0 = this;
            java.math.BigInteger r0 = r0.get(r1)
            double r0 = r0.doubleValue()
            return r0
    }

    public abstract org.bytedeco.javacpp.indexer.ULongIndexer put(long r1, long r3, long r5, java.math.BigInteger r7);

    public abstract org.bytedeco.javacpp.indexer.ULongIndexer put(long r1, long r3, java.math.BigInteger r5);

    public org.bytedeco.javacpp.indexer.ULongIndexer put(long r9, long r11, java.math.BigInteger... r13) {
            r8 = this;
            int r7 = r13.length
            r6 = 0
            r0 = r8
            r1 = r9
            r3 = r11
            r5 = r13
            org.bytedeco.javacpp.indexer.ULongIndexer r8 = r0.put(r1, r3, r5, r6, r7)
            return r8
    }

    public abstract org.bytedeco.javacpp.indexer.ULongIndexer put(long r1, long r3, java.math.BigInteger[] r5, int r6, int r7);

    public abstract org.bytedeco.javacpp.indexer.ULongIndexer put(long r1, java.math.BigInteger r3);

    public org.bytedeco.javacpp.indexer.ULongIndexer put(long r7, java.math.BigInteger... r9) {
            r6 = this;
            int r5 = r9.length
            r4 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            org.bytedeco.javacpp.indexer.ULongIndexer r6 = r0.put(r1, r3, r4, r5)
            return r6
    }

    public abstract org.bytedeco.javacpp.indexer.ULongIndexer put(long r1, java.math.BigInteger[] r3, int r4, int r5);

    public abstract org.bytedeco.javacpp.indexer.ULongIndexer put(long[] r1, java.math.BigInteger r2);

    public org.bytedeco.javacpp.indexer.ULongIndexer put(long[] r3, java.math.BigInteger... r4) {
            r2 = this;
            int r0 = r4.length
            r1 = 0
            org.bytedeco.javacpp.indexer.ULongIndexer r2 = r2.put(r3, r4, r1, r0)
            return r2
    }

    public abstract org.bytedeco.javacpp.indexer.ULongIndexer put(long[] r1, java.math.BigInteger[] r2, int r3, int r4);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer putDouble(long[] r1, double r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.ULongIndexer r0 = r0.putDouble(r1, r2)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.ULongIndexer putDouble(long[] r1, double r2) {
            r0 = this;
            java.math.BigDecimal r2 = java.math.BigDecimal.valueOf(r2)
            java.math.BigInteger r2 = r2.toBigInteger()
            org.bytedeco.javacpp.indexer.ULongIndexer r0 = r0.put(r1, r2)
            return r0
    }
}
