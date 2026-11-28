package com.apple.android.music.player.fragment;

import androidx.fragment.app.ComponentCallbacksC9028o;
import p910v5.AbstractC23659p;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC13789l0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ComponentCallbacksC9028o f48075a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlayerMainFragment.EnumC13745l f48076b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PlayerMainFragment f48077c;

    public RunnableC13789l0(PlayerMainFragment playerMainFragment, ComponentCallbacksC9028o componentCallbacksC9028o, PlayerMainFragment.EnumC13745l enumC13745l) {
        this.f48077c = playerMainFragment;
        this.f48075a = componentCallbacksC9028o;
        this.f48076b = enumC13745l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f48075a;
        if (componentCallbacksC9028o != null) {
            PlayerMainFragment.EnumC13745l enumC13745l = PlayerMainFragment.EnumC13745l.SONG;
            PlayerMainFragment playerMainFragment = this.f48077c;
            if (this.f48076b == enumC13745l || playerMainFragment.f47916a == enumC13745l) {
                PlayerMainFragment.m17390h1(playerMainFragment, playerMainFragment.f47916a == enumC13745l, (AbstractC23659p) componentCallbacksC9028o.getSharedElementEnterTransition());
            }
        }
    }
}
