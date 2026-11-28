package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$expandToDraggingState$1", f = "VocalAttenuationControl.kt", l = {1117, 1134}, m = "invokeSuspend")
public final class L0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42360b;

    public L0(com.apple.android.music.common.views.VocalAttenuationControl r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f42360b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.common.views.L0 r1 = new com.apple.android.music.common.views.L0
            com.apple.android.music.common.views.VocalAttenuationControl r0 = r0.f42360b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.views.L0 r0 = (com.apple.android.music.common.views.L0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            r16 = this;
            r0 = r16
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f42359a
            com.apple.android.music.common.views.VocalAttenuationControl r3 = r0.f42360b
            r9 = 1
            java.lang.String r10 = "vocalOn"
            r11 = 2
            if (r2 == 0) goto L23
            if (r2 == r9) goto L1f
            if (r2 != r11) goto L17
            p020ai.r.b(r17)
            goto L18a
        L17:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1f:
            p020ai.r.b(r17)
            goto L4f
        L23:
            p020ai.r.b(r17)
            q8.eg r2 = r3.f42506e
            com.apple.android.music.common.views.MaskingView r6 = r2.f72273a0
            kotlin.jvm.internal.l.f(r6, r10)
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 1064514355(0x3f733333, float:0.95)
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 1065353216(0x3f800000, float:1.0)
            java.util.ArrayList r2 = com.apple.android.music.common.views.VocalAttenuationControl.j(r3, r4, r5, r6, r7, r8)
            android.animation.AnimatorSet r4 = new android.animation.AnimatorSet
            r4.<init>()
            r4.playTogether(r2)
            r4.start()
            r0.f42359a = r9
            java.lang.Object r2 = com.apple.android.music.common.views.G.b(r4, r9, r0)
            if (r2 != r1) goto L4f
            goto L189
        L4f:
            q8.eg r2 = r3.f42506e
            com.apple.android.music.common.views.MaskingView r6 = r2.f72273a0
            kotlin.jvm.internal.l.f(r6, r10)
            r4 = 1064514355(0x3f733333, float:0.95)
            r5 = 1065353216(0x3f800000, float:1.0)
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 1065353216(0x3f800000, float:1.0)
            java.util.ArrayList r2 = com.apple.android.music.common.views.VocalAttenuationControl.j(r3, r4, r5, r6, r7, r8)
            Q2.c r4 = new Q2.c
            q8.eg r5 = r3.f42506e
            androidx.constraintlayout.widget.ConstraintLayout r6 = r5.f72271Y
            int r6 = r6.getHeight()
            float r6 = (float) r6
            r4.<init>(r6)
            Q2.e r6 = new Q2.e
            float r7 = com.apple.android.music.common.views.VocalAttenuationControl.f42492f0
            r6.<init>(r7)
            r7 = 1061662228(0x3f47ae14, float:0.78)
            r6.a(r7)
            r8 = 1144750080(0x443b8000, float:750.0)
            r6.b(r8)
            N7.b r10 = new N7.b
            Q2.d r12 = new Q2.d
            r12.<init>(r4)
            r4 = 0
            r12.f15628a = r4
            r12.f15635h = r4
            r12.f15643s = r6
            com.apple.android.music.common.views.F0 r6 = new com.apple.android.music.common.views.F0
            r6.<init>(r3)
            r12.b(r6)
            r6 = 0
            r10.<init>(r12, r6)
            Q2.c r12 = new Q2.c
            androidx.constraintlayout.widget.ConstraintLayout r13 = r5.f72271Y
            int r13 = r13.getWidth()
            float r13 = (float) r13
            r12.<init>(r13)
            Q2.e r13 = new Q2.e
            float r14 = com.apple.android.music.common.views.VocalAttenuationControl.f42493g0
            r13.<init>(r14)
            r13.a(r7)
            r13.b(r8)
            N7.b r14 = new N7.b
            Q2.d r15 = new Q2.d
            r15.<init>(r12)
            r15.f15628a = r4
            r15.f15635h = r4
            r15.f15643s = r13
            com.apple.android.music.common.views.G0 r12 = new com.apple.android.music.common.views.G0
            r12.<init>(r3)
            r15.b(r12)
            r14.<init>(r15, r6)
            Q2.c r12 = new Q2.c
            com.google.android.material.card.MaterialCardView r13 = r5.f72270X
            float r13 = r13.getRadius()
            r12.<init>(r13)
            Q2.e r13 = new Q2.e
            float r15 = com.apple.android.music.common.views.VocalAttenuationControl.f42489c0
            r13.<init>(r15)
            r13.a(r7)
            r13.b(r8)
            N7.b r15 = new N7.b
            Q2.d r9 = new Q2.d
            r9.<init>(r12)
            r9.f15628a = r4
            r9.f15635h = r4
            r9.f15643s = r13
            com.apple.android.music.common.views.u0 r12 = new com.apple.android.music.common.views.u0
            r12.<init>(r3)
            r9.b(r12)
            r15.<init>(r9, r6)
            Q2.c r9 = new Q2.c
            com.apple.android.music.common.views.MaskingView r5 = r5.f72273a0
            android.graphics.drawable.Drawable r5 = r5.getDrawableMask()
            if (r5 == 0) goto L10f
            int r5 = r5.getIntrinsicHeight()
            float r5 = (float) r5
            goto L110
        L10f:
            r5 = r4
        L110:
            r9.<init>(r5)
            Q2.e r5 = new Q2.e
            float r12 = com.apple.android.music.common.views.VocalAttenuationControl.f42491e0
            r5.<init>(r12)
            r5.a(r7)
            r5.b(r8)
            N7.b r7 = new N7.b
            Q2.d r12 = new Q2.d
            r12.<init>(r9)
            r12.f15628a = r4
            r12.f15635h = r4
            r12.f15643s = r5
            com.apple.android.music.common.views.v0 r5 = new com.apple.android.music.common.views.v0
            r5.<init>(r3)
            r12.b(r5)
            r7.<init>(r12, r6)
            Q2.c r5 = new Q2.c
            r5.<init>(r4)
            Q2.e r9 = new Q2.e
            r12 = 1065353216(0x3f800000, float:1.0)
            r9.<init>(r12)
            r9.a(r12)
            r9.b(r8)
            N7.b r8 = new N7.b
            Q2.d r13 = new Q2.d
            r13.<init>(r5)
            r5 = 998244352(0x3b800000, float:0.00390625)
            r13.f15637j = r5
            r13.f15628a = r4
            r13.f15635h = r4
            r13.f15634g = r12
            r13.f15643s = r9
            com.apple.android.music.common.views.K0 r4 = new com.apple.android.music.common.views.K0
            r4.<init>(r3)
            r13.b(r4)
            r8.<init>(r13, r6)
            N7.b[] r3 = new N7.b[]{r14, r10, r15, r7, r8}
            java.util.List r3 = p042bi.o.t(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            r2.addAll(r3)
            android.animation.AnimatorSet r3 = new android.animation.AnimatorSet
            r3.<init>()
            r3.playTogether(r2)
            r3.start()
            r0.f42359a = r11
            r2 = 1
            java.lang.Object r0 = com.apple.android.music.common.views.G.b(r3, r2, r0)
            if (r0 != r1) goto L18a
        L189:
            return r1
        L18a:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
