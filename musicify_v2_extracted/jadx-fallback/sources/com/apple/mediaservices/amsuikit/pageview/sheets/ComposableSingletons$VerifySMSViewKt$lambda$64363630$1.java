package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$VerifySMSViewKt$lambda$64363630$1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
    public static final com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$VerifySMSViewKt$lambda$64363630$1 INSTANCE = null;

    static {
            com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1 r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$VerifySMSViewKt$lambda$-64363630$1
            r0.<init>()
            com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$VerifySMSViewKt$lambda$64363630$1.INSTANCE = r0
            return
    }

    public ComposableSingletons$VerifySMSViewKt$lambda$64363630$1() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a() {
            kotlin.Unit r0 = invoke$lambda$4$lambda$3()
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(java.lang.String r0) {
            kotlin.Unit r0 = invoke$lambda$2$lambda$1(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c() {
            kotlin.Unit r0 = invoke$lambda$6$lambda$5()
            return r0
    }

    private static final kotlin.Unit invoke$lambda$2$lambda$1(java.lang.String r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit invoke$lambda$4$lambda$3() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit invoke$lambda$6$lambda$5() {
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

    public final void invoke(p506z0.InterfaceC6988n r9, int r10) {
            r8 = this;
            r8 = r10 & 3
            r10 = 2
            if (r8 != r10) goto L10
            boolean r8 = r9.j()
            if (r8 != 0) goto Lc
            goto L10
        Lc:
            r9.I()
            return
        L10:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS
            java.lang.String r2 = ""
            java.lang.String r3 = ""
            java.lang.String r1 = "867-5309"
            java.lang.String r4 = ""
            java.lang.String r5 = ""
            r0.<init>(r1, r2, r3, r4, r5)
            z0.t0 r8 = r0.getError()
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.VerificationFailed
            r4 = 0
            r5 = 0
            java.lang.String r3 = "TMobile"
            r6 = 12
            r7 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8.setValue(r1)
            r8 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r9.P(r8)
            java.lang.Object r10 = r9.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r1) goto L4a
            com.apple.mediaservices.amsuikit.pageview.sheets.d r10 = new com.apple.mediaservices.amsuikit.pageview.sheets.d
            r10.<init>()
            r9.t(r10)
        L4a:
            r3 = r10
            oi.l r3 = (p308oi.l) r3
            java.lang.Object r10 = A.b.c(r9, r8)
            if (r10 != r1) goto L5b
            com.apple.mediaservices.amsuikit.pageview.sheets.e r10 = new com.apple.mediaservices.amsuikit.pageview.sheets.e
            r10.<init>()
            r9.t(r10)
        L5b:
            r4 = r10
            oi.a r4 = (p308oi.a) r4
            java.lang.Object r8 = A.b.c(r9, r8)
            if (r8 != r1) goto L6c
            com.apple.mediaservices.amsuikit.pageview.sheets.f r8 = new com.apple.mediaservices.amsuikit.pageview.sheets.f
            r8.<init>()
            r9.t(r8)
        L6c:
            r5 = r8
            oi.a r5 = (p308oi.a) r5
            r9.J()
            r1 = 0
            r2 = 0
            r7 = 224688(0x36db0, float:3.14855E-40)
            r6 = r9
            com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt.access$VerifyView(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }
}
