package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E implements android.animation.Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p338q8.AbstractC6045o9 f45949a;

    public E(p338q8.AbstractC6045o9 r1) {
            r0 = this;
            r0.<init>()
            r0.f45949a = r1
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(android.animation.Animator r1) {
            r0 = this;
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            q8.o9 r1 = r1.f45949a
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r1 = r1.f73128X
            java.lang.String r2 = "bgLineFlexbox"
            kotlin.jvm.internal.l.f(r1, r2)
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            if (r2 == 0) goto L16
            r0 = -2
            r2.height = r0
            r1.setLayoutParams(r2)
            return
        L16:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r1.<init>(r2)
            throw r1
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
