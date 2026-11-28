package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class UByteRawIndexer extends org.bytedeco.javacpp.indexer.UByteIndexer {
    protected static final org.bytedeco.javacpp.indexer.Raw RAW = null;
    final long base;
    protected org.bytedeco.javacpp.BytePointer pointer;
    final long size;

    static {
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.Raw.getInstance()
            org.bytedeco.javacpp.indexer.UByteRawIndexer.RAW = r0
            return
    }

    public UByteRawIndexer(org.bytedeco.javacpp.BytePointer r5) {
            r4 = this;
            long r0 = r5.limit()
            long r2 = r5.position()
            long r0 = r0 - r2
            org.bytedeco.javacpp.indexer.Index r0 = org.bytedeco.javacpp.indexer.Index.create(r0)
            r4.<init>(r5, r0)
            return
    }

    public UByteRawIndexer(org.bytedeco.javacpp.BytePointer r5, org.bytedeco.javacpp.indexer.Index r6) {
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

    public UByteRawIndexer(org.bytedeco.javacpp.BytePointer r2, long... r3) {
            r1 = this;
            long[] r0 = org.bytedeco.javacpp.indexer.Indexer.strides(r3)
            r1.<init>(r2, r3, r0)
            return
    }

    public UByteRawIndexer(org.bytedeco.javacpp.BytePointer r1, long[] r2, long[] r3) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2, r3)
            r0.<init>(r1, r2)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.UByteIndexer
    public int get(long r1) {
            r0 = this;
            long r1 = r0.index(r1)
            int r0 = r0.getRaw(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UByteIndexer
    public int get(long r1, long r3) {
            r0 = this;
            long r1 = r0.index(r1, r3)
            int r0 = r0.getRaw(r1)
            r0 = r0 & 255(0xff, float:3.57E-43)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UByteIndexer
    public int get(long r1, long r3, long r5) {
            r0 = this;
            long r1 = r0.index(r1, r3, r5)
            int r0 = r0.getRaw(r1)
            r0 = r0 & 255(0xff, float:3.57E-43)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UByteIndexer
    public int get(long... r3) {
            r2 = this;
            long r0 = r2.index(r3)
            int r2 = r2.getRaw(r0)
            r2 = r2 & 255(0xff, float:3.57E-43)
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.UByteIndexer
    public org.bytedeco.javacpp.indexer.UByteIndexer get(long r7, long r9, int[] r11, int r12, int r13) {
            r6 = this;
            r0 = 0
        L1:
            if (r0 >= r13) goto L16
            int r1 = r12 + r0
            long r2 = r6.index(r7, r9)
            long r4 = (long) r0
            long r2 = r2 + r4
            int r2 = r6.getRaw(r2)
            r2 = r2 & 255(0xff, float:3.57E-43)
            r11[r1] = r2
            int r0 = r0 + 1
            goto L1
        L16:
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.UByteIndexer
    public org.bytedeco.javacpp.indexer.UByteIndexer get(long r7, int[] r9, int r10, int r11) {
            r6 = this;
            r0 = 0
        L1:
            if (r0 >= r11) goto L16
            int r1 = r10 + r0
            long r2 = r6.index(r7)
            long r4 = (long) r0
            long r2 = r2 + r4
            int r2 = r6.getRaw(r2)
            r2 = r2 & 255(0xff, float:3.57E-43)
            r9[r1] = r2
            int r0 = r0 + 1
            goto L1
        L16:
            return r6
    }

    @Override // org.bytedeco.javacpp.indexer.UByteIndexer
    public org.bytedeco.javacpp.indexer.UByteIndexer get(long[] r7, int[] r8, int r9, int r10) {
            r6 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L16
            int r1 = r9 + r0
            long r2 = r6.index(r7)
            long r4 = (long) r0
            long r2 = r2 + r4
            int r2 = r6.getRaw(r2)
            r2 = r2 & 255(0xff, float:3.57E-43)
            r8[r1] = r2
            int r0 = r0 + 1
            goto L1
        L16:
            return r6
    }

    public int getRaw(long r6) {
            r5 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.UByteRawIndexer.RAW
            long r1 = r5.base
            long r3 = r5.size
            long r5 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r6, r3)
            long r5 = r5 + r1
            byte r5 = r0.getByte(r5)
            r5 = r5 & 255(0xff, float:3.57E-43)
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.Pointer pointer() {
            r0 = this;
            org.bytedeco.javacpp.BytePointer r0 = r0.pointer
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UByteIndexer
    public org.bytedeco.javacpp.indexer.UByteIndexer put(long r1, int r3) {
            r0 = this;
            long r1 = r0.index(r1)
            r0.putRaw(r1, r3)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UByteIndexer
    public org.bytedeco.javacpp.indexer.UByteIndexer put(long r1, long r3, int r5) {
            r0 = this;
            long r1 = r0.index(r1, r3)
            r0.putRaw(r1, r5)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UByteIndexer
    public org.bytedeco.javacpp.indexer.UByteIndexer put(long r1, long r3, long r5, int r7) {
            r0 = this;
            long r1 = r0.index(r1, r3, r5)
            r0.putRaw(r1, r7)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.UByteIndexer
    public org.bytedeco.javacpp.indexer.UByteIndexer put(long r6, long r8, int[] r10, int r11, int r12) {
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

    @Override // org.bytedeco.javacpp.indexer.UByteIndexer
    public org.bytedeco.javacpp.indexer.UByteIndexer put(long r6, int[] r8, int r9, int r10) {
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

    @Override // org.bytedeco.javacpp.indexer.UByteIndexer
    public org.bytedeco.javacpp.indexer.UByteIndexer put(long[] r3, int r4) {
            r2 = this;
            long r0 = r2.index(r3)
            r2.putRaw(r0, r4)
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.UByteIndexer
    public org.bytedeco.javacpp.indexer.UByteIndexer put(long[] r6, int[] r7, int r8, int r9) {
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

    public org.bytedeco.javacpp.indexer.UByteIndexer putRaw(long r6, int r8) {
            r5 = this;
            org.bytedeco.javacpp.indexer.Raw r0 = org.bytedeco.javacpp.indexer.UByteRawIndexer.RAW
            long r1 = r5.base
            long r3 = r5.size
            long r6 = org.bytedeco.javacpp.indexer.Indexer.checkIndex(r6, r3)
            long r6 = r6 + r1
            byte r8 = (byte) r8
            r0.putByte(r6, r8)
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer reindex(org.bytedeco.javacpp.indexer.Index r1) {
            r0 = this;
            org.bytedeco.javacpp.indexer.UByteIndexer r0 = r0.reindex(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.UByteIndexer reindex(org.bytedeco.javacpp.indexer.Index r2) {
            r1 = this;
            org.bytedeco.javacpp.indexer.UByteRawIndexer r0 = new org.bytedeco.javacpp.indexer.UByteRawIndexer
            org.bytedeco.javacpp.BytePointer r1 = r1.pointer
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
