package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SendSMSViewKt$lambda$695201655$1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
    public static final com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$SendSMSViewKt$lambda$695201655$1 INSTANCE = null;

    static {
            com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$SendSMSViewKt$lambda$695201655$1 r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$SendSMSViewKt$lambda$695201655$1
            r0.<init>()
            com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$SendSMSViewKt$lambda$695201655$1.INSTANCE = r0
            return
    }

    public ComposableSingletons$SendSMSViewKt$lambda$695201655$1() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(java.lang.String r0) {
            kotlin.Unit r0 = invoke$lambda$3$lambda$2(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b() {
            kotlin.Unit r0 = invoke$lambda$1$lambda$0()
            return r0
    }

    private static final kotlin.Unit invoke$lambda$1$lambda$0() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit invoke$lambda$3$lambda$2(java.lang.String r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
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

    public final void invoke(p506z0.InterfaceC6988n r8, int r9) {
            r7 = this;
            r7 = r9 & 3
            r9 = 2
            if (r7 != r9) goto L10
            boolean r7 = r8.j()
            if (r7 != 0) goto Lc
            goto L10
        Lc:
            r8.I()
            return
        L10:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.WrongOtp
            r3 = 0
            r4 = 0
            r2 = 0
            r5 = 14
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r8.P(r7)
            java.lang.Object r9 = r8.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != r1) goto L33
            com.apple.mediaservices.amsuikit.pageview.sheets.b r9 = new com.apple.mediaservices.amsuikit.pageview.sheets.b
            r9.<init>()
            r8.t(r9)
        L33:
            r3 = r9
            oi.a r3 = (p308oi.a) r3
            java.lang.Object r7 = A.b.c(r8, r7)
            if (r7 != r1) goto L44
            com.apple.mediaservices.amsuikit.pageview.sheets.c r7 = new com.apple.mediaservices.amsuikit.pageview.sheets.c
            r7.<init>()
            r8.t(r7)
        L44:
            r4 = r7
            oi.l r4 = (p308oi.l) r4
            r8.J()
            r1 = r0
            java.lang.String r0 = "TMobile"
            r2 = 0
            r6 = 28038(0x6d86, float:3.929E-41)
            r5 = r8
            com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt.access$SendSMSView(r0, r1, r2, r3, r4, r5, r6)
            return
    }
}
