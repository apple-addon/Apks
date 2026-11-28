package com.apple.android.music.player.fragment;

import com.apple.android.music.player.f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class q0 extends p433v5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerMainFragment f46881a;

    public q0(PlayerMainFragment playerMainFragment) {
        this.f46881a = playerMainFragment;
    }

    @Override // v5.p.d
    public final void e(p433v5.p pVar) {
        PlayerMainFragment playerMainFragment = this.f46881a;
        playerMainFragment.f46659j = false;
        if (playerMainFragment.f46660k || playerMainFragment.f46645a == PlayerMainFragment.l.LYRICS) {
            return;
        }
        f1.g(playerMainFragment.getActivity(), playerMainFragment.f46645a);
    }
}
