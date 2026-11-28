package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43749a;

    public D(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f43749a = r1
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r1) {
            r0 = this;
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = r0.f43749a
            com.apple.android.music.common.banner.ActionBannerViewModel r0 = r0.f43811f0
            r1 = 0
            r0.notifySortBubbleTipVisible(r1)
            return
    }
}
