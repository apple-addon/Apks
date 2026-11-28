package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46884a;

    public r0(com.apple.android.music.player.fragment.PlayerMainFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46884a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            com.apple.android.music.player.fragment.PlayerMainFragment r4 = r4.f46884a
            boolean r0 = r4.isAdded()
            if (r0 == 0) goto L46
            android.view.View r0 = com.apple.android.music.player.fragment.PlayerMainFragment.f1(r4)
            if (r0 == 0) goto L13
            com.apple.android.music.player.fragment.PlayerMainFragment$i r1 = r4.f46646a0
            r1.f(r0)
        L13:
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r0 = r4.f46649c
            com.apple.android.music.player.fragment.PlayerMainFragment$i r1 = r4.f46646a0
            if (r1 == 0) goto L34
            r0.I(r1)
            com.apple.android.music.player.fragment.PlayerMainFragment$i r1 = r4.f46646a0
            r0.x(r1)
            android.view.View r1 = r4.getView()
            if (r1 == 0) goto L34
            com.apple.android.music.player.fragment.PlayerMainFragment$i r2 = r4.f46646a0
            android.view.ViewParent r1 = r1.getParent()
            android.view.View r1 = (android.view.View) r1
            int r3 = r0.f54409n0
            r2.c(r1, r3)
        L34:
            com.apple.android.music.player.e1 r1 = r4.f46662y
            r1.f46399T = r0
            androidx.fragment.app.o r4 = r4.m1()
            boolean r1 = r4 instanceof com.apple.android.music.player.fragment.AbstractC3918m
            if (r1 == 0) goto L46
            com.apple.android.music.player.fragment.m r4 = (com.apple.android.music.player.fragment.AbstractC3918m) r4
            com.apple.android.music.player.e1 r4 = r4.f46816a
            r4.f46399T = r0
        L46:
            return
    }
}
