package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class LongBufferIndexer extends org.bytedeco.javacpp.indexer.LongIndexer {
    protected java.nio.LongBuffer buffer;

    public LongBufferIndexer(java.nio.LongBuffer r3) {
            r2 = this;
            int r0 = r3.limit()
            long r0 = (long) r0
            org.bytedeco.javacpp.indexer.Index r0 = org.bytedeco.javacpp.indexer.Index.create(r0)
            r2.<init>(r3, r0)
            return
    }

    public LongBufferIndexer(java.nio.LongBuffer r1, org.bytedeco.javacpp.indexer.Index r2) {
            r0 = this;
            r0.<init>(r2)
            r0.buffer = r1
            return
    }

    public LongBufferIndexer(java.nio.LongBuffer r1, long... r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2)
            r0.<init>(r1, r2)
            return
    }

    public LongBufferIndexer(java.nio.LongBuffer r1, long[] r2, long[] r3) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2, r3)
            r0.<init>(r1, r2)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public java.nio.Buffer buffer() {
            r0 = this;
            java.nio.LongBuffer r0 = r0.buffer
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public long get(long r2) {
            r1 = this;
            java.nio.LongBuffer r0 = r1.buffer
            long r1 = r1.index(r2)
            int r1 = (int) r1
            long r1 = r0.get(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public long get(long r2, long r4) {
            r1 = this;
            java.nio.LongBuffer r0 = r1.buffer
            long r1 = r1.index(r2, r4)
            int r1 = (int) r1
            long r1 = r0.get(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public long get(long r2, long r4, long r6) {
            r1 = this;
            java.nio.LongBuffer r0 = r1.buffer
            long r1 = r1.index(r2, r4, r6)
            int r1 = (int) r1
            long r1 = r0.get(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public long get(long... r2) {
            r1 = this;
            java.nio.LongBuffer r0 = r1.buffer
            long r1 = r1.index(r2)
            int r1 = (int) r1
            long r1 = r0.get(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public org.bytedeco.javacpp.indexer.LongIndexer get(long r6, long r8, long[] r10, int r11, int r12) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r12) goto L16
            int r1 = r11 + r0
            java.nio.LongBuffer r2 = r5.buffer
            long r3 = r5.index(r6, r8)
            int r3 = (int) r3
            int r3 = r3 + r0
            long r2 = r2.get(r3)
            r10[r1] = r2
            int r0 = r0 + 1
            goto L1
        L16:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public org.bytedeco.javacpp.indexer.LongIndexer get(long r6, long[] r8, int r9, int r10) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L16
            int r1 = r9 + r0
            java.nio.LongBuffer r2 = r5.buffer
            long r3 = r5.index(r6)
            int r3 = (int) r3
            int r3 = r3 + r0
            long r2 = r2.get(r3)
            r8[r1] = r2
            int r0 = r0 + 1
            goto L1
        L16:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public org.bytedeco.javacpp.indexer.LongIndexer get(long[] r6, long[] r7, int r8, int r9) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L16
            int r1 = r8 + r0
            java.nio.LongBuffer r2 = r5.buffer
            long r3 = r5.index(r6)
            int r3 = (int) r3
            int r3 = r3 + r0
            long r2 = r2.get(r3)
            r7[r1] = r2
            int r0 = r0 + 1
            goto L1
        L16:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public org.bytedeco.javacpp.indexer.LongIndexer put(long r2, long r4) {
            r1 = this;
            java.nio.LongBuffer r0 = r1.buffer
            long r2 = r1.index(r2)
            int r2 = (int) r2
            r0.put(r2, r4)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public org.bytedeco.javacpp.indexer.LongIndexer put(long r2, long r4, long r6) {
            r1 = this;
            java.nio.LongBuffer r0 = r1.buffer
            long r2 = r1.index(r2, r4)
            int r2 = (int) r2
            r0.put(r2, r6)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public org.bytedeco.javacpp.indexer.LongIndexer put(long r2, long r4, long r6, long r8) {
            r1 = this;
            java.nio.LongBuffer r0 = r1.buffer
            long r2 = r1.index(r2, r4, r6)
            int r2 = (int) r2
            r0.put(r2, r8)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public org.bytedeco.javacpp.indexer.LongIndexer put(long r6, long r8, long[] r10, int r11, int r12) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r12) goto L15
            java.nio.LongBuffer r1 = r5.buffer
            long r2 = r5.index(r6, r8)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r11 + r0
            r3 = r10[r3]
            r1.put(r2, r3)
            int r0 = r0 + 1
            goto L1
        L15:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public org.bytedeco.javacpp.indexer.LongIndexer put(long r6, long[] r8, int r9, int r10) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L15
            java.nio.LongBuffer r1 = r5.buffer
            long r2 = r5.index(r6)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r9 + r0
            r3 = r8[r3]
            r1.put(r2, r3)
            int r0 = r0 + 1
            goto L1
        L15:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public org.bytedeco.javacpp.indexer.LongIndexer put(long[] r4, long r5) {
            r3 = this;
            java.nio.LongBuffer r0 = r3.buffer
            long r1 = r3.index(r4)
            int r4 = (int) r1
            r0.put(r4, r5)
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.LongIndexer
    public org.bytedeco.javacpp.indexer.LongIndexer put(long[] r6, long[] r7, int r8, int r9) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L15
            java.nio.LongBuffer r1 = r5.buffer
            long r2 = r5.index(r6)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r8 + r0
            r3 = r7[r3]
            r1.put(r2, r3)
            int r0 = r0 + 1
            goto L1
        L15:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer reindex(org.bytedeco.javacpp.indexer.Index r1) {
            r0 = this;
            org.bytedeco.javacpp.indexer.LongIndexer r0 = r0.reindex(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.LongIndexer reindex(org.bytedeco.javacpp.indexer.Index r2) {
            r1 = this;
            org.bytedeco.javacpp.indexer.LongBufferIndexer r0 = new org.bytedeco.javacpp.indexer.LongBufferIndexer
            java.nio.LongBuffer r1 = r1.buffer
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
