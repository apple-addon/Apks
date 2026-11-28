package com.apple.android.music.player.fragment;

import com.apple.android.music.common.fragment.C3464a;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3919m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3464a f46849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlayerMainFragment.l f46850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PlayerMainFragment f46851c;

    public RunnableC3919m0(PlayerMainFragment playerMainFragment, C3464a c3464a, PlayerMainFragment.l lVar) {
        this.f46851c = playerMainFragment;
        this.f46849a = c3464a;
        this.f46850b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3464a c3464a = this.f46849a;
        if (c3464a instanceof AbstractC3918m) {
            AbstractC3918m abstractC3918m = (AbstractC3918m) c3464a;
            abstractC3918m.D1();
            PlayerMainFragment playerMainFragment = this.f46851c;
            abstractC3918m.f46816a.f46399T = playerMainFragment.f46649c;
            PlayerMainFragment.l lVar = PlayerMainFragment.l.SONG;
            if (this.f46850b == lVar || playerMainFragment.f46645a == lVar) {
                PlayerMainFragment.h1(playerMainFragment, playerMainFragment.f46645a == lVar, (p433v5.p) abstractC3918m.getSharedElementEnterTransition());
            }
        }
    }
}
