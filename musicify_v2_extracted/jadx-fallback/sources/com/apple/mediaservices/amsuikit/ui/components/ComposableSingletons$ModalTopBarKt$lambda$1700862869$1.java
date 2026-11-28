package com.apple.mediaservices.amsuikit.ui.components;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$ModalTopBarKt$lambda$-1700862869$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ModalTopBarKt$lambda$1700862869$1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
    public static final com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$ModalTopBarKt$lambda$1700862869$1 INSTANCE = null;

    static {
            com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$ModalTopBarKt$lambda$-1700862869$1 r0 = new com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$ModalTopBarKt$lambda$-1700862869$1
            r0.<init>()
            com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$ModalTopBarKt$lambda$1700862869$1.INSTANCE = r0
            return
    }

    public ComposableSingletons$ModalTopBarKt$lambda$1700862869$1() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a() {
            kotlin.Unit r0 = invoke$lambda$2$lambda$1$lambda$0()
            return r0
    }

    private static final kotlin.Unit invoke$lambda$2$lambda$1$lambda$0() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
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

    public final void invoke(p506z0.InterfaceC6988n r7, int r8) {
            r6 = this;
            r6 = r8 & 3
            r8 = 2
            if (r6 != r8) goto L10
            boolean r6 = r7.j()
            if (r6 != 0) goto Lc
            goto L10
        Lc:
            r7.I()
            return
        L10:
            O0.i$a r6 = O0.i.a.f14365a
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r8 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
            r0 = 6
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme r1 = r8.getModalBottomSheetTheme(r7, r0)
            V0.f0 r1 = r1.getDialogShape()
            O0.i r6 = Kf.f.f(r6, r1)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r8 = r8.getColorScheme(r7, r0)
            long r0 = r8.m459getWhite0d7_KjU()
            V0.a0$a r8 = V0.a0.f23213a
            O0.i r6 = K.C1565w.b(r6, r0, r8)
            S.e$l r8 = S.C2057e.f18733c
            O0.e$a r0 = O0.c.a.f14350m
            r1 = 0
            S.z r8 = S.C2099x.a(r8, r0, r7, r1)
            long r0 = r7.m()
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r7.q()
            O0.i r6 = O0.h.c(r6, r7)
            o1.g$a r2 = p291o1.InterfaceC5563g.f66765I
            r2.getClass()
            o1.E$a r2 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r3 = r7.k()
            if (r3 == 0) goto Lab
            r7.G()
            boolean r3 = r7.g()
            if (r3 == 0) goto L62
            r7.H(r2)
            goto L65
        L62:
            r7.r()
        L65:
            o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r2, r7)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r1, r8, r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r8, r0)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r8)
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r8, r7)
            r6 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r7.P(r6)
            java.lang.Object r6 = r7.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r8) goto L98
            com.apple.mediaservices.amsuikit.ui.components.u r6 = new com.apple.mediaservices.amsuikit.ui.components.u
            r6.<init>()
            r7.t(r6)
        L98:
            r2 = r6
            oi.a r2 = (p308oi.a) r2
            r7.J()
            r5 = 1
            r0 = 0
            r4 = 48
            r3 = r7
            com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt.m426ModalTopBar3JVO9M(r0, r2, r3, r4, r5)
            r3.u()
            return
        Lab:
            Nj.K.g()
            r6 = 0
            throw r6
    }
}
