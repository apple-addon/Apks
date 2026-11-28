package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements p308oi.q<O0.i, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Rb.C1875d f39787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39788b;

    public n(Rb.C1875d r1, com.apple.android.music.collection2.fragment.AlbumPageFragment r2) {
            r0 = this;
            r0.<init>()
            r0.f39787a = r1
            r0.f39788b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(O0.i r4, p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
            r3 = this;
            O0.i r4 = (O0.i) r4
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.String r0 = "modifier"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = r6 & 6
            if (r0 != 0) goto L1d
            boolean r0 = r5.O(r4)
            if (r0 == 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = 2
        L1c:
            r6 = r6 | r0
        L1d:
            r0 = r6 & 19
            r1 = 18
            if (r0 != r1) goto L2e
            boolean r0 = r5.j()
            if (r0 != 0) goto L2a
            goto L2e
        L2a:
            r5.I()
            goto L5b
        L2e:
            Rb.d r0 = r3.f39787a
            r1 = -1874729403(0xffffffff9041e645, float:-3.8239932E-29)
            r5.P(r1)
            com.apple.android.music.collection2.fragment.AlbumPageFragment r3 = r3.f39788b
            boolean r1 = r5.C(r3)
            java.lang.Object r2 = r5.A()
            if (r1 != 0) goto L46
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L4f
        L46:
            Yb.a r2 = new Yb.a
            r1 = 1
            r2.<init>(r3, r1)
            r5.t(r2)
        L4f:
            oi.a r2 = (p308oi.a) r2
            r5.J()
            r3 = r6 & 14
            Sb.z5 r6 = r0.f16996f
            p417u7.g.a(r4, r6, r2, r5, r3)
        L5b:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
