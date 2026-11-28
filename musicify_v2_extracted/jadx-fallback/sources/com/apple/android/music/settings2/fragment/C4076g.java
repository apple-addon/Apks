package com.apple.android.music.settings2.fragment;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4076g implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Sa.d0 f49544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Sb.C2305w f49545b;

    public C4076g(Sa.d0 r1, Sb.C2305w r2) {
            r0 = this;
            r0.<init>()
            r0.f49544a = r1
            r0.f49545b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r4, p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
            r3 = this;
            r0 = 1
            U.d r4 = (U.InterfaceC2404d) r4
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.String r1 = "$this$item"
            kotlin.jvm.internal.l.g(r4, r1)
            r4 = r6 & 17
            r6 = 16
            if (r4 != r6) goto L21
            boolean r4 = r5.j()
            if (r4 != 0) goto L1d
            goto L21
        L1d:
            r5.I()
            goto L56
        L21:
            r4 = 0
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.g(r5, r4)
            Sa.d0 r6 = r3.f49544a
            java.lang.String r1 = r6.f19278f
            r2 = -545734937(0xffffffffdf78bee7, float:-1.7924018E19)
            r5.P(r2)
            if (r1 != 0) goto L32
            goto L37
        L32:
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.f(r1, r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L37:
            r5.J()
            java.lang.Object r4 = r6.f19279g
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L56
            Vb.t0 r4 = new Vb.t0
            Sb.w r3 = r3.f49545b
            r4.<init>(r6, r0, r3)
            r3 = 458026494(0x1b4cedfe, float:1.6951384E-22)
            H0.h r3 = H0.i.c(r3, r0, r4, r5)
            r4 = 6
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.b(r3, r5, r4)
        L56:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
