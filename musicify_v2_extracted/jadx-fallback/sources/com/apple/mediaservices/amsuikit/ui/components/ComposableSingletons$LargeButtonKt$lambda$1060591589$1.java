package com.apple.mediaservices.amsuikit.ui.components;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$LargeButtonKt$lambda$1060591589$1 implements p308oi.q<com.apple.mediaservices.amsuikit.ui.components.ButtonStyle, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
    public static final com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$LargeButtonKt$lambda$1060591589$1 INSTANCE = null;

    static {
            com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$LargeButtonKt$lambda$1060591589$1 r0 = new com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$LargeButtonKt$lambda$1060591589$1
            r0.<init>()
            com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$LargeButtonKt$lambda$1060591589$1.INSTANCE = r0
            return
    }

    public ComposableSingletons$LargeButtonKt$lambda$1060591589$1() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a() {
            kotlin.Unit r0 = invoke$lambda$1$lambda$0()
            return r0
    }

    private static final kotlin.Unit invoke$lambda$1$lambda$0() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // p308oi.q
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
            r0 = this;
            com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r1 = (com.apple.mediaservices.amsuikit.ui.components.ButtonStyle) r1
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r0.invoke(r1, r2, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final void invoke(com.apple.mediaservices.amsuikit.ui.components.ButtonStyle r11, p506z0.InterfaceC6988n r12, int r13) {
            r10 = this;
            java.lang.String r10 = "style"
            kotlin.jvm.internal.l.g(r11, r10)
            r10 = r13 & 6
            if (r10 != 0) goto L1c
            r10 = r13 & 8
            if (r10 != 0) goto L12
            boolean r10 = r12.O(r11)
            goto L16
        L12:
            boolean r10 = r12.C(r11)
        L16:
            if (r10 == 0) goto L1a
            r10 = 4
            goto L1b
        L1a:
            r10 = 2
        L1b:
            r13 = r13 | r10
        L1c:
            r10 = r13 & 19
            r0 = 18
            if (r10 != r0) goto L2d
            boolean r10 = r12.j()
            if (r10 != 0) goto L29
            goto L2d
        L29:
            r12.I()
            return
        L2d:
            r10 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r12.P(r10)
            java.lang.Object r10 = r12.A()
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r0) goto L43
            com.apple.mediaservices.amsuikit.ui.components.s r10 = new com.apple.mediaservices.amsuikit.ui.components.s
            r10.<init>()
            r12.t(r10)
        L43:
            r6 = r10
            oi.a r6 = (p308oi.a) r6
            r12.J()
            int r10 = r13 << 12
            r13 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r13
            r13 = 1575942(0x180c06, float:2.208365E-39)
            r8 = r10 | r13
            r3 = 0
            r5 = 0
            java.lang.String r0 = "Headline"
            r1 = 0
            r2 = 0
            r9 = 38
            r4 = r11
            r7 = r12
            com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }
}
