package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements p308oi.q<O0.i, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p268mh.C5525w f39789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f39790b;

    public o(p268mh.C5525w r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f39789a = r1
            r0.f39790b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(O0.i r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            O0.i r7 = (O0.i) r7
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            java.lang.String r9 = "modifier"
            kotlin.jvm.internal.l.g(r7, r9)
            r9 = r8 & 6
            if (r9 != 0) goto L1e
            boolean r9 = r4.O(r7)
            if (r9 == 0) goto L1c
            r9 = 4
            goto L1d
        L1c:
            r9 = 2
        L1d:
            r8 = r8 | r9
        L1e:
            r8 = r8 & 19
            r9 = 18
            if (r8 != r9) goto L2f
            boolean r8 = r4.j()
            if (r8 != 0) goto L2b
            goto L2f
        L2b:
            r4.I()
            goto L44
        L2f:
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r7 = S.C2062f1.d(r7, r8)
            mh.w r8 = r6.f39789a
            t7.d r9 = p397t7.d.ExtendGradient
            O0.i r0 = Gj.r.c(r7, r8, r9)
            r3 = 0
            r5 = 0
            long r1 = r6.f39790b
            p435v7.p.h(r0, r1, r3, r4, r5)
        L44:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
