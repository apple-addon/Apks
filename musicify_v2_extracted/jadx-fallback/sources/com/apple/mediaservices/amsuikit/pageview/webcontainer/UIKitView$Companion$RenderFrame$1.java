package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class UIKitView$Companion$RenderFrame$1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> $block;
    final /* synthetic */ O0.i $modifier;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView $view;

    public UIKitView$Companion$RenderFrame$1(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1, O0.i r2, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r3) {
            r0 = this;
            r0.$view = r1
            r0.$modifier = r2
            r0.$block = r3
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(long r0, p447w1.L r2) {
            kotlin.Unit r0 = invoke$lambda$5$lambda$4(r0, r2)
            return r0
    }

    public static /* synthetic */ O1.j b(com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame r0, O1.c r1) {
            O1.j r0 = invoke$lambda$3$lambda$2(r0, r1)
            return r0
    }

    private static final float invoke$lambda$1(p506z0.D1<java.lang.Float> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    private static final O1.j invoke$lambda$3$lambda$2(com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame r4, O1.c r5) {
            java.lang.String r0 = "$this$offset"
            kotlin.jvm.internal.l.g(r5, r0)
            float r0 = r4.m402getXD9Ej5fM()
            int r0 = r5.x0(r0)
            float r4 = r4.m403getYD9Ej5fM()
            int r4 = r5.x0(r4)
            long r0 = (long) r0
            r5 = 32
            long r0 = r0 << r5
            long r4 = (long) r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            O1.j r0 = new O1.j
            r0.<init>(r4)
            return r0
    }

    private static final kotlin.Unit invoke$lambda$5$lambda$4(long r1, p447w1.L r3) {
            java.lang.String r0 = "$this$semantics"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewKt.m418setAmsViewBackgroundColor4WTKRHQ(r3, r1)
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

    public final void invoke(p506z0.InterfaceC6988n r11, int r12) {
            r10 = this;
            r12 = r12 & 3
            r0 = 2
            if (r12 != r0) goto L10
            boolean r12 = r11.j()
            if (r12 != 0) goto Lc
            goto L10
        Lc:
            r11.I()
            return
        L10:
            r12 = 271171870(0x1029c11e, float:3.3478145E-29)
            r11.P(r12)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r12 = r10.$view
            z0.t0 r12 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.access$get_alphaAnimation$p(r12)
            java.lang.Object r12 = r12.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$AlphaAnimation r12 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.AlphaAnimation) r12
            double r0 = r12.getAlpha()
            float r2 = (float) r0
            long r0 = r12.m417getTimeUwyO8pc()
            long r0 = Hj.a.n(r0)
            int r12 = (int) r0
            r0 = 6
            r1 = 0
            r8 = 0
            I.R0 r3 = I.C1251m.f(r12, r1, r8, r0)
            r7 = 28
            r4 = 0
            r6 = 0
            r5 = r11
            z0.D1 r11 = I.C1239g.b(r2, r3, r4, r5, r6, r7)
            r5.J()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r12 = r10.$view
            z0.t0 r12 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.access$get_frame$p(r12)
            java.lang.Object r12 = r12.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame r12 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame) r12
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = r10.$view
            z0.t0 r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.access$get_backgroundColor$p(r0)
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor) r0
            long r2 = r0.mo404toAndroidColorWaAFU9c(r5, r1)
            O0.i$a r0 = O0.i.a.f14365a
            r4 = 5004770(0x4c5de2, float:7.013177E-39)
            r5.P(r4)
            boolean r6 = r5.O(r12)
            java.lang.Object r7 = r5.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != 0) goto L75
            if (r7 != r9) goto L7d
        L75:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.N r7 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.N
            r7.<init>(r12)
            r5.t(r7)
        L7d:
            oi.l r7 = (p308oi.l) r7
            r5.J()
            O0.i r12 = S.D0.a(r0, r7)
            float r11 = invoke$lambda$1(r11)
            O0.i r11 = R6.b.d(r12, r11)
            V0.a0$a r12 = V0.a0.f23213a
            O0.i r11 = K.C1565w.b(r11, r2, r12)
            r5.P(r4)
            boolean r12 = r5.f(r2)
            java.lang.Object r0 = r5.A()
            if (r12 != 0) goto La3
            if (r0 != r9) goto Lab
        La3:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.O r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.O
            r0.<init>(r2)
            r5.t(r0)
        Lab:
            oi.l r0 = (p308oi.l) r0
            r5.J()
            O0.i r11 = p447w1.v.b(r11, r1, r0)
            O0.i r12 = r10.$modifier
            O0.i r11 = r11.d1(r12)
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r10 = r10.$block
            O0.e r12 = O0.c.a.f14339a
            r0 = 1
            m1.a0 r12 = S.C2076l.d(r12, r0)
            long r2 = r5.m()
            int r0 = java.lang.Long.hashCode(r2)
            z0.J0 r2 = r5.q()
            O0.i r11 = O0.h.c(r11, r5)
            o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
            r3.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r4 = r5.k()
            if (r4 == 0) goto L118
            r5.G()
            boolean r4 = r5.g()
            if (r4 == 0) goto Led
            r5.H(r3)
            goto Lf0
        Led:
            r5.r()
        Lf0:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r12, r3, r5)
            o1.g$a$e r12 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r12, r5)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r12, r0)
            o1.g$a$a r12 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r12)
            o1.g$a$d r12 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r11, r12, r5)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r1)
            r10.invoke(r5, r11)
            r5.u()
            return
        L118:
            Nj.K.g()
            throw r8
    }
}
