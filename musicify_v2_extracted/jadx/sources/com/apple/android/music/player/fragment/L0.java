package com.apple.android.music.player.fragment;

import Sb.RunnableC2207h5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L0 extends p433v5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerSongViewFragment f46466a;

    public L0(PlayerSongViewFragment playerSongViewFragment) {
        this.f46466a = playerSongViewFragment;
    }

    @Override // v5.p.d
    public final void e(p433v5.p transition) {
        kotlin.jvm.internal.l.g(transition, "transition");
        String str = PlayerSongViewFragment.f46687t0;
        transition.y(this);
        PlayerSongViewFragment playerSongViewFragment = this.f46466a;
        playerSongViewFragment.f46697i0 = false;
        if (!playerSongViewFragment.f46698j0 || playerSongViewFragment.f46696h0) {
            return;
        }
        playerSongViewFragment.f46813V.post(new RunnableC2207h5(playerSongViewFragment, 2));
    }

    @Override // p433v5.s, v5.p.d
    public final void f(p433v5.p transition) {
        kotlin.jvm.internal.l.g(transition, "transition");
        String str = PlayerSongViewFragment.f46687t0;
        this.f46466a.f46697i0 = true;
    }
}
