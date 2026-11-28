package org.bytedeco.javacpp.indexer;

import org.bytedeco.javacpp.DoublePointer;
import org.bytedeco.javacpp.Pointer;
import p195J3.C2456G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DoubleRawIndexer extends DoubleIndexer {
    protected static final Raw RAW = Raw.getInstance();
    final long base;
    protected DoublePointer pointer;
    final long size;

    public DoubleRawIndexer(DoublePointer doublePointer) {
        this(doublePointer, Index.create(doublePointer.limit() - doublePointer.position()));
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public double get(long j10) {
        return getRaw(index(j10));
    }

    public double getRaw(long j10) {
        return RAW.getDouble(C2456G.m3867a(j10, this.size, 8L, this.base));
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public Pointer pointer() {
        return this.pointer;
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public DoubleIndexer put(long j10, double d10) {
        return putRaw(index(j10), d10);
    }

    public DoubleIndexer putRaw(long j10, double d10) {
        RAW.putDouble(C2456G.m3867a(j10, this.size, 8L, this.base), d10);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.pointer = null;
    }

    public DoubleRawIndexer(DoublePointer doublePointer, long... jArr) {
        this(doublePointer, Index.create(jArr));
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public DoubleIndexer get(long j10, double[] dArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            dArr[i10 + i12] = getRaw(index(j10) + ((long) i12));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public DoubleIndexer put(long j10, double[] dArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            putRaw(index(j10) + ((long) i12), dArr[i10 + i12]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public DoubleIndexer reindex(Index index) {
        return new DoubleRawIndexer(this.pointer, index);
    }

    public DoubleRawIndexer(DoublePointer doublePointer, long[] jArr, long[] jArr2) {
        this(doublePointer, Index.create(jArr, jArr2));
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public double get(long j10, long j11) {
        return getRaw(index(j10, j11));
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public DoubleIndexer put(long j10, long j11, double d10) {
        putRaw(index(j10, j11), d10);
        return this;
    }

    public DoubleRawIndexer(DoublePointer doublePointer, Index index) {
        super(index);
        this.pointer = doublePointer;
        this.base = (doublePointer.position() * 8) + doublePointer.address();
        this.size = doublePointer.limit() - doublePointer.position();
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public DoubleIndexer get(long j10, long j11, double[] dArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            dArr[i10 + i12] = getRaw(index(j10, j11) + ((long) i12));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public DoubleIndexer put(long j10, long j11, double[] dArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            putRaw(index(j10, j11) + ((long) i12), dArr[i10 + i12]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public double get(long j10, long j11, long j12) {
        return getRaw(index(j10, j11, j12));
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public DoubleIndexer put(long j10, long j11, long j12, double d10) {
        putRaw(index(j10, j11, j12), d10);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public double get(long... jArr) {
        return getRaw(index(jArr));
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public DoubleIndexer put(long[] jArr, double d10) {
        putRaw(index(jArr), d10);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public DoubleIndexer get(long[] jArr, double[] dArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            dArr[i10 + i12] = getRaw(index(jArr) + ((long) i12));
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.DoubleIndexer
    public DoubleIndexer put(long[] jArr, double[] dArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            putRaw(index(jArr) + ((long) i12), dArr[i10 + i12]);
        }
        return this;
    }
}
