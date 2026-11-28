package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CacheUtil {
    public static final int DEFAULT_BUFFER_SIZE_BYTES = 131072;
    public static final com.google.android.exoplayer2.upstream.cache.CacheKeyFactory DEFAULT_CACHE_KEY_FACTORY = null;

    /* JADX INFO: compiled from: MusicApp */
    public interface ProgressListener {
        void onProgress(long r1, long r3, long r5);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class ProgressNotifier {
        private long bytesCached;
        private final com.google.android.exoplayer2.upstream.cache.CacheUtil.ProgressListener listener;
        private long requestLength;

        public ProgressNotifier(com.google.android.exoplayer2.upstream.cache.CacheUtil.ProgressListener r1) {
                r0 = this;
                r0.<init>()
                r0.listener = r1
                return
        }

        public void init(long r8, long r10) {
                r7 = this;
                r7.requestLength = r8
                r7.bytesCached = r10
                com.google.android.exoplayer2.upstream.cache.CacheUtil$ProgressListener r0 = r7.listener
                r5 = 0
                r1 = r8
                r3 = r10
                r0.onProgress(r1, r3, r5)
                return
        }

        public void onBytesCached(long r10) {
                r9 = this;
                long r0 = r9.bytesCached
                long r5 = r0 + r10
                r9.bytesCached = r5
                com.google.android.exoplayer2.upstream.cache.CacheUtil$ProgressListener r2 = r9.listener
                long r3 = r9.requestLength
                r7 = r10
                r2.onProgress(r3, r5, r7)
                return
        }

        public void onRequestLengthResolved(long r9) {
                r8 = this;
                long r0 = r8.requestLength
                r2 = -1
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L18
                int r0 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
                if (r0 == 0) goto L18
                r8.requestLength = r9
                com.google.android.exoplayer2.upstream.cache.CacheUtil$ProgressListener r1 = r8.listener
                long r4 = r8.bytesCached
                r6 = 0
                r2 = r9
                r1.onProgress(r2, r4, r6)
            L18:
                return
        }
    }

    static {
            J3.B r0 = new J3.B
            r0.<init>()
            com.google.android.exoplayer2.upstream.cache.CacheUtil.DEFAULT_CACHE_KEY_FACTORY = r0
            return
    }

    private CacheUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ java.lang.String a(com.google.android.exoplayer2.upstream.DataSpec r0) {
            java.lang.String r0 = lambda$static$0(r0)
            return r0
    }

    private static java.lang.String buildCacheKey(com.google.android.exoplayer2.upstream.DataSpec r0, com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r1) {
            if (r1 == 0) goto L3
            goto L5
        L3:
            com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r1 = com.google.android.exoplayer2.upstream.cache.CacheUtil.DEFAULT_CACHE_KEY_FACTORY
        L5:
            java.lang.String r0 = r1.buildCacheKey(r0)
            return r0
    }

    public static void cache(com.google.android.exoplayer2.upstream.DataSpec r10, com.google.android.exoplayer2.upstream.cache.Cache r11, com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r12, com.google.android.exoplayer2.upstream.DataSource r13, com.google.android.exoplayer2.upstream.cache.CacheUtil.ProgressListener r14, java.util.concurrent.atomic.AtomicBoolean r15) throws java.io.IOException, java.lang.InterruptedException {
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r3 = new com.google.android.exoplayer2.upstream.cache.CacheDataSource
            r3.<init>(r11, r13)
            r13 = 131072(0x20000, float:1.83671E-40)
            byte[] r4 = new byte[r13]
            r6 = 0
            r9 = 0
            r5 = 0
            r0 = r10
            r1 = r11
            r2 = r12
            r7 = r14
            r8 = r15
            cache(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static void cache(com.google.android.exoplayer2.upstream.DataSpec r22, com.google.android.exoplayer2.upstream.cache.Cache r23, com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r24, com.google.android.exoplayer2.upstream.cache.CacheDataSource r25, byte[] r26, com.google.android.exoplayer2.util.PriorityTaskManager r27, int r28, com.google.android.exoplayer2.upstream.cache.CacheUtil.ProgressListener r29, java.util.concurrent.atomic.AtomicBoolean r30, boolean r31) throws java.io.IOException, java.lang.InterruptedException {
            r0 = r22
            r1 = r29
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r25)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r26)
            r2 = r24
            java.lang.String r3 = buildCacheKey(r0, r2)
            if (r1 == 0) goto L3b
            com.google.android.exoplayer2.upstream.cache.CacheUtil$ProgressNotifier r4 = new com.google.android.exoplayer2.upstream.cache.CacheUtil$ProgressNotifier
            r4.<init>(r1)
            android.util.Pair r1 = getCached(r22, r23, r24)
            java.lang.Object r2 = r1.first
            java.lang.Long r2 = (java.lang.Long) r2
            long r5 = r2.longValue()
            java.lang.Object r2 = r1.second
            java.lang.Long r2 = (java.lang.Long) r2
            long r7 = r2.longValue()
            r4.init(r5, r7)
            java.lang.Object r1 = r1.first
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            r9 = r4
            r4 = r1
            r1 = r23
            goto L43
        L3b:
            r1 = r23
            long r4 = getRequestLength(r0, r1, r3)
            r2 = 0
            r9 = r2
        L43:
            long r6 = r0.absoluteStreamPosition
            r12 = -1
            int r2 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            r14 = 0
            r15 = 1
            if (r2 != 0) goto L50
            r16 = r15
            goto L52
        L50:
            r16 = r14
        L52:
            r17 = r4
        L54:
            r10 = 0
            int r2 = (r17 > r10 ? 1 : (r17 == r10 ? 0 : -1))
            if (r2 == 0) goto Lb7
            throwExceptionIfInterruptedOrCancelled(r30)
            r19 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r2 = r3
            r3 = r6
            if (r16 == 0) goto L69
            r5 = r19
            goto L6b
        L69:
            r5 = r17
        L6b:
            long r5 = r1.getCachedLength(r2, r3, r5)
            r21 = r2
            r1 = r3
            int r3 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r3 <= 0) goto L77
            goto La9
        L77:
            long r3 = -r5
            int r5 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
            if (r5 != 0) goto L7f
            r5 = r3
            r3 = r12
            goto L80
        L7f:
            r5 = r3
        L80:
            int r7 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r7 != 0) goto L92
            r10 = r15
        L85:
            r7 = r27
            r8 = r28
            r11 = r30
            r19 = r5
            r5 = r25
            r6 = r26
            goto L94
        L92:
            r10 = r14
            goto L85
        L94:
            long r3 = readAndDiscard(r0, r1, r3, r5, r6, r7, r8, r9, r10, r11)
            int r0 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
            if (r0 >= 0) goto La7
            if (r31 == 0) goto Lb7
            if (r16 == 0) goto La1
            goto Lb7
        La1:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        La7:
            r5 = r19
        La9:
            long r0 = r1 + r5
            if (r16 != 0) goto Laf
            long r17 = r17 - r5
        Laf:
            r6 = r0
            r3 = r21
            r0 = r22
            r1 = r23
            goto L54
        Lb7:
            return
    }

    public static java.lang.String generateKey(android.net.Uri r0) {
            java.lang.String r0 = r0.toString()
            return r0
    }

    public static android.util.Pair<java.lang.Long, java.lang.Long> getCached(com.google.android.exoplayer2.upstream.DataSpec r17, com.google.android.exoplayer2.upstream.cache.Cache r18, com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r19) {
            r0 = r17
            r1 = r19
            java.lang.String r1 = buildCacheKey(r0, r1)
            long r2 = r0.absoluteStreamPosition
            r4 = r18
            long r6 = getRequestLength(r0, r4, r1)
            r8 = 0
            r10 = r6
            r12 = r8
        L14:
            int r0 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r0 == 0) goto L3f
            r14 = -1
            int r14 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            r15 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r0 = r4
            if (r14 == 0) goto L26
            r4 = r10
            goto L27
        L26:
            r4 = r15
        L27:
            long r4 = r0.getCachedLength(r1, r2, r4)
            int r0 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r0 <= 0) goto L31
            long r12 = r12 + r4
            goto L37
        L31:
            long r4 = -r4
            int r0 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            if (r0 != 0) goto L37
            goto L3f
        L37:
            long r2 = r2 + r4
            if (r14 != 0) goto L3b
            r4 = r8
        L3b:
            long r10 = r10 - r4
            r4 = r18
            goto L14
        L3f:
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            java.lang.Long r1 = java.lang.Long.valueOf(r12)
            android.util.Pair r0 = android.util.Pair.create(r0, r1)
            return r0
    }

    private static long getRequestLength(com.google.android.exoplayer2.upstream.DataSpec r5, com.google.android.exoplayer2.upstream.cache.Cache r6, java.lang.String r7) {
            long r0 = r5.length
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L9
            return r0
        L9:
            com.google.android.exoplayer2.upstream.cache.ContentMetadata r6 = r6.getContentMetadata(r7)
            long r6 = com.google.android.exoplayer2.upstream.cache.ContentMetadata.getContentLength(r6)
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 != 0) goto L16
            return r2
        L16:
            long r0 = r5.absoluteStreamPosition
            long r6 = r6 - r0
            return r6
    }

    public static boolean isCausedByPositionOutOfRange(java.io.IOException r1) {
        L0:
            if (r1 == 0) goto L14
            boolean r0 = r1 instanceof com.google.android.exoplayer2.upstream.DataSourceException
            if (r0 == 0) goto Lf
            r0 = r1
            com.google.android.exoplayer2.upstream.DataSourceException r0 = (com.google.android.exoplayer2.upstream.DataSourceException) r0
            int r0 = r0.reason
            if (r0 != 0) goto Lf
            r1 = 1
            return r1
        Lf:
            java.lang.Throwable r1 = r1.getCause()
            goto L0
        L14:
            r1 = 0
            return r1
    }

    private static /* synthetic */ java.lang.String lambda$static$0(com.google.android.exoplayer2.upstream.DataSpec r1) {
            java.lang.String r0 = r1.key
            if (r0 == 0) goto L5
            return r0
        L5:
            android.net.Uri r1 = r1.uri
            java.lang.String r1 = generateKey(r1)
            return r1
    }

    private static long readAndDiscard(com.google.android.exoplayer2.upstream.DataSpec r16, long r17, long r19, com.google.android.exoplayer2.upstream.DataSource r21, byte[] r22, com.google.android.exoplayer2.util.PriorityTaskManager r23, int r24, com.google.android.exoplayer2.upstream.cache.CacheUtil.ProgressNotifier r25, boolean r26, java.util.concurrent.atomic.AtomicBoolean r27) throws java.io.IOException, java.lang.InterruptedException {
            r1 = r16
            r2 = r21
            r3 = r22
            r4 = r25
            long r5 = r1.absoluteStreamPosition
            long r5 = r17 - r5
            r7 = -1
            int r0 = (r19 > r7 ? 1 : (r19 == r7 ? 0 : -1))
            if (r0 == 0) goto L15
            long r9 = r5 + r19
            goto L16
        L15:
            r9 = r7
        L16:
            r11 = r5
        L17:
            if (r23 == 0) goto L1c
            r23.proceed(r24)
        L1c:
            throwExceptionIfInterruptedOrCancelled(r27)
            int r13 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r13 == 0) goto L3f
            long r14 = r9 - r11
            com.google.android.exoplayer2.upstream.DataSpec r0 = r1.subrange(r11, r14)     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L31
            long r14 = r2.open(r0)     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L31
            r0 = 1
            goto L41
        L2f:
            r0 = move-exception
            goto L84
        L31:
            r0 = move-exception
            if (r26 == 0) goto L3e
            boolean r14 = isCausedByPositionOutOfRange(r0)     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
            if (r14 == 0) goto L3e
            com.google.android.exoplayer2.util.Util.closeQuietly(r2)     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
            goto L3f
        L3e:
            throw r0     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
        L3f:
            r14 = r7
            r0 = 0
        L41:
            if (r0 != 0) goto L4b
            com.google.android.exoplayer2.upstream.DataSpec r0 = r1.subrange(r11, r7)     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
            long r14 = r2.open(r0)     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
        L4b:
            if (r26 == 0) goto L57
            if (r4 == 0) goto L57
            int r0 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r0 == 0) goto L57
            long r14 = r14 + r11
            r4.onRequestLengthResolved(r14)     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
        L57:
            int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r0 == 0) goto L8e
            throwExceptionIfInterruptedOrCancelled(r27)     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
            if (r13 == 0) goto L6b
            int r0 = r3.length     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
            long r14 = (long) r0     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
            long r7 = r9 - r11
            long r7 = java.lang.Math.min(r14, r7)     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
            int r0 = (int) r7     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
        L69:
            r7 = 0
            goto L6d
        L6b:
            int r0 = r3.length     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
            goto L69
        L6d:
            int r0 = r2.read(r3, r7, r0)     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
            r8 = -1
            if (r0 != r8) goto L7a
            if (r4 == 0) goto L8e
            r4.onRequestLengthResolved(r11)     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
            goto L8e
        L7a:
            long r14 = (long) r0     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
            long r11 = r11 + r14
            if (r4 == 0) goto L81
            r4.onBytesCached(r14)     // Catch: java.lang.Throwable -> L2f com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L88
        L81:
            r7 = -1
            goto L57
        L84:
            com.google.android.exoplayer2.util.Util.closeQuietly(r2)
            throw r0
        L88:
            com.google.android.exoplayer2.util.Util.closeQuietly(r2)
            r7 = -1
            goto L17
        L8e:
            long r11 = r11 - r5
            com.google.android.exoplayer2.util.Util.closeQuietly(r2)
            return r11
    }

    public static void remove(com.google.android.exoplayer2.upstream.DataSpec r0, com.google.android.exoplayer2.upstream.cache.Cache r1, com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r2) {
            java.lang.String r0 = buildCacheKey(r0, r2)
            remove(r1, r0)
            return
    }

    public static void remove(com.google.android.exoplayer2.upstream.cache.Cache r1, java.lang.String r2) {
            java.util.NavigableSet r2 = r1.getCachedSpans(r2)
            java.util.Iterator r2 = r2.iterator()
        L8:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r2.next()
            com.google.android.exoplayer2.upstream.cache.CacheSpan r0 = (com.google.android.exoplayer2.upstream.cache.CacheSpan) r0
            r1.removeSpan(r0)     // Catch: com.google.android.exoplayer2.upstream.cache.Cache.CacheException -> L8
            goto L8
        L18:
            return
    }

    private static void throwExceptionIfInterruptedOrCancelled(java.util.concurrent.atomic.AtomicBoolean r1) throws java.lang.InterruptedException {
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto Lf
            if (r1 == 0) goto Le
            boolean r1 = r1.get()
            if (r1 != 0) goto Lf
        Le:
            return
        Lf:
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
    }
}
