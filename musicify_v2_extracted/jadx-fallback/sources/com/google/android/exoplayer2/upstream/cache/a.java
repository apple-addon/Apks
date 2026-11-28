package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements java.util.Comparator {
    @Override // java.util.Comparator
    public final int compare(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            com.google.android.exoplayer2.upstream.cache.CacheSpan r1 = (com.google.android.exoplayer2.upstream.cache.CacheSpan) r1
            com.google.android.exoplayer2.upstream.cache.CacheSpan r2 = (com.google.android.exoplayer2.upstream.cache.CacheSpan) r2
            int r0 = com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor.a(r1, r2)
            return r0
    }
}
