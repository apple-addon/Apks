package com.apple.android.music.player.fragment;

import com.apple.android.music.collection.mediaapi.fragment.RunnableC3279f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K0 extends p433v5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerSongViewFragment f46464a;

    public K0(PlayerSongViewFragment playerSongViewFragment) {
        this.f46464a = playerSongViewFragment;
    }

    @Override // v5.p.d
    public final void e(p433v5.p transition) {
        kotlin.jvm.internal.l.g(transition, "transition");
        String str = PlayerSongViewFragment.f46687t0;
        transition.y(this);
        PlayerSongViewFragment playerSongViewFragment = this.f46464a;
        playerSongViewFragment.f46696h0 = false;
        if (!playerSongViewFragment.f46698j0 || playerSongViewFragment.f46697i0) {
            return;
        }
        playerSongViewFragment.f46813V.post(new RunnableC3279f(playerSongViewFragment, 1));
    }

    @Override // p433v5.s, v5.p.d
    public final void f(p433v5.p transition) {
        kotlin.jvm.internal.l.g(transition, "transition");
        String str = PlayerSongViewFragment.f46687t0;
        this.f46464a.f46696h0 = true;
    }
}
