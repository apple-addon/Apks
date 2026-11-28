package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O1 implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38831a;

    public O1(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f38831a = r1
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            r1.removeOnLayoutChangeListener(r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = r0.f38831a
            q8.tb r2 = r0.f38934d
            java.lang.String r3 = "mBinding"
            r4 = 0
            if (r2 == 0) goto L52
            int r5 = r1.getHeight()
            android.view.ViewGroup$LayoutParams r6 = r1.getLayoutParams()
            boolean r7 = r6 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r7 == 0) goto L1b
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
            goto L1c
        L1b:
            r6 = r4
        L1c:
            r7 = 0
            if (r6 == 0) goto L22
            int r6 = r6.topMargin
            goto L23
        L22:
            r6 = r7
        L23:
            int r5 = r5 + r6
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r6 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r6 == 0) goto L2f
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            goto L30
        L2f:
            r1 = r4
        L30:
            if (r1 == 0) goto L34
            int r7 = r1.bottomMargin
        L34:
            int r5 = r5 + r7
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            int r1 = r1.intValue()
            com.google.android.material.appbar.CollapsingToolbarLayout r2 = r2.f73565a0
            r2.setMinimumHeight(r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            q8.tb r0 = r0.f38934d
            if (r0 == 0) goto L4e
            com.google.android.material.appbar.CollapsingToolbarLayout r0 = r0.f73565a0
            r0.getMinimumHeight()
            return
        L4e:
            kotlin.jvm.internal.l.m(r3)
            throw r4
        L52:
            kotlin.jvm.internal.l.m(r3)
            throw r4
    }
}
