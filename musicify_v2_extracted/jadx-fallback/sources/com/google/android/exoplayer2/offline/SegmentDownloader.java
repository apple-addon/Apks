package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.offline.FilterableManifest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class SegmentDownloader<M extends com.google.android.exoplayer2.offline.FilterableManifest<M>> implements com.google.android.exoplayer2.offline.Downloader {
    private static final int BUFFER_SIZE_BYTES = 131072;
    private final com.google.android.exoplayer2.upstream.cache.Cache cache;
    private final com.google.android.exoplayer2.upstream.cache.CacheKeyFactory cacheKeyFactory;
    private final com.google.android.exoplayer2.upstream.cache.CacheDataSource dataSource;
    private final java.util.concurrent.atomic.AtomicBoolean isCanceled;
    private final com.google.android.exoplayer2.upstream.DataSpec manifestDataSpec;
    private final com.google.android.exoplayer2.upstream.cache.CacheDataSource offlineDataSource;
    private final com.google.android.exoplayer2.util.PriorityTaskManager priorityTaskManager;
    private final java.util.ArrayList<com.google.android.exoplayer2.offline.StreamKey> streamKeys;

    /* JADX INFO: compiled from: MusicApp */
    public static final class ProgressNotifier implements com.google.android.exoplayer2.upstream.cache.CacheUtil.ProgressListener {
        private long bytesDownloaded;
        private final long contentLength;
        private final com.google.android.exoplayer2.offline.Downloader.ProgressListener progressListener;
        private int segmentsDownloaded;
        private final int totalSegments;

        public ProgressNotifier(com.google.android.exoplayer2.offline.Downloader.ProgressListener r1, long r2, int r4, long r5, int r7) {
                r0 = this;
                r0.<init>()
                r0.progressListener = r1
                r0.contentLength = r2
                r0.totalSegments = r4
                r0.bytesDownloaded = r5
                r0.segmentsDownloaded = r7
                return
        }

        private float getPercentDownloaded() {
                r6 = this;
                long r0 = r6.contentLength
                r2 = -1
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                r3 = 1120403456(0x42c80000, float:100.0)
                if (r2 == 0) goto L17
                r4 = 0
                int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r2 == 0) goto L17
                long r4 = r6.bytesDownloaded
                float r6 = (float) r4
                float r6 = r6 * r3
                float r0 = (float) r0
            L15:
                float r6 = r6 / r0
                return r6
            L17:
                int r0 = r6.totalSegments
                if (r0 == 0) goto L21
                int r6 = r6.segmentsDownloaded
                float r6 = (float) r6
                float r6 = r6 * r3
                float r0 = (float) r0
                goto L15
            L21:
                r6 = -1082130432(0xffffffffbf800000, float:-1.0)
                return r6
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CacheUtil.ProgressListener
        public void onProgress(long r7, long r9, long r11) {
                r6 = this;
                long r7 = r6.bytesDownloaded
                long r3 = r7 + r11
                r6.bytesDownloaded = r3
                com.google.android.exoplayer2.offline.Downloader$ProgressListener r0 = r6.progressListener
                long r1 = r6.contentLength
                float r5 = r6.getPercentDownloaded()
                r0.onProgress(r1, r3, r5)
                return
        }

        public void onSegmentDownloaded() {
                r7 = this;
                int r0 = r7.segmentsDownloaded
                int r0 = r0 + 1
                r7.segmentsDownloaded = r0
                com.google.android.exoplayer2.offline.Downloader$ProgressListener r1 = r7.progressListener
                long r2 = r7.contentLength
                long r4 = r7.bytesDownloaded
                float r6 = r7.getPercentDownloaded()
                r1.onProgress(r2, r4, r6)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Segment implements java.lang.Comparable<com.google.android.exoplayer2.offline.SegmentDownloader.Segment> {
        public final com.google.android.exoplayer2.upstream.DataSpec dataSpec;
        public final long startTimeUs;

        public Segment(long r1, com.google.android.exoplayer2.upstream.DataSpec r3) {
                r0 = this;
                r0.<init>()
                r0.startTimeUs = r1
                r0.dataSpec = r3
                return
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(com.google.android.exoplayer2.offline.SegmentDownloader.Segment r3) {
                r2 = this;
                long r0 = r2.startTimeUs
                long r2 = r3.startTimeUs
                int r2 = com.google.android.exoplayer2.util.Util.compareLong(r0, r2)
                return r2
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(com.google.android.exoplayer2.offline.SegmentDownloader.Segment r1) {
                r0 = this;
                com.google.android.exoplayer2.offline.SegmentDownloader$Segment r1 = (com.google.android.exoplayer2.offline.SegmentDownloader.Segment) r1
                int r0 = r0.compareTo2(r1)
                return r0
        }
    }

    public SegmentDownloader(android.net.Uri r1, java.util.List<com.google.android.exoplayer2.offline.StreamKey> r2, com.google.android.exoplayer2.offline.DownloaderConstructorHelper r3) {
            r0 = this;
            r0.<init>()
            com.google.android.exoplayer2.upstream.DataSpec r1 = getCompressibleDataSpec(r1)
            r0.manifestDataSpec = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r2)
            r0.streamKeys = r1
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r3.getCache()
            r0.cache = r1
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r1 = r3.createCacheDataSource()
            r0.dataSource = r1
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r1 = r3.createOfflineCacheDataSource()
            r0.offlineDataSource = r1
            com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r1 = r3.getCacheKeyFactory()
            r0.cacheKeyFactory = r1
            com.google.android.exoplayer2.util.PriorityTaskManager r1 = r3.getPriorityTaskManager()
            r0.priorityTaskManager = r1
            java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
            r1.<init>()
            r0.isCanceled = r1
            return
    }

    public static com.google.android.exoplayer2.upstream.DataSpec getCompressibleDataSpec(android.net.Uri r8) {
            com.google.android.exoplayer2.upstream.DataSpec r0 = new com.google.android.exoplayer2.upstream.DataSpec
            r6 = 0
            r7 = 1
            r2 = 0
            r4 = -1
            r1 = r8
            r0.<init>(r1, r2, r4, r6, r7)
            return r0
    }

    private void removeDataSpec(com.google.android.exoplayer2.upstream.DataSpec r2) {
            r1 = this;
            com.google.android.exoplayer2.upstream.cache.Cache r0 = r1.cache
            com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r1 = r1.cacheKeyFactory
            com.google.android.exoplayer2.upstream.cache.CacheUtil.remove(r2, r0, r1)
            return
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public void cancel() {
            r1 = this;
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.isCanceled
            r0 = 1
            r1.set(r0)
            return
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public final void download(com.google.android.exoplayer2.offline.Downloader.ProgressListener r19) throws java.io.IOException, java.lang.InterruptedException {
            r18 = this;
            r1 = r18
            com.google.android.exoplayer2.util.PriorityTaskManager r0 = r1.priorityTaskManager
            r2 = -1000(0xfffffffffffffc18, float:NaN)
            r0.add(r2)
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r0 = r1.dataSource     // Catch: java.lang.Throwable -> L22
            com.google.android.exoplayer2.upstream.DataSpec r3 = r1.manifestDataSpec     // Catch: java.lang.Throwable -> L22
            com.google.android.exoplayer2.offline.FilterableManifest r0 = r1.getManifest(r0, r3)     // Catch: java.lang.Throwable -> L22
            java.util.ArrayList<com.google.android.exoplayer2.offline.StreamKey> r3 = r1.streamKeys     // Catch: java.lang.Throwable -> L22
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L22
            if (r3 != 0) goto L25
            java.util.ArrayList<com.google.android.exoplayer2.offline.StreamKey> r3 = r1.streamKeys     // Catch: java.lang.Throwable -> L22
            java.lang.Object r0 = r0.copy(r3)     // Catch: java.lang.Throwable -> L22
            com.google.android.exoplayer2.offline.FilterableManifest r0 = (com.google.android.exoplayer2.offline.FilterableManifest) r0     // Catch: java.lang.Throwable -> L22
            goto L25
        L22:
            r0 = move-exception
            goto Lb7
        L25:
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r3 = r1.dataSource     // Catch: java.lang.Throwable -> L22
            r4 = 0
            java.util.List r0 = r1.getSegments(r3, r0, r4)     // Catch: java.lang.Throwable -> L22
            int r9 = r0.size()     // Catch: java.lang.Throwable -> L22
            int r3 = r0.size()     // Catch: java.lang.Throwable -> L22
            int r3 = r3 + (-1)
            r5 = 0
            r12 = r4
            r7 = r5
            r10 = r7
        L3b:
            if (r3 < 0) goto L77
            java.lang.Object r5 = r0.get(r3)     // Catch: java.lang.Throwable -> L22
            com.google.android.exoplayer2.offline.SegmentDownloader$Segment r5 = (com.google.android.exoplayer2.offline.SegmentDownloader.Segment) r5     // Catch: java.lang.Throwable -> L22
            com.google.android.exoplayer2.upstream.DataSpec r5 = r5.dataSpec     // Catch: java.lang.Throwable -> L22
            com.google.android.exoplayer2.upstream.cache.Cache r6 = r1.cache     // Catch: java.lang.Throwable -> L22
            com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r13 = r1.cacheKeyFactory     // Catch: java.lang.Throwable -> L22
            android.util.Pair r5 = com.google.android.exoplayer2.upstream.cache.CacheUtil.getCached(r5, r6, r13)     // Catch: java.lang.Throwable -> L22
            java.lang.Object r6 = r5.first     // Catch: java.lang.Throwable -> L22
            java.lang.Long r6 = (java.lang.Long) r6     // Catch: java.lang.Throwable -> L22
            long r13 = r6.longValue()     // Catch: java.lang.Throwable -> L22
            java.lang.Object r5 = r5.second     // Catch: java.lang.Throwable -> L22
            java.lang.Long r5 = (java.lang.Long) r5     // Catch: java.lang.Throwable -> L22
            long r5 = r5.longValue()     // Catch: java.lang.Throwable -> L22
            long r10 = r10 + r5
            r15 = -1
            int r17 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r17 == 0) goto L73
            int r5 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r5 != 0) goto L6d
            int r12 = r12 + 1
            r0.remove(r3)     // Catch: java.lang.Throwable -> L22
        L6d:
            int r5 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r5 == 0) goto L74
            long r7 = r7 + r13
            goto L74
        L73:
            r7 = r15
        L74:
            int r3 = r3 + (-1)
            goto L3b
        L77:
            java.util.Collections.sort(r0)     // Catch: java.lang.Throwable -> L22
            if (r19 == 0) goto L85
            com.google.android.exoplayer2.offline.SegmentDownloader$ProgressNotifier r5 = new com.google.android.exoplayer2.offline.SegmentDownloader$ProgressNotifier     // Catch: java.lang.Throwable -> L22
            r6 = r19
            r5.<init>(r6, r7, r9, r10, r12)     // Catch: java.lang.Throwable -> L22
        L83:
            r13 = r5
            goto L87
        L85:
            r5 = 0
            goto L83
        L87:
            r3 = 131072(0x20000, float:1.83671E-40)
            byte[] r10 = new byte[r3]     // Catch: java.lang.Throwable -> L22
        L8b:
            int r3 = r0.size()     // Catch: java.lang.Throwable -> L22
            if (r4 >= r3) goto Lb1
            java.lang.Object r3 = r0.get(r4)     // Catch: java.lang.Throwable -> L22
            com.google.android.exoplayer2.offline.SegmentDownloader$Segment r3 = (com.google.android.exoplayer2.offline.SegmentDownloader.Segment) r3     // Catch: java.lang.Throwable -> L22
            com.google.android.exoplayer2.upstream.DataSpec r6 = r3.dataSpec     // Catch: java.lang.Throwable -> L22
            com.google.android.exoplayer2.upstream.cache.Cache r7 = r1.cache     // Catch: java.lang.Throwable -> L22
            com.google.android.exoplayer2.upstream.cache.CacheKeyFactory r8 = r1.cacheKeyFactory     // Catch: java.lang.Throwable -> L22
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r9 = r1.dataSource     // Catch: java.lang.Throwable -> L22
            com.google.android.exoplayer2.util.PriorityTaskManager r11 = r1.priorityTaskManager     // Catch: java.lang.Throwable -> L22
            java.util.concurrent.atomic.AtomicBoolean r14 = r1.isCanceled     // Catch: java.lang.Throwable -> L22
            r15 = 1
            r12 = -1000(0xfffffffffffffc18, float:NaN)
            com.google.android.exoplayer2.upstream.cache.CacheUtil.cache(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L22
            if (r13 == 0) goto Lae
            r13.onSegmentDownloaded()     // Catch: java.lang.Throwable -> L22
        Lae:
            int r4 = r4 + 1
            goto L8b
        Lb1:
            com.google.android.exoplayer2.util.PriorityTaskManager r0 = r1.priorityTaskManager
            r0.remove(r2)
            return
        Lb7:
            com.google.android.exoplayer2.util.PriorityTaskManager r1 = r1.priorityTaskManager
            r1.remove(r2)
            throw r0
    }

    public abstract M getManifest(com.google.android.exoplayer2.upstream.DataSource r1, com.google.android.exoplayer2.upstream.DataSpec r2) throws java.io.IOException;

    public abstract java.util.List<com.google.android.exoplayer2.offline.SegmentDownloader.Segment> getSegments(com.google.android.exoplayer2.upstream.DataSource r1, M r2, boolean r3) throws java.lang.InterruptedException, java.io.IOException;

    @Override // com.google.android.exoplayer2.offline.Downloader
    public final void remove() throws java.lang.InterruptedException {
            r3 = this;
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r0 = r3.offlineDataSource     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L32
            com.google.android.exoplayer2.upstream.DataSpec r1 = r3.manifestDataSpec     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L32
            com.google.android.exoplayer2.offline.FilterableManifest r0 = r3.getManifest(r0, r1)     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L32
            com.google.android.exoplayer2.upstream.cache.CacheDataSource r1 = r3.offlineDataSource     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L32
            r2 = 1
            java.util.List r0 = r3.getSegments(r1, r0, r2)     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L32
            r1 = 0
        L10:
            int r2 = r0.size()     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L32
            if (r1 >= r2) goto L26
            java.lang.Object r2 = r0.get(r1)     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L32
            com.google.android.exoplayer2.offline.SegmentDownloader$Segment r2 = (com.google.android.exoplayer2.offline.SegmentDownloader.Segment) r2     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L32
            com.google.android.exoplayer2.upstream.DataSpec r2 = r2.dataSpec     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L32
            r3.removeDataSpec(r2)     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L32
            int r1 = r1 + 1
            goto L10
        L24:
            r0 = move-exception
            goto L2c
        L26:
            com.google.android.exoplayer2.upstream.DataSpec r0 = r3.manifestDataSpec
            r3.removeDataSpec(r0)
            return
        L2c:
            com.google.android.exoplayer2.upstream.DataSpec r1 = r3.manifestDataSpec
            r3.removeDataSpec(r1)
            throw r0
        L32:
            com.google.android.exoplayer2.upstream.DataSpec r0 = r3.manifestDataSpec
            r3.removeDataSpec(r0)
            return
    }
}
