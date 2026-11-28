package com.apple.android.music.player.fragment;

import android.animation.ValueAnimator;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.player.C13583A;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13775e0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f48039a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FullWidthAlphaGradientFlexboxLayout f48040b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int[] f48041c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ PlayerLyricsViewFragment f48042d;

    public C13775e0(PlayerLyricsViewFragment playerLyricsViewFragment, boolean z10, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, int[] iArr) {
        this.f48042d = playerLyricsViewFragment;
        this.f48039a = z10;
        this.f48040b = fullWidthAlphaGradientFlexboxLayout;
        this.f48041c = iArr;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z10 = this.f48039a;
        float fFloatValue = !z10 ? ((Float) valueAnimator.getAnimatedValue()).floatValue() + 0.0f : 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f48042d.f47844p0.getClass();
        float[] fArrM17157m0 = C13583A.m17157m0(fFloatValue, 1.5f, z10);
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout = this.f48040b;
        fullWidthAlphaGradientFlexboxLayout.getClass();
        FullWidthAlphaGradientFlexboxLayout.EnumC12078b position = FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP;
        C19981l.m26525g(position, "position");
        fullWidthAlphaGradientFlexboxLayout.f43524T.get(0).m16140b(this.f48041c, fArrM17157m0, null);
    }
}
