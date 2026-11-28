package com.apple.android.music.player;

import android.animation.Animator;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;

/* JADX INFO: renamed from: com.apple.android.music.player.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13603K implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullWidthAlphaGradientFlexboxLayout.C12077a f47235a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f47236b;

    public C13603K(FullWidthAlphaGradientFlexboxLayout.C12077a c12077a, boolean z10) {
        this.f47235a = c12077a;
        this.f47236b = z10;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f47235a.m16139a(this.f47236b);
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
