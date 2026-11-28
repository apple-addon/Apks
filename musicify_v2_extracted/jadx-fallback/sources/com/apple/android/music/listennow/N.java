package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N implements androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.listennow.ListenNowFragment f45183a;

    public N(com.apple.android.music.listennow.ListenNowFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f45183a = r1
            return
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
    public final void a() {
            r1 = this;
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = com.apple.android.music.listennow.ListenNowFragment.f45070d0
            com.apple.android.music.listennow.ListenNowFragment r1 = r1.f45183a
            com.apple.android.music.listennow.ListenNowViewModel r1 = r1.D1()
            r0 = 1
            r1.reload(r0)
            return
    }
}
