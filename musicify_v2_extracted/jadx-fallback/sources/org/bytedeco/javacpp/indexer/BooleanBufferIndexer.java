package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BooleanBufferIndexer extends org.bytedeco.javacpp.indexer.BooleanIndexer {
    protected java.nio.ByteBuffer buffer;

    public BooleanBufferIndexer(java.nio.ByteBuffer r3) {
            r2 = this;
            int r0 = r3.limit()
            long r0 = (long) r0
            org.bytedeco.javacpp.indexer.Index r0 = org.bytedeco.javacpp.indexer.Index.create(r0)
            r2.<init>(r3, r0)
            return
    }

    public BooleanBufferIndexer(java.nio.ByteBuffer r1, org.bytedeco.javacpp.indexer.Index r2) {
            r0 = this;
            r0.<init>(r2)
            r0.buffer = r1
            return
    }

    public BooleanBufferIndexer(java.nio.ByteBuffer r1, long... r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2)
            r0.<init>(r1, r2)
            return
    }

    public BooleanBufferIndexer(java.nio.ByteBuffer r1, long[] r2, long[] r3) {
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

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public org.bytedeco.javacpp.indexer.BooleanIndexer get(long r7, long r9, boolean[] r11, int r12, int r13) {
            r6 = this;
            r0 = 0
            r1 = r0
        L2:
            if (r1 >= r13) goto L1c
            int r2 = r12 + r1
            java.nio.ByteBuffer r3 = r6.buffer
            long r4 = r6.index(r7, r9)
            int r4 = (int) r4
            int r4 = r4 + r1
            byte r3 = r3.get(r4)
            if (r3 == 0) goto L16
            r3 = 1
            goto L17
        L16:
            r3 = r0
        L17:
            r11[r2] = r3
            int r1 = r1 + 1
            goto L2
        L1c:
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public org.bytedeco.javacpp.indexer.BooleanIndexer get(long r7, boolean[] r9, int r10, int r11) {
            r6 = this;
            r0 = 0
            r1 = r0
        L2:
            if (r1 >= r11) goto L1c
            int r2 = r10 + r1
            java.nio.ByteBuffer r3 = r6.buffer
            long r4 = r6.index(r7)
            int r4 = (int) r4
            int r4 = r4 + r1
            byte r3 = r3.get(r4)
            if (r3 == 0) goto L16
            r3 = 1
            goto L17
        L16:
            r3 = r0
        L17:
            r9[r2] = r3
            int r1 = r1 + 1
            goto L2
        L1c:
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public org.bytedeco.javacpp.indexer.BooleanIndexer get(long[] r7, boolean[] r8, int r9, int r10) {
            r6 = this;
            r0 = 0
            r1 = r0
        L2:
            if (r1 >= r10) goto L1c
            int r2 = r9 + r1
            java.nio.ByteBuffer r3 = r6.buffer
            long r4 = r6.index(r7)
            int r4 = (int) r4
            int r4 = r4 + r1
            byte r3 = r3.get(r4)
            if (r3 == 0) goto L16
            r3 = 1
            goto L17
        L16:
            r3 = r0
        L17:
            r8[r2] = r3
            int r1 = r1 + 1
            goto L2
        L1c:
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public boolean get(long r2) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            long r1 = r1.index(r2)
            int r1 = (int) r1
            byte r1 = r0.get(r1)
            if (r1 == 0) goto Lf
            r1 = 1
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public boolean get(long r2, long r4) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            long r1 = r1.index(r2, r4)
            int r1 = (int) r1
            byte r1 = r0.get(r1)
            if (r1 == 0) goto Lf
            r1 = 1
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public boolean get(long r2, long r4, long r6) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            long r1 = r1.index(r2, r4, r6)
            int r1 = (int) r1
            byte r1 = r0.get(r1)
            if (r1 == 0) goto Lf
            r1 = 1
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public boolean get(long... r2) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            long r1 = r1.index(r2)
            int r1 = (int) r1
            byte r1 = r0.get(r1)
            if (r1 == 0) goto Lf
            r1 = 1
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public org.bytedeco.javacpp.indexer.BooleanIndexer put(long r2, long r4, long r6, boolean r8) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            long r2 = r1.index(r2, r4, r6)
            int r2 = (int) r2
            r0.put(r2, r8)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public org.bytedeco.javacpp.indexer.BooleanIndexer put(long r2, long r4, boolean r6) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            long r2 = r1.index(r2, r4)
            int r2 = (int) r2
            r0.put(r2, r6)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public org.bytedeco.javacpp.indexer.BooleanIndexer put(long r5, long r7, boolean[] r9, int r10, int r11) {
            r4 = this;
            r0 = 0
        L1:
            if (r0 >= r11) goto L15
            java.nio.ByteBuffer r1 = r4.buffer
            long r2 = r4.index(r5, r7)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r10 + r0
            boolean r3 = r9[r3]
            r1.put(r2, r3)
            int r0 = r0 + 1
            goto L1
        L15:
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public org.bytedeco.javacpp.indexer.BooleanIndexer put(long r2, boolean r4) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.buffer
            long r2 = r1.index(r2)
            int r2 = (int) r2
            r0.put(r2, r4)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public org.bytedeco.javacpp.indexer.BooleanIndexer put(long r5, boolean[] r7, int r8, int r9) {
            r4 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L15
            java.nio.ByteBuffer r1 = r4.buffer
            long r2 = r4.index(r5)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r8 + r0
            boolean r3 = r7[r3]
            r1.put(r2, r3)
            int r0 = r0 + 1
            goto L1
        L15:
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public org.bytedeco.javacpp.indexer.BooleanIndexer put(long[] r4, boolean r5) {
            r3 = this;
            java.nio.ByteBuffer r0 = r3.buffer
            long r1 = r3.index(r4)
            int r4 = (int) r1
            r0.put(r4, r5)
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.BooleanIndexer
    public org.bytedeco.javacpp.indexer.BooleanIndexer put(long[] r5, boolean[] r6, int r7, int r8) {
            r4 = this;
            r0 = 0
        L1:
            if (r0 >= r8) goto L15
            java.nio.ByteBuffer r1 = r4.buffer
            long r2 = r4.index(r5)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r7 + r0
            boolean r3 = r6[r3]
            r1.put(r2, r3)
            int r0 = r0 + 1
            goto L1
        L15:
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.BooleanIndexer reindex(org.bytedeco.javacpp.indexer.Index r2) {
            r1 = this;
            org.bytedeco.javacpp.indexer.BooleanBufferIndexer r0 = new org.bytedeco.javacpp.indexer.BooleanBufferIndexer
            java.nio.ByteBuffer r1 = r1.buffer
            r0.<init>(r1, r2)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer reindex(org.bytedeco.javacpp.indexer.Index r1) {
            r0 = this;
            org.bytedeco.javacpp.indexer.BooleanIndexer r0 = r0.reindex(r1)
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
