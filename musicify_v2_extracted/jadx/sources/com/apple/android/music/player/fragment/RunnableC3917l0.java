package com.apple.android.music.player.fragment;

import androidx.fragment.app.ComponentCallbacksC2867o;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3917l0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f46803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlayerMainFragment.l f46804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PlayerMainFragment f46805c;

    public RunnableC3917l0(PlayerMainFragment playerMainFragment, ComponentCallbacksC2867o componentCallbacksC2867o, PlayerMainFragment.l lVar) {
        this.f46805c = playerMainFragment;
        this.f46803a = componentCallbacksC2867o;
        this.f46804b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f46803a;
        if (componentCallbacksC2867o != null) {
            PlayerMainFragment.l lVar = PlayerMainFragment.l.SONG;
            PlayerMainFragment playerMainFragment = this.f46805c;
            if (this.f46804b == lVar || playerMainFragment.f46645a == lVar) {
                PlayerMainFragment.h1(playerMainFragment, playerMainFragment.f46645a == lVar, (p433v5.p) componentCallbacksC2867o.getSharedElementEnterTransition());
            }
        }
    }
}
