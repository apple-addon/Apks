package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class StrideIndex extends Index {
    protected final long[] strides;

    public StrideIndex(long... jArr) {
        this(jArr, defaultStrides(jArr));
    }

    public static long[] defaultStrides(long... jArr) {
        long[] jArr2 = new long[jArr.length];
        jArr2[jArr.length - 1] = 1;
        for (int length = jArr.length - 2; length >= 0; length--) {
            int i10 = length + 1;
            jArr2[length] = jArr2[i10] * jArr[i10];
        }
        return jArr2;
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long j10) {
        return j10 * this.strides[0];
    }

    public long[] strides() {
        return this.strides;
    }

    public StrideIndex(long[] jArr, long[] jArr2) {
        super(jArr);
        this.strides = jArr2;
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long j10, long j11) {
        long[] jArr = this.strides;
        return (j11 * jArr[1]) + (j10 * jArr[0]);
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long j10, long j11, long j12) {
        long[] jArr = this.strides;
        return (j12 * jArr[2]) + (j11 * jArr[1]) + (j10 * jArr[0]);
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long... jArr) {
        long j10 = 0;
        for (int i10 = 0; i10 < jArr.length; i10++) {
            long[] jArr2 = this.strides;
            if (i10 >= jArr2.length) {
                break;
            }
            j10 += jArr[i10] * jArr2[i10];
        }
        return j10;
    }
}
