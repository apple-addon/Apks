package com.apple.android.music.player.fragment;

import android.animation.ValueAnimator;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3903e0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f46767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FullWidthAlphaGradientFlexboxLayout f46768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int[] f46769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46770d;

    public C3903e0(PlayerLyricsViewFragment playerLyricsViewFragment, boolean z10, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, int[] iArr) {
        this.f46770d = playerLyricsViewFragment;
        this.f46767a = z10;
        this.f46768b = fullWidthAlphaGradientFlexboxLayout;
        this.f46769c = iArr;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z10 = this.f46767a;
        float fFloatValue = !z10 ? ((Float) valueAnimator.getAnimatedValue()).floatValue() + 0.0f : 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f46770d.f46573p0.getClass();
        float[] fArrM0 = com.apple.android.music.player.A.m0(fFloatValue, 1.5f, z10);
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout = this.f46768b;
        fullWidthAlphaGradientFlexboxLayout.getClass();
        FullWidthAlphaGradientFlexboxLayout.b position = FullWidthAlphaGradientFlexboxLayout.b.TOP;
        kotlin.jvm.internal.l.g(position, "position");
        fullWidthAlphaGradientFlexboxLayout.f42326T.get(0).b(this.f46769c, fArrM0, null);
    }
}
