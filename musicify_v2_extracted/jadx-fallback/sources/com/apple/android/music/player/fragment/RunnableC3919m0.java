package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3919m0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.fragment.C3464a f46849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment.l f46850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46851c;

    public RunnableC3919m0(com.apple.android.music.player.fragment.PlayerMainFragment r1, com.apple.android.music.common.fragment.C3464a r2, com.apple.android.music.player.fragment.PlayerMainFragment.l r3) {
            r0 = this;
            r0.<init>()
            r0.f46851c = r1
            r0.f46849a = r2
            r0.f46850b = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            com.apple.android.music.common.fragment.a r0 = r4.f46849a
            boolean r1 = r0 instanceof com.apple.android.music.player.fragment.AbstractC3918m
            if (r1 == 0) goto L2d
            com.apple.android.music.player.fragment.m r0 = (com.apple.android.music.player.fragment.AbstractC3918m) r0
            r0.D1()
            com.apple.android.music.player.fragment.PlayerMainFragment r1 = r4.f46851c
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r2 = r1.f46649c
            com.apple.android.music.player.e1 r3 = r0.f46816a
            r3.f46399T = r2
            com.apple.android.music.player.fragment.PlayerMainFragment$l r2 = com.apple.android.music.player.fragment.PlayerMainFragment.l.SONG
            com.apple.android.music.player.fragment.PlayerMainFragment$l r4 = r4.f46850b
            if (r4 == r2) goto L1d
            com.apple.android.music.player.fragment.PlayerMainFragment$l r4 = r1.f46645a
            if (r4 != r2) goto L2d
        L1d:
            com.apple.android.music.player.fragment.PlayerMainFragment$l r4 = r1.f46645a
            if (r4 != r2) goto L23
            r4 = 1
            goto L24
        L23:
            r4 = 0
        L24:
            java.lang.Object r0 = r0.getSharedElementEnterTransition()
            v5.p r0 = (p433v5.p) r0
            com.apple.android.music.player.fragment.PlayerMainFragment.h1(r1, r4, r0)
        L2d:
            return
    }
}
