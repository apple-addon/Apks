package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.animation.ArgbEvaluator f45931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.A f45932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int[] f45933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.lang.Integer> f45934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.e f45935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.List<androidx.databinding.ViewDataBinding> f45936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p338q8.AbstractC6045o9 f45937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f45938h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int[] f45939j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.lang.Integer> f45940k;
    public final /* synthetic */ com.apple.android.music.player.A.a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ boolean f45941x;

    public C(com.apple.android.music.player.A r1, int[] r2, java.util.List<java.lang.Integer> r3, com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.e r4, java.util.List<? extends androidx.databinding.ViewDataBinding> r5, p338q8.AbstractC6045o9 r6, boolean r7, int[] r8, java.util.List<java.lang.Integer> r9, com.apple.android.music.player.A.a r10, boolean r11) {
            r0 = this;
            r0.<init>()
            r0.f45932b = r1
            r0.f45933c = r2
            r0.f45934d = r3
            r0.f45935e = r4
            r0.f45936f = r5
            r0.f45937g = r6
            r0.f45938h = r7
            r0.f45939j = r8
            r0.f45940k = r9
            r0.l = r10
            r0.f45941x = r11
            android.animation.ArgbEvaluator r1 = new android.animation.ArgbEvaluator
            r1.<init>()
            r0.f45931a = r1
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r14) {
            r13 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.Object r14 = r14.getAnimatedValue()
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Float"
            kotlin.jvm.internal.l.e(r14, r0)
            java.lang.Float r14 = (java.lang.Float) r14
            float r14 = r14.floatValue()
            android.animation.ArgbEvaluator r0 = r13.f45931a
            com.apple.android.music.player.A r1 = r13.f45932b
            int[] r2 = r1.f45834Y
            r3 = 0
            r2 = r2[r3]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int[] r1 = r1.f45833X
            r1 = r1[r3]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r14 = r0.evaluate(r14, r2, r1)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r14, r0)
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r14 = r14.intValue()
            com.apple.android.music.player.B r0 = new com.apple.android.music.player.B
            r0.<init>(r14)
            int[] r9 = r13.f45933c
            java.util.List<java.lang.Integer> r1 = r13.f45934d
            r0.invoke(r9, r1)
            q8.o9 r1 = r13.f45937g
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r7 = r1.f73128X
            java.lang.String r2 = "bgLineFlexbox"
            kotlin.jvm.internal.l.f(r7, r2)
            r12 = 4
            int[] r8 = new int[r12]
            r4 = r3
        L51:
            if (r4 >= r12) goto L58
            r8[r4] = r14
            int r4 = r4 + 1
            goto L51
        L58:
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b r11 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.TOP
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$e r5 = r13.f45935e
            java.util.List<androidx.databinding.ViewDataBinding> r6 = r13.f45936f
            boolean r10 = r13.f45938h
            com.apple.android.music.player.A r4 = r13.f45932b
            r4.X(r5, r6, r7, r8, r9, r10, r11)
            int[] r4 = r13.f45939j
            if (r4 == 0) goto La4
            java.util.List<java.lang.Integer> r6 = r13.f45940k
            if (r6 == 0) goto La4
            r0.invoke(r4, r6)
            com.apple.android.music.player.A$a r0 = r13.l
            android.util.ArrayMap<java.lang.Integer, com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$e> r0 = r0.f45868J
            if (r0 == 0) goto L84
            int r4 = r5.f47126d
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r0 = r0.get(r4)
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$e r0 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.e) r0
        L82:
            r5 = r0
            goto L86
        L84:
            r0 = 0
            goto L82
        L86:
            r0 = 1
            java.util.List r6 = com.apple.android.music.player.A.i0(r5, r0)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r7 = r1.f73128X
            kotlin.jvm.internal.l.f(r7, r2)
            int[] r8 = new int[r12]
        L92:
            if (r3 >= r12) goto L99
            r8[r3] = r14
            int r3 = r3 + 1
            goto L92
        L99:
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b r11 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.BOTTOM
            int[] r9 = r13.f45939j
            boolean r10 = r13.f45941x
            com.apple.android.music.player.A r4 = r13.f45932b
            r4.X(r5, r6, r7, r8, r9, r10, r11)
        La4:
            return
    }
}
