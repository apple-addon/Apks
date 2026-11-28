package com.apple.android.music.player.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ObjectAnimator f46441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlayerSongViewFragment f46442b;

    public D0(ObjectAnimator objectAnimator, PlayerSongViewFragment playerSongViewFragment) {
        this.f46441a = objectAnimator;
        this.f46442b = playerSongViewFragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
        this.f46441a.removeListener(this);
        String str = PlayerSongViewFragment.f46687t0;
        this.f46442b.Q1().enablePlayerBackgroundAnimation(true);
    }
}
