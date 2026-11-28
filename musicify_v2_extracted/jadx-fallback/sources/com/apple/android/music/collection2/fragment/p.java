package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p435v7.F f39791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B7.c f39792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B7.f f39793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0.h f39794d;

    public p(p435v7.F r1, B7.c r2, B7.f r3, H0.h r4) {
            r0 = this;
            r0.<init>()
            r0.f39791a = r1
            r0.f39792b = r2
            r0.f39793c = r3
            r0.f39794d = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            S.A r7 = (S.A) r7
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            java.lang.String r9 = "$this$CollectionHeader"
            kotlin.jvm.internal.l.g(r7, r9)
            r7 = r8 & 17
            r8 = 16
            if (r7 != r8) goto L21
            boolean r7 = r4.j()
            if (r7 != 0) goto L1d
            goto L21
        L1d:
            r4.I()
            goto L2e
        L21:
            H0.h r3 = r6.f39794d
            v7.F r0 = r6.f39791a
            B7.c r1 = r6.f39792b
            r5 = 3120(0xc30, float:4.372E-42)
            B7.f r2 = r6.f39793c
            p435v7.E.d(r0, r1, r2, r3, r4, r5)
        L2e:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
