package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class V implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44527a;

    public /* synthetic */ V(int r1) {
            r0 = this;
            r0.f44527a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            int r0 = r0.f44527a
            switch(r0) {
                case 0: goto L30;
                default: goto L5;
            }
        L5:
            int[] r1 = (int[]) r1
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r2 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout) r2
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            java.lang.String r3 = "restingColor"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "flexbox"
            kotlin.jvm.internal.l.g(r2, r3)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r2 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.A(r2)
            if (r2 == 0) goto L2d
            if (r0 == 0) goto L24
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L25
        L24:
            r0 = 0
        L25:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r3 = 0
            r2.b(r1, r3, r0)
        L2d:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L30:
            V.x r1 = (V.InterfaceC2532x) r1
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.intValue()
            com.apple.android.music.library.model.LibrarySections r3 = (com.apple.android.music.library.model.LibrarySections) r3
            java.lang.String r0 = "$this$itemsIndexed"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 12
            long r0 = Gj.C1149a.b(r0)
            V.c r2 = new V.c
            r2.<init>(r0)
            return r2
    }
}
