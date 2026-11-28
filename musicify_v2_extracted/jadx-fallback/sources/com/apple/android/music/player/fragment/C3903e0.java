package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3903e0 implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f46767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout f46768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int[] f46769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46770d;

    public C3903e0(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1, boolean r2, com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r3, int[] r4) {
            r0 = this;
            r0.<init>()
            r0.f46770d = r1
            r0.f46767a = r2
            r0.f46768b = r3
            r0.f46769c = r4
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r4) {
            r3 = this;
            boolean r0 = r3.f46767a
            if (r0 != 0) goto L11
            java.lang.Object r4 = r4.getAnimatedValue()
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            r1 = 0
            float r4 = r4 + r1
            goto L1f
        L11:
            java.lang.Object r4 = r4.getAnimatedValue()
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            r1 = 1065353216(0x3f800000, float:1.0)
            float r4 = r1 - r4
        L1f:
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1 = r3.f46770d
            com.apple.android.music.player.A r1 = r1.f46573p0
            r1.getClass()
            r1 = 1069547520(0x3fc00000, float:1.5)
            float[] r4 = com.apple.android.music.player.A.m0(r4, r1, r0)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r0 = r3.f46768b
            r0.getClass()
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b r1 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.TOP
            java.lang.String r2 = "position"
            kotlin.jvm.internal.l.g(r1, r2)
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r0 = r0.f42326T
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r0 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a) r0
            int[] r3 = r3.f46769c
            r1 = 0
            r0.b(r3, r4, r1)
            return
    }
}
