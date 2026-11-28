package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Bfloat16ArrayIndexer extends org.bytedeco.javacpp.indexer.Bfloat16Indexer {
    protected short[] array;

    public Bfloat16ArrayIndexer(short[] r3) {
            r2 = this;
            int r0 = r3.length
            long r0 = (long) r0
            org.bytedeco.javacpp.indexer.Index r0 = org.bytedeco.javacpp.indexer.Index.create(r0)
            r2.<init>(r3, r0)
            return
    }

    public Bfloat16ArrayIndexer(short[] r1, org.bytedeco.javacpp.indexer.Index r2) {
            r0 = this;
            r0.<init>(r2)
            r0.array = r1
            return
    }

    public Bfloat16ArrayIndexer(short[] r1, long... r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2)
            r0.<init>(r1, r2)
            return
    }

    public Bfloat16ArrayIndexer(short[] r1, long[] r2, long[] r3) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Index r2 = org.bytedeco.javacpp.indexer.Index.create(r2, r3)
            r0.<init>(r1, r2)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ java.lang.Object array() {
            r0 = this;
            short[] r0 = r0.array()
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public short[] array() {
            r0 = this;
            short[] r0 = r0.array
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer
    public float get(long r2) {
            r1 = this;
            short[] r0 = r1.array
            long r1 = r1.index(r2)
            int r1 = (int) r1
            short r1 = r0[r1]
            float r1 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.toFloat(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer
    public float get(long r2, long r4) {
            r1 = this;
            short[] r0 = r1.array
            long r1 = r1.index(r2, r4)
            int r1 = (int) r1
            short r1 = r0[r1]
            float r1 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.toFloat(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer
    public float get(long r2, long r4, long r6) {
            r1 = this;
            short[] r0 = r1.array
            long r1 = r1.index(r2, r4, r6)
            int r1 = (int) r1
            short r1 = r0[r1]
            float r1 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.toFloat(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer
    public float get(long... r2) {
            r1 = this;
            short[] r0 = r1.array
            long r1 = r1.index(r2)
            int r1 = (int) r1
            short r1 = r0[r1]
            float r1 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.toFloat(r1)
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer
    public org.bytedeco.javacpp.indexer.Bfloat16Indexer get(long r6, long r8, float[] r10, int r11, int r12) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r12) goto L18
            int r1 = r11 + r0
            short[] r2 = r5.array
            long r3 = r5.index(r6, r8)
            int r3 = (int) r3
            int r3 = r3 + r0
            short r2 = r2[r3]
            float r2 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.toFloat(r2)
            r10[r1] = r2
            int r0 = r0 + 1
            goto L1
        L18:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer
    public org.bytedeco.javacpp.indexer.Bfloat16Indexer get(long r6, float[] r8, int r9, int r10) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r10) goto L18
            int r1 = r9 + r0
            short[] r2 = r5.array
            long r3 = r5.index(r6)
            int r3 = (int) r3
            int r3 = r3 + r0
            short r2 = r2[r3]
            float r2 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.toFloat(r2)
            r8[r1] = r2
            int r0 = r0 + 1
            goto L1
        L18:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer
    public org.bytedeco.javacpp.indexer.Bfloat16Indexer get(long[] r6, float[] r7, int r8, int r9) {
            r5 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L18
            int r1 = r8 + r0
            short[] r2 = r5.array
            long r3 = r5.index(r6)
            int r3 = (int) r3
            int r3 = r3 + r0
            short r2 = r2[r3]
            float r2 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.toFloat(r2)
            r7[r1] = r2
            int r0 = r0 + 1
            goto L1
        L18:
            return r5
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer
    public org.bytedeco.javacpp.indexer.Bfloat16Indexer put(long r2, float r4) {
            r1 = this;
            short[] r0 = r1.array
            long r2 = r1.index(r2)
            int r2 = (int) r2
            int r3 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.fromFloat(r4)
            short r3 = (short) r3
            r0[r2] = r3
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer
    public org.bytedeco.javacpp.indexer.Bfloat16Indexer put(long r2, long r4, float r6) {
            r1 = this;
            short[] r0 = r1.array
            long r2 = r1.index(r2, r4)
            int r2 = (int) r2
            int r3 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.fromFloat(r6)
            short r3 = (short) r3
            r0[r2] = r3
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer
    public org.bytedeco.javacpp.indexer.Bfloat16Indexer put(long r2, long r4, long r6, float r8) {
            r1 = this;
            short[] r0 = r1.array
            long r2 = r1.index(r2, r4, r6)
            int r2 = (int) r2
            int r3 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.fromFloat(r8)
            short r3 = (short) r3
            r0[r2] = r3
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer
    public org.bytedeco.javacpp.indexer.Bfloat16Indexer put(long r5, long r7, float[] r9, int r10, int r11) {
            r4 = this;
            r0 = 0
        L1:
            if (r0 >= r11) goto L19
            short[] r1 = r4.array
            long r2 = r4.index(r5, r7)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r10 + r0
            r3 = r9[r3]
            int r3 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.fromFloat(r3)
            short r3 = (short) r3
            r1[r2] = r3
            int r0 = r0 + 1
            goto L1
        L19:
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer
    public org.bytedeco.javacpp.indexer.Bfloat16Indexer put(long r5, float[] r7, int r8, int r9) {
            r4 = this;
            r0 = 0
        L1:
            if (r0 >= r9) goto L19
            short[] r1 = r4.array
            long r2 = r4.index(r5)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r8 + r0
            r3 = r7[r3]
            int r3 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.fromFloat(r3)
            short r3 = (short) r3
            r1[r2] = r3
            int r0 = r0 + 1
            goto L1
        L19:
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer
    public org.bytedeco.javacpp.indexer.Bfloat16Indexer put(long[] r4, float r5) {
            r3 = this;
            short[] r0 = r3.array
            long r1 = r3.index(r4)
            int r4 = (int) r1
            int r5 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.fromFloat(r5)
            short r5 = (short) r5
            r0[r4] = r5
            return r3
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer
    public org.bytedeco.javacpp.indexer.Bfloat16Indexer put(long[] r5, float[] r6, int r7, int r8) {
            r4 = this;
            r0 = 0
        L1:
            if (r0 >= r8) goto L19
            short[] r1 = r4.array
            long r2 = r4.index(r5)
            int r2 = (int) r2
            int r2 = r2 + r0
            int r3 = r7 + r0
            r3 = r6[r3]
            int r3 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.fromFloat(r3)
            short r3 = (short) r3
            r1[r2] = r3
            int r0 = r0 + 1
            goto L1
        L19:
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.Bfloat16Indexer, org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer putDouble(long[] r1, double r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Bfloat16Indexer r0 = super.putDouble(r1, r2)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.Bfloat16Indexer reindex(org.bytedeco.javacpp.indexer.Index r2) {
            r1 = this;
            org.bytedeco.javacpp.indexer.Bfloat16ArrayIndexer r0 = new org.bytedeco.javacpp.indexer.Bfloat16ArrayIndexer
            short[] r1 = r1.array
            r0.<init>(r1, r2)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer reindex(org.bytedeco.javacpp.indexer.Index r1) {
            r0 = this;
            org.bytedeco.javacpp.indexer.Bfloat16Indexer r0 = r0.reindex(r1)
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
