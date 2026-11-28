package org.bytedeco.javacpp.indexer;

import java.math.BigInteger;
import java.nio.Buffer;
import java.nio.LongBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ULongBufferIndexer extends ULongIndexer {
    protected LongBuffer buffer;

    public ULongBufferIndexer(LongBuffer longBuffer) {
        this(longBuffer, Index.create(longBuffer.limit()));
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public Buffer buffer() {
        return this.buffer;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public BigInteger get(long j10) {
        return ULongIndexer.toBigInteger(this.buffer.get((int) index(j10)));
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer put(long j10, BigInteger bigInteger) {
        this.buffer.put((int) index(j10), ULongIndexer.fromBigInteger(bigInteger));
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.buffer = null;
    }

    public ULongBufferIndexer(LongBuffer longBuffer, long... jArr) {
        this(longBuffer, Index.create(jArr));
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer get(long j10, BigInteger[] bigIntegerArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            bigIntegerArr[i10 + i12] = ULongIndexer.toBigInteger(this.buffer.get(((int) index(j10)) + i12));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer put(long j10, BigInteger[] bigIntegerArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            this.buffer.put(((int) index(j10)) + i12, ULongIndexer.fromBigInteger(bigIntegerArr[i10 + i12]));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public ULongIndexer reindex(Index index) {
        return new ULongBufferIndexer(this.buffer, index);
    }

    public ULongBufferIndexer(LongBuffer longBuffer, long[] jArr, long[] jArr2) {
        this(longBuffer, Index.create(jArr, jArr2));
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public BigInteger get(long j10, long j11) {
        return ULongIndexer.toBigInteger(this.buffer.get((int) index(j10, j11)));
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer put(long j10, long j11, BigInteger bigInteger) {
        this.buffer.put((int) index(j10, j11), ULongIndexer.fromBigInteger(bigInteger));
        return this;
    }

    public ULongBufferIndexer(LongBuffer longBuffer, Index index) {
        super(index);
        this.buffer = longBuffer;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer get(long j10, long j11, BigInteger[] bigIntegerArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            bigIntegerArr[i10 + i12] = ULongIndexer.toBigInteger(this.buffer.get(((int) index(j10, j11)) + i12));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer put(long j10, long j11, BigInteger[] bigIntegerArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            this.buffer.put(((int) index(j10, j11)) + i12, ULongIndexer.fromBigInteger(bigIntegerArr[i10 + i12]));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public BigInteger get(long j10, long j11, long j12) {
        return ULongIndexer.toBigInteger(this.buffer.get((int) index(j10, j11, j12)));
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer put(long j10, long j11, long j12, BigInteger bigInteger) {
        this.buffer.put((int) index(j10, j11, j12), ULongIndexer.fromBigInteger(bigInteger));
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public BigInteger get(long... jArr) {
        return ULongIndexer.toBigInteger(this.buffer.get((int) index(jArr)));
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer put(long[] jArr, BigInteger bigInteger) {
        this.buffer.put((int) index(jArr), ULongIndexer.fromBigInteger(bigInteger));
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer get(long[] jArr, BigInteger[] bigIntegerArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            bigIntegerArr[i10 + i12] = ULongIndexer.toBigInteger(this.buffer.get(((int) index(jArr)) + i12));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.ULongIndexer
    public ULongIndexer put(long[] jArr, BigInteger[] bigIntegerArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            this.buffer.put(((int) index(jArr)) + i12, ULongIndexer.fromBigInteger(bigIntegerArr[i10 + i12]));
        }
        return this;
    }
}
