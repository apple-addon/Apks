package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class W0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39048b;

    public /* synthetic */ W0(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f39047a = r2
            r0.f39048b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f39047a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            z0.t0 r1 = r1.f39048b
            kotlin.Unit r1 = com.apple.applemediaservices.onboardingkit.PrivacyLinkWithModalKt.a(r1)
            return r1
        Lc:
            z0.t0 r1 = r1.f39048b
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
