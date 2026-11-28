package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BooleanIndexer extends org.bytedeco.javacpp.indexer.Indexer {
    public static final int VALUE_BYTES = 1;


    public BooleanIndexer(org.bytedeco.javacpp.indexer.Index r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public BooleanIndexer(long[] r1, long[] r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static org.bytedeco.javacpp.indexer.BooleanIndexer create(java.nio.ByteBuffer r1) {
            org.bytedeco.javacpp.indexer.BooleanBufferIndexer r0 = new org.bytedeco.javacpp.indexer.BooleanBufferIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.BooleanIndexer create(java.nio.ByteBuffer r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.BooleanBufferIndexer r0 = new org.bytedeco.javacpp.indexer.BooleanBufferIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.BooleanIndexer create(java.nio.ByteBuffer r1, long... r2) {
            org.bytedeco.javacpp.indexer.BooleanBufferIndexer r0 = new org.bytedeco.javacpp.indexer.BooleanBufferIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.BooleanIndexer create(java.nio.ByteBuffer r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.BooleanBufferIndexer r0 = new org.bytedeco.javacpp.indexer.BooleanBufferIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.BooleanIndexer create(org.bytedeco.javacpp.BooleanPointer r1) {
            org.bytedeco.javacpp.indexer.BooleanRawIndexer r0 = new org.bytedeco.javacpp.indexer.BooleanRawIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.BooleanIndexer create(org.bytedeco.javacpp.BooleanPointer r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.BooleanRawIndexer r0 = new org.bytedeco.javacpp.indexer.BooleanRawIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.BooleanIndexer create(org.bytedeco.javacpp.BooleanPointer r6, org.bytedeco.javacpp.indexer.Index r7, boolean r8) {
            if (r8 == 0) goto L18
            org.bytedeco.javacpp.indexer.Raw r8 = org.bytedeco.javacpp.indexer.Raw.getInstance()
            if (r8 == 0) goto Le
            org.bytedeco.javacpp.indexer.BooleanRawIndexer r8 = new org.bytedeco.javacpp.indexer.BooleanRawIndexer
            r8.<init>(r6, r7)
            return r8
        Le:
            org.bytedeco.javacpp.indexer.BooleanBufferIndexer r8 = new org.bytedeco.javacpp.indexer.BooleanBufferIndexer
            java.nio.ByteBuffer r6 = r6.asByteBuffer()
            r8.<init>(r6, r7)
            return r8
        L18:
            long r4 = r6.position()
            long r0 = r6.limit()
            long r0 = r0 - r4
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r0 = java.lang.Math.min(r0, r2)
            int r8 = (int) r0
            boolean[] r1 = new boolean[r8]
            r6.get(r1)
            org.bytedeco.javacpp.indexer.BooleanIndexer$1 r0 = new org.bytedeco.javacpp.indexer.BooleanIndexer$1
            r3 = r6
            r2 = r7
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.BooleanIndexer create(org.bytedeco.javacpp.BooleanPointer r1, long... r2) {
            org.bytedeco.javacpp.indexer.BooleanRawIndexer r0 = new org.bytedeco.javacpp.indexer.BooleanRawIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.BooleanIndexer create(org.bytedeco.javacpp.BooleanPointer r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.BooleanRawIndexer r0 = new org.bytedeco.javacpp.indexer.BooleanRawIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.BooleanIndexer create(org.bytedeco.javacpp.BooleanPointer r0, long[] r1, long[] r2, boolean r3) {
            org.bytedeco.javacpp.indexer.Index r1 = org.bytedeco.javacpp.indexer.Index.create(r1, r2)
            org.bytedeco.javacpp.indexer.BooleanIndexer r0 = create(r0, r1, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.BooleanIndexer create(boolean[] r1) {
            org.bytedeco.javacpp.indexer.BooleanArrayIndexer r0 = new org.bytedeco.javacpp.indexer.BooleanArrayIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.BooleanIndexer create(boolean[] r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.BooleanArrayIndexer r0 = new org.bytedeco.javacpp.indexer.BooleanArrayIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.BooleanIndexer create(boolean[] r1, long... r2) {
            org.bytedeco.javacpp.indexer.BooleanArrayIndexer r0 = new org.bytedeco.javacpp.indexer.BooleanArrayIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.BooleanIndexer create(boolean[] r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.BooleanArrayIndexer r0 = new org.bytedeco.javacpp.indexer.BooleanArrayIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public org.bytedeco.javacpp.indexer.BooleanIndexer get(long r9, long r11, boolean[] r13) {
            r8 = this;
            int r7 = r13.length
            r6 = 0
            r0 = r8
            r1 = r9
            r3 = r11
            r5 = r13
            org.bytedeco.javacpp.indexer.BooleanIndexer r8 = r0.get(r1, r3, r5, r6, r7)
            return r8
    }

    public abstract org.bytedeco.javacpp.indexer.BooleanIndexer get(long r1, long r3, boolean[] r5, int r6, int r7);

    public org.bytedeco.javacpp.indexer.BooleanIndexer get(long r7, boolean[] r9) {
            r6 = this;
            int r5 = r9.length
            r4 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            org.bytedeco.javacpp.indexer.BooleanIndexer r6 = r0.get(r1, r3, r4, r5)
            return r6
    }

    public abstract org.bytedeco.javacpp.indexer.BooleanIndexer get(long r1, boolean[] r3, int r4, int r5);

    public org.bytedeco.javacpp.indexer.BooleanIndexer get(long[] r3, boolean[] r4) {
            r2 = this;
            int r0 = r4.length
            r1 = 0
            org.bytedeco.javacpp.indexer.BooleanIndexer r2 = r2.get(r3, r4, r1, r0)
            return r2
    }

    public abstract org.bytedeco.javacpp.indexer.BooleanIndexer get(long[] r1, boolean[] r2, int r3, int r4);

    public abstract boolean get(long r1);

    public abstract boolean get(long r1, long r3);

    public abstract boolean get(long r1, long r3, long r5);

    public abstract boolean get(long... r1);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... r1) {
            r0 = this;
            boolean r0 = r0.get(r1)
            if (r0 == 0) goto L9
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            return r0
        L9:
            r0 = 0
            return r0
    }

    public abstract org.bytedeco.javacpp.indexer.BooleanIndexer put(long r1, long r3, long r5, boolean r7);

    public abstract org.bytedeco.javacpp.indexer.BooleanIndexer put(long r1, long r3, boolean r5);

    public org.bytedeco.javacpp.indexer.BooleanIndexer put(long r9, long r11, boolean... r13) {
            r8 = this;
            int r7 = r13.length
            r6 = 0
            r0 = r8
            r1 = r9
            r3 = r11
            r5 = r13
            org.bytedeco.javacpp.indexer.BooleanIndexer r8 = r0.put(r1, r3, r5, r6, r7)
            return r8
    }

    public abstract org.bytedeco.javacpp.indexer.BooleanIndexer put(long r1, long r3, boolean[] r5, int r6, int r7);

    public abstract org.bytedeco.javacpp.indexer.BooleanIndexer put(long r1, boolean r3);

    public org.bytedeco.javacpp.indexer.BooleanIndexer put(long r7, boolean... r9) {
            r6 = this;
            int r5 = r9.length
            r4 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            org.bytedeco.javacpp.indexer.BooleanIndexer r6 = r0.put(r1, r3, r4, r5)
            return r6
    }

    public abstract org.bytedeco.javacpp.indexer.BooleanIndexer put(long r1, boolean[] r3, int r4, int r5);

    public abstract org.bytedeco.javacpp.indexer.BooleanIndexer put(long[] r1, boolean r2);

    public org.bytedeco.javacpp.indexer.BooleanIndexer put(long[] r3, boolean... r4) {
            r2 = this;
            int r0 = r4.length
            r1 = 0
            org.bytedeco.javacpp.indexer.BooleanIndexer r2 = r2.put(r3, r4, r1, r0)
            return r2
    }

    public abstract org.bytedeco.javacpp.indexer.BooleanIndexer put(long[] r1, boolean[] r2, int r3, int r4);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.BooleanIndexer putDouble(long[] r3, double r4) {
            r2 = this;
            r0 = 0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 == 0) goto L8
            r4 = 1
            goto L9
        L8:
            r4 = 0
        L9:
            org.bytedeco.javacpp.indexer.BooleanIndexer r2 = r2.put(r3, r4)
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer putDouble(long[] r1, double r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.BooleanIndexer r0 = r0.putDouble(r1, r2)
            return r0
    }
}
