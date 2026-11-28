package org.bytedeco.javacpp.indexer;

import java.nio.Buffer;
import java.nio.IntBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class UIntBufferIndexer extends UIntIndexer {
    protected IntBuffer buffer;

    public UIntBufferIndexer(IntBuffer intBuffer) {
        this(intBuffer, Index.create(intBuffer.limit()));
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public Buffer buffer() {
        return this.buffer;
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public long get(long j10) {
        return ((long) this.buffer.get((int) index(j10))) & 4294967295L;
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public UIntIndexer put(long j10, long j11) {
        this.buffer.put((int) index(j10), (int) j11);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public void release() {
        this.buffer = null;
    }

    public UIntBufferIndexer(IntBuffer intBuffer, long... jArr) {
        this(intBuffer, Index.create(jArr));
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public UIntIndexer get(long j10, long[] jArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            jArr[i10 + i12] = ((long) this.buffer.get(((int) index(j10)) + i12)) & 4294967295L;
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public UIntIndexer put(long j10, long[] jArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            this.buffer.put(((int) index(j10)) + i12, (int) jArr[i10 + i12]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public UIntIndexer reindex(Index index) {
        return new UIntBufferIndexer(this.buffer, index);
    }

    public UIntBufferIndexer(IntBuffer intBuffer, long[] jArr, long[] jArr2) {
        this(intBuffer, Index.create(jArr, jArr2));
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public long get(long j10, long j11) {
        return ((long) this.buffer.get((int) index(j10, j11))) & 4294967295L;
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public UIntIndexer put(long j10, long j11, long j12) {
        this.buffer.put((int) index(j10, j11), (int) j12);
        return this;
    }

    public UIntBufferIndexer(IntBuffer intBuffer, Index index) {
        super(index);
        this.buffer = intBuffer;
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public UIntIndexer get(long j10, long j11, long[] jArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            jArr[i10 + i12] = ((long) this.buffer.get(((int) index(j10, j11)) + i12)) & 4294967295L;
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public UIntIndexer put(long j10, long j11, long[] jArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            this.buffer.put(((int) index(j10, j11)) + i12, (int) jArr[i10 + i12]);
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public long get(long j10, long j11, long j12) {
        return ((long) this.buffer.get((int) index(j10, j11, j12))) & 4294967295L;
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public UIntIndexer put(long j10, long j11, long j12, long j13) {
        this.buffer.put((int) index(j10, j11, j12), (int) j13);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public long get(long... jArr) {
        return ((long) this.buffer.get((int) index(jArr))) & 4294967295L;
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public UIntIndexer put(long[] jArr, long j10) {
        this.buffer.put((int) index(jArr), (int) j10);
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public UIntIndexer get(long[] jArr, long[] jArr2, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            jArr2[i10 + i12] = ((long) this.buffer.get(((int) index(jArr)) + i12)) & 4294967295L;
        }
        return this;
    }

    @Override // org.bytedeco.javacpp.indexer.UIntIndexer
    public UIntIndexer put(long[] jArr, long[] jArr2, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            this.buffer.put(((int) index(jArr)) + i12, (int) jArr2[i10 + i12]);
        }
        return this;
    }
}
