package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3905f0 extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout f46775a;

    public C3905f0(com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r1) {
            r0 = this;
            r0.f46775a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            r2 = 2131363503(0x7f0a06af, float:1.8346817E38)
            r0 = 0
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r1 = r1.f46775a
            r1.setTag(r2, r0)
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r2) {
            r1 = this;
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r1 = r1.f46775a
            r0 = 2131363503(0x7f0a06af, float:1.8346817E38)
            r1.setTag(r0, r2)
            return
    }
}
