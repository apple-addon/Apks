package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CacheDataSource implements com.google.android.exoplayer2.upstream.DataSource {
    public static final int CACHE_IGNORED_REASON_ERROR = 0;
    public static final int CACHE_IGNORED_REASON_UNSET_LENGTH = 1;
    private static final int CACHE_NOT_IGNORED = -1;
    public static final int FLAG_BLOCK_ON_CACHE = 1;
    public static final int FLAG_IGNORE_CACHE_FOR_UNSET_LENGTH_REQUESTS = 4;
    public static final int FLAG_IGNORE_CACHE_ON_ERROR = 2;
    private static final long MIN_READ_BEFORE_CHECKING_CACHE = 102400;
    private android.net.Uri actualUri;
    private final boolean blockOnCache;
    private long bytesRemaining;
    private final com.google.android.exoplayer2.upstream.cache.Cache cache;
    private final com.google.android.exoplayer2.upstream.cache.CacheKeyFactory cacheKeyFactory;
    private final com.google.android.exoplayer2.upstream.DataSource cacheReadDataSource;
    private final com.google.android.exoplayer2.upstream.DataSource cacheWriteDataSource;
    private long checkCachePosition;
    private com.google.android.exoplayer2.upstream.DataSource currentDataSource;
    private boolean currentDataSpecLengthUnset;
    private com.google.android.exoplayer2.upstream.cache.CacheSpan currentHoleSpan;
    private boolean currentRequestIgnoresCache;
    private final com.google.android.exoplayer2.upstream.cache.CacheDataSource.EventListener eventListener;
    private int flags;
    private byte[] httpBody;
    private int httpMethod;
    private java.util.Map<java.lang.String, java.lang.String> httpRequestHeaders;
    private final boolean ignoreCacheForUnsetLengthRequests;
    private final boolean ignoreCacheOnError;
    private java.lang.String key;
    private long readPosition;
    private boolean seenCacheError;
    private long totalCachedBytesRead;
    private final com.google.android.exoplayer2.upstream.DataSource upstreamDataSource;
    private android.net.Uri uri;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface CacheIgnoredReason {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface EventListener {
        void onCacheIgnored(int r1);

        void onCachedBytesRead(long r1, long r3);
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public CacheDataSource(com.google.android.exoplayer2.upstream.cache.Cache r2, com.google.android.exoplayer2.upstream.DataSource r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public CacheDataSource(com.google.android.exoplayer2.upstream.cache.Cache r8, com.google.android.exoplayer2.upstream.DataSource r9, int r10) {
            r7 = this;
            com.google.android.exoplayer2.upstream.FileDataSource r3 = new com.google.android.exoplayer2.upstream.FileDataSource
            r3.<init>()
            com.google.android.exoplayer2.upstream.cache.CacheDataSink r4 = new com.google.android.exoplayer2.upstream.cache.CacheDataSink
            r0 = 5242880(0x500000, double:2.590327E-317)
            r4.<init>(r8, r0)
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public CacheDataSource(com.google.android.exoplayer2.upstream.cache.Cache r9, com.google.android.exoplayer2.upstream.DataSource r10, com.google.android.exoplayer2.upstream.DataSource r11, com.google.android.exoplayer2.upstream.DataSink r12, int r13, com.google.android.exoplayer2.upstream.cache.CacheDataSource.EventListener r14) {
            r8 = this;
            r7 = 0
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public CacheDataSource(com.google.android.exoplayer2.upstream.cache.Cache r2, com.google.android.exoplayer2.upstream.DataSource r3, com.google.android.exoplayer2.upstream.DataSource r4, com.google.android.exoplayer2.upstream.DataSink r5, int r6, com.google.android.exoplayer2.upstream.cache.CacheDataSource.EventListener r7, com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r8) {
            r1 = this;
            r1.<init>()
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.httpRequestHeaders = r0
            r1.cache = r2
            r1.cacheReadDataSource = r4
            if (r8 == 0) goto Le
            goto L10
        Le:
            com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r8 = com.google.android.exoplayer2.upstream.cache.CacheUtil.DEFAULT_CACHE_KEY_FACTORY
        L10:
            r1.cacheKeyFactory = r8
            r2 = r6 & 1
            r4 = 0
            r8 = 1
            if (r2 == 0) goto L1a
            r2 = r8
            goto L1b
        L1a:
            r2 = r4
        L1b:
            r1.blockOnCache = r2
            r2 = r6 & 2
            if (r2 == 0) goto L23
            r2 = r8
            goto L24
        L23:
            r2 = r4
        L24:
            r1.ignoreCacheOnError = r2
            r2 = r6 & 4
            if (r2 == 0) goto L2b
            r4 = r8
        L2b:
            r1.ignoreCacheForUnsetLengthRequests = r4
            r1.upstreamDataSource = r3
            if (r5 == 0) goto L39
            com.google.android.exoplayer2.upstream.TeeDataSource r2 = new com.google.android.exoplayer2.upstream.TeeDataSource
            r2.<init>(r3, r5)
            r1.cacheWriteDataSource = r2
            goto L3c
        L39:
            r2 = 0
            r1.cacheWriteDataSource = r2
        L3c:
            r1.eventListener = r7
            return
    }

    private void closeCurrentSource() throws java.io.IOException {
            r4 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r4.currentDataSource
            if (r0 != 0) goto L5
            goto L19
        L5:
            r1 = 0
            r2 = 0
            r0.close()     // Catch: java.lang.Throwable -> L1a
            r4.currentDataSource = r2
            r4.currentDataSpecLengthUnset = r1
            com.google.android.exoplayer2.upstream.cache.CacheSpan r0 = r4.currentHoleSpan
            if (r0 == 0) goto L19
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r4.cache
            r1.releaseHoleSpan(r0)
            r4.currentHoleSpan = r2
        L19:
            return
        L1a:
            r0 = move-exception
            r4.currentDataSource = r2
            r4.currentDataSpecLengthUnset = r1
            com.google.android.exoplayer2.upstream.cache.CacheSpan r1 = r4.currentHoleSpan
            if (r1 == 0) goto L2a
            com.google.android.exoplayer2.upstream.cache.Cache r3 = r4.cache
            r3.releaseHoleSpan(r1)
            r4.currentHoleSpan = r2
        L2a:
            throw r0
    }

    private static android.net.Uri getRedirectedUriOrDefault(com.google.android.exoplayer2.upstream.cache.Cache r0, java.lang.String r1, android.net.Uri r2) {
            com.google.android.exoplayer2.upstream.cache.ContentMetadata r0 = r0.getContentMetadata(r1)
            android.net.Uri r0 = com.google.android.exoplayer2.upstream.cache.ContentMetadata.getRedirectedUri(r0)
            if (r0 == 0) goto Lb
            return r0
        Lb:
            return r2
    }

    private void handleBeforeThrow(java.lang.Throwable r2) {
            r1 = this;
            boolean r0 = r1.isReadingFromCache()
            if (r0 != 0) goto Lc
            boolean r2 = r2 instanceof com.google.android.exoplayer2.upstream.cache.Cache.CacheException
            if (r2 == 0) goto Lb
            goto Lc
        Lb:
            return
        Lc:
            r2 = 1
            r1.seenCacheError = r2
            return
    }

    private boolean isBypassingCache() {
            r1 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.currentDataSource
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.upstreamDataSource
            if (r0 != r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    private boolean isReadingFromCache() {
            r1 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.currentDataSource
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.cacheReadDataSource
            if (r0 != r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    private boolean isReadingFromUpstream() {
            r0 = this;
            boolean r0 = r0.isReadingFromCache()
            r0 = r0 ^ 1
            return r0
    }

    private boolean isWritingToCache() {
            r1 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.currentDataSource
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.cacheWriteDataSource
            if (r0 != r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    private void notifyBytesRead() {
            r7 = this;
            com.google.android.exoplayer2.upstream.cache.CacheDataSource$EventListener r0 = r7.eventListener
            if (r0 == 0) goto L19
            long r1 = r7.totalCachedBytesRead
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L19
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r7.cache
            long r1 = r1.getCacheSpace()
            long r5 = r7.totalCachedBytesRead
            r0.onCachedBytesRead(r1, r5)
            r7.totalCachedBytesRead = r3
        L19:
            return
    }

    private void notifyCacheIgnored(int r1) {
            r0 = this;
            com.google.android.exoplayer2.upstream.cache.CacheDataSource$EventListener r0 = r0.eventListener
            if (r0 == 0) goto L7
            r0.onCacheIgnored(r1)
        L7:
            return
    }

    private void openNextSource(boolean r33) throws java.io.IOException {
            r32 = this;
            r1 = r32
            boolean r0 = r1.currentRequestIgnoresCache
            if (r0 == 0) goto L8
            r0 = 0
            goto L2e
        L8:
            boolean r0 = r1.blockOnCache
            if (r0 == 0) goto L24
            com.google.android.exoplayer2.upstream.cache.Cache r0 = r1.cache     // Catch: java.lang.InterruptedException -> L17
            java.lang.String r3 = r1.key     // Catch: java.lang.InterruptedException -> L17
            long r4 = r1.readPosition     // Catch: java.lang.InterruptedException -> L17
            com.google.android.exoplayer2.upstream.cache.CacheSpan r0 = r0.startReadWrite(r3, r4)     // Catch: java.lang.InterruptedException -> L17
            goto L2e
        L17:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            java.io.InterruptedIOException r0 = new java.io.InterruptedIOException
            r0.<init>()
            throw r0
        L24:
            com.google.android.exoplayer2.upstream.cache.Cache r0 = r1.cache
            java.lang.String r3 = r1.key
            long r4 = r1.readPosition
            com.google.android.exoplayer2.upstream.cache.CacheSpan r0 = r0.startReadWriteNonBlocking(r3, r4)
        L2e:
            r3 = -1
            if (r0 != 0) goto L53
            com.google.android.exoplayer2.upstream.DataSource r5 = r1.upstreamDataSource
            com.google.android.exoplayer2.upstream.DataSpec r6 = new com.google.android.exoplayer2.upstream.DataSpec
            android.net.Uri r7 = r1.uri
            int r8 = r1.httpMethod
            byte[] r9 = r1.httpBody
            long r10 = r1.readPosition
            long r14 = r1.bytesRemaining
            java.lang.String r12 = r1.key
            int r13 = r1.flags
            java.util.Map<java.lang.String, java.lang.String> r2 = r1.httpRequestHeaders
            r16 = r12
            r17 = r13
            r12 = r10
            r18 = r2
            r6.<init>(r7, r8, r9, r10, r12, r14, r16, r17, r18)
        L50:
            r2 = r0
            goto Lce
        L53:
            boolean r2 = r0.isCached
            if (r2 == 0) goto L81
            java.io.File r2 = r0.file
            android.net.Uri r6 = android.net.Uri.fromFile(r2)
            long r7 = r1.readPosition
            long r9 = r0.position
            long r9 = r7 - r9
            long r7 = r0.length
            long r7 = r7 - r9
            long r11 = r1.bytesRemaining
            int r2 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r2 == 0) goto L70
            long r7 = java.lang.Math.min(r7, r11)
        L70:
            r11 = r7
            com.google.android.exoplayer2.upstream.DataSpec r5 = new com.google.android.exoplayer2.upstream.DataSpec
            long r7 = r1.readPosition
            java.lang.String r13 = r1.key
            int r14 = r1.flags
            r5.<init>(r6, r7, r9, r11, r13, r14)
            com.google.android.exoplayer2.upstream.DataSource r2 = r1.cacheReadDataSource
            r6 = r5
            r5 = r2
            goto L50
        L81:
            boolean r2 = r0.isOpenEnded()
            if (r2 == 0) goto L8c
            long r5 = r1.bytesRemaining
        L89:
            r27 = r5
            goto L99
        L8c:
            long r5 = r0.length
            long r7 = r1.bytesRemaining
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 == 0) goto L89
            long r5 = java.lang.Math.min(r5, r7)
            goto L89
        L99:
            com.google.android.exoplayer2.upstream.DataSpec r19 = new com.google.android.exoplayer2.upstream.DataSpec
            android.net.Uri r2 = r1.uri
            int r5 = r1.httpMethod
            byte[] r6 = r1.httpBody
            long r7 = r1.readPosition
            java.lang.String r9 = r1.key
            int r10 = r1.flags
            java.util.Map<java.lang.String, java.lang.String> r11 = r1.httpRequestHeaders
            r25 = r7
            r20 = r2
            r21 = r5
            r22 = r6
            r23 = r7
            r29 = r9
            r30 = r10
            r31 = r11
            r19.<init>(r20, r21, r22, r23, r25, r27, r29, r30, r31)
            com.google.android.exoplayer2.upstream.DataSource r5 = r1.cacheWriteDataSource
            if (r5 == 0) goto Lc4
            r2 = r0
            r6 = r19
            goto Lce
        Lc4:
            com.google.android.exoplayer2.upstream.DataSource r5 = r1.upstreamDataSource
            com.google.android.exoplayer2.upstream.cache.Cache r2 = r1.cache
            r2.releaseHoleSpan(r0)
            r6 = r19
            r2 = 0
        Lce:
            boolean r0 = r1.currentRequestIgnoresCache
            if (r0 != 0) goto Ldd
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.upstreamDataSource
            if (r5 != r0) goto Ldd
            long r7 = r1.readPosition
            r9 = 102400(0x19000, double:5.05923E-319)
            long r7 = r7 + r9
            goto Le2
        Ldd:
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        Le2:
            r1.checkCachePosition = r7
            if (r33 == 0) goto L103
            boolean r0 = r1.isBypassingCache()
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.upstreamDataSource
            if (r5 != r0) goto Lf2
            goto L15d
        Lf2:
            r1.closeCurrentSource()     // Catch: java.lang.Throwable -> Lf6
            goto L103
        Lf6:
            r0 = move-exception
            boolean r3 = r2.isHoleSpan()
            if (r3 == 0) goto L102
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r1.cache
            r1.releaseHoleSpan(r2)
        L102:
            throw r0
        L103:
            if (r2 == 0) goto L10d
            boolean r0 = r2.isHoleSpan()
            if (r0 == 0) goto L10d
            r1.currentHoleSpan = r2
        L10d:
            r1.currentDataSource = r5
            long r7 = r6.length
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 != 0) goto L117
            r0 = 1
            goto L118
        L117:
            r0 = 0
        L118:
            r1.currentDataSpecLengthUnset = r0
            long r5 = r5.open(r6)
            com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations r0 = new com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations
            r0.<init>()
            boolean r2 = r1.currentDataSpecLengthUnset
            if (r2 == 0) goto L133
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 == 0) goto L133
            r1.bytesRemaining = r5
            long r2 = r1.readPosition
            long r2 = r2 + r5
            com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations.setContentLength(r0, r2)
        L133:
            boolean r2 = r1.isReadingFromUpstream()
            if (r2 == 0) goto L150
            com.google.android.exoplayer2.upstream.DataSource r2 = r1.currentDataSource
            android.net.Uri r2 = r2.getUri()
            r1.actualUri = r2
            android.net.Uri r3 = r1.uri
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L14c
            android.net.Uri r2 = r1.actualUri
            goto L14d
        L14c:
            r2 = 0
        L14d:
            com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations.setRedirectedUri(r0, r2)
        L150:
            boolean r2 = r1.isWritingToCache()
            if (r2 == 0) goto L15d
            com.google.android.exoplayer2.upstream.cache.Cache r2 = r1.cache
            java.lang.String r1 = r1.key
            r2.applyContentMetadataMutations(r1, r0)
        L15d:
            return
    }

    private void setNoBytesRemainingAndMaybeStoreLength() throws java.io.IOException {
            r3 = this;
            r0 = 0
            r3.bytesRemaining = r0
            boolean r0 = r3.isWritingToCache()
            if (r0 == 0) goto L1b
            com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations r0 = new com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations
            r0.<init>()
            long r1 = r3.readPosition
            com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations.setContentLength(r0, r1)
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r3.cache
            java.lang.String r3 = r3.key
            r1.applyContentMetadataMutations(r3, r0)
        L1b:
            return
    }

    private int shouldIgnoreCacheForRequest(com.google.android.exoplayer2.upstream.DataSpec r3) {
            r2 = this;
            boolean r0 = r2.ignoreCacheOnError
            if (r0 == 0) goto La
            boolean r0 = r2.seenCacheError
            if (r0 == 0) goto La
            r2 = 0
            return r2
        La:
            boolean r2 = r2.ignoreCacheForUnsetLengthRequests
            if (r2 == 0) goto L18
            long r2 = r3.length
            r0 = -1
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L18
            r2 = 1
            return r2
        L18:
            r2 = -1
            return r2
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r2) {
            r1 = this;
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.cacheReadDataSource
            r0.addTransferListener(r2)
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.upstreamDataSource
            r1.addTransferListener(r2)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws java.io.IOException {
            r3 = this;
            r0 = 0
            r3.uri = r0
            r3.actualUri = r0
            r1 = 1
            r3.httpMethod = r1
            r3.httpBody = r0
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r3.httpRequestHeaders = r1
            r1 = 0
            r3.flags = r1
            r1 = 0
            r3.readPosition = r1
            r3.key = r0
            r3.notifyBytesRead()
            r3.closeCurrentSource()     // Catch: java.lang.Throwable -> L1e
            return
        L1e:
            r0 = move-exception
            r3.handleBeforeThrow(r0)
            throw r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r1 = this;
            boolean r0 = r1.isReadingFromUpstream()
            if (r0 == 0) goto Ld
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.upstreamDataSource
            java.util.Map r1 = r1.getResponseHeaders()
            return r1
        Ld:
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            return r1
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r0 = this;
            android.net.Uri r0 = r0.actualUri
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r7) throws java.io.IOException {
            r6 = this;
            com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r0 = r6.cacheKeyFactory     // Catch: java.lang.Throwable -> L3b
            java.lang.String r0 = r0.buildCacheKey(r7)     // Catch: java.lang.Throwable -> L3b
            r6.key = r0     // Catch: java.lang.Throwable -> L3b
            android.net.Uri r1 = r7.uri     // Catch: java.lang.Throwable -> L3b
            r6.uri = r1     // Catch: java.lang.Throwable -> L3b
            com.google.android.exoplayer2.upstream.cache.Cache r2 = r6.cache     // Catch: java.lang.Throwable -> L3b
            android.net.Uri r0 = getRedirectedUriOrDefault(r2, r0, r1)     // Catch: java.lang.Throwable -> L3b
            r6.actualUri = r0     // Catch: java.lang.Throwable -> L3b
            int r0 = r7.httpMethod     // Catch: java.lang.Throwable -> L3b
            r6.httpMethod = r0     // Catch: java.lang.Throwable -> L3b
            byte[] r0 = r7.httpBody     // Catch: java.lang.Throwable -> L3b
            r6.httpBody = r0     // Catch: java.lang.Throwable -> L3b
            java.util.Map<java.lang.String, java.lang.String> r0 = r7.httpRequestHeaders     // Catch: java.lang.Throwable -> L3b
            r6.httpRequestHeaders = r0     // Catch: java.lang.Throwable -> L3b
            int r0 = r7.flags     // Catch: java.lang.Throwable -> L3b
            r6.flags = r0     // Catch: java.lang.Throwable -> L3b
            long r0 = r7.position     // Catch: java.lang.Throwable -> L3b
            r6.readPosition = r0     // Catch: java.lang.Throwable -> L3b
            int r0 = r6.shouldIgnoreCacheForRequest(r7)     // Catch: java.lang.Throwable -> L3b
            r1 = -1
            r2 = 0
            if (r0 == r1) goto L32
            r1 = 1
            goto L33
        L32:
            r1 = r2
        L33:
            r6.currentRequestIgnoresCache = r1     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L3d
            r6.notifyCacheIgnored(r0)     // Catch: java.lang.Throwable -> L3b
            goto L3d
        L3b:
            r7 = move-exception
            goto L76
        L3d:
            long r0 = r7.length     // Catch: java.lang.Throwable -> L3b
            r3 = -1
            int r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r5 != 0) goto L6e
            boolean r5 = r6.currentRequestIgnoresCache     // Catch: java.lang.Throwable -> L3b
            if (r5 == 0) goto L4a
            goto L6e
        L4a:
            com.google.android.exoplayer2.upstream.cache.Cache r0 = r6.cache     // Catch: java.lang.Throwable -> L3b
            java.lang.String r1 = r6.key     // Catch: java.lang.Throwable -> L3b
            com.google.android.exoplayer2.upstream.cache.ContentMetadata r0 = r0.getContentMetadata(r1)     // Catch: java.lang.Throwable -> L3b
            long r0 = com.google.android.exoplayer2.upstream.cache.ContentMetadata.getContentLength(r0)     // Catch: java.lang.Throwable -> L3b
            r6.bytesRemaining = r0     // Catch: java.lang.Throwable -> L3b
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 == 0) goto L70
            long r3 = r7.position     // Catch: java.lang.Throwable -> L3b
            long r0 = r0 - r3
            r6.bytesRemaining = r0     // Catch: java.lang.Throwable -> L3b
            r3 = 0
            int r7 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r7 <= 0) goto L68
            goto L70
        L68:
            com.google.android.exoplayer2.upstream.DataSourceException r7 = new com.google.android.exoplayer2.upstream.DataSourceException     // Catch: java.lang.Throwable -> L3b
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L3b
            throw r7     // Catch: java.lang.Throwable -> L3b
        L6e:
            r6.bytesRemaining = r0     // Catch: java.lang.Throwable -> L3b
        L70:
            r6.openNextSource(r2)     // Catch: java.lang.Throwable -> L3b
            long r6 = r6.bytesRemaining     // Catch: java.lang.Throwable -> L3b
            return r6
        L76:
            r6.handleBeforeThrow(r7)
            throw r7
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r10, int r11, int r12) throws java.io.IOException {
            r9 = this;
            r0 = 0
            if (r12 != 0) goto L4
            return r0
        L4:
            long r1 = r9.bytesRemaining
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = -1
            if (r1 != 0) goto Le
            return r2
        Le:
            long r5 = r9.readPosition     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            long r7 = r9.checkCachePosition     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 < 0) goto L1f
            r1 = 1
            r9.openNextSource(r1)     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            goto L1f
        L1b:
            r10 = move-exception
            goto L64
        L1d:
            r10 = move-exception
            goto L68
        L1f:
            com.google.android.exoplayer2.upstream.DataSource r1 = r9.currentDataSource     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            int r1 = r1.read(r10, r11, r12)     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            r5 = -1
            if (r1 == r2) goto L45
            boolean r10 = r9.isReadingFromCache()     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            if (r10 == 0) goto L35
            long r10 = r9.totalCachedBytesRead     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            long r3 = (long) r1     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            long r10 = r10 + r3
            r9.totalCachedBytesRead = r10     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
        L35:
            long r10 = r9.readPosition     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            long r3 = (long) r1     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            long r10 = r10 + r3
            r9.readPosition = r10     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            long r10 = r9.bytesRemaining     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            int r12 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r12 == 0) goto L58
            long r10 = r10 - r3
            r9.bytesRemaining = r10     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            return r1
        L45:
            boolean r7 = r9.currentDataSpecLengthUnset     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            if (r7 == 0) goto L4d
            r9.setNoBytesRemainingAndMaybeStoreLength()     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            return r1
        L4d:
            long r7 = r9.bytesRemaining     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r3 > 0) goto L59
            int r3 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r3 != 0) goto L58
            goto L59
        L58:
            return r1
        L59:
            r9.closeCurrentSource()     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            r9.openNextSource(r0)     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            int r9 = r9.read(r10, r11, r12)     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1d
            return r9
        L64:
            r9.handleBeforeThrow(r10)
            throw r10
        L68:
            boolean r11 = r9.currentDataSpecLengthUnset
            if (r11 == 0) goto L76
            boolean r11 = com.google.android.exoplayer2.upstream.cache.CacheUtil.isCausedByPositionOutOfRange(r10)
            if (r11 == 0) goto L76
            r9.setNoBytesRemainingAndMaybeStoreLength()
            return r2
        L76:
            r9.handleBeforeThrow(r10)
            throw r10
    }
}
