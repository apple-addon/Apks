package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K implements android.animation.Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a f45970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f45971b;

    public K(com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f45970a = r1
            r0.f45971b = r2
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(android.animation.Animator r1) {
            r0 = this;
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r1 = r0.f45970a
            boolean r0 = r0.f45971b
            r1.a(r0)
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(android.animation.Animator r1) {
            r0 = this;
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            return
    }
}
