package com.apple.android.music.player.fragment;

import android.os.Bundle;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC13787k0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerMainFragment.EnumC13745l f48071a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bundle f48072b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PlayerMainFragment f48073c;

    public RunnableC13787k0(PlayerMainFragment playerMainFragment, PlayerMainFragment.EnumC13745l enumC13745l, Bundle bundle) {
        this.f48073c = playerMainFragment;
        this.f48071a = enumC13745l;
        this.f48072b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = PlayerMainFragment.f47900g0;
        this.f48073c.m17401s1(this.f48071a, this.f48072b);
    }
}
