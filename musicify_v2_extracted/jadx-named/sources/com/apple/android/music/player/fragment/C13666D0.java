package com.apple.android.music.player.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13666D0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ObjectAnimator f47712a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlayerSongViewFragment f47713b;

    public C13666D0(ObjectAnimator objectAnimator, PlayerSongViewFragment playerSongViewFragment) {
        this.f47712a = objectAnimator;
        this.f47713b = playerSongViewFragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        C19981l.m26525g(animation, "animation");
        this.f47712a.removeListener(this);
        String str = PlayerSongViewFragment.f47959t0;
        this.f47713b.m17414Q1().enablePlayerBackgroundAnimation(true);
    }
}
