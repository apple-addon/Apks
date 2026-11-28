package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import android.util.Pair;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p195J3.C2446B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CacheUtil {
    public static final int DEFAULT_BUFFER_SIZE_BYTES = 131072;
    public static final CacheKeyFactory DEFAULT_CACHE_KEY_FACTORY = new C2446B();

    /* JADX INFO: compiled from: MusicApp */
    public interface ProgressListener {
        void onProgress(long j10, long j11, long j12);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class ProgressNotifier {
        private long bytesCached;
        private final ProgressListener listener;
        private long requestLength;

        public ProgressNotifier(ProgressListener progressListener) {
            this.listener = progressListener;
        }

        public void init(long j10, long j11) {
            this.requestLength = j10;
            this.bytesCached = j11;
            this.listener.onProgress(j10, j11, 0L);
        }

        public void onBytesCached(long j10) {
            long j11 = this.bytesCached + j10;
            this.bytesCached = j11;
            this.listener.onProgress(this.requestLength, j11, j10);
        }

        public void onRequestLengthResolved(long j10) {
            if (this.requestLength != -1 || j10 == -1) {
                return;
            }
            this.requestLength = j10;
            this.listener.onProgress(j10, this.bytesCached, 0L);
        }
    }

    private CacheUtil() {
    }

    private static String buildCacheKey(DataSpec dataSpec, CacheKeyFactory cacheKeyFactory) {
        if (cacheKeyFactory == null) {
            cacheKeyFactory = DEFAULT_CACHE_KEY_FACTORY;
        }
        return cacheKeyFactory.buildCacheKey(dataSpec);
    }

    public static void cache(DataSpec dataSpec, Cache cache, CacheKeyFactory cacheKeyFactory, DataSource dataSource, ProgressListener progressListener, AtomicBoolean atomicBoolean) throws InterruptedException, IOException {
        cache(dataSpec, cache, cacheKeyFactory, new CacheDataSource(cache, dataSource), new byte[131072], null, 0, progressListener, atomicBoolean, false);
    }

    public static String generateKey(Uri uri) {
        return uri.toString();
    }

    public static Pair<Long, Long> getCached(DataSpec dataSpec, Cache cache, CacheKeyFactory cacheKeyFactory) {
        String strBuildCacheKey = buildCacheKey(dataSpec, cacheKeyFactory);
        long j10 = dataSpec.absoluteStreamPosition;
        Cache cache2 = cache;
        long requestLength = getRequestLength(dataSpec, cache2, strBuildCacheKey);
        long j11 = requestLength;
        long j12 = 0;
        while (j11 != 0) {
            long cachedLength = cache2.getCachedLength(strBuildCacheKey, j10, j11 != -1 ? j11 : Long.MAX_VALUE);
            if (cachedLength <= 0) {
                cachedLength = -cachedLength;
                if (cachedLength == Long.MAX_VALUE) {
                    break;
                }
            } else {
                j12 += cachedLength;
            }
            j10 += cachedLength;
            if (j11 == -1) {
                cachedLength = 0;
            }
            j11 -= cachedLength;
            cache2 = cache;
        }
        return Pair.create(Long.valueOf(requestLength), Long.valueOf(j12));
    }

    private static long getRequestLength(DataSpec dataSpec, Cache cache, String str) {
        long j10 = dataSpec.length;
        if (j10 != -1) {
            return j10;
        }
        long contentLength = ContentMetadata.getContentLength(cache.getContentMetadata(str));
        if (contentLength == -1) {
            return -1L;
        }
        return contentLength - dataSpec.absoluteStreamPosition;
    }

    public static boolean isCausedByPositionOutOfRange(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).reason == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$static$0(DataSpec dataSpec) {
        String str = dataSpec.key;
        return str != null ? str : generateKey(dataSpec.uri);
    }

    private static long readAndDiscard(DataSpec dataSpec, long j10, long j11, DataSource dataSource, byte[] bArr, PriorityTaskManager priorityTaskManager, int i10, ProgressNotifier progressNotifier, boolean z10, AtomicBoolean atomicBoolean) throws InterruptedException, IOException {
        long jOpen;
        boolean z11;
        long j12 = j10 - dataSpec.absoluteStreamPosition;
        long j13 = -1;
        long j14 = j11 != -1 ? j12 + j11 : -1L;
        long j15 = j12;
        while (true) {
            if (priorityTaskManager != null) {
                priorityTaskManager.proceed(i10);
            }
            throwExceptionIfInterruptedOrCancelled(atomicBoolean);
            if (j14 != j13) {
                try {
                    try {
                        jOpen = dataSource.open(dataSpec.subrange(j15, j14 - j15));
                        z11 = true;
                        break;
                    } catch (IOException e10) {
                        if (z10) {
                            try {
                                if (isCausedByPositionOutOfRange(e10)) {
                                    Util.closeQuietly(dataSource);
                                    jOpen = j13;
                                    z11 = false;
                                    break;
                                }
                            } catch (PriorityTaskManager.PriorityTooLowException unused) {
                                Util.closeQuietly(dataSource);
                                j13 = -1;
                            }
                        }
                        throw e10;
                    }
                } catch (Throwable th2) {
                    Util.closeQuietly(dataSource);
                    throw th2;
                }
            }
            jOpen = j13;
            z11 = false;
            break;
        }
        if (!z11) {
            jOpen = dataSource.open(dataSpec.subrange(j15, j13));
        }
        if (z10 && progressNotifier != null && jOpen != j13) {
            progressNotifier.onRequestLengthResolved(jOpen + j15);
        }
        while (j15 != j14) {
            throwExceptionIfInterruptedOrCancelled(atomicBoolean);
            int i11 = dataSource.read(bArr, 0, j14 != j13 ? (int) Math.min(bArr.length, j14 - j15) : bArr.length);
            if (i11 == -1) {
                if (progressNotifier == null) {
                    break;
                }
                progressNotifier.onRequestLengthResolved(j15);
                break;
            }
            long j16 = i11;
            j15 += j16;
            if (progressNotifier != null) {
                progressNotifier.onBytesCached(j16);
            }
        }
        long j17 = j15 - j12;
        Util.closeQuietly(dataSource);
        return j17;
    }

    public static void remove(DataSpec dataSpec, Cache cache, CacheKeyFactory cacheKeyFactory) {
        remove(cache, buildCacheKey(dataSpec, cacheKeyFactory));
    }

    private static void throwExceptionIfInterruptedOrCancelled(AtomicBoolean atomicBoolean) throws InterruptedException {
        if (Thread.interrupted() || (atomicBoolean != null && atomicBoolean.get())) {
            throw new InterruptedException();
        }
    }

    public static void cache(DataSpec dataSpec, Cache cache, CacheKeyFactory cacheKeyFactory, CacheDataSource cacheDataSource, byte[] bArr, PriorityTaskManager priorityTaskManager, int i10, ProgressListener progressListener, AtomicBoolean atomicBoolean, boolean z10) throws InterruptedException, IOException {
        Cache cache2;
        long requestLength;
        ProgressNotifier progressNotifier;
        DataSpec dataSpec2 = dataSpec;
        Assertions.checkNotNull(cacheDataSource);
        Assertions.checkNotNull(bArr);
        String strBuildCacheKey = buildCacheKey(dataSpec2, cacheKeyFactory);
        if (progressListener != null) {
            ProgressNotifier progressNotifier2 = new ProgressNotifier(progressListener);
            Pair<Long, Long> cached = getCached(dataSpec, cache, cacheKeyFactory);
            progressNotifier2.init(((Long) cached.first).longValue(), ((Long) cached.second).longValue());
            progressNotifier = progressNotifier2;
            requestLength = ((Long) cached.first).longValue();
            cache2 = cache;
        } else {
            cache2 = cache;
            requestLength = getRequestLength(dataSpec2, cache2, strBuildCacheKey);
            progressNotifier = null;
        }
        long j10 = dataSpec2.absoluteStreamPosition;
        boolean z11 = requestLength == -1;
        long j11 = requestLength;
        while (j11 != 0) {
            throwExceptionIfInterruptedOrCancelled(atomicBoolean);
            String str = strBuildCacheKey;
            long j12 = j10;
            long cachedLength = cache2.getCachedLength(str, j12, z11 ? Long.MAX_VALUE : j11);
            if (cachedLength <= 0) {
                long j13 = -cachedLength;
                if (j13 == Long.MAX_VALUE) {
                    j13 = -1;
                }
                if (readAndDiscard(dataSpec2, j12, j13, cacheDataSource, bArr, priorityTaskManager, i10, progressNotifier, j13 == j11, atomicBoolean) < j13) {
                    if (z10 && !z11) {
                        throw new EOFException();
                    }
                    return;
                }
                cachedLength = j13;
            }
            long j14 = j12 + cachedLength;
            if (!z11) {
                j11 -= cachedLength;
            }
            j10 = j14;
            strBuildCacheKey = str;
            dataSpec2 = dataSpec;
            cache2 = cache;
        }
    }

    public static void remove(Cache cache, String str) {
        Iterator<CacheSpan> it = cache.getCachedSpans(str).iterator();
        while (it.hasNext()) {
            try {
                cache.removeSpan(it.next());
            } catch (Cache.CacheException unused) {
            }
        }
    }
}
