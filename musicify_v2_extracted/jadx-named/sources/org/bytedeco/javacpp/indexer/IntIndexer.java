package org.bytedeco.javacpp.indexer;

import java.nio.IntBuffer;
import org.bytedeco.javacpp.IntPointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class IntIndexer extends Indexer {
    public static final int VALUE_BYTES = 4;

    public IntIndexer(Index index) {
        super(index);
    }

    public static IntIndexer create(int[] iArr) {
        return new IntArrayIndexer(iArr);
    }

    public abstract int get(long j10);

    public abstract int get(long j10, long j11);

    public abstract int get(long j10, long j11, long j12);

    public abstract int get(long... jArr);

    public abstract IntIndexer get(long j10, long j11, int[] iArr, int i10, int i11);

    public IntIndexer get(long j10, int[] iArr) {
        return get(j10, iArr, 0, iArr.length);
    }

    public abstract IntIndexer get(long j10, int[] iArr, int i10, int i11);

    public abstract IntIndexer get(long[] jArr, int[] iArr, int i10, int i11);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... jArr) {
        return get(jArr);
    }

    public abstract IntIndexer put(long j10, int i10);

    public abstract IntIndexer put(long j10, long j11, int i10);

    public abstract IntIndexer put(long j10, long j11, long j12, int i10);

    public abstract IntIndexer put(long j10, long j11, int[] iArr, int i10, int i11);

    public IntIndexer put(long j10, int... iArr) {
        return put(j10, iArr, 0, iArr.length);
    }

    public abstract IntIndexer put(long j10, int[] iArr, int i10, int i11);

    public abstract IntIndexer put(long[] jArr, int i10);

    public abstract IntIndexer put(long[] jArr, int[] iArr, int i10, int i11);

    public IntIndexer(long[] jArr, long[] jArr2) {
        super(jArr, jArr2);
    }

    public static IntIndexer create(IntBuffer intBuffer) {
        return new IntBufferIndexer(intBuffer);
    }

    public IntIndexer get(long j10, long j11, int[] iArr) {
        return get(j10, j11, iArr, 0, iArr.length);
    }

    public IntIndexer put(long j10, long j11, int... iArr) {
        return put(j10, j11, iArr, 0, iArr.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public IntIndexer putDouble(long[] jArr, double d10) {
        return put(jArr, (int) d10);
    }

    public static IntIndexer create(IntPointer intPointer) {
        return new IntRawIndexer(intPointer);
    }

    public IntIndexer get(long[] jArr, int[] iArr) {
        return get(jArr, iArr, 0, iArr.length);
    }

    public IntIndexer put(long[] jArr, int... iArr) {
        return put(jArr, iArr, 0, iArr.length);
    }

    public static IntIndexer create(int[] iArr, Index index) {
        return new IntArrayIndexer(iArr, index);
    }

    public static IntIndexer create(IntBuffer intBuffer, Index index) {
        return new IntBufferIndexer(intBuffer, index);
    }

    public static IntIndexer create(IntPointer intPointer, Index index) {
        return new IntRawIndexer(intPointer, index);
    }

    public static IntIndexer create(int[] iArr, long... jArr) {
        return new IntArrayIndexer(iArr, jArr);
    }

    public static IntIndexer create(IntBuffer intBuffer, long... jArr) {
        return new IntBufferIndexer(intBuffer, jArr);
    }

    public static IntIndexer create(IntPointer intPointer, long... jArr) {
        return new IntRawIndexer(intPointer, jArr);
    }

    public static IntIndexer create(int[] iArr, long[] jArr, long[] jArr2) {
        return new IntArrayIndexer(iArr, jArr, jArr2);
    }

    public static IntIndexer create(IntBuffer intBuffer, long[] jArr, long[] jArr2) {
        return new IntBufferIndexer(intBuffer, jArr, jArr2);
    }

    public static IntIndexer create(IntPointer intPointer, long[] jArr, long[] jArr2) {
        return new IntRawIndexer(intPointer, jArr, jArr2);
    }

    public static IntIndexer create(IntPointer intPointer, long[] jArr, long[] jArr2, boolean z10) {
        return create(intPointer, Index.create(jArr, jArr2), z10);
    }

    public static IntIndexer create(final IntPointer intPointer, Index index, boolean z10) {
        if (z10) {
            return Raw.getInstance() != null ? new IntRawIndexer(intPointer, index) : new IntBufferIndexer(intPointer.asBuffer(), index);
        }
        final long jPosition = intPointer.position();
        int[] iArr = new int[(int) Math.min(intPointer.limit() - jPosition, 2147483647L)];
        intPointer.get(iArr);
        return new IntArrayIndexer(iArr, index) { // from class: org.bytedeco.javacpp.indexer.IntIndexer.1
            @Override // org.bytedeco.javacpp.indexer.IntArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                intPointer.position(jPosition).put(this.array);
                super.release();
            }
        };
    }
}
