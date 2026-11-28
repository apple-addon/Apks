package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ByteIndexer extends org.bytedeco.javacpp.indexer.Indexer {
    public static final int VALUE_BYTES = 1;


    public ByteIndexer(org.bytedeco.javacpp.indexer.Index r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public ByteIndexer(long[] r1, long[] r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static org.bytedeco.javacpp.indexer.ByteIndexer create(java.nio.ByteBuffer r1) {
            org.bytedeco.javacpp.indexer.ByteBufferIndexer r0 = new org.bytedeco.javacpp.indexer.ByteBufferIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ByteIndexer create(java.nio.ByteBuffer r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.ByteBufferIndexer r0 = new org.bytedeco.javacpp.indexer.ByteBufferIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ByteIndexer create(java.nio.ByteBuffer r1, long... r2) {
            org.bytedeco.javacpp.indexer.ByteBufferIndexer r0 = new org.bytedeco.javacpp.indexer.ByteBufferIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ByteIndexer create(java.nio.ByteBuffer r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.ByteBufferIndexer r0 = new org.bytedeco.javacpp.indexer.ByteBufferIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ByteIndexer create(org.bytedeco.javacpp.BytePointer r1) {
            org.bytedeco.javacpp.indexer.ByteRawIndexer r0 = new org.bytedeco.javacpp.indexer.ByteRawIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ByteIndexer create(org.bytedeco.javacpp.BytePointer r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.ByteRawIndexer r0 = new org.bytedeco.javacpp.indexer.ByteRawIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ByteIndexer create(org.bytedeco.javacpp.BytePointer r6, org.bytedeco.javacpp.indexer.Index r7, boolean r8) {
            if (r8 == 0) goto L18
            org.bytedeco.javacpp.indexer.Raw r8 = org.bytedeco.javacpp.indexer.Raw.getInstance()
            if (r8 == 0) goto Le
            org.bytedeco.javacpp.indexer.ByteRawIndexer r8 = new org.bytedeco.javacpp.indexer.ByteRawIndexer
            r8.<init>(r6, r7)
            return r8
        Le:
            org.bytedeco.javacpp.indexer.ByteBufferIndexer r8 = new org.bytedeco.javacpp.indexer.ByteBufferIndexer
            java.nio.ByteBuffer r6 = r6.asBuffer()
            r8.<init>(r6, r7)
            return r8
        L18:
            long r4 = r6.position()
            long r0 = r6.limit()
            long r0 = r0 - r4
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r0 = java.lang.Math.min(r0, r2)
            int r8 = (int) r0
            byte[] r1 = new byte[r8]
            r6.get(r1)
            org.bytedeco.javacpp.indexer.ByteIndexer$1 r0 = new org.bytedeco.javacpp.indexer.ByteIndexer$1
            r3 = r6
            r2 = r7
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ByteIndexer create(org.bytedeco.javacpp.BytePointer r1, long... r2) {
            org.bytedeco.javacpp.indexer.ByteRawIndexer r0 = new org.bytedeco.javacpp.indexer.ByteRawIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ByteIndexer create(org.bytedeco.javacpp.BytePointer r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.ByteRawIndexer r0 = new org.bytedeco.javacpp.indexer.ByteRawIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ByteIndexer create(org.bytedeco.javacpp.BytePointer r0, long[] r1, long[] r2, boolean r3) {
            org.bytedeco.javacpp.indexer.Index r1 = org.bytedeco.javacpp.indexer.Index.create(r1, r2)
            org.bytedeco.javacpp.indexer.ByteIndexer r0 = create(r0, r1, r3)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ByteIndexer create(byte[] r1) {
            org.bytedeco.javacpp.indexer.ByteArrayIndexer r0 = new org.bytedeco.javacpp.indexer.ByteArrayIndexer
            r0.<init>(r1)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ByteIndexer create(byte[] r1, org.bytedeco.javacpp.indexer.Index r2) {
            org.bytedeco.javacpp.indexer.ByteArrayIndexer r0 = new org.bytedeco.javacpp.indexer.ByteArrayIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ByteIndexer create(byte[] r1, long... r2) {
            org.bytedeco.javacpp.indexer.ByteArrayIndexer r0 = new org.bytedeco.javacpp.indexer.ByteArrayIndexer
            r0.<init>(r1, r2)
            return r0
    }

    public static org.bytedeco.javacpp.indexer.ByteIndexer create(byte[] r1, long[] r2, long[] r3) {
            org.bytedeco.javacpp.indexer.ByteArrayIndexer r0 = new org.bytedeco.javacpp.indexer.ByteArrayIndexer
            r0.<init>(r1, r2, r3)
            return r0
    }

    public abstract byte get(long r1);

    public abstract byte get(long r1, long r3);

    public abstract byte get(long r1, long r3, long r5);

    public abstract byte get(long... r1);

    public org.bytedeco.javacpp.indexer.ByteIndexer get(long r9, long r11, byte[] r13) {
            r8 = this;
            int r7 = r13.length
            r6 = 0
            r0 = r8
            r1 = r9
            r3 = r11
            r5 = r13
            org.bytedeco.javacpp.indexer.ByteIndexer r8 = r0.get(r1, r3, r5, r6, r7)
            return r8
    }

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer get(long r1, long r3, byte[] r5, int r6, int r7);

    public org.bytedeco.javacpp.indexer.ByteIndexer get(long r7, byte[] r9) {
            r6 = this;
            int r5 = r9.length
            r4 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            org.bytedeco.javacpp.indexer.ByteIndexer r6 = r0.get(r1, r3, r4, r5)
            return r6
    }

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer get(long r1, byte[] r3, int r4, int r5);

    public org.bytedeco.javacpp.indexer.ByteIndexer get(long[] r3, byte[] r4) {
            r2 = this;
            int r0 = r4.length
            r1 = 0
            org.bytedeco.javacpp.indexer.ByteIndexer r2 = r2.get(r3, r4, r1, r0)
            return r2
    }

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer get(long[] r1, byte[] r2, int r3, int r4);

    public float getBfloat16(long r1) {
            r0 = this;
            short r0 = r0.getShort(r1)
            float r0 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.toFloat(r0)
            return r0
    }

    public boolean getBoolean(long r1) {
            r0 = this;
            byte r0 = r0.get(r1)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public abstract byte getByte(long r1);

    public abstract char getChar(long r1);

    public abstract double getDouble(long r1);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... r1) {
            r0 = this;
            byte r0 = r0.get(r1)
            double r0 = (double) r0
            return r0
    }

    public abstract float getFloat(long r1);

    public float getHalf(long r1) {
            r0 = this;
            short r0 = r0.getShort(r1)
            float r0 = org.bytedeco.javacpp.indexer.HalfIndexer.toFloat(r0)
            return r0
    }

    public abstract int getInt(long r1);

    public abstract long getLong(long r1);

    public abstract short getShort(long r1);

    public int getUByte(long r1) {
            r0 = this;
            byte r0 = r0.getByte(r1)
            r0 = r0 & 255(0xff, float:3.57E-43)
            return r0
    }

    public long getUInt(long r3) {
            r2 = this;
            int r2 = r2.getInt(r3)
            long r2 = (long) r2
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            return r2
    }

    public java.math.BigInteger getULong(long r1) {
            r0 = this;
            long r0 = r0.getLong(r1)
            java.math.BigInteger r0 = org.bytedeco.javacpp.indexer.ULongIndexer.toBigInteger(r0)
            return r0
    }

    public int getUShort(long r1) {
            r0 = this;
            short r0 = r0.getShort(r1)
            r1 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r1
            return r0
    }

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer put(long r1, byte r3);

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer put(long r1, long r3, byte r5);

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer put(long r1, long r3, long r5, byte r7);

    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r9, long r11, byte... r13) {
            r8 = this;
            int r7 = r13.length
            r6 = 0
            r0 = r8
            r1 = r9
            r3 = r11
            r5 = r13
            org.bytedeco.javacpp.indexer.ByteIndexer r8 = r0.put(r1, r3, r5, r6, r7)
            return r8
    }

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer put(long r1, long r3, byte[] r5, int r6, int r7);

    public org.bytedeco.javacpp.indexer.ByteIndexer put(long r7, byte... r9) {
            r6 = this;
            int r5 = r9.length
            r4 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            org.bytedeco.javacpp.indexer.ByteIndexer r6 = r0.put(r1, r3, r4, r5)
            return r6
    }

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer put(long r1, byte[] r3, int r4, int r5);

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer put(long[] r1, byte r2);

    public org.bytedeco.javacpp.indexer.ByteIndexer put(long[] r3, byte... r4) {
            r2 = this;
            int r0 = r4.length
            r1 = 0
            org.bytedeco.javacpp.indexer.ByteIndexer r2 = r2.put(r3, r4, r1, r0)
            return r2
    }

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer put(long[] r1, byte[] r2, int r3, int r4);

    public org.bytedeco.javacpp.indexer.ByteIndexer putBfloat16(long r1, float r3) {
            r0 = this;
            int r3 = org.bytedeco.javacpp.indexer.Bfloat16Indexer.fromFloat(r3)
            short r3 = (short) r3
            org.bytedeco.javacpp.indexer.ByteIndexer r0 = r0.putShort(r1, r3)
            return r0
    }

    public org.bytedeco.javacpp.indexer.ByteIndexer putBoolean(long r1, boolean r3) {
            r0 = this;
            org.bytedeco.javacpp.indexer.ByteIndexer r0 = r0.put(r1, r3)
            return r0
    }

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer putByte(long r1, byte r3);

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer putChar(long r1, char r3);

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer putDouble(long r1, double r3);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public org.bytedeco.javacpp.indexer.ByteIndexer putDouble(long[] r1, double r2) {
            r0 = this;
            int r2 = (int) r2
            byte r2 = (byte) r2
            org.bytedeco.javacpp.indexer.ByteIndexer r0 = r0.put(r1, r2)
            return r0
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.indexer.Indexer putDouble(long[] r1, double r2) {
            r0 = this;
            org.bytedeco.javacpp.indexer.ByteIndexer r0 = r0.putDouble(r1, r2)
            return r0
    }

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer putFloat(long r1, float r3);

    public org.bytedeco.javacpp.indexer.ByteIndexer putHalf(long r1, float r3) {
            r0 = this;
            int r3 = org.bytedeco.javacpp.indexer.HalfIndexer.fromFloat(r3)
            short r3 = (short) r3
            org.bytedeco.javacpp.indexer.ByteIndexer r0 = r0.putShort(r1, r3)
            return r0
    }

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer putInt(long r1, int r3);

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer putLong(long r1, long r3);

    public abstract org.bytedeco.javacpp.indexer.ByteIndexer putShort(long r1, short r3);

    public org.bytedeco.javacpp.indexer.ByteIndexer putUByte(long r1, int r3) {
            r0 = this;
            byte r3 = (byte) r3
            org.bytedeco.javacpp.indexer.ByteIndexer r0 = r0.putByte(r1, r3)
            return r0
    }

    public org.bytedeco.javacpp.indexer.ByteIndexer putUInt(long r1, long r3) {
            r0 = this;
            int r3 = (int) r3
            org.bytedeco.javacpp.indexer.ByteIndexer r0 = r0.putInt(r1, r3)
            return r0
    }

    public org.bytedeco.javacpp.indexer.ByteIndexer putULong(long r3, java.math.BigInteger r5) {
            r2 = this;
            long r0 = org.bytedeco.javacpp.indexer.ULongIndexer.fromBigInteger(r5)
            org.bytedeco.javacpp.indexer.ByteIndexer r2 = r2.putLong(r3, r0)
            return r2
    }

    public org.bytedeco.javacpp.indexer.ByteIndexer putUShort(long r1, int r3) {
            r0 = this;
            short r3 = (short) r3
            org.bytedeco.javacpp.indexer.ByteIndexer r0 = r0.putShort(r1, r3)
            return r0
    }
}
