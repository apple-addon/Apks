package com.google.android.exoplayer2.upstream.cache;

import java.util.Comparator;

/* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.cache.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C16455a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return LeastRecentlyUsedCacheEvictor.compare((CacheSpan) obj, (CacheSpan) obj2);
    }
}
