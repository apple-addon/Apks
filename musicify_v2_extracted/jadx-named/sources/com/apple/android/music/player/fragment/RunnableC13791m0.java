package com.apple.android.music.player.fragment;

import com.apple.android.music.common.fragment.C11883a;
import p910v5.AbstractC23659p;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC13791m0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11883a f48122a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlayerMainFragment.EnumC13745l f48123b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PlayerMainFragment f48124c;

    public RunnableC13791m0(PlayerMainFragment playerMainFragment, C11883a c11883a, PlayerMainFragment.EnumC13745l enumC13745l) {
        this.f48124c = playerMainFragment;
        this.f48122a = c11883a;
        this.f48123b = enumC13745l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C11883a c11883a = this.f48122a;
        if (c11883a instanceof AbstractC13790m) {
            AbstractC13790m abstractC13790m = (AbstractC13790m) c11883a;
            abstractC13790m.mo17326D1();
            PlayerMainFragment playerMainFragment = this.f48124c;
            abstractC13790m.f48088a.f47670T = playerMainFragment.f47920c;
            PlayerMainFragment.EnumC13745l enumC13745l = PlayerMainFragment.EnumC13745l.SONG;
            if (this.f48123b == enumC13745l || playerMainFragment.f47916a == enumC13745l) {
                PlayerMainFragment.m17390h1(playerMainFragment, playerMainFragment.f47916a == enumC13745l, (AbstractC23659p) abstractC13790m.getSharedElementEnterTransition());
            }
        }
    }
}
