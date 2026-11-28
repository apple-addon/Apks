package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class OneIndex extends org.bytedeco.javacpp.indexer.Index {
    public OneIndex(long r3) {
            r2 = this;
            r0 = 1
            long[] r0 = new long[r0]
            r1 = 0
            r0[r1] = r3
            r2.<init>(r0)
            return
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long r1) {
            r0 = this;
            return r1
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long r1, long r3) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long r1, long r3, long r5) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // org.bytedeco.javacpp.indexer.Index
    public long index(long... r2) {
            r1 = this;
            int r1 = r2.length
            r0 = 1
            if (r1 != r0) goto L8
            r1 = 0
            r1 = r2[r1]
            return r1
        L8:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            r1.<init>()
            throw r1
    }
}
