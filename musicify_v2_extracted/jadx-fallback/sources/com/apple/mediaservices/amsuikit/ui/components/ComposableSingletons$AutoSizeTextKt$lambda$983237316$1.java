package com.apple.mediaservices.amsuikit.ui.components;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$AutoSizeTextKt$lambda$983237316$1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
    public static final com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AutoSizeTextKt$lambda$983237316$1 INSTANCE = null;

    static {
            com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1 r0 = new com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1
            r0.<init>()
            com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AutoSizeTextKt$lambda$983237316$1.INSTANCE = r0
            return
    }

    public ComposableSingletons$AutoSizeTextKt$lambda$983237316$1() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(p506z0.InterfaceC7000t0 r1) {
            r0 = 15
            kotlin.Unit r1 = invoke$lambda$7$lambda$6$lambda$5(r0, r1)
            return r1
    }

    public static /* synthetic */ kotlin.Unit b(p506z0.InterfaceC7000t0 r1) {
            r0 = 15
            kotlin.Unit r1 = invoke$lambda$7$lambda$4$lambda$3(r0, r1)
            return r1
    }

    private static final int invoke$lambda$1(p506z0.InterfaceC7000t0<java.lang.Integer> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    private static final void invoke$lambda$2(p506z0.InterfaceC7000t0<java.lang.Integer> r0, int r1) {
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.setValue(r1)
            return
    }

    private static final kotlin.Unit invoke$lambda$7$lambda$4$lambda$3(int r1, p506z0.InterfaceC7000t0 r2) {
            int r0 = invoke$lambda$1(r2)
            int r0 = r0 + 1
            int r0 = r0 % r1
            invoke$lambda$2(r2, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit invoke$lambda$7$lambda$6$lambda$5(int r1, p506z0.InterfaceC7000t0 r2) {
            int r0 = invoke$lambda$1(r2)
            int r0 = r0 + r1
            int r0 = r0 + (-1)
            int r0 = r0 % r1
            invoke$lambda$2(r2, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
            r0 = this;
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0.invoke(r1, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final void invoke(p506z0.InterfaceC6988n r33, int r34) {
            r32 = this;
            r10 = r33
            r0 = r34 & 3
            r1 = 2
            if (r0 != r1) goto L12
            boolean r0 = r10.j()
            if (r0 != 0) goto Le
            goto L12
        Le:
            r10.I()
            return
        L12:
            r0 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r10.P(r0)
            java.lang.Object r0 = r10.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r11) goto L2d
            r0 = 8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            z0.C0 r0 = C4.f.h(r0)
            r10.t(r0)
        L2d:
            r12 = r0
            z0.t0 r12 = (p506z0.InterfaceC7000t0) r12
            r10.J()
            O0.i$a r0 = O0.i.a.f14365a
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r1 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r2 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r3 = r1.getColorScheme(r10, r2)
            com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme r3 = r3.getAppleColorScheme()
            long r3 = r3.m504getSystemBackgroundSecondary0d7_KjU()
            V0.a0$a r5 = V0.a0.f23213a
            O0.i r0 = K.C1565w.b(r0, r3, r5)
            S.e$l r3 = S.C2057e.f18733c
            O0.e$a r4 = O0.c.a.f14350m
            r5 = 0
            S.z r3 = S.C2099x.a(r3, r4, r10, r5)
            long r4 = r10.m()
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r10.q()
            O0.i r0 = O0.h.c(r0, r10)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r7 = r10.k()
            r8 = 0
            if (r7 == 0) goto L1ba
            r10.G()
            boolean r7 = r10.g()
            if (r7 == 0) goto L7e
            r10.H(r6)
            goto L81
        L7e:
            r10.r()
        L81:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r6, r10)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r10)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r3, r10)
            int r0 = invoke$lambda$1(r12)
            kotlin.jvm.internal.D r3 = new kotlin.jvm.internal.D
            r3.<init>()
            java.util.List<java.lang.String> r4 = N1.b.f12661a
            int r4 = r4.size()
            N1.a r5 = new N1.a
            r5.<init>(r3, r4)
            Fj.i r3 = Fj.p.w(r5)
            Fj.i r0 = Fj.t.L(r3, r0)
            r3 = 62
            java.lang.String r4 = " "
            java.lang.String r0 = Fj.t.F(r0, r4, r8, r3)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            Fj.i r0 = p042bi.n.L(r0)
            r3 = 63
            java.lang.String r0 = Fj.t.F(r0, r8, r8, r3)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTypography r1 = r1.getTypography(r10, r2)
            z1.X r13 = r1.getTitle1Emph()
            r27 = 0
            r28 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 3
            r24 = 0
            r26 = 0
            r29 = 16744447(0xff7fff, float:2.3463968E-38)
            z1.X r1 = p507z1.X.a(r13, r14, r16, r18, r19, r20, r22, r23, r24, r26, r27, r28, r29)
            r5 = 0
            r6 = 0
            r2 = 1061494456(0x3f451eb8, float:0.77)
            r3 = 2
            r4 = 0
            r9 = 3456(0xd80, float:4.843E-42)
            r10 = 112(0x70, float:1.57E-43)
            r8 = r33
            com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt.m419AutoSizeTextXh_q3k0(r0, r1, r2, r3, r4, r5, r6, r8, r9, r10)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "size = "
            r0.<init>(r1)
            int r1 = invoke$lambda$1(r12)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r20 = 0
            r22 = 0
            r1 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r13 = r11
            r11 = 0
            r14 = r12
            r12 = 0
            r15 = r13
            r16 = r14
            r13 = 0
            r17 = r15
            r15 = 0
            r18 = r16
            r16 = 0
            r19 = r17
            r17 = 0
            r21 = r18
            r18 = 0
            r23 = r19
            r19 = 0
            r24 = r23
            r23 = 0
            r25 = r24
            r24 = 262142(0x3fffe, float:3.67339E-40)
            r31 = r21
            r30 = r25
            r21 = r33
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r10 = r21
            r13 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r10.P(r13)
            java.lang.Object r0 = r10.A()
            r15 = r30
            if (r0 != r15) goto L16f
            com.apple.mediaservices.amsuikit.ui.components.q r0 = new com.apple.mediaservices.amsuikit.ui.components.q
            r14 = r31
            r0.<init>(r14)
            r10.t(r0)
            goto L171
        L16f:
            r14 = r31
        L171:
            oi.a r0 = (p308oi.a) r0
            r10.J()
            com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AutoSizeTextKt r16 = com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AutoSizeTextKt.INSTANCE
            oi.q r9 = r16.m421getLambda$1499632618$AMSUIKit_release()
            r7 = 0
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r11 = 805306374(0x30000006, float:4.656616E-10)
            r12 = 510(0x1fe, float:7.15E-43)
            p446w0.L.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r10.P(r13)
            java.lang.Object r0 = r10.A()
            if (r0 != r15) goto L19d
            com.apple.mediaservices.amsuikit.ui.components.r r0 = new com.apple.mediaservices.amsuikit.ui.components.r
            r0.<init>(r14)
            r10.t(r0)
        L19d:
            oi.a r0 = (p308oi.a) r0
            r10.J()
            oi.q r9 = r16.m422getLambda$641038721$AMSUIKit_release()
            r7 = 0
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r11 = 805306374(0x30000006, float:4.656616E-10)
            r12 = 510(0x1fe, float:7.15E-43)
            p446w0.L.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r33.u()
            return
        L1ba:
            Nj.K.g()
            throw r8
    }
}
