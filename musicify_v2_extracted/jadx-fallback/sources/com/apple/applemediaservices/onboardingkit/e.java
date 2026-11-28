package com.apple.applemediaservices.onboardingkit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f51746b;

    public /* synthetic */ e(int r1, int r2) {
            r0 = this;
            r0.f51745a = r2
            r0.f51746b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f51745a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r1 = r1.f51746b
            switch(r0) {
                case 0: goto L14;
                default: goto Lf;
            }
        Lf:
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.a(r1, r2, r3)
            return r1
        L14:
            kotlin.Unit r1 = com.apple.applemediaservices.onboardingkit.PrivacyLinkKt.c(r1, r2, r3)
            return r1
    }
}
