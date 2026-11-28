package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class q0 extends p433v5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46881a;

    public q0(com.apple.android.music.player.fragment.PlayerMainFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46881a = r1
            return
    }

    @Override // v5.p.d
    public final void e(p433v5.p r2) {
            r1 = this;
            r2 = 0
            com.apple.android.music.player.fragment.PlayerMainFragment r1 = r1.f46881a
            r1.f46659j = r2
            boolean r2 = r1.f46660k
            if (r2 != 0) goto L18
            com.apple.android.music.player.fragment.PlayerMainFragment$l r2 = r1.f46645a
            com.apple.android.music.player.fragment.PlayerMainFragment$l r0 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
            if (r2 == r0) goto L18
            androidx.fragment.app.t r2 = r1.getActivity()
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = r1.f46645a
            com.apple.android.music.player.f1.g(r2, r1)
        L18:
            return
    }
}
