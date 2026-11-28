package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Index {
    protected final long[] sizes;

    public Index(long... jArr) {
        this.sizes = jArr;
    }

    public static Index create(long j10) {
        return new OneIndex(j10);
    }

    public long index(long j10) {
        return index(j10);
    }

    public abstract long index(long... jArr);

    public int rank() {
        return this.sizes.length;
    }

    public long size(int i10) {
        return this.sizes[i10];
    }

    public long[] sizes() {
        return this.sizes;
    }

    public static Index create(long... jArr) {
        return new StrideIndex(jArr);
    }

    public long index(long j10, long j11) {
        return index(j10, j11);
    }

    public static Index create(long[] jArr, long[] jArr2) {
        return new StrideIndex(jArr, jArr2);
    }

    public long index(long j10, long j11, long j12) {
        return index(j10, j11, j12);
    }

    public static Index create(long[] jArr, long[] jArr2, long[] jArr3, long[] jArr4, long[] jArr5) {
        return new HyperslabIndex(jArr, jArr2, jArr3, jArr4, jArr5);
    }

    public static Index create(long[] jArr, long[] jArr2, long[] jArr3, long[] jArr4, long[] jArr5, long[] jArr6) {
        return new HyperslabIndex(jArr, jArr2, jArr3, jArr4, jArr5, jArr6);
    }
}
