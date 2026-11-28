package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements android.view.translation.ViewTranslationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p312p1.A f67746a = null;

    static {
            p1.A r0 = new p1.A
            r0.<init>()
            p312p1.A.f67746a = r0
            return
    }

    public final boolean onClearTranslation(android.view.View r13) {
            r12 = this;
            java.lang.String r12 = "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView"
            kotlin.jvm.internal.l.e(r13, r12)
            androidx.compose.ui.platform.a r13 = (androidx.compose.ui.platform.a) r13
            Q0.a r12 = r13.getContentCaptureManager$ui()
            r12.getClass()
            Q0.a$a r13 = Q0.a.EnumC0163a.SHOW_ORIGINAL
            r12.f15591f = r13
            F.k r12 = r12.d()
            java.lang.Object[] r13 = r12.f3641c
            long[] r12 = r12.f3639a
            int r0 = r12.length
            int r0 = r0 + (-2)
            if (r0 < 0) goto L7a
            r1 = 0
            r2 = r1
        L21:
            r3 = r12[r2]
            long r5 = ~r3
            r7 = 7
            long r5 = r5 << r7
            long r5 = r5 & r3
            r7 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r7
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L75
            int r5 = r2 - r0
            int r5 = ~r5
            int r5 = r5 >>> 31
            r6 = 8
            int r5 = 8 - r5
            r7 = r1
        L3b:
            if (r7 >= r5) goto L73
            r8 = 255(0xff, double:1.26E-321)
            long r8 = r8 & r3
            r10 = 128(0x80, double:6.3E-322)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 >= 0) goto L6f
            int r8 = r2 << 3
            int r8 = r8 + r7
            r8 = r13[r8]
            w1.A r8 = (p447w1.A) r8
            w1.y r8 = r8.f80043a
            w1.q r8 = r8.f80189d
            w1.K<java.lang.Boolean> r9 = p447w1.D.f80053D
            java.lang.Object r9 = p447w1.r.a(r8, r9)
            if (r9 == 0) goto L6f
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r9 = p447w1.C6561p.f80165n
            java.lang.Object r8 = p447w1.r.a(r8, r9)
            w1.a r8 = (p447w1.C6546a) r8
            if (r8 == 0) goto L6f
            T extends ai.f<? extends java.lang.Boolean> r8 = r8.f80128b
            oi.a r8 = (p308oi.a) r8
            if (r8 == 0) goto L6f
            java.lang.Object r8 = r8.invoke()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
        L6f:
            long r3 = r3 >> r6
            int r7 = r7 + 1
            goto L3b
        L73:
            if (r5 != r6) goto L7a
        L75:
            if (r2 == r0) goto L7a
            int r2 = r2 + 1
            goto L21
        L7a:
            r12 = 1
            return r12
    }

    public final boolean onHideTranslation(android.view.View r13) {
            r12 = this;
            java.lang.String r12 = "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView"
            kotlin.jvm.internal.l.e(r13, r12)
            androidx.compose.ui.platform.a r13 = (androidx.compose.ui.platform.a) r13
            Q0.a r12 = r13.getContentCaptureManager$ui()
            r12.getClass()
            Q0.a$a r13 = Q0.a.EnumC0163a.SHOW_ORIGINAL
            r12.f15591f = r13
            F.k r12 = r12.d()
            java.lang.Object[] r13 = r12.f3641c
            long[] r12 = r12.f3639a
            int r0 = r12.length
            int r0 = r0 + (-2)
            if (r0 < 0) goto L82
            r1 = 0
            r2 = r1
        L21:
            r3 = r12[r2]
            long r5 = ~r3
            r7 = 7
            long r5 = r5 << r7
            long r5 = r5 & r3
            r7 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r7
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L7d
            int r5 = r2 - r0
            int r5 = ~r5
            int r5 = r5 >>> 31
            r6 = 8
            int r5 = 8 - r5
            r7 = r1
        L3b:
            if (r7 >= r5) goto L7b
            r8 = 255(0xff, double:1.26E-321)
            long r8 = r8 & r3
            r10 = 128(0x80, double:6.3E-322)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 >= 0) goto L77
            int r8 = r2 << 3
            int r8 = r8 + r7
            r8 = r13[r8]
            w1.A r8 = (p447w1.A) r8
            w1.y r8 = r8.f80043a
            w1.q r8 = r8.f80189d
            w1.K<java.lang.Boolean> r9 = p447w1.D.f80053D
            java.lang.Object r9 = p447w1.r.a(r8, r9)
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 == 0) goto L77
            w1.K<w1.a<oi.l<java.lang.Boolean, java.lang.Boolean>>> r9 = p447w1.C6561p.f80164m
            java.lang.Object r8 = p447w1.r.a(r8, r9)
            w1.a r8 = (p447w1.C6546a) r8
            if (r8 == 0) goto L77
            T extends ai.f<? extends java.lang.Boolean> r8 = r8.f80128b
            oi.l r8 = (p308oi.l) r8
            if (r8 == 0) goto L77
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            java.lang.Object r8 = r8.invoke(r9)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
        L77:
            long r3 = r3 >> r6
            int r7 = r7 + 1
            goto L3b
        L7b:
            if (r5 != r6) goto L82
        L7d:
            if (r2 == r0) goto L82
            int r2 = r2 + 1
            goto L21
        L82:
            r12 = 1
            return r12
    }

    public final boolean onShowTranslation(android.view.View r13) {
            r12 = this;
            java.lang.String r12 = "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView"
            kotlin.jvm.internal.l.e(r13, r12)
            androidx.compose.ui.platform.a r13 = (androidx.compose.ui.platform.a) r13
            Q0.a r12 = r13.getContentCaptureManager$ui()
            r12.getClass()
            Q0.a$a r13 = Q0.a.EnumC0163a.SHOW_TRANSLATED
            r12.f15591f = r13
            F.k r12 = r12.d()
            java.lang.Object[] r13 = r12.f3641c
            long[] r12 = r12.f3639a
            int r0 = r12.length
            int r0 = r0 + (-2)
            if (r0 < 0) goto L82
            r1 = 0
            r2 = r1
        L21:
            r3 = r12[r2]
            long r5 = ~r3
            r7 = 7
            long r5 = r5 << r7
            long r5 = r5 & r3
            r7 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r7
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L7d
            int r5 = r2 - r0
            int r5 = ~r5
            int r5 = r5 >>> 31
            r6 = 8
            int r5 = 8 - r5
            r7 = r1
        L3b:
            if (r7 >= r5) goto L7b
            r8 = 255(0xff, double:1.26E-321)
            long r8 = r8 & r3
            r10 = 128(0x80, double:6.3E-322)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 >= 0) goto L77
            int r8 = r2 << 3
            int r8 = r8 + r7
            r8 = r13[r8]
            w1.A r8 = (p447w1.A) r8
            w1.y r8 = r8.f80043a
            w1.q r8 = r8.f80189d
            w1.K<java.lang.Boolean> r9 = p447w1.D.f80053D
            java.lang.Object r9 = p447w1.r.a(r8, r9)
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 == 0) goto L77
            w1.K<w1.a<oi.l<java.lang.Boolean, java.lang.Boolean>>> r9 = p447w1.C6561p.f80164m
            java.lang.Object r8 = p447w1.r.a(r8, r9)
            w1.a r8 = (p447w1.C6546a) r8
            if (r8 == 0) goto L77
            T extends ai.f<? extends java.lang.Boolean> r8 = r8.f80128b
            oi.l r8 = (p308oi.l) r8
            if (r8 == 0) goto L77
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            java.lang.Object r8 = r8.invoke(r9)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
        L77:
            long r3 = r3 >> r6
            int r7 = r7 + 1
            goto L3b
        L7b:
            if (r5 != r6) goto L82
        L7d:
            if (r2 == r0) goto L82
            int r2 = r2 + 1
            goto L21
        L82:
            r12 = 1
            return r12
    }
}
