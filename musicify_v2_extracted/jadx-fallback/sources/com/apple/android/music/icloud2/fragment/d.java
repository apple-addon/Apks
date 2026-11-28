package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f43449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f43450b;

    public d(H0.h r1, H0.h r2) {
            r0 = this;
            r0.<init>()
            r0.f43449a = r1
            r0.f43450b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r3, p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
            r2 = this;
            S.A r3 = (S.A) r3
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.String r0 = "$this$PreferenceCard"
            kotlin.jvm.internal.l.g(r3, r0)
            r3 = r5 & 17
            r5 = 16
            if (r3 != r5) goto L20
            boolean r3 = r4.j()
            if (r3 != 0) goto L1c
            goto L20
        L1c:
            r4.I()
            goto L69
        L20:
            lb.b r3 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r3 = r3.a()
            boolean r3 = r3.shouldSwapNameOrder()
            H0.h r5 = r2.f43450b
            H0.h r2 = r2.f43449a
            r0 = 0
            r1 = 6
            if (r3 == 0) goto L4f
            r3 = -797608091(0xffffffffd0757765, float:-1.647297E10)
            r4.P(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r2.invoke(r4, r3)
            p011a9.s.b(r4, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r5.invoke(r4, r2)
            r4.J()
            goto L69
        L4f:
            r3 = -797467227(0xffffffffd0779da5, float:-1.6617215E10)
            r4.P(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r5.invoke(r4, r3)
            p011a9.s.b(r4, r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r2.invoke(r4, r3)
            r4.J()
        L69:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
