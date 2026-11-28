package com.apple.android.music.player;

import android.animation.Animator;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FullWidthAlphaGradientFlexboxLayout.a f45970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f45971b;

    public K(FullWidthAlphaGradientFlexboxLayout.a aVar, boolean z10) {
        this.f45970a = aVar;
        this.f45971b = z10;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f45970a.a(this.f45971b);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
