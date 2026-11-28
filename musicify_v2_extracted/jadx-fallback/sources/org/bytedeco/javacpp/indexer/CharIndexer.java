package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class CharIndexer extends org.bytedeco.javacpp.indexer.Indexer {
    public static final int VALUE_BYTES = 2;


    public CharIndexer(org.bytedeco.javacpp.indexer.Index r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public CharIndexer(long[] r1, long[] r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static org.bytedeco.javacpp.indexer.CharIndexer create(java.nio.CharBuffer r1) {
            org.bytedeco.javacpp.indexer.CharBufferIndexer r0 = new org.bytedeco.javacpp.indexer.CharBufferIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.CharIndexer create(java.nio.CharBuffer r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.CharBufferIndexer r0 = new org.bytedeco.javacpp.indexer.CharBufferIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.CharIndexer create(java.nio.CharBuffer r1, long... r2) {
            org.bytedeco.javacpp.indexer.CharBufferIndexer r0 = new org.bytedeco.javacpp.indexer.CharBufferIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.CharIndexer create(java.nio.CharBuffer r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.CharBufferIndexer r0 = new org.bytedeco.javacpp.indexer.CharBufferIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.CharIndexer create(org.bytedeco.javacpp.CharPointer r1) {
            org.bytedeco.javacpp.indexer.CharRawIndexer r0 = new org.bytedeco.javacpp.indexer.CharRawIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.CharIndexer create(org.bytedeco.javacpp.CharPointer r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.CharRawIndexer r0 = new org.bytedeco.javacpp.indexer.CharRawIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.CharIndexer create(org.bytedeco.javacpp.CharPointer r6, org.bytedeco.javacpp.indexer.Index r7, boolean r8) {
            if (r8 == 0) goto L18
            org.bytedeco.javacpp.indexer.Raw r8 = org.bytedeco.javacpp.indexer.Raw.getInstance()
            if (r8 == 0) goto Le
            org.bytedeco.javacpp.indexer.CharRawIndexer r8 = new org.bytedeco.javacpp.indexer.CharRawIndexer
            r8.<init>(r6, r7)
            return r8
        Le:
            org.bytedeco.javacpp.indexer.CharBufferIndexer r8 = new org.bytedeco.javacpp.indexer.CharBufferIndexer
            java.nio.CharBuffer r6 = r6.asBuffer()
            r8.<init>(r6, r7)
            return r8
        L18:
            long r4 = r6.position()
            long r0 = r6.limit()
            long r0 = r0 - r4
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r0 = java.lang.Math.min(r0, r2)
            int r8 = (int) r0
            char[] r1 = new char[r8]
            r6.get(r1)
            org.bytedeco.javacpp.indexer.CharIndexer$1 r0 = new org.bytedeco.javacpp.indexer.CharIndexer$1
            r3 = r6
            r2 = r7
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.CharIndexer create(org.bytedeco.javacpp.CharPointer r1, long... r2) {
            org.bytedeco.javacpp.indexer.CharRawIndexer r0 = new org.bytedeco.javacpp.indexer.CharRawIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.CharIndexer create(org.bytedeco.javacpp.CharPointer r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.CharRawIndexer r0 = new org.bytedeco.javacpp.indexer.CharRawIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.CharIndexer create(org.bytedeco.javacpp.CharPointer r0, long[] r1, long[] r2, boolean r3) {
            org.bytedeco.javacpp.indexer.Index r1 = org.bytedeco.javacpp.indexer.Index.create(r1, r2)
            org.bytedeco.javacpp.indexer.CharIndexer r0 = create(r0, r1, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.CharIndexer create(char[] r1) {
            org.bytedeco.javacpp.indexer.CharArrayIndexer r0 = new org.bytedeco.javacpp.indexer.CharArrayIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.CharIndexer create(char[] r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.CharArrayIndexer r0 = new org.bytedeco.javacpp.indexer.CharArrayIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.CharIndexer create(char[] r1, long... r2) {
            org.bytedeco.javacpp.indexer.CharArrayIndexer r0 = new org.bytedeco.javacpp.indexer.CharArrayIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.CharIndexer create(char[] r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.CharArrayIndexer r0 = new org.bytedeco.javacpp.indexer.CharArrayIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public abstract char get(long r1);

    public abstract char get(long r1, long r3);

    public abstract char get(long r1, long r3, long r5);

    public abstract char get(long... r1);

    public org.bytedeco.javacpp.indexer.CharIndexer get(long r9, long r11, char[] r13) {
            r8 = this;
            int r7 = r13.length
            r6 = 0
            r0 = r8
            r1 = r9
            r3 = r11
            r5 = r13
            org.bytedeco.javacpp.indexer.CharIndexer r8 = r0.get(r1, r3, r5, r6, r7)
            return r8
    }

    public abstract org.bytedeco.javacpp.indexer.CharIndexer get(long r1, long r3, char[] r5, int r6, int r7);

    public org.bytedeco.javacpp.indexer.CharIndexer get(long r7, char[] r9) {
            r6 = this;
            int r5 = r9.length
            r4 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            org.bytedeco.javacpp.indexer.CharIndexer r6 = r0.get(r1, r3, r4, r5)
            return r6
    }

    public abstract org.bytedeco.javacpp.indexer.CharIndexer get(long r1, char[] r3, int r4, int r5);

    public org.bytedeco.javacpp.indexer.CharIndexer get(long[] r3, char[] r4) {
            r2 = this;
            int r0 = r4.length
            r1 = 0
            org.bytedeco.javacpp.indexer.CharIndexer r2 = r2.get(r3, r4, r1, r0)
            return r2
    }

    public abstract org.bytedeco.javacpp.indexer.CharIndexer get(long[] r1, char[] r2, int r3, int r4);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... r1) {
            r0 = this;
            char r0 = r0.get(r1)
            double r0 = (double) r0
            return r0
    }

    public abstract org.bytedeco.javacpp.indexer.CharIndexer put(long r1, char r3);

    public abstract org.bytedeco.javacpp.indexer.CharIndexer put(long r1, long r3, char r5);

    public abstract org.bytedeco.javacpp.indexer.CharIndexer put(long r1, long r3, long r5, char r7);

    public org.bytedeco.javacpp.indexer.CharIndexer put(long r9, long r11, char... r13) {
            r8 = this;
            int r7 = r13.length
            r6 = 0
            r0 = r8
            r1 = r9
            r3 = r11
            r5 = r13
            org.bytedeco.javacpp.indexer.CharIndexer r8 = r0.put(r1, r3, r5, r6, r7)
            return r8
    }

    public abstract org.bytedeco.javacpp.indexer.CharIndexer put(long r1, long r3, char[] r5, int r6, int r7);

    public org.bytedeco.javacpp.indexer.CharIndexer put(long r7, char... r9) {
            r6 = this;
            int r5 = r9.length
            r4 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            org.bytedeco.javacpp.indexer.CharIndexer r6 = r0.put(r1, r3, r4, r5)
            return r6
    }

    public abstract org.bytedeco.javacpp.indexer.CharIndexer put(long r1, char[] r3, int r4, int r5);

    public abstract org.bytedeco.javacpp.indexer.CharIndexer put(long[] r1, char r2);

    public org.bytedeco.javacpp.indexer.CharIndexer put(long[] r3, char... r4) {
            r2 = this;
            int r0 = r4.length
            r1 = 0
            org.bytedeco.javacpp.indexer.CharIndexer r2 = r2.put(r3, r4, r1, r0)
            return r2
    }

    public abstract org.bytedeco.javacpp.indexer.CharIndexer put(long[] r1, char[] r2, int r3, int r4);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.CharIndexer putDouble(long[] r1, double r2) {
            r0 = this;
            int r2 = (int) r2
            char r2 = (char) r2
            org.bytedeco.javacpp.indexer.CharIndexer r0 = r0.put(r1, r2)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer putDouble(long[] r1, double r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.CharIndexer r0 = r0.putDouble(r1, r2)
            return r0
    }
}
