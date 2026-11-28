package com.apple.android.medialibrary.results;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements android.content.ComponentCallbacks, android.content.ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.util.LruCache<java.lang.Integer, com.apple.android.music.model.CollectionItemView> f37830a;

    public final void a(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            android.util.LruCache<java.lang.Integer, com.apple.android.music.model.CollectionItemView> r0 = r0.f37830a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.put(r1, r2)
            return
    }

    public final com.apple.android.music.model.CollectionItemView b(int r1) {
            r0 = this;
            android.util.LruCache<java.lang.Integer, com.apple.android.music.model.CollectionItemView> r0 = r0.f37830a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            return r0
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            return
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
            r0 = this;
            android.util.LruCache<java.lang.Integer, com.apple.android.music.model.CollectionItemView> r0 = r0.f37830a
            r0.evictAll()
            return
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int r2) {
            r1 = this;
            r0 = 60
            android.util.LruCache<java.lang.Integer, com.apple.android.music.model.CollectionItemView> r1 = r1.f37830a
            if (r2 < r0) goto La
            r1.evictAll()
            return
        La:
            r0 = 40
            if (r2 < r0) goto L17
            int r2 = r1.size()
            int r2 = r2 / 2
            r1.trimToSize(r2)
        L17:
            return
    }
}
