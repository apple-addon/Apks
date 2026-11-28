package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class UIntIndexer extends org.bytedeco.javacpp.indexer.Indexer {
    public static final int VALUE_BYTES = 4;


    public UIntIndexer(org.bytedeco.javacpp.indexer.Index r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public UIntIndexer(long[] r1, long[] r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static org.bytedeco.javacpp.indexer.UIntIndexer create(java.nio.IntBuffer r1) {
            org.bytedeco.javacpp.indexer.UIntBufferIndexer r0 = new org.bytedeco.javacpp.indexer.UIntBufferIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.UIntIndexer create(java.nio.IntBuffer r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.UIntBufferIndexer r0 = new org.bytedeco.javacpp.indexer.UIntBufferIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.UIntIndexer create(java.nio.IntBuffer r1, long... r2) {
            org.bytedeco.javacpp.indexer.UIntBufferIndexer r0 = new org.bytedeco.javacpp.indexer.UIntBufferIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.UIntIndexer create(java.nio.IntBuffer r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.UIntBufferIndexer r0 = new org.bytedeco.javacpp.indexer.UIntBufferIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.UIntIndexer create(org.bytedeco.javacpp.IntPointer r1) {
            org.bytedeco.javacpp.indexer.UIntRawIndexer r0 = new org.bytedeco.javacpp.indexer.UIntRawIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.UIntIndexer create(org.bytedeco.javacpp.IntPointer r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.UIntRawIndexer r0 = new org.bytedeco.javacpp.indexer.UIntRawIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.UIntIndexer create(org.bytedeco.javacpp.IntPointer r6, org.bytedeco.javacpp.indexer.Index r7, boolean r8) {
            if (r8 == 0) goto L18
            org.bytedeco.javacpp.indexer.Raw r8 = org.bytedeco.javacpp.indexer.Raw.getInstance()
            if (r8 == 0) goto Le
            org.bytedeco.javacpp.indexer.UIntRawIndexer r8 = new org.bytedeco.javacpp.indexer.UIntRawIndexer
            r8.<init>(r6, r7)
            return r8
        Le:
            org.bytedeco.javacpp.indexer.UIntBufferIndexer r8 = new org.bytedeco.javacpp.indexer.UIntBufferIndexer
            java.nio.IntBuffer r6 = r6.asBuffer()
            r8.<init>(r6, r7)
            return r8
        L18:
            long r4 = r6.position()
            long r0 = r6.limit()
            long r0 = r0 - r4
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r0 = java.lang.Math.min(r0, r2)
            int r8 = (int) r0
            int[] r1 = new int[r8]
            r6.get(r1)
            org.bytedeco.javacpp.indexer.UIntIndexer$1 r0 = new org.bytedeco.javacpp.indexer.UIntIndexer$1
            r3 = r6
            r2 = r7
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.UIntIndexer create(org.bytedeco.javacpp.IntPointer r1, long... r2) {
            org.bytedeco.javacpp.indexer.UIntRawIndexer r0 = new org.bytedeco.javacpp.indexer.UIntRawIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.UIntIndexer create(org.bytedeco.javacpp.IntPointer r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.UIntRawIndexer r0 = new org.bytedeco.javacpp.indexer.UIntRawIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.UIntIndexer create(org.bytedeco.javacpp.IntPointer r0, long[] r1, long[] r2, boolean r3) {
            org.bytedeco.javacpp.indexer.Index r1 = org.bytedeco.javacpp.indexer.Index.create(r1, r2)
            org.bytedeco.javacpp.indexer.UIntIndexer r0 = create(r0, r1, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.UIntIndexer create(int[] r1) {
            org.bytedeco.javacpp.indexer.UIntArrayIndexer r0 = new org.bytedeco.javacpp.indexer.UIntArrayIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.UIntIndexer create(int[] r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.UIntArrayIndexer r0 = new org.bytedeco.javacpp.indexer.UIntArrayIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.UIntIndexer create(int[] r1, long... r2) {
            org.bytedeco.javacpp.indexer.UIntArrayIndexer r0 = new org.bytedeco.javacpp.indexer.UIntArrayIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.UIntIndexer create(int[] r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.UIntArrayIndexer r0 = new org.bytedeco.javacpp.indexer.UIntArrayIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public abstract long get(long r1);

    public abstract long get(long r1, long r3);

    public abstract long get(long r1, long r3, long r5);

    public abstract long get(long... r1);

    public org.bytedeco.javacpp.indexer.UIntIndexer get(long r9, long r11, long[] r13) {
            r8 = this;
            int r7 = r13.length
            r6 = 0
            r0 = r8
            r1 = r9
            r3 = r11
            r5 = r13
            org.bytedeco.javacpp.indexer.UIntIndexer r8 = r0.get(r1, r3, r5, r6, r7)
            return r8
    }

    public abstract org.bytedeco.javacpp.indexer.UIntIndexer get(long r1, long r3, long[] r5, int r6, int r7);

    public org.bytedeco.javacpp.indexer.UIntIndexer get(long r7, long[] r9) {
            r6 = this;
            int r5 = r9.length
            r4 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            org.bytedeco.javacpp.indexer.UIntIndexer r6 = r0.get(r1, r3, r4, r5)
            return r6
    }

    public abstract org.bytedeco.javacpp.indexer.UIntIndexer get(long r1, long[] r3, int r4, int r5);

    public org.bytedeco.javacpp.indexer.UIntIndexer get(long[] r3, long[] r4) {
            r2 = this;
            int r0 = r4.length
            r1 = 0
            org.bytedeco.javacpp.indexer.UIntIndexer r2 = r2.get(r3, r4, r1, r0)
            return r2
    }

    public abstract org.bytedeco.javacpp.indexer.UIntIndexer get(long[] r1, long[] r2, int r3, int r4);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... r1) {
            r0 = this;
            long r0 = r0.get(r1)
            double r0 = (double) r0
            return r0
    }

    public abstract org.bytedeco.javacpp.indexer.UIntIndexer put(long r1, long r3);

    public abstract org.bytedeco.javacpp.indexer.UIntIndexer put(long r1, long r3, long r5);

    public abstract org.bytedeco.javacpp.indexer.UIntIndexer put(long r1, long r3, long r5, long r7);

    public org.bytedeco.javacpp.indexer.UIntIndexer put(long r9, long r11, long... r13) {
            r8 = this;
            int r7 = r13.length
            r6 = 0
            r0 = r8
            r1 = r9
            r3 = r11
            r5 = r13
            org.bytedeco.javacpp.indexer.UIntIndexer r8 = r0.put(r1, r3, r5, r6, r7)
            return r8
    }

    public abstract org.bytedeco.javacpp.indexer.UIntIndexer put(long r1, long r3, long[] r5, int r6, int r7);

    public org.bytedeco.javacpp.indexer.UIntIndexer put(long r7, long... r9) {
            r6 = this;
            int r5 = r9.length
            r4 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            org.bytedeco.javacpp.indexer.UIntIndexer r6 = r0.put(r1, r3, r4, r5)
            return r6
    }

    public abstract org.bytedeco.javacpp.indexer.UIntIndexer put(long r1, long[] r3, int r4, int r5);

    public abstract org.bytedeco.javacpp.indexer.UIntIndexer put(long[] r1, long r2);

    public org.bytedeco.javacpp.indexer.UIntIndexer put(long[] r3, long... r4) {
            r2 = this;
            int r0 = r4.length
            r1 = 0
            org.bytedeco.javacpp.indexer.UIntIndexer r2 = r2.put(r3, r4, r1, r0)
            return r2
    }

    public abstract org.bytedeco.javacpp.indexer.UIntIndexer put(long[] r1, long[] r2, int r3, int r4);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer putDouble(long[] r1, double r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.UIntIndexer r0 = r0.putDouble(r1, r2)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.UIntIndexer putDouble(long[] r1, double r2) {
            r0 = this;
            int r2 = (int) r2
            long r2 = (long) r2
            org.bytedeco.javacpp.indexer.UIntIndexer r0 = r0.put(r1, r2)
            return r0
    }
}
