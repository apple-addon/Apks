package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ByteArrayIndexer extends org.bytedeco.javacpp.indexer.ByteIndexer {
    protected static final org.bytedeco.javacpp.indexer.Raw RAW = null;
    protected byte[] array;
    protected java.nio.ByteBuffer buffer;

    static {
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.Raw.getInstance()
            org.bytedeco.javacpp.indexer.ByteArrayIndexer.RAW = r0
            return
    }

    public ByteArrayIndexer(byte[] r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            org.bytedeco.javacpp.indexer.Index r0 = org.bytedeco.javacpp.indexer.Index.create(r0)
            r2.<init>(r3, r0)
            return
    }

    public ByteArrayIndexer(byte[] r1, org.bytedeco.javacpp.indexer.Index r2) {
            r0 = this;
            r0.<init>(r2)
            r0.array = r1
            return
    }

    public ByteArrayIndexer(byte[] r1, long... r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2)
            r0.<init>(r1, r2)
            return
    }

    public ByteArrayIndexer(byte[] r1, long[] r2, long[] r3) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2, r3)
            r0.<init>(r1, r2)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ java.lang.Object array() {
            r0 = this;
            byte[] r0 = r0.array()
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public byte[] array() {
            r0 = this;
            byte[] r0 = r0.array
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long r2) {
            r1 = this;
            byte[] r0 = r1.array
            long r1 = r1.index(r2)
            int r1 = (int) r1
            r1 = r0[r1]
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long r2, long r4) {
            r1 = this;
            byte[] r0 = r1.array
            long r1 = r1.index(r2, r4)
            int r1 = (int) r1
            r1 = r0[r1]
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long r2, long r4, long r6) {
            r1 = this;
            byte[] r0 = r1.array
            long r1 = r1.index(r2, r4, r6)
            int r1 = (int) r1
            r1 = r0[r1]
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long... r2) {
            r1 = this;
            byte[] r0 = r1.array
            long r1 = r1.index(r2)
            int r1 = (int) r1
            r1 = r0[r1]
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer get(long r6, long r8, byte[] r10, int r11, int r12) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r12) goto L14
            int r1 = r11 + r0
            byte[] r2 = r5.array
            long r3 = r5.index(r6, r8)
            int r3 = (int) r3
            int r3 = r3 + r0
            r2 = r2[r3]
            r10[r1] = r2
            int r0 = r0 + 1
            goto L1
        L14:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer get(long r6, byte[] r8, int r9, int r10) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L14
            int r1 = r9 + r0
            byte[] r2 = r5.array
            long r3 = r5.index(r6)
            int r3 = (int) r3
            int r3 = r3 + r0
            r2 = r2[r3]
            r8[r1] = r2
            int r0 = r0 + 1
            goto L1
        L14:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer get(long[] r6, byte[] r7, int r8, int r9) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L14
            int r1 = r8 + r0
            byte[] r2 = r5.array
            long r3 = r5.index(r6)
            int r3 = (int) r3
            int r3 = r3 + r0
            r2 = r2[r3]
            r7[r1] = r2
            int r0 = r0 + 1
            goto L1
        L14:
            return r5
    }

    public java.nio.ByteBuffer getBuffer() {
            r2 = this;
            java.nio.ByteBuffer r0 = r2.buffer
            if (r0 != 0) goto L14
            byte[] r0 = r2.array
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r0 = r0.order(r1)
            r2.buffer = r0
        L14:
            java.nio.ByteBuffer r2 = r2.buffer
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte getByte(long r1) {
            r0 = this;
            byte[] r0 = r0.array
            int r1 = (int) r1
            r0 = r0[r1]
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public char getChar(long r4) {
            r3 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteArrayIndexer.RAW
            if (r0 == 0) goto L13
            byte[] r3 = r3.array
            int r1 = r3.length
            int r1 = r1 + (-1)
            long r1 = (long) r1
            long r4 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r4, r1)
            char r3 = r0.getChar(r3, r4)
            return r3
        L13:
            java.nio.ByteBuffer r3 = r3.getBuffer()
            int r4 = (int) r4
            char r3 = r3.getChar(r4)
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public double getDouble(long r4) {
            r3 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteArrayIndexer.RAW
            if (r0 == 0) goto L13
            byte[] r3 = r3.array
            int r1 = r3.length
            int r1 = r1 + (-7)
            long r1 = (long) r1
            long r4 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r4, r1)
            double r3 = r0.getDouble(r3, r4)
            return r3
        L13:
            java.nio.ByteBuffer r3 = r3.getBuffer()
            int r4 = (int) r4
            double r3 = r3.getDouble(r4)
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public float getFloat(long r4) {
            r3 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteArrayIndexer.RAW
            if (r0 == 0) goto L13
            byte[] r3 = r3.array
            int r1 = r3.length
            int r1 = r1 + (-3)
            long r1 = (long) r1
            long r4 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r4, r1)
            float r3 = r0.getFloat(r3, r4)
            return r3
        L13:
            java.nio.ByteBuffer r3 = r3.getBuffer()
            int r4 = (int) r4
            float r3 = r3.getFloat(r4)
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public int getInt(long r4) {
            r3 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteArrayIndexer.RAW
            if (r0 == 0) goto L13
            byte[] r3 = r3.array
            int r1 = r3.length
            int r1 = r1 + (-3)
            long r1 = (long) r1
            long r4 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r4, r1)
            int r3 = r0.getInt(r3, r4)
            return r3
        L13:
            java.nio.ByteBuffer r3 = r3.getBuffer()
            int r4 = (int) r4
            int r3 = r3.getInt(r4)
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public long getLong(long r4) {
            r3 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteArrayIndexer.RAW
            if (r0 == 0) goto L13
            byte[] r3 = r3.array
            int r1 = r3.length
            int r1 = r1 + (-7)
            long r1 = (long) r1
            long r4 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r4, r1)
            long r3 = r0.getLong(r3, r4)
            return r3
        L13:
            java.nio.ByteBuffer r3 = r3.getBuffer()
            int r4 = (int) r4
            long r3 = r3.getLong(r4)
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public short getShort(long r4) {
            r3 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteArrayIndexer.RAW
            if (r0 == 0) goto L13
            byte[] r3 = r3.array
            int r1 = r3.length
            int r1 = r1 + (-1)
            long r1 = (long) r1
            long r4 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r4, r1)
            short r3 = r0.getShort(r3, r4)
            return r3
        L13:
            java.nio.ByteBuffer r3 = r3.getBuffer()
            int r4 = (int) r4
            short r3 = r3.getShort(r4)
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r2, byte r4) {
            r1 = this;
            byte[] r0 = r1.array
            long r2 = r1.index(r2)
            int r2 = (int) r2
            r0[r2] = r4
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r2, long r4, byte r6) {
            r1 = this;
            byte[] r0 = r1.array
            long r2 = r1.index(r2, r4)
            int r2 = (int) r2
            r0[r2] = r6
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r2, long r4, long r6, byte r8) {
            r1 = this;
            byte[] r0 = r1.array
            long r2 = r1.index(r2, r4, r6)
            int r2 = (int) r2
            r0[r2] = r8
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r5, long r7, byte[] r9, int r10, int r11) {
            r4 = this;
            r0 = 0
        L1:
            if (r0 >= r11) goto L14
            byte[] r1 = r4.array
            long r2 = r4.index(r5, r7)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r10 + r0
            r3 = r9[r3]
            r1[r2] = r3
            int r0 = r0 + 1
            goto L1
        L14:
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r5, byte[] r7, int r8, int r9) {
            r4 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L14
            byte[] r1 = r4.array
            long r2 = r4.index(r5)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r8 + r0
            r3 = r7[r3]
            r1[r2] = r3
            int r0 = r0 + 1
            goto L1
        L14:
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long[] r4, byte r5) {
            r3 = this;
            byte[] r0 = r3.array
            long r1 = r3.index(r4)
            int r4 = (int) r1
            r0[r4] = r5
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long[] r5, byte[] r6, int r7, int r8) {
            r4 = this;
            r0 = 0
        L1:
            if (r0 >= r8) goto L14
            byte[] r1 = r4.array
            long r2 = r4.index(r5)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r7 + r0
            r3 = r6[r3]
            r1[r2] = r3
            int r0 = r0 + 1
            goto L1
        L14:
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putByte(long r2, byte r4) {
            r1 = this;
            byte[] r0 = r1.array
            int r2 = (int) r2
            r0[r2] = r4
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putChar(long r5, char r7) {
            r4 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteArrayIndexer.RAW
            if (r0 == 0) goto L12
            byte[] r1 = r4.array
            int r2 = r1.length
            int r2 = r2 + (-1)
            long r2 = (long) r2
            long r5 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r5, r2)
            r0.putChar(r1, r5, r7)
            return r4
        L12:
            java.nio.ByteBuffer r0 = r4.getBuffer()
            int r5 = (int) r5
            r0.putChar(r5, r7)
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putDouble(long r7, double r9) {
            r6 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteArrayIndexer.RAW
            if (r0 == 0) goto L13
            byte[] r1 = r6.array
            int r2 = r1.length
            int r2 = r2 + (-7)
            long r2 = (long) r2
            long r2 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r7, r2)
            r4 = r9
            r0.putDouble(r1, r2, r4)
            return r6
        L13:
            r4 = r9
            java.nio.ByteBuffer r9 = r6.getBuffer()
            int r7 = (int) r7
            r9.putDouble(r7, r4)
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer, org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer putDouble(long[] r1, double r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.ByteIndexer r0 = super.putDouble(r1, r2)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putFloat(long r5, float r7) {
            r4 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteArrayIndexer.RAW
            if (r0 == 0) goto L12
            byte[] r1 = r4.array
            int r2 = r1.length
            int r2 = r2 + (-3)
            long r2 = (long) r2
            long r5 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r5, r2)
            r0.putFloat(r1, r5, r7)
            return r4
        L12:
            java.nio.ByteBuffer r0 = r4.getBuffer()
            int r5 = (int) r5
            r0.putFloat(r5, r7)
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putInt(long r5, int r7) {
            r4 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteArrayIndexer.RAW
            if (r0 == 0) goto L12
            byte[] r1 = r4.array
            int r2 = r1.length
            int r2 = r2 + (-3)
            long r2 = (long) r2
            long r5 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r5, r2)
            r0.putInt(r1, r5, r7)
            return r4
        L12:
            java.nio.ByteBuffer r0 = r4.getBuffer()
            int r5 = (int) r5
            r0.putInt(r5, r7)
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putLong(long r7, long r9) {
            r6 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteArrayIndexer.RAW
            if (r0 == 0) goto L13
            byte[] r1 = r6.array
            int r2 = r1.length
            int r2 = r2 + (-7)
            long r2 = (long) r2
            long r2 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r7, r2)
            r4 = r9
            r0.putLong(r1, r2, r4)
            return r6
        L13:
            r4 = r9
            java.nio.ByteBuffer r9 = r6.getBuffer()
            int r7 = (int) r7
            r9.putLong(r7, r4)
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putShort(long r5, short r7) {
            r4 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.ByteArrayIndexer.RAW
            if (r0 == 0) goto L12
            byte[] r1 = r4.array
            int r2 = r1.length
            int r2 = r2 + (-1)
            long r2 = (long) r2
            long r5 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r5, r2)
            r0.putShort(r1, r5, r7)
            return r4
        L12:
            java.nio.ByteBuffer r0 = r4.getBuffer()
            int r5 = (int) r5
            r0.putShort(r5, r7)
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.ByteIndexer reindex(org.bytedeco.javacpp.indexer.Index r2) {
            r1 = this;
            org.bytedeco.javacpp.indexer.ByteArrayIndexer r0 = new org.bytedeco.javacpp.indexer.ByteArrayIndexer
            byte[] r1 = r1.array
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
            r1.array = r0
            return
    }
}
