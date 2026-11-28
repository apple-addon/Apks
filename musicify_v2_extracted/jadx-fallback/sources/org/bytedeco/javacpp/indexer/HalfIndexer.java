package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class HalfIndexer extends org.bytedeco.javacpp.indexer.Indexer {
    public static final int VALUE_BYTES = 2;


    public HalfIndexer(org.bytedeco.javacpp.indexer.Index r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public HalfIndexer(long[] r1, long[] r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static org.bytedeco.javacpp.indexer.HalfIndexer create(java.nio.ShortBuffer r1) {
            org.bytedeco.javacpp.indexer.HalfBufferIndexer r0 = new org.bytedeco.javacpp.indexer.HalfBufferIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.HalfIndexer create(java.nio.ShortBuffer r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.HalfBufferIndexer r0 = new org.bytedeco.javacpp.indexer.HalfBufferIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.HalfIndexer create(java.nio.ShortBuffer r1, long... r2) {
            org.bytedeco.javacpp.indexer.HalfBufferIndexer r0 = new org.bytedeco.javacpp.indexer.HalfBufferIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.HalfIndexer create(java.nio.ShortBuffer r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.HalfBufferIndexer r0 = new org.bytedeco.javacpp.indexer.HalfBufferIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.HalfIndexer create(org.bytedeco.javacpp.ShortPointer r1) {
            org.bytedeco.javacpp.indexer.HalfRawIndexer r0 = new org.bytedeco.javacpp.indexer.HalfRawIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.HalfIndexer create(org.bytedeco.javacpp.ShortPointer r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.HalfRawIndexer r0 = new org.bytedeco.javacpp.indexer.HalfRawIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.HalfIndexer create(org.bytedeco.javacpp.ShortPointer r6, org.bytedeco.javacpp.indexer.Index r7, boolean r8) {
            if (r8 == 0) goto L18
            org.bytedeco.javacpp.indexer.Raw r8 = org.bytedeco.javacpp.indexer.Raw.getInstance()
            if (r8 == 0) goto Le
            org.bytedeco.javacpp.indexer.HalfRawIndexer r8 = new org.bytedeco.javacpp.indexer.HalfRawIndexer
            r8.<init>(r6, r7)
            return r8
        Le:
            org.bytedeco.javacpp.indexer.HalfBufferIndexer r8 = new org.bytedeco.javacpp.indexer.HalfBufferIndexer
            java.nio.ShortBuffer r6 = r6.asBuffer()
            r8.<init>(r6, r7)
            return r8
        L18:
            long r4 = r6.position()
            long r0 = r6.limit()
            long r0 = r0 - r4
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r0 = java.lang.Math.min(r0, r2)
            int r8 = (int) r0
            short[] r1 = new short[r8]
            r6.get(r1)
            org.bytedeco.javacpp.indexer.HalfIndexer$1 r0 = new org.bytedeco.javacpp.indexer.HalfIndexer$1
            r3 = r6
            r2 = r7
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.HalfIndexer create(org.bytedeco.javacpp.ShortPointer r1, long... r2) {
            org.bytedeco.javacpp.indexer.HalfRawIndexer r0 = new org.bytedeco.javacpp.indexer.HalfRawIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.HalfIndexer create(org.bytedeco.javacpp.ShortPointer r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.HalfRawIndexer r0 = new org.bytedeco.javacpp.indexer.HalfRawIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.HalfIndexer create(org.bytedeco.javacpp.ShortPointer r0, long[] r1, long[] r2, boolean r3) {
            org.bytedeco.javacpp.indexer.Index r1 = org.bytedeco.javacpp.indexer.Index.create(r1, r2)
            org.bytedeco.javacpp.indexer.HalfIndexer r0 = create(r0, r1, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.HalfIndexer create(short[] r1) {
            org.bytedeco.javacpp.indexer.HalfArrayIndexer r0 = new org.bytedeco.javacpp.indexer.HalfArrayIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.HalfIndexer create(short[] r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.HalfArrayIndexer r0 = new org.bytedeco.javacpp.indexer.HalfArrayIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.HalfIndexer create(short[] r1, long... r2) {
            org.bytedeco.javacpp.indexer.HalfArrayIndexer r0 = new org.bytedeco.javacpp.indexer.HalfArrayIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.HalfIndexer create(short[] r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.HalfArrayIndexer r0 = new org.bytedeco.javacpp.indexer.HalfArrayIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static int fromFloat(float r5) {
            int r5 = java.lang.Float.floatToIntBits(r5)
            int r0 = r5 >>> 16
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            r1 = r1 & r5
            int r2 = r1 + 4096
            r3 = 8388607(0x7fffff, float:1.1754942E-38)
            r4 = 1199570944(0x47800000, float:65536.0)
            if (r2 < r4) goto L2a
            if (r1 < r4) goto L27
            r1 = 2139095040(0x7f800000, float:Infinity)
            if (r2 >= r1) goto L20
            r5 = r0 | 31744(0x7c00, float:4.4483E-41)
            return r5
        L20:
            r0 = r0 | 31744(0x7c00, float:4.4483E-41)
            r5 = r5 & r3
            int r5 = r5 >>> 13
            r5 = r5 | r0
            return r5
        L27:
            r5 = r0 | 31743(0x7bff, float:4.4481E-41)
            return r5
        L2a:
            r4 = 947912704(0x38800000, float:6.1035156E-5)
            if (r2 < r4) goto L36
            r5 = -939520000(0xffffffffc8001000, float:-131136.0)
            int r1 = r1 + r5
            int r5 = r1 >>> 13
            r5 = r5 | r0
            return r5
        L36:
            r4 = 855638016(0x33000000, float:2.9802322E-8)
            if (r2 >= r4) goto L3b
            return r0
        L3b:
            int r1 = r1 >>> 23
            r5 = r5 & r3
            r2 = 8388608(0x800000, float:1.1754944E-38)
            r5 = r5 | r2
            int r3 = r1 + (-102)
            int r2 = r2 >>> r3
            int r5 = r5 + r2
            int r1 = 126 - r1
            int r5 = r5 >>> r1
            r5 = r5 | r0
            return r5
    }

    public static float toFloat(int r3) {
            r0 = r3 & 1023(0x3ff, float:1.434E-42)
            r1 = r3 & 31744(0x7c00, float:4.4483E-41)
            r2 = 31744(0x7c00, float:4.4483E-41)
            if (r1 != r2) goto Lc
            r1 = 261120(0x3fc00, float:3.65907E-40)
            goto L22
        Lc:
            if (r1 == 0) goto L13
            r2 = 114688(0x1c000, float:1.60712E-40)
            int r1 = r1 + r2
            goto L22
        L13:
            if (r0 == 0) goto L22
            r1 = 115712(0x1c400, float:1.62147E-40)
        L18:
            int r0 = r0 << 1
            int r1 = r1 + (-1024)
            r2 = r0 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L18
            r0 = r0 & 1023(0x3ff, float:1.434E-42)
        L22:
            r2 = 32768(0x8000, float:4.5918E-41)
            r3 = r3 & r2
            int r3 = r3 << 16
            r0 = r0 | r1
            int r0 = r0 << 13
            r3 = r3 | r0
            float r3 = java.lang.Float.intBitsToFloat(r3)
            return r3
    }

    public abstract float get(long r1);

    public abstract float get(long r1, long r3);

    public abstract float get(long r1, long r3, long r5);

    public abstract float get(long... r1);

    public org.bytedeco.javacpp.indexer.HalfIndexer get(long r9, long r11, float[] r13) {
            r8 = this;
            int r7 = r13.length
            r6 = 0
            r0 = r8
            r1 = r9
            r3 = r11
            r5 = r13
            org.bytedeco.javacpp.indexer.HalfIndexer r8 = r0.get(r1, r3, r5, r6, r7)
            return r8
    }

    public abstract org.bytedeco.javacpp.indexer.HalfIndexer get(long r1, long r3, float[] r5, int r6, int r7);

    public org.bytedeco.javacpp.indexer.HalfIndexer get(long r7, float[] r9) {
            r6 = this;
            int r5 = r9.length
            r4 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            org.bytedeco.javacpp.indexer.HalfIndexer r6 = r0.get(r1, r3, r4, r5)
            return r6
    }

    public abstract org.bytedeco.javacpp.indexer.HalfIndexer get(long r1, float[] r3, int r4, int r5);

    public org.bytedeco.javacpp.indexer.HalfIndexer get(long[] r3, float[] r4) {
            r2 = this;
            int r0 = r4.length
            r1 = 0
            org.bytedeco.javacpp.indexer.HalfIndexer r2 = r2.get(r3, r4, r1, r0)
            return r2
    }

    public abstract org.bytedeco.javacpp.indexer.HalfIndexer get(long[] r1, float[] r2, int r3, int r4);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... r1) {
            r0 = this;
            float r0 = r0.get(r1)
            double r0 = (double) r0
            return r0
    }

    public abstract org.bytedeco.javacpp.indexer.HalfIndexer put(long r1, float r3);

    public abstract org.bytedeco.javacpp.indexer.HalfIndexer put(long r1, long r3, float r5);

    public abstract org.bytedeco.javacpp.indexer.HalfIndexer put(long r1, long r3, long r5, float r7);

    public org.bytedeco.javacpp.indexer.HalfIndexer put(long r9, long r11, float... r13) {
            r8 = this;
            int r7 = r13.length
            r6 = 0
            r0 = r8
            r1 = r9
            r3 = r11
            r5 = r13
            org.bytedeco.javacpp.indexer.HalfIndexer r8 = r0.put(r1, r3, r5, r6, r7)
            return r8
    }

    public abstract org.bytedeco.javacpp.indexer.HalfIndexer put(long r1, long r3, float[] r5, int r6, int r7);

    public org.bytedeco.javacpp.indexer.HalfIndexer put(long r7, float... r9) {
            r6 = this;
            int r5 = r9.length
            r4 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            org.bytedeco.javacpp.indexer.HalfIndexer r6 = r0.put(r1, r3, r4, r5)
            return r6
    }

    public abstract org.bytedeco.javacpp.indexer.HalfIndexer put(long r1, float[] r3, int r4, int r5);

    public abstract org.bytedeco.javacpp.indexer.HalfIndexer put(long[] r1, float r2);

    public org.bytedeco.javacpp.indexer.HalfIndexer put(long[] r3, float... r4) {
            r2 = this;
            int r0 = r4.length
            r1 = 0
            org.bytedeco.javacpp.indexer.HalfIndexer r2 = r2.put(r3, r4, r1, r0)
            return r2
    }

    public abstract org.bytedeco.javacpp.indexer.HalfIndexer put(long[] r1, float[] r2, int r3, int r4);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.HalfIndexer putDouble(long[] r1, double r2) {
            r0 = this;
            float r2 = (float) r2
            org.bytedeco.javacpp.indexer.HalfIndexer r0 = r0.put(r1, r2)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer putDouble(long[] r1, double r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.HalfIndexer r0 = r0.putDouble(r1, r2)
            return r0
    }
}
