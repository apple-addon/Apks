package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CacheDataSink implements com.google.android.exoplayer2.upstream.DataSink {
    public static final int DEFAULT_BUFFER_SIZE = 20480;
    public static final long DEFAULT_FRAGMENT_SIZE = 5242880;
    private static final long MIN_RECOMMENDED_FRAGMENT_SIZE = 2097152;
    private static final java.lang.String TAG = "CacheDataSink";
    private final int bufferSize;
    private com.google.android.exoplayer2.util.ReusableBufferedOutputStream bufferedOutputStream;
    private final com.google.android.exoplayer2.upstream.cache.Cache cache;
    private com.google.android.exoplayer2.upstream.DataSpec dataSpec;
    private long dataSpecBytesWritten;
    private long dataSpecFragmentSize;
    private java.io.File file;
    private final long fragmentSize;
    private java.io.OutputStream outputStream;
    private long outputStreamBytesWritten;

    /* JADX INFO: compiled from: MusicApp */
    public static class CacheDataSinkException extends com.google.android.exoplayer2.upstream.cache.Cache.CacheException {
        public CacheDataSinkException(java.io.IOException r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    public CacheDataSink(com.google.android.exoplayer2.upstream.cache.Cache r2, long r3) {
            r1 = this;
            r0 = 20480(0x5000, float:2.8699E-41)
            r1.<init>(r2, r3, r0)
            return
    }

    public CacheDataSink(com.google.android.exoplayer2.upstream.cache.Cache r5, long r6, int r8) {
            r4 = this;
            r4.<init>()
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r1 = -1
            if (r0 > 0) goto L12
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 != 0) goto L10
            goto L12
        L10:
            r0 = 0
            goto L13
        L12:
            r0 = 1
        L13:
            java.lang.String r3 = "fragmentSize must be positive or C.LENGTH_UNSET."
            com.google.android.exoplayer2.util.Assertions.checkState(r0, r3)
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 == 0) goto L2a
            r1 = 2097152(0x200000, double:1.036131E-317)
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 >= 0) goto L2a
            java.lang.String r1 = "CacheDataSink"
            java.lang.String r2 = "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance."
            com.google.android.exoplayer2.util.Log.w(r1, r2)
        L2a:
            java.lang.Object r5 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r5)
            com.google.android.exoplayer2.upstream.cache.Cache r5 = (com.google.android.exoplayer2.upstream.cache.Cache) r5
            r4.cache = r5
            if (r0 != 0) goto L39
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L39:
            r4.fragmentSize = r6
            r4.bufferSize = r8
            return
    }

    private void closeCurrentOutputStream() throws java.io.IOException {
            r4 = this;
            java.io.OutputStream r0 = r4.outputStream
            if (r0 != 0) goto L5
            return
        L5:
            r1 = 0
            r0.flush()     // Catch: java.lang.Throwable -> L1c
            java.io.OutputStream r0 = r4.outputStream
            com.google.android.exoplayer2.util.Util.closeQuietly(r0)
            r4.outputStream = r1
            java.io.File r0 = r4.file
            r4.file = r1
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r4.cache
            long r2 = r4.outputStreamBytesWritten
            r1.commitFile(r0, r2)
            return
        L1c:
            r0 = move-exception
            java.io.OutputStream r2 = r4.outputStream
            com.google.android.exoplayer2.util.Util.closeQuietly(r2)
            r4.outputStream = r1
            java.io.File r2 = r4.file
            r4.file = r1
            r2.delete()
            throw r0
    }

    private void openNextOutputStream() throws java.io.IOException {
            r10 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = r10.dataSpec
            long r0 = r0.length
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Lc
        La:
            r8 = r2
            goto L16
        Lc:
            long r2 = r10.dataSpecBytesWritten
            long r0 = r0 - r2
            long r2 = r10.dataSpecFragmentSize
            long r2 = java.lang.Math.min(r0, r2)
            goto La
        L16:
            com.google.android.exoplayer2.upstream.cache.Cache r4 = r10.cache
            com.google.android.exoplayer2.upstream.DataSpec r0 = r10.dataSpec
            java.lang.String r5 = r0.key
            long r0 = r0.absoluteStreamPosition
            long r2 = r10.dataSpecBytesWritten
            long r6 = r0 + r2
            java.io.File r0 = r4.startFile(r5, r6, r8)
            r10.file = r0
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            java.io.File r1 = r10.file
            r0.<init>(r1)
            int r1 = r10.bufferSize
            if (r1 <= 0) goto L49
            com.google.android.exoplayer2.util.ReusableBufferedOutputStream r1 = r10.bufferedOutputStream
            if (r1 != 0) goto L41
            com.google.android.exoplayer2.util.ReusableBufferedOutputStream r1 = new com.google.android.exoplayer2.util.ReusableBufferedOutputStream
            int r2 = r10.bufferSize
            r1.<init>(r0, r2)
            r10.bufferedOutputStream = r1
            goto L44
        L41:
            r1.reset(r0)
        L44:
            com.google.android.exoplayer2.util.ReusableBufferedOutputStream r0 = r10.bufferedOutputStream
            r10.outputStream = r0
            goto L4b
        L49:
            r10.outputStream = r0
        L4b:
            r0 = 0
            r10.outputStreamBytesWritten = r0
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void close() throws com.google.android.exoplayer2.upstream.cache.CacheDataSink.CacheDataSinkException {
            r1 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = r1.dataSpec
            if (r0 != 0) goto L5
            return
        L5:
            r1.closeCurrentOutputStream()     // Catch: java.io.IOException -> L9
            return
        L9:
            r1 = move-exception
            com.google.android.exoplayer2.upstream.cache.CacheDataSink$CacheDataSinkException r0 = new com.google.android.exoplayer2.upstream.cache.CacheDataSink$CacheDataSinkException
            r0.<init>(r1)
            throw r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void open(com.google.android.exoplayer2.upstream.DataSpec r5) throws com.google.android.exoplayer2.upstream.cache.CacheDataSink.CacheDataSinkException {
            r4 = this;
            long r0 = r5.length
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L13
            r0 = 2
            boolean r0 = r5.isFlagSet(r0)
            if (r0 == 0) goto L13
            r5 = 0
            r4.dataSpec = r5
            return
        L13:
            r4.dataSpec = r5
            r0 = 4
            boolean r5 = r5.isFlagSet(r0)
            if (r5 == 0) goto L1f
            long r0 = r4.fragmentSize
            goto L24
        L1f:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L24:
            r4.dataSpecFragmentSize = r0
            r0 = 0
            r4.dataSpecBytesWritten = r0
            r4.openNextOutputStream()     // Catch: java.io.IOException -> L2e
            return
        L2e:
            r4 = move-exception
            com.google.android.exoplayer2.upstream.cache.CacheDataSink$CacheDataSinkException r5 = new com.google.android.exoplayer2.upstream.cache.CacheDataSink$CacheDataSinkException
            r5.<init>(r4)
            throw r5
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void write(byte[] r8, int r9, int r10) throws com.google.android.exoplayer2.upstream.cache.CacheDataSink.CacheDataSinkException {
            r7 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = r7.dataSpec
            if (r0 != 0) goto L5
            goto L3e
        L5:
            r0 = 0
        L6:
            if (r0 >= r10) goto L3e
            long r1 = r7.outputStreamBytesWritten     // Catch: java.io.IOException -> L37
            long r3 = r7.dataSpecFragmentSize     // Catch: java.io.IOException -> L37
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L16
            r7.closeCurrentOutputStream()     // Catch: java.io.IOException -> L37
            r7.openNextOutputStream()     // Catch: java.io.IOException -> L37
        L16:
            int r1 = r10 - r0
            long r1 = (long) r1     // Catch: java.io.IOException -> L37
            long r3 = r7.dataSpecFragmentSize     // Catch: java.io.IOException -> L37
            long r5 = r7.outputStreamBytesWritten     // Catch: java.io.IOException -> L37
            long r3 = r3 - r5
            long r1 = java.lang.Math.min(r1, r3)     // Catch: java.io.IOException -> L37
            int r1 = (int) r1     // Catch: java.io.IOException -> L37
            java.io.OutputStream r2 = r7.outputStream     // Catch: java.io.IOException -> L37
            int r3 = r9 + r0
            r2.write(r8, r3, r1)     // Catch: java.io.IOException -> L37
            int r0 = r0 + r1
            long r2 = r7.outputStreamBytesWritten     // Catch: java.io.IOException -> L37
            long r4 = (long) r1     // Catch: java.io.IOException -> L37
            long r2 = r2 + r4
            r7.outputStreamBytesWritten = r2     // Catch: java.io.IOException -> L37
            long r1 = r7.dataSpecBytesWritten     // Catch: java.io.IOException -> L37
            long r1 = r1 + r4
            r7.dataSpecBytesWritten = r1     // Catch: java.io.IOException -> L37
            goto L6
        L37:
            r7 = move-exception
            com.google.android.exoplayer2.upstream.cache.CacheDataSink$CacheDataSinkException r8 = new com.google.android.exoplayer2.upstream.cache.CacheDataSink$CacheDataSinkException
            r8.<init>(r7)
            throw r8
        L3e:
            return
    }
}
