package com.apple.android.medialibrary.results;

import android.content.ComponentCallbacks;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.util.LruCache;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: com.apple.android.medialibrary.results.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacksC10526m implements ComponentCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: a */
    public LruCache<Integer, CollectionItemView> f38425a;

    /* JADX INFO: renamed from: a */
    public final void m15169a(int i10, CollectionItemView collectionItemView) {
        this.f38425a.put(Integer.valueOf(i10), collectionItemView);
    }

    /* JADX INFO: renamed from: b */
    public final CollectionItemView m15170b(int i10) {
        return this.f38425a.get(Integer.valueOf(i10));
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f38425a.evictAll();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        LruCache<Integer, CollectionItemView> lruCache = this.f38425a;
        if (i10 >= 60) {
            lruCache.evictAll();
        } else if (i10 >= 40) {
            lruCache.trimToSize(lruCache.size() / 2);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
