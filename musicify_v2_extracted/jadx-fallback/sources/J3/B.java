package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements C3.C1004w.a, Dh.e, com.google.android.exoplayer2.util.EventDispatcher.Event, com.google.android.exoplayer2.upstream.cache.CacheKeyFactory, com.airbnb.epoxy.g0 {
    public static java.lang.String a(java.lang.StringBuilder r0, java.lang.String r1, java.lang.String r2) {
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public static java.util.HashMap b(java.lang.String r1, java.lang.String r2) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r0.put(r1, r2)
            return r0
    }

    public static void c(java.lang.StringBuilder r0, java.lang.String r1, long r2, java.lang.String r4) {
            r0.append(r1)
            r0.append(r2)
            r0.append(r4)
            return
    }

    public static void e(java.lang.StringBuilder r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.String r4) {
            r0.append(r1)
            r0.append(r2)
            r0.append(r3)
            r0.append(r4)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.music.AppleMusicApplication$d r0 = r0.f37773b
            r0.a(r1)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheKeyFactory
    public java.lang.String buildCacheKey(com.google.android.exoplayer2.upstream.DataSpec r1) {
            r0 = this;
            java.lang.String r0 = com.google.android.exoplayer2.upstream.cache.CacheUtil.a(r1)
            return r0
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.Q r1 = (com.apple.android.music.Q) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.O(r1, r2)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(java.lang.Object r1) {
            r0 = this;
            com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener r1 = (com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener) r1
            r1.onDrmKeysRestored()
            return
    }
}
