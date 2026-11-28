package com.apple.android.music.settings2.fragment;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4075f implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Sa.d0 f49543a;

    public C4075f(Sa.d0 r1) {
            r0 = this;
            r0.<init>()
            r0.f49543a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r3, p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
            r2 = this;
            U.d r3 = (U.InterfaceC2404d) r3
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r3, r0)
            r3 = r5 & 17
            r5 = 16
            if (r3 != r5) goto L20
            boolean r3 = r4.j()
            if (r3 != 0) goto L1c
            goto L20
        L1c:
            r4.I()
            goto L4b
        L20:
            r3 = 2132017502(0x7f14015e, float:1.9673284E38)
            java.lang.String r3 = O1.q.s(r4, r3)
            r5 = 0
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.f(r3, r4, r5)
            com.apple.android.music.settings2.fragment.e r3 = new com.apple.android.music.settings2.fragment.e
            Sa.d0 r2 = r2.f49543a
            r3.<init>(r2)
            r0 = -1620281740(0xffffffff9f6c7674, float:-5.0072926E-20)
            r1 = 1
            H0.h r3 = H0.i.c(r0, r1, r3, r4)
            r0 = 6
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.b(r3, r4, r0)
            java.lang.String r2 = r2.f19277e
            if (r2 != 0) goto L43
            goto L4b
        L43:
            z1.c r3 = new z1.c
            r3.<init>(r2)
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.e(r3, r4, r5)
        L4b:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
