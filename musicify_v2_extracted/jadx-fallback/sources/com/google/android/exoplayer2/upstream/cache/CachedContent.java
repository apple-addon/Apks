package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class CachedContent {
    private static final java.lang.String TAG = "CachedContent";
    private final java.util.TreeSet<com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan> cachedSpans;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public final int f52591id;
    public final java.lang.String key;
    private boolean locked;
    private com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata metadata;

    public CachedContent(int r2, java.lang.String r3) {
            r1 = this;
            com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r0 = com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata.EMPTY
            r1.<init>(r2, r3, r0)
            return
    }

    public CachedContent(int r1, java.lang.String r2, com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r3) {
            r0 = this;
            r0.<init>()
            r0.f52591id = r1
            r0.key = r2
            r0.metadata = r3
            java.util.TreeSet r1 = new java.util.TreeSet
            r1.<init>()
            r0.cachedSpans = r1
            return
    }

    public void addSpan(com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r1) {
            r0 = this;
            java.util.TreeSet<com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan> r0 = r0.cachedSpans
            r0.add(r1)
            return
    }

    public boolean applyMetadataMutations(com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations r2) {
            r1 = this;
            com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r0 = r1.metadata
            com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r2 = r0.copyWithMutationsApplied(r2)
            r1.metadata = r2
            boolean r1 = r2.equals(r0)
            r1 = r1 ^ 1
            return r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L37
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.google.android.exoplayer2.upstream.cache.CachedContent> r3 = com.google.android.exoplayer2.upstream.cache.CachedContent.class
            if (r3 == r2) goto L10
            goto L37
        L10:
            com.google.android.exoplayer2.upstream.cache.CachedContent r5 = (com.google.android.exoplayer2.upstream.cache.CachedContent) r5
            int r2 = r4.f52591id
            int r3 = r5.f52591id
            if (r2 != r3) goto L37
            java.lang.String r2 = r4.key
            java.lang.String r3 = r5.key
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L37
            java.util.TreeSet<com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan> r2 = r4.cachedSpans
            java.util.TreeSet<com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan> r3 = r5.cachedSpans
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L37
            com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r4 = r4.metadata
            com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r5 = r5.metadata
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L37
            return r0
        L37:
            return r1
    }

    public long getCachedBytesLength(long r10, long r12) {
            r9 = this;
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r0 = r9.getSpan(r10)
            boolean r1 = r0.isHoleSpan()
            if (r1 == 0) goto L1e
            boolean r9 = r0.isOpenEnded()
            if (r9 == 0) goto L16
            r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L18
        L16:
            long r9 = r0.length
        L18:
            long r9 = java.lang.Math.min(r9, r12)
            long r9 = -r9
            return r9
        L1e:
            long r1 = r10 + r12
            long r3 = r0.position
            long r5 = r0.length
            long r3 = r3 + r5
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 >= 0) goto L52
            java.util.TreeSet<com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan> r9 = r9.cachedSpans
            r5 = 0
            java.util.NavigableSet r9 = r9.tailSet(r0, r5)
            java.util.Iterator r9 = r9.iterator()
        L34:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r0 = r9.next()
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r0 = (com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan) r0
            long r5 = r0.position
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 <= 0) goto L47
            goto L52
        L47:
            long r7 = r0.length
            long r5 = r5 + r7
            long r3 = java.lang.Math.max(r3, r5)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L34
        L52:
            long r3 = r3 - r10
            long r9 = java.lang.Math.min(r3, r12)
            return r9
    }

    public com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata getMetadata() {
            r0 = this;
            com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r0 = r0.metadata
            return r0
    }

    public com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan getSpan(long r7) {
            r6 = this;
            java.lang.String r0 = r6.key
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r0 = com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan.createLookup(r0, r7)
            java.util.TreeSet<com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan> r1 = r6.cachedSpans
            java.lang.Object r1 = r1.floor(r0)
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r1 = (com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan) r1
            if (r1 == 0) goto L1a
            long r2 = r1.position
            long r4 = r1.length
            long r2 = r2 + r4
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 <= 0) goto L1a
            return r1
        L1a:
            java.util.TreeSet<com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan> r1 = r6.cachedSpans
            java.lang.Object r0 = r1.ceiling(r0)
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r0 = (com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan) r0
            if (r0 != 0) goto L2b
            java.lang.String r6 = r6.key
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r6 = com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan.createOpenHole(r6, r7)
            return r6
        L2b:
            java.lang.String r6 = r6.key
            long r0 = r0.position
            long r0 = r0 - r7
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r6 = com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan.createClosedHole(r6, r7, r0)
            return r6
    }

    public java.util.TreeSet<com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan> getSpans() {
            r0 = this;
            java.util.TreeSet<com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan> r0 = r0.cachedSpans
            return r0
    }

    public int hashCode() {
            r3 = this;
            int r0 = r3.f52591id
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.key
            int r0 = J3.C.a(r0, r1, r2)
            com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r3 = r3.metadata
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public boolean isEmpty() {
            r0 = this;
            java.util.TreeSet<com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan> r0 = r0.cachedSpans
            boolean r0 = r0.isEmpty()
            return r0
    }

    public boolean isLocked() {
            r0 = this;
            boolean r0 = r0.locked
            return r0
    }

    public boolean removeSpan(com.google.android.exoplayer2.upstream.cache.CacheSpan r1) {
            r0 = this;
            java.util.TreeSet<com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan> r0 = r0.cachedSpans
            boolean r0 = r0.remove(r1)
            if (r0 == 0) goto Lf
            java.io.File r0 = r1.file
            r0.delete()
            r0 = 1
            return r0
        Lf:
            r0 = 0
            return r0
    }

    public com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan setLastTouchTimestamp(com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r8, long r9, boolean r11) {
            r7 = this;
            java.util.TreeSet<com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan> r0 = r7.cachedSpans
            boolean r0 = r0.remove(r8)
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            java.io.File r0 = r8.file
            if (r11 == 0) goto L3e
            java.io.File r1 = r0.getParentFile()
            long r3 = r8.position
            int r2 = r7.f52591id
            r5 = r9
            java.io.File r9 = com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan.getCacheFile(r1, r2, r3, r5)
            boolean r10 = r0.renameTo(r9)
            if (r10 == 0) goto L22
            r0 = r9
            goto L3f
        L22:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Failed to rename "
            r10.<init>(r11)
            r10.append(r0)
            java.lang.String r11 = " to "
            r10.append(r11)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            java.lang.String r10 = "CachedContent"
            com.google.android.exoplayer2.util.Log.w(r10, r9)
            goto L3f
        L3e:
            r5 = r9
        L3f:
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r8 = r8.copyWithFileAndLastTouchTimestamp(r0, r5)
            java.util.TreeSet<com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan> r7 = r7.cachedSpans
            r7.add(r8)
            return r8
    }

    public void setLocked(boolean r1) {
            r0 = this;
            r0.locked = r1
            return
    }
}
