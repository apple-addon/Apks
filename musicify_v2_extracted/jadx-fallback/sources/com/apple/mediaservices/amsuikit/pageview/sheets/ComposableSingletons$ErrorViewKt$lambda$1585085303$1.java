package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$ErrorViewKt$lambda$-1585085303$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ErrorViewKt$lambda$1585085303$1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
    public static final com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$ErrorViewKt$lambda$1585085303$1 INSTANCE = null;

    static {
            com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$ErrorViewKt$lambda$-1585085303$1 r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$ErrorViewKt$lambda$-1585085303$1
            r0.<init>()
            com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$ErrorViewKt$lambda$1585085303$1.INSTANCE = r0
            return
    }

    public ComposableSingletons$ErrorViewKt$lambda$1585085303$1() {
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

    public final void invoke(p506z0.InterfaceC6988n r3, int r4) {
            r2 = this;
            r2 = r4 & 3
            r4 = 2
            if (r2 != r4) goto L10
            boolean r2 = r3.j()
            if (r2 != 0) goto Lc
            goto L10
        Lc:
            r3.I()
            return
        L10:
            r2 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r3.P(r2)
            java.lang.Object r2 = r3.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r4) goto L26
            com.apple.mediaservices.amsuikit.pageview.sheets.a r2 = new com.apple.mediaservices.amsuikit.pageview.sheets.a
            r2.<init>()
            r3.t(r2)
        L26:
            oi.a r2 = (p308oi.a) r2
            r3.J()
            r4 = 438(0x1b6, float:6.14E-43)
            java.lang.String r0 = "message"
            r1 = 0
            com.apple.mediaservices.amsuikit.pageview.sheets.ErrorViewKt.ErrorView(r0, r2, r1, r3, r4)
            return
    }
}
