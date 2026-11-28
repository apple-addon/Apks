package com.apple.android.music.player.fragment;

import kotlin.jvm.internal.C19981l;
import p389Sb.RunnableC6065h5;
import p910v5.AbstractC23659p;
import p910v5.C23662s;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13682L0 extends C23662s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerSongViewFragment f47737a;

    public C13682L0(PlayerSongViewFragment playerSongViewFragment) {
        this.f47737a = playerSongViewFragment;
    }

    @Override // p910v5.AbstractC23659p.d
    /* JADX INFO: renamed from: e */
    public final void mo17323e(AbstractC23659p transition) {
        C19981l.m26525g(transition, "transition");
        String str = PlayerSongViewFragment.f47959t0;
        transition.mo30032y(this);
        PlayerSongViewFragment playerSongViewFragment = this.f47737a;
        playerSongViewFragment.f47969i0 = false;
        if (!playerSongViewFragment.f47970j0 || playerSongViewFragment.f47968h0) {
            return;
        }
        playerSongViewFragment.f48085V.post(new RunnableC6065h5(playerSongViewFragment, 2));
    }

    @Override // p910v5.C23662s, p910v5.AbstractC23659p.d
    /* JADX INFO: renamed from: f */
    public final void mo17324f(AbstractC23659p transition) {
        C19981l.m26525g(transition, "transition");
        String str = PlayerSongViewFragment.f47959t0;
        this.f47737a.f47969i0 = true;
    }
}
