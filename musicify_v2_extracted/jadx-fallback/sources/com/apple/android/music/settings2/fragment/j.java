package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<Sa.e0> f49550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F7.C1126e f49551b;

    public j(java.util.List r1, F7.C1126e r2) {
            r0 = this;
            r0.<init>()
            r0.f49550a = r1
            r0.f49551b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r1 = this;
            U.d r2 = (U.InterfaceC2404d) r2
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = r4 & 17
            r4 = 16
            if (r2 != r4) goto L20
            boolean r2 = r3.j()
            if (r2 != 0) goto L1c
            goto L20
        L1c:
            r3.I()
            goto L35
        L20:
            com.apple.android.music.settings2.fragment.i r2 = new com.apple.android.music.settings2.fragment.i
            java.util.List<Sa.e0> r4 = r1.f49550a
            F7.e r1 = r1.f49551b
            r2.<init>(r4, r1)
            r1 = 1406377834(0x53d39f6a, float:1.8178252E12)
            r4 = 1
            H0.h r1 = H0.i.c(r1, r4, r2, r3)
            r2 = 6
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.b(r1, r3, r2)
        L35:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
