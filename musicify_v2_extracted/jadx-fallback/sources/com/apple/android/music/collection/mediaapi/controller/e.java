package com.apple.android.music.collection.mediaapi.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends androidx.recyclerview.widget.RecyclerView.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c f38586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.D f38587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p338q8.AbstractC5988l3 f38589d;

    public e(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c r1, kotlin.jvm.internal.D r2, com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r3, p338q8.AbstractC5988l3 r4) {
            r0 = this;
            r0.f38586a = r1
            r0.f38587b = r2
            r0.f38588c = r3
            r0.f38589d = r4
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void a() {
            r4 = this;
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$c r0 = r4.f38586a
            androidx.recyclerview.widget.e<T> r1 = r0.f33600d
            java.util.List<T> r1 = r1.f33401f
            int r1 = r1.size()
            kotlin.jvm.internal.D r2 = r4.f38587b
            int r3 = r2.f62967a
            if (r1 <= r3) goto L21
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1 = r4.f38588c
            androidx.viewpager2.widget.ViewPager2 r1 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCoverViewPager$p(r1)
            if (r1 == 0) goto L1e
            int r2 = r2.f62967a
            r3 = 0
            r1.d(r2, r3)
        L1e:
            r0.v(r4)
        L21:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void b(int r2, int r3) {
            r1 = this;
            if (r2 < 0) goto L1b
            kotlin.jvm.internal.D r2 = r1.f38587b
            int r0 = r2.f62967a
            if (r3 < r0) goto L1b
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r3 = r1.f38588c
            androidx.viewpager2.widget.ViewPager2 r3 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCoverViewPager$p(r3)
            if (r3 == 0) goto L16
            int r2 = r2.f62967a
            r0 = 0
            r3.d(r2, r0)
        L16:
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$c r2 = r1.f38586a
            r2.v(r1)
        L1b:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void d(int r2, int r3) {
            r1 = this;
            if (r2 < 0) goto L27
            kotlin.jvm.internal.D r2 = r1.f38587b
            int r0 = r2.f62967a
            if (r3 < r0) goto L27
            q8.l3 r3 = r1.f38589d
            com.google.android.material.tabs.TabLayout r3 = r3.f72843Y
            java.lang.String r0 = "editplaylistArtworkTablayout"
            kotlin.jvm.internal.l.f(r3, r0)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = r1.f38588c
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$createTabLayout(r0, r3)
            androidx.viewpager2.widget.ViewPager2 r3 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCoverViewPager$p(r0)
            if (r3 == 0) goto L22
            int r2 = r2.f62967a
            r0 = 0
            r3.d(r2, r0)
        L22:
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$c r2 = r1.f38586a
            r2.v(r1)
        L27:
            return
    }
}
