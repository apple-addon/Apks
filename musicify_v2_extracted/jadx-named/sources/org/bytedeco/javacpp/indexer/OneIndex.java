package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class OneIndex extends Index {
    public OneIndex(long j10) {
        super(j10);
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long j10) {
        return j10;
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long j10, long j11) {
        throw new UnsupportedOperationException();
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long j10, long j11, long j12) {
        throw new UnsupportedOperationException();
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long... jArr) {
        if (jArr.length == 1) {
            return jArr[0];
        }
        throw new UnsupportedOperationException();
    }
}
