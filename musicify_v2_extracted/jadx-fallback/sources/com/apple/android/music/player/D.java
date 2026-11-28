package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.animation.ArgbEvaluator f45943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int[] f45944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f45945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.A f45946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int[] f45947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a f45948f;

    public D(int[] r1, java.util.ArrayList r2, com.apple.android.music.player.A r3, int[] r4, com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a r5) {
            r0 = this;
            r0.<init>()
            r0.f45944b = r1
            r0.f45945c = r2
            r0.f45946d = r3
            r0.f45947e = r4
            r0.f45948f = r5
            android.animation.ArgbEvaluator r1 = new android.animation.ArgbEvaluator
            r1.<init>()
            r0.f45943a = r1
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r6) {
            r5 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.Object r6 = r6.getAnimatedValue()
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Float"
            kotlin.jvm.internal.l.e(r6, r0)
            java.lang.Float r6 = (java.lang.Float) r6
            float r6 = r6.floatValue()
            android.animation.ArgbEvaluator r0 = r5.f45943a
            java.util.ArrayList r1 = r5.f45945c
            r2 = 0
            java.lang.Object r3 = r1.get(r2)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            int[] r4 = r5.f45944b
            r3 = r4[r3]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.android.music.player.A r4 = r5.f45946d
            int[] r4 = r4.f45834Y
            r4 = r4[r2]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r6 = r0.evaluate(r6, r3, r4)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r6, r0)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r0 = r1.size()
        L48:
            int[] r3 = r5.f45947e
            if (r2 >= r0) goto L5b
            java.lang.Object r4 = r1.get(r2)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r3[r4] = r6
            int r2 = r2 + 1
            goto L48
        L5b:
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r5 = r5.f45948f
            float[] r6 = r5.f42336h
            r0 = 0
            r5.b(r3, r6, r0)
            return
    }
}
