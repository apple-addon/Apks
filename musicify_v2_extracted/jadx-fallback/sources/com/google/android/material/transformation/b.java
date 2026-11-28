package com.google.android.material.transformation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p207jf.e f55369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.graphics.drawable.Drawable f55370b;

    public b(p207jf.e r1, android.graphics.drawable.Drawable r2) {
            r0 = this;
            r0.f55369a = r1
            r0.f55370b = r2
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            jf.e r0 = r0.f55369a
            r1 = 0
            r0.setCircularRevealOverlayDrawable(r1)
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            jf.e r1 = r0.f55369a
            android.graphics.drawable.Drawable r0 = r0.f55370b
            r1.setCircularRevealOverlayDrawable(r0)
            return
    }
}
