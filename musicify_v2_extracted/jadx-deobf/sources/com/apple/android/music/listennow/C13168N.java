package com.apple.android.music.listennow;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.model.notifications.BannerTargetLocation;

/* JADX INFO: renamed from: com.apple.android.music.listennow.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13168N implements SwipeRefreshLayout.InterfaceC9513f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ListenNowFragment f46417a;

    public C13168N(ListenNowFragment listenNowFragment) {
        this.f46417a = listenNowFragment;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.InterfaceC9513f
    /* JADX INFO: renamed from: a */
    public final void mo2680a() {
        BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
        this.f46417a.m16829D1().reload(true);
    }
}
