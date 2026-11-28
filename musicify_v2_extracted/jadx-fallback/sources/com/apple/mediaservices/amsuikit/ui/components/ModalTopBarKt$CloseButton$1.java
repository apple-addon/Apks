package com.apple.mediaservices.amsuikit.ui.components;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ModalTopBarKt$CloseButton$1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ p308oi.a<kotlin.Unit> $onClick;
    final /* synthetic */ long $tint;

    public ModalTopBarKt$CloseButton$1(p308oi.a<kotlin.Unit> r1, long r2) {
            r0 = this;
            r0.$onClick = r1
            r0.$tint = r2
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(p308oi.a r0) {
            kotlin.Unit r0 = invoke$lambda$1$lambda$0(r0)
            return r0
    }

    private static final kotlin.Unit invoke$lambda$1$lambda$0(p308oi.a r0) {
            r0.invoke()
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

    public final void invoke(p506z0.InterfaceC6988n r10, int r11) {
            r9 = this;
            r11 = r11 & 3
            r0 = 2
            if (r11 != r0) goto L10
            boolean r11 = r10.j()
            if (r11 != 0) goto Lc
            goto L10
        Lc:
            r10.I()
            return
        L10:
            com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables r11 = com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables.INSTANCE
            int r11 = r11.getXmark()
            r0 = 54
            b1.d r1 = p411u1.f.b(r11, r10, r0)
            int r11 = com.apple.applemediaservices.amsuikit.R.string.ax_sign_in_close
            java.lang.String r2 = O1.q.s(r10, r11)
            O0.i$a r3 = O0.i.a.f14365a
            r11 = 5004770(0x4c5de2, float:7.013177E-39)
            r10.P(r11)
            oi.a<kotlin.Unit> r11 = r9.$onClick
            boolean r11 = r10.O(r11)
            oi.a<kotlin.Unit> r0 = r9.$onClick
            java.lang.Object r4 = r10.A()
            if (r11 != 0) goto L3c
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r11) goto L44
        L3c:
            com.apple.mediaservices.amsuikit.ui.components.G r4 = new com.apple.mediaservices.amsuikit.ui.components.G
            r4.<init>(r0)
            r10.t(r4)
        L44:
            r7 = r4
            oi.a r7 = (p308oi.a) r7
            r10.J()
            r5 = 0
            r6 = 0
            r4 = 0
            r8 = 15
            O0.i r11 = K.U.c(r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amsuikit.ui.components.ModalTopButtonStyle r0 = com.apple.mediaservices.amsuikit.ui.components.ModalTopButtonStyle.INSTANCE
            float r0 = r0.m429getIconSizeD9Ej5fM()
            O0.i r3 = S.C2062f1.n(r11, r0)
            long r4 = r9.$tint
            r7 = 0
            r8 = 0
            r6 = r10
            p446w0.R1.c(r1, r2, r3, r4, r6, r7, r8)
            return
    }
}
