package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DoubleArrayIndexer extends org.bytedeco.javacpp.indexer.DoubleIndexer {
    protected double[] array;

    public DoubleArrayIndexer(double[] r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            org.bytedeco.javacpp.indexer.Index r0 = org.bytedeco.javacpp.indexer.Index.create(r0)
            r2.<init>(r3, r0)
            return
    }

    public DoubleArrayIndexer(double[] r1, org.bytedeco.javacpp.indexer.Index r2) {
            r0 = this;
            r0.<init>(r2)
            r0.array = r1
            return
    }

    public DoubleArrayIndexer(double[] r1, long... r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2)
            r0.<init>(r1, r2)
            return
    }

    public DoubleArrayIndexer(double[] r1, long[] r2, long[] r3) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2, r3)
            r0.<init>(r1, r2)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ java.lang.Object array() {
            r0 = this;
            double[] r0 = r0.array()
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double[] array() {
            r0 = this;
            double[] r0 = r0.array
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public double get(long r2) {
            r1 = this;
            double[] r0 = r1.array
            long r1 = r1.index(r2)
            int r1 = (int) r1
            r1 = r0[r1]
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public double get(long r2, long r4) {
            r1 = this;
            double[] r0 = r1.array
            long r1 = r1.index(r2, r4)
            int r1 = (int) r1
            r1 = r0[r1]
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public double get(long r2, long r4, long r6) {
            r1 = this;
            double[] r0 = r1.array
            long r1 = r1.index(r2, r4, r6)
            int r1 = (int) r1
            r1 = r0[r1]
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public double get(long... r2) {
            r1 = this;
            double[] r0 = r1.array
            long r1 = r1.index(r2)
            int r1 = (int) r1
            r1 = r0[r1]
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public org.bytedeco.javacpp.indexer.DoubleIndexer get(long r6, long r8, double[] r10, int r11, int r12) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r12) goto L14
            int r1 = r11 + r0
            double[] r2 = r5.array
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

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public org.bytedeco.javacpp.indexer.DoubleIndexer get(long r6, double[] r8, int r9, int r10) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L14
            int r1 = r9 + r0
            double[] r2 = r5.array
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

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public org.bytedeco.javacpp.indexer.DoubleIndexer get(long[] r6, double[] r7, int r8, int r9) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L14
            int r1 = r8 + r0
            double[] r2 = r5.array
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

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public org.bytedeco.javacpp.indexer.DoubleIndexer put(long r2, double r4) {
            r1 = this;
            double[] r0 = r1.array
            long r2 = r1.index(r2)
            int r2 = (int) r2
            r0[r2] = r4
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public org.bytedeco.javacpp.indexer.DoubleIndexer put(long r2, long r4, double r6) {
            r1 = this;
            double[] r0 = r1.array
            long r2 = r1.index(r2, r4)
            int r2 = (int) r2
            r0[r2] = r6
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public org.bytedeco.javacpp.indexer.DoubleIndexer put(long r2, long r4, long r6, double r8) {
            r1 = this;
            double[] r0 = r1.array
            long r2 = r1.index(r2, r4, r6)
            int r2 = (int) r2
            r0[r2] = r8
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public org.bytedeco.javacpp.indexer.DoubleIndexer put(long r6, long r8, double[] r10, int r11, int r12) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r12) goto L14
            double[] r1 = r5.array
            long r2 = r5.index(r6, r8)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r11 + r0
            r3 = r10[r3]
            r1[r2] = r3
            int r0 = r0 + 1
            goto L1
        L14:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public org.bytedeco.javacpp.indexer.DoubleIndexer put(long r6, double[] r8, int r9, int r10) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L14
            double[] r1 = r5.array
            long r2 = r5.index(r6)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r9 + r0
            r3 = r8[r3]
            r1[r2] = r3
            int r0 = r0 + 1
            goto L1
        L14:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public org.bytedeco.javacpp.indexer.DoubleIndexer put(long[] r4, double r5) {
            r3 = this;
            double[] r0 = r3.array
            long r1 = r3.index(r4)
            int r4 = (int) r1
            r0[r4] = r5
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public org.bytedeco.javacpp.indexer.DoubleIndexer put(long[] r6, double[] r7, int r8, int r9) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L14
            double[] r1 = r5.array
            long r2 = r5.index(r6)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r8 + r0
            r3 = r7[r3]
            r1[r2] = r3
            int r0 = r0 + 1
            goto L1
        L14:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer, org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer putDouble(long[] r1, double r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.DoubleIndexer r0 = super.putDouble(r1, r2)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.DoubleIndexer reindex(org.bytedeco.javacpp.indexer.Index r2) {
            r1 = this;
            org.bytedeco.javacpp.indexer.DoubleArrayIndexer r0 = new org.bytedeco.javacpp.indexer.DoubleArrayIndexer
            double[] r1 = r1.array
            r0.<init>(r1, r2)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer reindex(org.bytedeco.javacpp.indexer.Index r1) {
            r0 = this;
            org.bytedeco.javacpp.indexer.DoubleIndexer r0 = r0.reindex(r1)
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
