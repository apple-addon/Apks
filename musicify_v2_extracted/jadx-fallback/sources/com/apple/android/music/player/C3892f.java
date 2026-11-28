package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3892f implements p308oi.q {
    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            int[] r1 = (int[]) r1
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r2 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout) r2
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            java.lang.String r3 = "restingColor"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "flexbox"
            kotlin.jvm.internal.l.g(r2, r3)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r2 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.A(r2)
            if (r2 == 0) goto L28
            if (r0 == 0) goto L1f
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L20
        L1f:
            r0 = 0
        L20:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r3 = 0
            r2.b(r1, r3, r0)
        L28:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
