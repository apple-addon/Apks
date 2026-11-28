package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class UIntBufferIndexer extends org.bytedeco.javacpp.indexer.UIntIndexer {
    protected java.nio.IntBuffer buffer;

    public UIntBufferIndexer(java.nio.IntBuffer r3) {
            r2 = this;
            int r0 = r3.limit()
            long r0 = (long) r0
            org.bytedeco.javacpp.indexer.Index r0 = org.bytedeco.javacpp.indexer.Index.create(r0)
            r2.<init>(r3, r0)
            return
    }

    public UIntBufferIndexer(java.nio.IntBuffer r1, org.bytedeco.javacpp.indexer.Index r2) {
            r0 = this;
            r0.<init>(r2)
            r0.buffer = r1
            return
    }

    public UIntBufferIndexer(java.nio.IntBuffer r1, long... r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2)
            r0.<init>(r1, r2)
            return
    }

    public UIntBufferIndexer(java.nio.IntBuffer r1, long[] r2, long[] r3) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2, r3)
            r0.<init>(r1, r2)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public java.nio.Buffer buffer() {
            r0 = this;
            java.nio.IntBuffer r0 = r0.buffer
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public long get(long r3) {
            r2 = this;
            java.nio.IntBuffer r0 = r2.buffer
            long r2 = r2.index(r3)
            int r2 = (int) r2
            int r2 = r0.get(r2)
            long r2 = (long) r2
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public long get(long r2, long r4) {
            r1 = this;
            java.nio.IntBuffer r0 = r1.buffer
            long r1 = r1.index(r2, r4)
            int r1 = (int) r1
            int r1 = r0.get(r1)
            long r1 = (long) r1
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public long get(long r2, long r4, long r6) {
            r1 = this;
            java.nio.IntBuffer r0 = r1.buffer
            long r1 = r1.index(r2, r4, r6)
            int r1 = (int) r1
            int r1 = r0.get(r1)
            long r1 = (long) r1
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public long get(long... r3) {
            r2 = this;
            java.nio.IntBuffer r0 = r2.buffer
            long r2 = r2.index(r3)
            int r2 = (int) r2
            int r2 = r0.get(r2)
            long r2 = (long) r2
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer get(long r7, long r9, long[] r11, int r12, int r13) {
            r6 = this;
            r0 = 0
        L1:
            if (r0 >= r13) goto L1d
            int r1 = r12 + r0
            java.nio.IntBuffer r2 = r6.buffer
            long r3 = r6.index(r7, r9)
            int r3 = (int) r3
            int r3 = r3 + r0
            int r2 = r2.get(r3)
            long r2 = (long) r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            r11[r1] = r2
            int r0 = r0 + 1
            goto L1
        L1d:
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer get(long r7, long[] r9, int r10, int r11) {
            r6 = this;
            r0 = 0
        L1:
            if (r0 >= r11) goto L1d
            int r1 = r10 + r0
            java.nio.IntBuffer r2 = r6.buffer
            long r3 = r6.index(r7)
            int r3 = (int) r3
            int r3 = r3 + r0
            int r2 = r2.get(r3)
            long r2 = (long) r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            r9[r1] = r2
            int r0 = r0 + 1
            goto L1
        L1d:
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer get(long[] r7, long[] r8, int r9, int r10) {
            r6 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L1d
            int r1 = r9 + r0
            java.nio.IntBuffer r2 = r6.buffer
            long r3 = r6.index(r7)
            int r3 = (int) r3
            int r3 = r3 + r0
            int r2 = r2.get(r3)
            long r2 = (long) r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            r8[r1] = r2
            int r0 = r0 + 1
            goto L1
        L1d:
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer put(long r2, long r4) {
            r1 = this;
            java.nio.IntBuffer r0 = r1.buffer
            long r2 = r1.index(r2)
            int r2 = (int) r2
            int r3 = (int) r4
            r0.put(r2, r3)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer put(long r2, long r4, long r6) {
            r1 = this;
            java.nio.IntBuffer r0 = r1.buffer
            long r2 = r1.index(r2, r4)
            int r2 = (int) r2
            int r3 = (int) r6
            r0.put(r2, r3)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer put(long r2, long r4, long r6, long r8) {
            r1 = this;
            java.nio.IntBuffer r0 = r1.buffer
            long r2 = r1.index(r2, r4, r6)
            int r2 = (int) r2
            int r3 = (int) r8
            r0.put(r2, r3)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer put(long r6, long r8, long[] r10, int r11, int r12) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r12) goto L16
            java.nio.IntBuffer r1 = r5.buffer
            long r2 = r5.index(r6, r8)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r11 + r0
            r3 = r10[r3]
            int r3 = (int) r3
            r1.put(r2, r3)
            int r0 = r0 + 1
            goto L1
        L16:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer put(long r6, long[] r8, int r9, int r10) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L16
            java.nio.IntBuffer r1 = r5.buffer
            long r2 = r5.index(r6)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r9 + r0
            r3 = r8[r3]
            int r3 = (int) r3
            r1.put(r2, r3)
            int r0 = r0 + 1
            goto L1
        L16:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer put(long[] r4, long r5) {
            r3 = this;
            java.nio.IntBuffer r0 = r3.buffer
            long r1 = r3.index(r4)
            int r4 = (int) r1
            int r5 = (int) r5
            r0.put(r4, r5)
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer put(long[] r6, long[] r7, int r8, int r9) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L16
            java.nio.IntBuffer r1 = r5.buffer
            long r2 = r5.index(r6)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r8 + r0
            r3 = r7[r3]
            int r3 = (int) r3
            r1.put(r2, r3)
            int r0 = r0 + 1
            goto L1
        L16:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer reindex(org.bytedeco.javacpp.indexer.Index r1) {
            r0 = this;
            org.bytedeco.javacpp.indexer.UIntIndexer r0 = r0.reindex(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.UIntIndexer reindex(org.bytedeco.javacpp.indexer.Index r2) {
            r1 = this;
            org.bytedeco.javacpp.indexer.UIntBufferIndexer r0 = new org.bytedeco.javacpp.indexer.UIntBufferIndexer
            java.nio.IntBuffer r1 = r1.buffer
            r0.<init>(r1, r2)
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
