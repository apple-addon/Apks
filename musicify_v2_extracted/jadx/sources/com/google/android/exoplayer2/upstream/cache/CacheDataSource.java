package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.TeeDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CacheDataSource implements DataSource {
    public static final int CACHE_IGNORED_REASON_ERROR = 0;
    public static final int CACHE_IGNORED_REASON_UNSET_LENGTH = 1;
    private static final int CACHE_NOT_IGNORED = -1;
    public static final int FLAG_BLOCK_ON_CACHE = 1;
    public static final int FLAG_IGNORE_CACHE_FOR_UNSET_LENGTH_REQUESTS = 4;
    public static final int FLAG_IGNORE_CACHE_ON_ERROR = 2;
    private static final long MIN_READ_BEFORE_CHECKING_CACHE = 102400;
    private Uri actualUri;
    private final boolean blockOnCache;
    private long bytesRemaining;
    private final Cache cache;
    private final CacheKeyFactory cacheKeyFactory;
    private final DataSource cacheReadDataSource;
    private final DataSource cacheWriteDataSource;
    private long checkCachePosition;
    private DataSource currentDataSource;
    private boolean currentDataSpecLengthUnset;
    private CacheSpan currentHoleSpan;
    private boolean currentRequestIgnoresCache;
    private final EventListener eventListener;
    private int flags;
    private byte[] httpBody;
    private int httpMethod;
    private Map<String, String> httpRequestHeaders;
    private final boolean ignoreCacheForUnsetLengthRequests;
    private final boolean ignoreCacheOnError;
    private String key;
    private long readPosition;
    private boolean seenCacheError;
    private long totalCachedBytesRead;
    private final DataSource upstreamDataSource;
    private Uri uri;

    /* JADX INFO: compiled from: MusicApp */
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface CacheIgnoredReason {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface EventListener {
        void onCacheIgnored(int i10);

        void onCachedBytesRead(long j10, long j11);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public CacheDataSource(Cache cache, DataSource dataSource) {
        this(cache, dataSource, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void closeCurrentSource() throws IOException {
        DataSource dataSource = this.currentDataSource;
        if (dataSource == null) {
            return;
        }
        try {
            dataSource.close();
        } finally {
            this.currentDataSource = null;
            this.currentDataSpecLengthUnset = false;
            CacheSpan cacheSpan = this.currentHoleSpan;
            if (cacheSpan != null) {
                this.cache.releaseHoleSpan(cacheSpan);
                this.currentHoleSpan = null;
            }
        }
    }

    private static Uri getRedirectedUriOrDefault(Cache cache, String str, Uri uri) {
        Uri redirectedUri = ContentMetadata.getRedirectedUri(cache.getContentMetadata(str));
        return redirectedUri != null ? redirectedUri : uri;
    }

    private void handleBeforeThrow(Throwable th2) {
        if (isReadingFromCache() || (th2 instanceof Cache.CacheException)) {
            this.seenCacheError = true;
        }
    }

    private boolean isBypassingCache() {
        return this.currentDataSource == this.upstreamDataSource;
    }

    private boolean isReadingFromCache() {
        return this.currentDataSource == this.cacheReadDataSource;
    }

    private boolean isReadingFromUpstream() {
        return !isReadingFromCache();
    }

    private boolean isWritingToCache() {
        return this.currentDataSource == this.cacheWriteDataSource;
    }

    private void notifyBytesRead() {
        EventListener eventListener = this.eventListener;
        if (eventListener == null || this.totalCachedBytesRead <= 0) {
            return;
        }
        eventListener.onCachedBytesRead(this.cache.getCacheSpace(), this.totalCachedBytesRead);
        this.totalCachedBytesRead = 0L;
    }

    private void notifyCacheIgnored(int i10) {
        EventListener eventListener = this.eventListener;
        if (eventListener != null) {
            eventListener.onCacheIgnored(i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:57:0x0115  */
    /* JADX WARN: Code duplicated, block: B:58:0x0117  */
    /* JADX WARN: Code duplicated, block: B:66:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x0149  */
    /* JADX WARN: Code duplicated, block: B:69:0x014c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0156  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    private void openNextSource(boolean z10) throws IOException {
        CacheSpan cacheSpanStartReadWrite;
        long jMin;
        DataSource dataSource;
        DataSpec dataSpec;
        CacheSpan cacheSpan;
        long j10;
        boolean z11;
        long jOpen;
        ContentMetadataMutations contentMetadataMutations;
        Uri uri;
        Uri uri2;
        if (this.currentRequestIgnoresCache) {
            cacheSpanStartReadWrite = null;
        } else if (this.blockOnCache) {
            try {
                cacheSpanStartReadWrite = this.cache.startReadWrite(this.key, this.readPosition);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            cacheSpanStartReadWrite = this.cache.startReadWriteNonBlocking(this.key, this.readPosition);
        }
        if (cacheSpanStartReadWrite != null) {
            if (cacheSpanStartReadWrite.isCached) {
                Uri uriFromFile = Uri.fromFile(cacheSpanStartReadWrite.file);
                long j11 = this.readPosition - cacheSpanStartReadWrite.position;
                long jMin2 = cacheSpanStartReadWrite.length - j11;
                long j12 = this.bytesRemaining;
                if (j12 != -1) {
                    jMin2 = Math.min(jMin2, j12);
                }
                dataSpec = new DataSpec(uriFromFile, this.readPosition, j11, jMin2, this.key, this.flags);
                dataSource = this.cacheReadDataSource;
            } else {
                if (cacheSpanStartReadWrite.isOpenEnded()) {
                    jMin = this.bytesRemaining;
                } else {
                    jMin = cacheSpanStartReadWrite.length;
                    long j13 = this.bytesRemaining;
                    if (j13 != -1) {
                        jMin = Math.min(jMin, j13);
                    }
                }
                long j14 = jMin;
                Uri uri3 = this.uri;
                int i10 = this.httpMethod;
                byte[] bArr = this.httpBody;
                long j15 = this.readPosition;
                DataSpec dataSpec2 = new DataSpec(uri3, i10, bArr, j15, j15, j14, this.key, this.flags, this.httpRequestHeaders);
                dataSource = this.cacheWriteDataSource;
                if (dataSource != null) {
                    cacheSpan = cacheSpanStartReadWrite;
                    dataSpec = dataSpec2;
                } else {
                    dataSource = this.upstreamDataSource;
                    this.cache.releaseHoleSpan(cacheSpanStartReadWrite);
                    dataSpec = dataSpec2;
                    cacheSpan = null;
                }
            }
            if (this.currentRequestIgnoresCache && dataSource == this.upstreamDataSource) {
                j10 = this.readPosition + MIN_READ_BEFORE_CHECKING_CACHE;
            } else {
                j10 = Long.MAX_VALUE;
            }
            this.checkCachePosition = j10;
            if (z10) {
                Assertions.checkState(isBypassingCache());
                if (dataSource == this.upstreamDataSource) {
                    return;
                }
                try {
                    closeCurrentSource();
                } catch (Throwable th2) {
                    if (cacheSpan.isHoleSpan()) {
                        this.cache.releaseHoleSpan(cacheSpan);
                    }
                    throw th2;
                }
            }
            if (cacheSpan != null && cacheSpan.isHoleSpan()) {
                this.currentHoleSpan = cacheSpan;
            }
            this.currentDataSource = dataSource;
            if (dataSpec.length == -1) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.currentDataSpecLengthUnset = z11;
            jOpen = dataSource.open(dataSpec);
            contentMetadataMutations = new ContentMetadataMutations();
            if (this.currentDataSpecLengthUnset && jOpen != -1) {
                this.bytesRemaining = jOpen;
                ContentMetadataMutations.setContentLength(contentMetadataMutations, this.readPosition + jOpen);
            }
            if (isReadingFromUpstream()) {
                uri = this.currentDataSource.getUri();
                this.actualUri = uri;
                if (this.uri.equals(uri)) {
                    uri2 = null;
                } else {
                    uri2 = this.actualUri;
                }
                ContentMetadataMutations.setRedirectedUri(contentMetadataMutations, uri2);
            }
            if (isWritingToCache()) {
                this.cache.applyContentMetadataMutations(this.key, contentMetadataMutations);
            }
        }
        dataSource = this.upstreamDataSource;
        Uri uri4 = this.uri;
        int i11 = this.httpMethod;
        byte[] bArr2 = this.httpBody;
        long j16 = this.readPosition;
        dataSpec = new DataSpec(uri4, i11, bArr2, j16, j16, this.bytesRemaining, this.key, this.flags, this.httpRequestHeaders);
        cacheSpan = cacheSpanStartReadWrite;
        if (this.currentRequestIgnoresCache) {
            j10 = Long.MAX_VALUE;
        } else {
            j10 = Long.MAX_VALUE;
        }
        this.checkCachePosition = j10;
        if (z10) {
            Assertions.checkState(isBypassingCache());
            if (dataSource == this.upstreamDataSource) {
                return;
            } else {
                closeCurrentSource();
            }
        }
        if (cacheSpan != null) {
            this.currentHoleSpan = cacheSpan;
        }
        this.currentDataSource = dataSource;
        if (dataSpec.length == -1) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.currentDataSpecLengthUnset = z11;
        jOpen = dataSource.open(dataSpec);
        contentMetadataMutations = new ContentMetadataMutations();
        if (this.currentDataSpecLengthUnset) {
            this.bytesRemaining = jOpen;
            ContentMetadataMutations.setContentLength(contentMetadataMutations, this.readPosition + jOpen);
        }
        if (isReadingFromUpstream()) {
            uri = this.currentDataSource.getUri();
            this.actualUri = uri;
            if (this.uri.equals(uri)) {
                uri2 = this.actualUri;
            } else {
                uri2 = null;
            }
            ContentMetadataMutations.setRedirectedUri(contentMetadataMutations, uri2);
        }
        if (isWritingToCache()) {
            this.cache.applyContentMetadataMutations(this.key, contentMetadataMutations);
        }
    }

    private void setNoBytesRemainingAndMaybeStoreLength() throws IOException {
        this.bytesRemaining = 0L;
        if (isWritingToCache()) {
            ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
            ContentMetadataMutations.setContentLength(contentMetadataMutations, this.readPosition);
            this.cache.applyContentMetadataMutations(this.key, contentMetadataMutations);
        }
    }

    private int shouldIgnoreCacheForRequest(DataSpec dataSpec) {
        if (this.ignoreCacheOnError && this.seenCacheError) {
            return 0;
        }
        return (this.ignoreCacheForUnsetLengthRequests && dataSpec.length == -1) ? 1 : -1;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(TransferListener transferListener) {
        this.cacheReadDataSource.addTransferListener(transferListener);
        this.upstreamDataSource.addTransferListener(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        this.uri = null;
        this.actualUri = null;
        this.httpMethod = 1;
        this.httpBody = null;
        this.httpRequestHeaders = Collections.EMPTY_MAP;
        this.flags = 0;
        this.readPosition = 0L;
        this.key = null;
        notifyBytesRead();
        try {
            closeCurrentSource();
        } catch (Throwable th2) {
            handleBeforeThrow(th2);
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Map<String, List<String>> getResponseHeaders() {
        return isReadingFromUpstream() ? this.upstreamDataSource.getResponseHeaders() : Collections.EMPTY_MAP;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.actualUri;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
        return false;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(DataSpec dataSpec) throws IOException {
        try {
            String strBuildCacheKey = this.cacheKeyFactory.buildCacheKey(dataSpec);
            this.key = strBuildCacheKey;
            Uri uri = dataSpec.uri;
            this.uri = uri;
            this.actualUri = getRedirectedUriOrDefault(this.cache, strBuildCacheKey, uri);
            this.httpMethod = dataSpec.httpMethod;
            this.httpBody = dataSpec.httpBody;
            this.httpRequestHeaders = dataSpec.httpRequestHeaders;
            this.flags = dataSpec.flags;
            this.readPosition = dataSpec.position;
            int iShouldIgnoreCacheForRequest = shouldIgnoreCacheForRequest(dataSpec);
            boolean z10 = iShouldIgnoreCacheForRequest != -1;
            this.currentRequestIgnoresCache = z10;
            if (z10) {
                notifyCacheIgnored(iShouldIgnoreCacheForRequest);
            }
            long j10 = dataSpec.length;
            if (j10 != -1 || this.currentRequestIgnoresCache) {
                this.bytesRemaining = j10;
            } else {
                long contentLength = ContentMetadata.getContentLength(this.cache.getContentMetadata(this.key));
                this.bytesRemaining = contentLength;
                if (contentLength != -1) {
                    long j11 = contentLength - dataSpec.position;
                    this.bytesRemaining = j11;
                    if (j11 <= 0) {
                        throw new DataSourceException(0);
                    }
                }
            }
            openNextSource(false);
            return this.bytesRemaining;
        } catch (Throwable th2) {
            handleBeforeThrow(th2);
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        if (this.bytesRemaining == 0) {
            return -1;
        }
        try {
            if (this.readPosition >= this.checkCachePosition) {
                openNextSource(true);
            }
            int i12 = this.currentDataSource.read(bArr, i10, i11);
            if (i12 == -1) {
                if (this.currentDataSpecLengthUnset) {
                    setNoBytesRemainingAndMaybeStoreLength();
                    return i12;
                }
                long j10 = this.bytesRemaining;
                if (j10 <= 0) {
                    if (j10 == -1) {
                    }
                }
                closeCurrentSource();
                openNextSource(false);
                return read(bArr, i10, i11);
            }
            if (isReadingFromCache()) {
                this.totalCachedBytesRead += (long) i12;
            }
            long j11 = i12;
            this.readPosition += j11;
            long j12 = this.bytesRemaining;
            if (j12 != -1) {
                this.bytesRemaining = j12 - j11;
                return i12;
            }
            return i12;
        } catch (IOException e10) {
            if (this.currentDataSpecLengthUnset && CacheUtil.isCausedByPositionOutOfRange(e10)) {
                setNoBytesRemainingAndMaybeStoreLength();
                return -1;
            }
            handleBeforeThrow(e10);
            throw e10;
        } catch (Throwable th2) {
            handleBeforeThrow(th2);
            throw th2;
        }
    }

    public CacheDataSource(Cache cache, DataSource dataSource, int i10) {
        this(cache, dataSource, new FileDataSource(), new CacheDataSink(cache, CacheDataSink.DEFAULT_FRAGMENT_SIZE), i10, null);
    }

    public CacheDataSource(Cache cache, DataSource dataSource, DataSource dataSource2, DataSink dataSink, int i10, EventListener eventListener) {
        this(cache, dataSource, dataSource2, dataSink, i10, eventListener, null);
    }

    public CacheDataSource(Cache cache, DataSource dataSource, DataSource dataSource2, DataSink dataSink, int i10, EventListener eventListener, CacheKeyFactory cacheKeyFactory) {
        this.httpRequestHeaders = Collections.EMPTY_MAP;
        this.cache = cache;
        this.cacheReadDataSource = dataSource2;
        this.cacheKeyFactory = cacheKeyFactory == null ? CacheUtil.DEFAULT_CACHE_KEY_FACTORY : cacheKeyFactory;
        this.blockOnCache = (i10 & 1) != 0;
        this.ignoreCacheOnError = (i10 & 2) != 0;
        this.ignoreCacheForUnsetLengthRequests = (i10 & 4) != 0;
        this.upstreamDataSource = dataSource;
        if (dataSink != null) {
            this.cacheWriteDataSource = new TeeDataSource(dataSource, dataSink);
        } else {
            this.cacheWriteDataSource = null;
        }
        this.eventListener = eventListener;
    }
}
