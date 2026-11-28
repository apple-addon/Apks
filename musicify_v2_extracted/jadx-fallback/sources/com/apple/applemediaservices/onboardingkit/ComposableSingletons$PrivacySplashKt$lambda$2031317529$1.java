package com.apple.applemediaservices.onboardingkit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$PrivacySplashKt$lambda$2031317529$1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
    public static final com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacySplashKt$lambda$2031317529$1 INSTANCE = null;

    static {
            com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacySplashKt$lambda$2031317529$1 r0 = new com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacySplashKt$lambda$2031317529$1
            r0.<init>()
            com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacySplashKt$lambda$2031317529$1.INSTANCE = r0
            return
    }

    public ComposableSingletons$PrivacySplashKt$lambda$2031317529$1() {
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
            com.apple.applemediaservices.onboardingkit.PrivacyBundle$Companion r6 = com.apple.applemediaservices.onboardingkit.PrivacyBundle.Companion
            java.util.List r6 = r6.getAll()
            java.lang.Object r6 = p042bi.v.b0(r6)
            r0 = r6
            com.apple.applemediaservices.onboardingkit.PrivacyBundle r0 = (com.apple.applemediaservices.onboardingkit.PrivacyBundle) r0
            r6 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r7.P(r6)
            java.lang.Object r6 = r7.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r8) goto L33
            com.apple.applemediaservices.onboardingkit.a r6 = new com.apple.applemediaservices.onboardingkit.a
            r6.<init>()
            r7.t(r6)
        L33:
            r2 = r6
            oi.a r2 = (p308oi.a) r2
            r7.J()
            r5 = 2
            r1 = 0
            r4 = 384(0x180, float:5.38E-43)
            r3 = r7
            com.apple.applemediaservices.onboardingkit.PrivacySplashKt.PrivacySplashDialog(r0, r1, r2, r3, r4, r5)
            return
    }
}
