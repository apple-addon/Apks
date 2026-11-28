package org.bytedeco.javacpp.indexer;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.LongBuffer;
import org.bytedeco.javacpp.LongPointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ULongIndexer extends Indexer {
    public static final int VALUE_BYTES = 8;

    public ULongIndexer(Index index) {
        super(index);
    }

    public static ULongIndexer create(long[] jArr) {
        return new ULongArrayIndexer(jArr);
    }

    public static long fromBigInteger(BigInteger bigInteger) {
        return bigInteger.longValue();
    }

    public static BigInteger toBigInteger(long j10) {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(Long.MAX_VALUE & j10);
        return j10 < 0 ? bigIntegerValueOf.setBit(63) : bigIntegerValueOf;
    }

    public abstract BigInteger get(long j10);

    public abstract BigInteger get(long j10, long j11);

    public abstract BigInteger get(long j10, long j11, long j12);

    public abstract BigInteger get(long... jArr);

    public abstract ULongIndexer get(long j10, long j11, BigInteger[] bigIntegerArr, int i10, int i11);

    public ULongIndexer get(long j10, BigInteger[] bigIntegerArr) {
        return get(j10, bigIntegerArr, 0, bigIntegerArr.length);
    }

    public abstract ULongIndexer get(long j10, BigInteger[] bigIntegerArr, int i10, int i11);

    public abstract ULongIndexer get(long[] jArr, BigInteger[] bigIntegerArr, int i10, int i11);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... jArr) {
        return get(jArr).doubleValue();
    }

    public abstract ULongIndexer put(long j10, long j11, long j12, BigInteger bigInteger);

    public abstract ULongIndexer put(long j10, long j11, BigInteger bigInteger);

    public abstract ULongIndexer put(long j10, long j11, BigInteger[] bigIntegerArr, int i10, int i11);

    public abstract ULongIndexer put(long j10, BigInteger bigInteger);

    public ULongIndexer put(long j10, BigInteger... bigIntegerArr) {
        return put(j10, bigIntegerArr, 0, bigIntegerArr.length);
    }

    public abstract ULongIndexer put(long j10, BigInteger[] bigIntegerArr, int i10, int i11);

    public abstract ULongIndexer put(long[] jArr, BigInteger bigInteger);

    public abstract ULongIndexer put(long[] jArr, BigInteger[] bigIntegerArr, int i10, int i11);

    public ULongIndexer(long[] jArr, long[] jArr2) {
        super(jArr, jArr2);
    }

    public static ULongIndexer create(LongBuffer longBuffer) {
        return new ULongBufferIndexer(longBuffer);
    }

    public ULongIndexer get(long j10, long j11, BigInteger[] bigIntegerArr) {
        return get(j10, j11, bigIntegerArr, 0, bigIntegerArr.length);
    }

    public ULongIndexer put(long j10, long j11, BigInteger... bigIntegerArr) {
        return put(j10, j11, bigIntegerArr, 0, bigIntegerArr.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public ULongIndexer putDouble(long[] jArr, double d10) {
        return put(jArr, BigDecimal.valueOf(d10).toBigInteger());
    }

    public static ULongIndexer create(LongPointer longPointer) {
        return new ULongRawIndexer(longPointer);
    }

    public ULongIndexer get(long[] jArr, BigInteger[] bigIntegerArr) {
        return get(jArr, bigIntegerArr, 0, bigIntegerArr.length);
    }

    public ULongIndexer put(long[] jArr, BigInteger... bigIntegerArr) {
        return put(jArr, bigIntegerArr, 0, bigIntegerArr.length);
    }

    public static ULongIndexer create(long[] jArr, Index index) {
        return new ULongArrayIndexer(jArr, index);
    }

    public static ULongIndexer create(LongBuffer longBuffer, Index index) {
        return new ULongBufferIndexer(longBuffer, index);
    }

    public static ULongIndexer create(LongPointer longPointer, Index index) {
        return new ULongRawIndexer(longPointer, index);
    }

    public static ULongIndexer create(long[] jArr, long... jArr2) {
        return new ULongArrayIndexer(jArr, jArr2);
    }

    public static ULongIndexer create(LongBuffer longBuffer, long... jArr) {
        return new ULongBufferIndexer(longBuffer, jArr);
    }

    public static ULongIndexer create(LongPointer longPointer, long... jArr) {
        return new ULongRawIndexer(longPointer, jArr);
    }

    public static ULongIndexer create(long[] jArr, long[] jArr2, long[] jArr3) {
        return new ULongArrayIndexer(jArr, jArr2, jArr3);
    }

    public static ULongIndexer create(LongBuffer longBuffer, long[] jArr, long[] jArr2) {
        return new ULongBufferIndexer(longBuffer, jArr, jArr2);
    }

    public static ULongIndexer create(LongPointer longPointer, long[] jArr, long[] jArr2) {
        return new ULongRawIndexer(longPointer, jArr, jArr2);
    }

    public static ULongIndexer create(LongPointer longPointer, long[] jArr, long[] jArr2, boolean z10) {
        return create(longPointer, Index.create(jArr, jArr2), z10);
    }

    public static ULongIndexer create(final LongPointer longPointer, Index index, boolean z10) {
        if (z10) {
            return Raw.getInstance() != null ? new ULongRawIndexer(longPointer, index) : new ULongBufferIndexer(longPointer.asBuffer(), index);
        }
        final long jPosition = longPointer.position();
        long[] jArr = new long[(int) Math.min(longPointer.limit() - jPosition, 2147483647L)];
        longPointer.get(jArr);
        return new ULongArrayIndexer(jArr, index) { // from class: org.bytedeco.javacpp.indexer.ULongIndexer.1
            @Override // org.bytedeco.javacpp.indexer.ULongArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                longPointer.position(jPosition).put(this.array);
                super.release();
            }
        };
    }
}
