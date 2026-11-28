package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ByteRawIndexer extends org.bytedeco.javacpp.indexer.ByteIndexer {
    protected static final org.bytedeco.javacpp.indexer.Raw RAW = null;
    final long base;
    protected org.bytedeco.javacpp.BytePointer pointer;
    final long size;

    static {
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.Raw.getInstance()
            org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW = r0
            return
    }

    public ByteRawIndexer(org.bytedeco.javacpp.BytePointer r5) {
            r4 = this;
            long r0 = r5.limit()
            long r2 = r5.position()
            long r0 = r0 - r2
            org.bytedeco.javacpp.indexer.Index r0 = org.bytedeco.javacpp.indexer.Index.create(r0)
            r4.<init>(r5, r0)
            return
    }

    public ByteRawIndexer(org.bytedeco.javacpp.BytePointer r5, org.bytedeco.javacpp.indexer.Index r6) {
            r4 = this;
            r4.<init>(r6)
            r4.pointer = r5
            long r0 = r5.address()
            long r2 = r5.position()
            long r2 = r2 + r0
            r4.base = r2
            long r0 = r5.limit()
            long r5 = r5.position()
            long r0 = r0 - r5
            r4.size = r0
            return
    }

    public ByteRawIndexer(org.bytedeco.javacpp.BytePointer r2, long... r3) {
            r1 = this;
            long[] r0 = org.bytedeco.javacpp.indexer.Indexer.strides(r3)
            r1.<init>(r2, r3, r0)
            return
    }

    public ByteRawIndexer(org.bytedeco.javacpp.BytePointer r1, long[] r2, long[] r3) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2, r3)
            r0.<init>(r1, r2)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long r1) {
            r0 = this;
            long r1 = r0.index(r1)
            byte r0 = r0.getRaw(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long r1, long r3) {
            r0 = this;
            long r1 = r0.index(r1, r3)
            byte r0 = r0.getRaw(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long r1, long r3, long r5) {
            r0 = this;
            long r1 = r0.index(r1, r3, r5)
            byte r0 = r0.getRaw(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long... r3) {
            r2 = this;
            long r0 = r2.index(r3)
            byte r2 = r2.getRaw(r0)
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer get(long r7, long r9, byte[] r11, int r12, int r13) {
            r6 = this;
            r0 = 0
        L1:
            if (r0 >= r13) goto L14
            int r1 = r12 + r0
            long r2 = r6.index(r7, r9)
            long r4 = (long) r0
            long r2 = r2 + r4
            byte r2 = r6.getRaw(r2)
            r11[r1] = r2
            int r0 = r0 + 1
            goto L1
        L14:
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer get(long r7, byte[] r9, int r10, int r11) {
            r6 = this;
            r0 = 0
        L1:
            if (r0 >= r11) goto L14
            int r1 = r10 + r0
            long r2 = r6.index(r7)
            long r4 = (long) r0
            long r2 = r2 + r4
            byte r2 = r6.getRaw(r2)
            r9[r1] = r2
            int r0 = r0 + 1
            goto L1
        L14:
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer get(long[] r7, byte[] r8, int r9, int r10) {
            r6 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L14
            int r1 = r9 + r0
            long r2 = r6.index(r7)
            long r4 = (long) r0
            long r2 = r2 + r4
            byte r2 = r6.getRaw(r2)
            r8[r1] = r2
            int r0 = r0 + 1
            goto L1
        L14:
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte getByte(long r8) {
            r7 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r7.base
            long r3 = r7.size
            r5 = 1
            long r3 = r3 - r5
            long r7 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r8, r3)
            long r7 = r7 + r1
            byte r7 = r0.getByte(r7)
            return r7
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public char getChar(long r8) {
            r7 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r7.base
            long r3 = r7.size
            r5 = 1
            long r3 = r3 - r5
            long r7 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r8, r3)
            long r7 = r7 + r1
            char r7 = r0.getChar(r7)
            return r7
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public double getDouble(long r8) {
            r7 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r7.base
            long r3 = r7.size
            r5 = 7
            long r3 = r3 - r5
            long r7 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r8, r3)
            long r7 = r7 + r1
            double r7 = r0.getDouble(r7)
            return r7
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public float getFloat(long r8) {
            r7 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r7.base
            long r3 = r7.size
            r5 = 3
            long r3 = r3 - r5
            long r7 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r8, r3)
            long r7 = r7 + r1
            float r7 = r0.getFloat(r7)
            return r7
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public int getInt(long r8) {
            r7 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r7.base
            long r3 = r7.size
            r5 = 3
            long r3 = r3 - r5
            long r7 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r8, r3)
            long r7 = r7 + r1
            int r7 = r0.getInt(r7)
            return r7
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public long getLong(long r8) {
            r7 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r7.base
            long r3 = r7.size
            r5 = 7
            long r3 = r3 - r5
            long r7 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r8, r3)
            long r7 = r7 + r1
            long r7 = r0.getLong(r7)
            return r7
    }

    public byte getRaw(long r6) {
            r5 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r5.base
            long r3 = r5.size
            long r5 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r6, r3)
            long r5 = r5 + r1
            byte r5 = r0.getByte(r5)
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public short getShort(long r8) {
            r7 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r7.base
            long r3 = r7.size
            r5 = 1
            long r3 = r3 - r5
            long r7 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r8, r3)
            long r7 = r7 + r1
            short r7 = r0.getShort(r7)
            return r7
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.Pointer pointer() {
            r0 = this;
            org.bytedeco.javacpp.BytePointer r0 = r0.pointer
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r1, byte r3) {
            r0 = this;
            long r1 = r0.index(r1)
            org.bytedeco.javacpp.indexer.ByteIndexer r0 = r0.putRaw(r1, r3)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r1, long r3, byte r5) {
            r0 = this;
            long r1 = r0.index(r1, r3)
            r0.putRaw(r1, r5)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r1, long r3, long r5, byte r7) {
            r0 = this;
            long r1 = r0.index(r1, r3, r5)
            r0.putRaw(r1, r7)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r6, long r8, byte[] r10, int r11, int r12) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r12) goto L13
            long r1 = r5.index(r6, r8)
            long r3 = (long) r0
            long r1 = r1 + r3
            int r3 = r11 + r0
            r3 = r10[r3]
            r5.putRaw(r1, r3)
            int r0 = r0 + 1
            goto L1
        L13:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r6, byte[] r8, int r9, int r10) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L13
            long r1 = r5.index(r6)
            long r3 = (long) r0
            long r1 = r1 + r3
            int r3 = r9 + r0
            r3 = r8[r3]
            r5.putRaw(r1, r3)
            int r0 = r0 + 1
            goto L1
        L13:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long[] r3, byte r4) {
            r2 = this;
            long r0 = r2.index(r3)
            r2.putRaw(r0, r4)
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long[] r6, byte[] r7, int r8, int r9) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L13
            long r1 = r5.index(r6)
            long r3 = (long) r0
            long r1 = r1 + r3
            int r3 = r8 + r0
            r3 = r7[r3]
            r5.putRaw(r1, r3)
            int r0 = r0 + 1
            goto L1
        L13:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putByte(long r8, byte r10) {
            r7 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r7.base
            long r3 = r7.size
            r5 = 1
            long r3 = r3 - r5
            long r8 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r8, r3)
            long r8 = r8 + r1
            r0.putByte(r8, r10)
            return r7
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putChar(long r8, char r10) {
            r7 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r7.base
            long r3 = r7.size
            r5 = 1
            long r3 = r3 - r5
            long r8 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r8, r3)
            long r8 = r8 + r1
            r0.putChar(r8, r10)
            return r7
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putDouble(long r8, double r10) {
            r7 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r7.base
            long r3 = r7.size
            r5 = 7
            long r3 = r3 - r5
            long r8 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r8, r3)
            long r8 = r8 + r1
            r0.putDouble(r8, r10)
            return r7
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putFloat(long r8, float r10) {
            r7 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r7.base
            long r3 = r7.size
            r5 = 3
            long r3 = r3 - r5
            long r8 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r8, r3)
            long r8 = r8 + r1
            r0.putFloat(r8, r10)
            return r7
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putInt(long r8, int r10) {
            r7 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r7.base
            long r3 = r7.size
            r5 = 3
            long r3 = r3 - r5
            long r8 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r8, r3)
            long r8 = r8 + r1
            r0.putInt(r8, r10)
            return r7
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putLong(long r8, long r10) {
            r7 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r7.base
            long r3 = r7.size
            r5 = 7
            long r3 = r3 - r5
            long r8 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r8, r3)
            long r8 = r8 + r1
            r0.putLong(r8, r10)
            return r7
    }

    public org.bytedeco.javacpp.indexer.ByteIndexer putRaw(long r6, byte r8) {
            r5 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r5.base
            long r3 = r5.size
            long r6 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r6, r3)
            long r6 = r6 + r1
            r0.putByte(r6, r8)
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putShort(long r8, short r10) {
            r7 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteRawIndexer.RAW
            long r1 = r7.base
            long r3 = r7.size
            r5 = 1
            long r3 = r3 - r5
            long r8 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r8, r3)
            long r8 = r8 + r1
            r0.putShort(r8, r10)
            return r7
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.ByteIndexer reindex(org.bytedeco.javacpp.indexer.Index r2) {
            r1 = this;
            org.bytedeco.javacpp.indexer.ByteRawIndexer r0 = new org.bytedeco.javacpp.indexer.ByteRawIndexer
            org.bytedeco.javacpp.BytePointer r1 = r1.pointer
            r0.<init>(r1, r2)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer reindex(org.bytedeco.javacpp.indexer.Index r1) {
            r0 = this;
            org.bytedeco.javacpp.indexer.ByteIndexer r0 = r0.reindex(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
            r1 = this;
            r0 = 0
            r1.pointer = r0
            return
    }
}
