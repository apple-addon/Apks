package com.apple.android.music.player.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13779g0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public boolean f48053a = false;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FullWidthAlphaGradientFlexboxLayout f48054b;

    public C13779g0(FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout) {
        this.f48054b = fullWidthAlphaGradientFlexboxLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f48053a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f48053a) {
            return;
        }
        this.f48054b.setVisibility(4);
    }
}
