package org.bytedeco.javacpp.indexer;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import org.bytedeco.javacpp.BytePointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ByteIndexer extends Indexer {
    public static final int VALUE_BYTES = 1;

    public ByteIndexer(Index index) {
        super(index);
    }

    public static ByteIndexer create(byte[] bArr) {
        return new ByteArrayIndexer(bArr);
    }

    public abstract byte get(long j10);

    public abstract byte get(long j10, long j11);

    public abstract byte get(long j10, long j11, long j12);

    public abstract byte get(long... jArr);

    public abstract ByteIndexer get(long j10, long j11, byte[] bArr, int i10, int i11);

    public ByteIndexer get(long j10, byte[] bArr) {
        return get(j10, bArr, 0, bArr.length);
    }

    public abstract ByteIndexer get(long j10, byte[] bArr, int i10, int i11);

    public abstract ByteIndexer get(long[] jArr, byte[] bArr, int i10, int i11);

    public float getBfloat16(long j10) {
        return Bfloat16Indexer.toFloat(getShort(j10));
    }

    public boolean getBoolean(long j10) {
        return get(j10) != 0;
    }

    public abstract byte getByte(long j10);

    public abstract char getChar(long j10);

    public abstract double getDouble(long j10);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... jArr) {
        return get(jArr);
    }

    public abstract float getFloat(long j10);

    public float getHalf(long j10) {
        return HalfIndexer.toFloat(getShort(j10));
    }

    public abstract int getInt(long j10);

    public abstract long getLong(long j10);

    public abstract short getShort(long j10);

    public int getUByte(long j10) {
        return getByte(j10) & 255;
    }

    public long getUInt(long j10) {
        return ((long) getInt(j10)) & 4294967295L;
    }

    public BigInteger getULong(long j10) {
        return ULongIndexer.toBigInteger(getLong(j10));
    }

    public int getUShort(long j10) {
        return getShort(j10) & 65535;
    }

    public abstract ByteIndexer put(long j10, byte b10);

    public abstract ByteIndexer put(long j10, long j11, byte b10);

    public abstract ByteIndexer put(long j10, long j11, long j12, byte b10);

    public abstract ByteIndexer put(long j10, long j11, byte[] bArr, int i10, int i11);

    public ByteIndexer put(long j10, byte... bArr) {
        return put(j10, bArr, 0, bArr.length);
    }

    public abstract ByteIndexer put(long j10, byte[] bArr, int i10, int i11);

    public abstract ByteIndexer put(long[] jArr, byte b10);

    public abstract ByteIndexer put(long[] jArr, byte[] bArr, int i10, int i11);

    public ByteIndexer putBfloat16(long j10, float f10) {
        return putShort(j10, (short) Bfloat16Indexer.fromFloat(f10));
    }

    public ByteIndexer putBoolean(long j10, boolean z10) {
        return put(j10, z10 ? (byte) 1 : (byte) 0);
    }

    public abstract ByteIndexer putByte(long j10, byte b10);

    public abstract ByteIndexer putChar(long j10, char c10);

    public abstract ByteIndexer putDouble(long j10, double d10);

    public abstract ByteIndexer putFloat(long j10, float f10);

    public ByteIndexer putHalf(long j10, float f10) {
        return putShort(j10, (short) HalfIndexer.fromFloat(f10));
    }

    public abstract ByteIndexer putInt(long j10, int i10);

    public abstract ByteIndexer putLong(long j10, long j11);

    public abstract ByteIndexer putShort(long j10, short s10);

    public ByteIndexer putUByte(long j10, int i10) {
        return putByte(j10, (byte) i10);
    }

    public ByteIndexer putUInt(long j10, long j11) {
        return putInt(j10, (int) j11);
    }

    public ByteIndexer putULong(long j10, BigInteger bigInteger) {
        return putLong(j10, ULongIndexer.fromBigInteger(bigInteger));
    }

    public ByteIndexer putUShort(long j10, int i10) {
        return putShort(j10, (short) i10);
    }

    public ByteIndexer(long[] jArr, long[] jArr2) {
        super(jArr, jArr2);
    }

    public static ByteIndexer create(ByteBuffer byteBuffer) {
        return new ByteBufferIndexer(byteBuffer);
    }

    public ByteIndexer get(long j10, long j11, byte[] bArr) {
        return get(j10, j11, bArr, 0, bArr.length);
    }

    public ByteIndexer put(long j10, long j11, byte... bArr) {
        return put(j10, j11, bArr, 0, bArr.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public ByteIndexer putDouble(long[] jArr, double d10) {
        return put(jArr, (byte) d10);
    }

    public static ByteIndexer create(BytePointer bytePointer) {
        return new ByteRawIndexer(bytePointer);
    }

    public ByteIndexer get(long[] jArr, byte[] bArr) {
        return get(jArr, bArr, 0, bArr.length);
    }

    public ByteIndexer put(long[] jArr, byte... bArr) {
        return put(jArr, bArr, 0, bArr.length);
    }

    public static ByteIndexer create(byte[] bArr, Index index) {
        return new ByteArrayIndexer(bArr, index);
    }

    public static ByteIndexer create(ByteBuffer byteBuffer, Index index) {
        return new ByteBufferIndexer(byteBuffer, index);
    }

    public static ByteIndexer create(BytePointer bytePointer, Index index) {
        return new ByteRawIndexer(bytePointer, index);
    }

    public static ByteIndexer create(byte[] bArr, long... jArr) {
        return new ByteArrayIndexer(bArr, jArr);
    }

    public static ByteIndexer create(ByteBuffer byteBuffer, long... jArr) {
        return new ByteBufferIndexer(byteBuffer, jArr);
    }

    public static ByteIndexer create(BytePointer bytePointer, long... jArr) {
        return new ByteRawIndexer(bytePointer, jArr);
    }

    public static ByteIndexer create(byte[] bArr, long[] jArr, long[] jArr2) {
        return new ByteArrayIndexer(bArr, jArr, jArr2);
    }

    public static ByteIndexer create(ByteBuffer byteBuffer, long[] jArr, long[] jArr2) {
        return new ByteBufferIndexer(byteBuffer, jArr, jArr2);
    }

    public static ByteIndexer create(BytePointer bytePointer, long[] jArr, long[] jArr2) {
        return new ByteRawIndexer(bytePointer, jArr, jArr2);
    }

    public static ByteIndexer create(BytePointer bytePointer, long[] jArr, long[] jArr2, boolean z10) {
        return create(bytePointer, Index.create(jArr, jArr2), z10);
    }

    public static ByteIndexer create(final BytePointer bytePointer, Index index, boolean z10) {
        if (z10) {
            return Raw.getInstance() != null ? new ByteRawIndexer(bytePointer, index) : new ByteBufferIndexer(bytePointer.asBuffer(), index);
        }
        final long jPosition = bytePointer.position();
        byte[] bArr = new byte[(int) Math.min(bytePointer.limit() - jPosition, 2147483647L)];
        bytePointer.get(bArr);
        return new ByteArrayIndexer(bArr, index) { // from class: org.bytedeco.javacpp.indexer.ByteIndexer.1
            @Override // org.bytedeco.javacpp.indexer.ByteArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                bytePointer.position(jPosition).put(this.array);
                super.release();
            }
        };
    }
}
