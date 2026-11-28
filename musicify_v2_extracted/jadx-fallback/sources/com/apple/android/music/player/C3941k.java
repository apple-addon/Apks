package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3941k implements p308oi.r {
    @Override // p308oi.r
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5) {
            r1 = this;
            com.google.android.flexbox.FlexboxLayout r2 = (com.google.android.flexbox.FlexboxLayout) r2
            java.lang.Float r3 = (java.lang.Float) r3
            float r1 = r3.floatValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r4 = r5.booleanValue()
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r2, r5)
            r5 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            if (r4 != 0) goto L2c
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r0, r5)
            goto L31
        L2c:
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r5, r0)
        L31:
            java.lang.Object r5 = r4.component1()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            java.lang.Object r4 = r4.component2()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            if (r0 == 0) goto L5b
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = (androidx.constraintlayout.widget.ConstraintLayout.b) r0
            r0.f30213R = r1
            if (r3 != 0) goto L52
            goto L53
        L52:
            r5 = r4
        L53:
            r0.f30200E = r5
            r2.setLayoutParams(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L5b:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            r1.<init>(r2)
            throw r1
    }
}
