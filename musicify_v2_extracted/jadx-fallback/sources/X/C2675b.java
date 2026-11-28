package X;

/* JADX INFO: renamed from: X.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2675b implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25277a;

    public /* synthetic */ C2675b(int r1) {
            r0 = this;
            r0.f25277a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r2 = r2.f25277a
            switch(r2) {
                case 0: goto L42;
                case 1: goto L10;
                default: goto L5;
            }
        L5:
            L0.w r3 = (L0.w) r3
            K1.f$a r4 = (K1.f.a) r4
            float r2 = r4.f9871a
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            return r2
        L10:
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r3 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r2 = r4.intValue()
            java.lang.String r4 = "wordViewsContainer"
            kotlin.jvm.internal.l.g(r3, r4)
            android.view.View r2 = r3.findViewById(r2)
            if (r2 == 0) goto L3c
            r3.removeView(r2)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a r2 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.A(r3)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b r4 = com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.b.TOP
            java.lang.String r0 = "position"
            kotlin.jvm.internal.l.g(r4, r0)
            r4 = 1
            if (r2 == 0) goto L3d
            android.util.SparseArray<com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a> r3 = r3.f42326T
            int r2 = r2.f42331c
            r3.remove(r2)
            goto L3d
        L3c:
            r4 = 0
        L3d:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)
            return r2
        L42:
            L0.w r3 = (L0.w) r3
            X.d r4 = (X.C2677d) r4
            int r2 = r4.l()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            float r3 = r4.m()
            r0 = -1090519040(0xffffffffbf000000, float:-0.5)
            r1 = 1056964608(0x3f000000, float:0.5)
            float r3 = p425ui.j.g(r3, r0, r1)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            int r4 = r4.o()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r4}
            java.util.List r2 = p042bi.o.t(r2)
            return r2
    }
}
