package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3907g0 extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f46781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout f46782b;

    public C3907g0(com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r1) {
            r0 = this;
            r0.f46782b = r1
            r0.<init>()
            r1 = 0
            r0.f46781a = r1
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(android.animation.Animator r1) {
            r0 = this;
            r1 = 1
            r0.f46781a = r1
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            boolean r1 = r0.f46781a
            if (r1 != 0) goto La
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r0 = r0.f46782b
            r1 = 4
            r0.setVisibility(r1)
        La:
            return
    }
}
