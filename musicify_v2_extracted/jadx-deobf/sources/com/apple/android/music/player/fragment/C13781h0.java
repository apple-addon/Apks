package com.apple.android.music.player.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13781h0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public boolean f48059a = false;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ObjectAnimator f48060b;

    public C13781h0(ObjectAnimator objectAnimator) {
        this.f48060b = objectAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f48059a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f48059a) {
            return;
        }
        this.f48060b.start();
    }
}
