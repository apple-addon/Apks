package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ByteBufferIndexer extends org.bytedeco.javacpp.indexer.ByteIndexer {
    protected java.nio.ByteBuffer buffer;

    public ByteBufferIndexer(java.nio.ByteBuffer r3) {
            r2 = this;
            int r0 = r3.limit()
            long r0 = (long) r0
            org.bytedeco.javacpp.indexer.Index r0 = org.bytedeco.javacpp.indexer.Index.create(r0)
            r2.<init>(r3, r0)
            return
    }

    public ByteBufferIndexer(java.nio.ByteBuffer r1, org.bytedeco.javacpp.indexer.Index r2) {
            r0 = this;
            r0.<init>(r2)
            r0.buffer = r1
            return
    }

    public ByteBufferIndexer(java.nio.ByteBuffer r1, long... r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2)
            r0.<init>(r1, r2)
            return
    }

    public ByteBufferIndexer(java.nio.ByteBuffer r1, long[] r2, long[] r3) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2, r3)
            r0.<init>(r1, r2)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public java.nio.Buffer buffer() {
            r0 = this;
            java.nio.ByteBuffer r0 = r0.buffer
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long r2) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            long r1 = r1.index(r2)
            int r1 = (int) r1
            byte r1 = r0.get(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long r2, long r4) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            long r1 = r1.index(r2, r4)
            int r1 = (int) r1
            byte r1 = r0.get(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long r2, long r4, long r6) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            long r1 = r1.index(r2, r4, r6)
            int r1 = (int) r1
            byte r1 = r0.get(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte get(long... r2) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            long r1 = r1.index(r2)
            int r1 = (int) r1
            byte r1 = r0.get(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer get(long r6, long r8, byte[] r10, int r11, int r12) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r12) goto L16
            int r1 = r11 + r0
            java.nio.ByteBuffer r2 = r5.buffer
            long r3 = r5.index(r6, r8)
            int r3 = (int) r3
            int r3 = r3 + r0
            byte r2 = r2.get(r3)
            r10[r1] = r2
            int r0 = r0 + 1
            goto L1
        L16:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer get(long r6, byte[] r8, int r9, int r10) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L16
            int r1 = r9 + r0
            java.nio.ByteBuffer r2 = r5.buffer
            long r3 = r5.index(r6)
            int r3 = (int) r3
            int r3 = r3 + r0
            byte r2 = r2.get(r3)
            r8[r1] = r2
            int r0 = r0 + 1
            goto L1
        L16:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer get(long[] r6, byte[] r7, int r8, int r9) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L16
            int r1 = r8 + r0
            java.nio.ByteBuffer r2 = r5.buffer
            long r3 = r5.index(r6)
            int r3 = (int) r3
            int r3 = r3 + r0
            byte r2 = r2.get(r3)
            r7[r1] = r2
            int r0 = r0 + 1
            goto L1
        L16:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public byte getByte(long r1) {
            r0 = this;
            java.nio.ByteBuffer r0 = r0.buffer
            int r1 = (int) r1
            byte r0 = r0.get(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public char getChar(long r1) {
            r0 = this;
            java.nio.ByteBuffer r0 = r0.buffer
            int r1 = (int) r1
            char r0 = r0.getChar(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public double getDouble(long r1) {
            r0 = this;
            java.nio.ByteBuffer r0 = r0.buffer
            int r1 = (int) r1
            double r0 = r0.getDouble(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public float getFloat(long r1) {
            r0 = this;
            java.nio.ByteBuffer r0 = r0.buffer
            int r1 = (int) r1
            float r0 = r0.getFloat(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public int getInt(long r1) {
            r0 = this;
            java.nio.ByteBuffer r0 = r0.buffer
            int r1 = (int) r1
            int r0 = r0.getInt(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public long getLong(long r1) {
            r0 = this;
            java.nio.ByteBuffer r0 = r0.buffer
            int r1 = (int) r1
            long r0 = r0.getLong(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public short getShort(long r1) {
            r0 = this;
            java.nio.ByteBuffer r0 = r0.buffer
            int r1 = (int) r1
            short r0 = r0.getShort(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r2, byte r4) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            long r2 = r1.index(r2)
            int r2 = (int) r2
            r0.put(r2, r4)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r2, long r4, byte r6) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            long r2 = r1.index(r2, r4)
            int r2 = (int) r2
            r0.put(r2, r6)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r2, long r4, long r6, byte r8) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            long r2 = r1.index(r2, r4, r6)
            int r2 = (int) r2
            r0.put(r2, r8)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r5, long r7, byte[] r9, int r10, int r11) {
            r4 = this;
            r0 = 0
        L1:
            if (r0 >= r11) goto L15
            java.nio.ByteBuffer r1 = r4.buffer
            long r2 = r4.index(r5, r7)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r10 + r0
            r3 = r9[r3]
            r1.put(r2, r3)
            int r0 = r0 + 1
            goto L1
        L15:
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r5, byte[] r7, int r8, int r9) {
            r4 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L15
            java.nio.ByteBuffer r1 = r4.buffer
            long r2 = r4.index(r5)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r8 + r0
            r3 = r7[r3]
            r1.put(r2, r3)
            int r0 = r0 + 1
            goto L1
        L15:
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long[] r4, byte r5) {
            r3 = this;
            java.nio.ByteBuffer r0 = r3.buffer
            long r1 = r3.index(r4)
            int r4 = (int) r1
            r0.put(r4, r5)
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer put(long[] r5, byte[] r6, int r7, int r8) {
            r4 = this;
            r0 = 0
        L1:
            if (r0 >= r8) goto L15
            java.nio.ByteBuffer r1 = r4.buffer
            long r2 = r4.index(r5)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r7 + r0
            r3 = r6[r3]
            r1.put(r2, r3)
            int r0 = r0 + 1
            goto L1
        L15:
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putByte(long r2, byte r4) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            int r2 = (int) r2
            r0.put(r2, r4)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putChar(long r2, char r4) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            int r2 = (int) r2
            r0.putChar(r2, r4)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putDouble(long r2, double r4) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            int r2 = (int) r2
            r0.putDouble(r2, r4)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putFloat(long r2, float r4) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            int r2 = (int) r2
            r0.putFloat(r2, r4)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putInt(long r2, int r4) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            int r2 = (int) r2
            r0.putInt(r2, r4)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putLong(long r2, long r4) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            int r2 = (int) r2
            r0.putLong(r2, r4)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.ByteIndexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putShort(long r2, short r4) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            int r2 = (int) r2
            r0.putShort(r2, r4)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.ByteIndexer reindex(org.bytedeco.javacpp.indexer.Index r2) {
            r1 = this;
            org.bytedeco.javacpp.indexer.ByteBufferIndexer r0 = new org.bytedeco.javacpp.indexer.ByteBufferIndexer
            java.nio.ByteBuffer r1 = r1.buffer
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
            r1.buffer = r0
            return
    }
}
