package org.bytedeco.javacpp.indexer;

import java.nio.Buffer;
import org.bytedeco.javacpp.Pointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Indexer implements AutoCloseable {
    protected final Index index;
    protected Indexable indexable;

    @Deprecated
    protected long[] sizes;

    @Deprecated
    protected long[] strides;

    public Indexer(Index index) {
        this.index = index;
        this.sizes = index.sizes();
        if (index instanceof StrideIndex) {
            this.strides = ((StrideIndex) index).strides();
        }
    }

    public static final long checkIndex(long j10, long j11) {
        if (j10 < 0 || j10 >= j11) {
            throw new IndexOutOfBoundsException(Long.toString(j10));
        }
        return j10;
    }

    public Object array() {
        return null;
    }

    public Buffer buffer() {
        return null;
    }

    @Deprecated
    public long channels() {
        long[] jArr = this.sizes;
        if (jArr.length <= 2 || jArr.length >= 4) {
            return -1L;
        }
        return jArr[2];
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        release();
    }

    @Deprecated
    public long cols() {
        long[] jArr = this.sizes;
        if (jArr.length <= 1 || jArr.length >= 4) {
            return -1L;
        }
        return jArr[1];
    }

    public abstract double getDouble(long... jArr);

    @Deprecated
    public long height() {
        long[] jArr = this.sizes;
        if (jArr.length <= 0 || jArr.length >= 4) {
            return -1L;
        }
        return jArr[0];
    }

    public long index(long j10) {
        return this.index.index(j10);
    }

    public Indexable indexable() {
        return this.indexable;
    }

    public Pointer pointer() {
        return null;
    }

    public abstract Indexer putDouble(long[] jArr, double d10);

    public int rank() {
        return this.index.rank();
    }

    public abstract <I extends Indexer> I reindex(Index index);

    public abstract void release();

    @Deprecated
    public long rows() {
        long[] jArr = this.sizes;
        if (jArr.length <= 0 || jArr.length >= 4) {
            return -1L;
        }
        return jArr[0];
    }

    public long size(int i10) {
        return this.index.size(i10);
    }

    public long[] sizes() {
        return this.index.sizes();
    }

    @Deprecated
    public long stride(int i10) {
        long[] jArr = this.strides;
        if (jArr != null) {
            return jArr[i10];
        }
        return -1L;
    }

    @Deprecated
    public long[] strides() {
        return this.strides;
    }

    public String toString() {
        int i10;
        char c10 = 2;
        char c11 = 1;
        long[] jArr = this.sizes;
        int i11 = 0;
        long j10 = 1;
        long j11 = jArr.length > 0 ? jArr[0] : 1L;
        long j12 = jArr.length > 1 ? jArr[1] : 1L;
        long j13 = jArr.length > 2 ? jArr[2] : 1L;
        StringBuilder sb2 = new StringBuilder(j11 > 1 ? "\n[ " : "[ ");
        int i12 = 0;
        while (true) {
            long j14 = i12;
            if (j14 >= j11) {
                sb2.append(" ]");
                return sb2.toString();
            }
            char c12 = c10;
            char c13 = c11;
            long j15 = j13;
            int i13 = i11;
            while (true) {
                long j16 = i13;
                if (j16 >= j12) {
                    break;
                }
                int i14 = i11;
                if (j15 > j10) {
                    sb2.append("(");
                }
                long j17 = j10;
                int i15 = i14;
                while (true) {
                    long j18 = i15;
                    i10 = i13;
                    if (j18 >= j15) {
                        break;
                    }
                    long j19 = j16;
                    long[] jArr2 = new long[3];
                    jArr2[i14] = j14;
                    jArr2[c13] = j19;
                    jArr2[c12] = j18;
                    sb2.append((float) getDouble(jArr2));
                    if (j18 < j15 - j17) {
                        sb2.append(", ");
                    }
                    i15++;
                    i13 = i10;
                    j16 = j19;
                }
                long j20 = j16;
                if (j15 > j10) {
                    sb2.append(")");
                }
                if (j20 < j12 - j17) {
                    sb2.append(", ");
                }
                i13 = i10 + 1;
                i11 = i14;
                j10 = j17;
            }
            int i16 = i11;
            long j21 = j10;
            if (j14 < j11 - j21) {
                sb2.append("\n  ");
            }
            i12++;
            c10 = c12;
            c11 = c13;
            j13 = j15;
            i11 = i16;
            j10 = j21;
        }
    }

    @Deprecated
    public long width() {
        long[] jArr = this.sizes;
        if (jArr.length <= 1 || jArr.length >= 4) {
            return -1L;
        }
        return jArr[1];
    }

    @Deprecated
    public static long[] strides(long... jArr) {
        return StrideIndex.defaultStrides(jArr);
    }

    public long index(long j10, long j11) {
        return this.index.index(j10, j11);
    }

    public Indexer indexable(Indexable indexable) {
        this.indexable = indexable;
        return this;
    }

    public long index(long j10, long j11, long j12) {
        return this.index.index(j10, j11, j12);
    }

    public long index(long... jArr) {
        return this.index.index(jArr);
    }

    public Indexer(long[] jArr, long[] jArr2) {
        this(Index.create(jArr, jArr2));
    }
}
