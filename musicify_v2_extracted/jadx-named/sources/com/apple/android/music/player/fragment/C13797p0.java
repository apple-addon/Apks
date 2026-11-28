package com.apple.android.music.player.fragment;

import com.apple.android.music.player.C13658f1;
import p910v5.AbstractC23659p;
import p910v5.C23662s;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13797p0 extends C23662s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerMainFragment f48152a;

    public C13797p0(PlayerMainFragment playerMainFragment) {
        this.f48152a = playerMainFragment;
    }

    @Override // p910v5.AbstractC23659p.d
    /* JADX INFO: renamed from: e */
    public final void mo17323e(AbstractC23659p abstractC23659p) {
        PlayerMainFragment playerMainFragment = this.f48152a;
        playerMainFragment.f47931k = false;
        if (playerMainFragment.f47930j || playerMainFragment.f47916a == PlayerMainFragment.EnumC13745l.LYRICS) {
            return;
        }
        C13658f1.m17314g(playerMainFragment.getActivity(), playerMainFragment.f47916a);
    }
}
