package com.apple.android.music.listennow;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.model.notifications.BannerTargetLocation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N implements SwipeRefreshLayout.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListenNowFragment f45183a;

    public N(ListenNowFragment listenNowFragment) {
        this.f45183a = listenNowFragment;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
    public final void a() {
        BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
        this.f45183a.D1().reload(true);
    }
}
