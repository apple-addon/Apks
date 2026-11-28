package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class UIntRawIndexer extends org.bytedeco.javacpp.indexer.UIntIndexer {
    protected static final org.bytedeco.javacpp.indexer.Raw RAW = null;
    final long base;
    protected org.bytedeco.javacpp.IntPointer pointer;
    final long size;

    static {
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.Raw.getInstance()
            org.bytedeco.javacpp.indexer.UIntRawIndexer.RAW = r0
            return
    }

    public UIntRawIndexer(org.bytedeco.javacpp.IntPointer r5) {
            r4 = this;
            long r0 = r5.limit()
            long r2 = r5.position()
            long r0 = r0 - r2
            org.bytedeco.javacpp.indexer.Index r0 = org.bytedeco.javacpp.indexer.Index.create(r0)
            r4.<init>(r5, r0)
            return
    }

    public UIntRawIndexer(org.bytedeco.javacpp.IntPointer r7, org.bytedeco.javacpp.indexer.Index r8) {
            r6 = this;
            r6.<init>(r8)
            r6.pointer = r7
            long r0 = r7.address()
            long r2 = r7.position()
            r4 = 4
            long r2 = r2 * r4
            long r2 = r2 + r0
            r6.base = r2
            long r0 = r7.limit()
            long r7 = r7.position()
            long r0 = r0 - r7
            r6.size = r0
            return
    }

    public UIntRawIndexer(org.bytedeco.javacpp.IntPointer r1, long... r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2)
            r0.<init>(r1, r2)
            return
    }

    public UIntRawIndexer(org.bytedeco.javacpp.IntPointer r1, long[] r2, long[] r3) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2, r3)
            r0.<init>(r1, r2)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public long get(long r1) {
            r0 = this;
            long r1 = r0.index(r1)
            long r0 = r0.getRaw(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public long get(long r1, long r3) {
            r0 = this;
            long r1 = r0.index(r1, r3)
            long r0 = r0.getRaw(r1)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public long get(long r1, long r3, long r5) {
            r0 = this;
            long r1 = r0.index(r1, r3, r5)
            long r0 = r0.getRaw(r1)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public long get(long... r3) {
            r2 = this;
            long r0 = r2.index(r3)
            long r2 = r2.getRaw(r0)
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer get(long r7, long r9, long[] r11, int r12, int r13) {
            r6 = this;
            r0 = 0
        L1:
            if (r0 >= r13) goto L1a
            int r1 = r12 + r0
            long r2 = r6.index(r7, r9)
            long r4 = (long) r0
            long r2 = r2 + r4
            long r2 = r6.getRaw(r2)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            r11[r1] = r2
            int r0 = r0 + 1
            goto L1
        L1a:
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer get(long r7, long[] r9, int r10, int r11) {
            r6 = this;
            r0 = 0
        L1:
            if (r0 >= r11) goto L1a
            int r1 = r10 + r0
            long r2 = r6.index(r7)
            long r4 = (long) r0
            long r2 = r2 + r4
            long r2 = r6.getRaw(r2)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            r9[r1] = r2
            int r0 = r0 + 1
            goto L1
        L1a:
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer get(long[] r7, long[] r8, int r9, int r10) {
            r6 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L1a
            int r1 = r9 + r0
            long r2 = r6.index(r7)
            long r4 = (long) r0
            long r2 = r2 + r4
            long r2 = r6.getRaw(r2)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            r8[r1] = r2
            int r0 = r0 + 1
            goto L1
        L1a:
            return r6
    }

    public long getRaw(long r10) {
            r9 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.UIntRawIndexer.RAW
            long r7 = r9.base
            long r3 = r9.size
            r5 = 4
            r1 = r10
            long r9 = J3.G.a(r1, r3, r5, r7)
            int r9 = r0.getInt(r9)
            long r9 = (long) r9
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r9 & r0
            return r9
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.Pointer pointer() {
            r0 = this;
            org.bytedeco.javacpp.IntPointer r0 = r0.pointer
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer put(long r1, long r3) {
            r0 = this;
            long r1 = r0.index(r1)
            org.bytedeco.javacpp.indexer.UIntIndexer r0 = r0.putRaw(r1, r3)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer put(long r1, long r3, long r5) {
            r0 = this;
            long r1 = r0.index(r1, r3)
            r0.putRaw(r1, r5)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer put(long r1, long r3, long r5, long r7) {
            r0 = this;
            long r1 = r0.index(r1, r3, r5)
            r0.putRaw(r1, r7)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer put(long r6, long r8, long[] r10, int r11, int r12) {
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

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer put(long r6, long[] r8, int r9, int r10) {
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

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer put(long[] r3, long r4) {
            r2 = this;
            long r0 = r2.index(r3)
            r2.putRaw(r0, r4)
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public org.bytedeco.javacpp.indexer.UIntIndexer put(long[] r6, long[] r7, int r8, int r9) {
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

    public org.bytedeco.javacpp.indexer.UIntIndexer putRaw(long r10, long r12) {
            r9 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.UIntRawIndexer.RAW
            long r7 = r9.base
            long r3 = r9.size
            r5 = 4
            r1 = r10
            long r10 = J3.G.a(r1, r3, r5, r7)
            int r12 = (int) r12
            r0.putInt(r10, r12)
            return r9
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
            org.bytedeco.javacpp.indexer.UIntRawIndexer r0 = new org.bytedeco.javacpp.indexer.UIntRawIndexer
            org.bytedeco.javacpp.IntPointer r1 = r1.pointer
            r0.<init>(r1, r2)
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
