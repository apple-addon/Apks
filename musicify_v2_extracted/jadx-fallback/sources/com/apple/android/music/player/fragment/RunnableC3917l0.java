package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3917l0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f46803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment.l f46804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46805c;

    public RunnableC3917l0(com.apple.android.music.player.fragment.PlayerMainFragment r1, androidx.fragment.app.ComponentCallbacksC2867o r2, com.apple.android.music.player.fragment.PlayerMainFragment.l r3) {
            r0 = this;
            r0.<init>()
            r0.f46805c = r1
            r0.f46803a = r2
            r0.f46804b = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            androidx.fragment.app.o r0 = r3.f46803a
            if (r0 == 0) goto L20
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = com.apple.android.music.player.fragment.PlayerMainFragment.l.SONG
            com.apple.android.music.player.fragment.PlayerMainFragment r2 = r3.f46805c
            com.apple.android.music.player.fragment.PlayerMainFragment$l r3 = r3.f46804b
            if (r3 == r1) goto L10
            com.apple.android.music.player.fragment.PlayerMainFragment$l r3 = r2.f46645a
            if (r3 != r1) goto L20
        L10:
            com.apple.android.music.player.fragment.PlayerMainFragment$l r3 = r2.f46645a
            if (r3 != r1) goto L16
            r3 = 1
            goto L17
        L16:
            r3 = 0
        L17:
            java.lang.Object r0 = r0.getSharedElementEnterTransition()
            v5.p r0 = (p433v5.p) r0
            com.apple.android.music.player.fragment.PlayerMainFragment.h1(r2, r3, r0)
        L20:
            return
    }
}
