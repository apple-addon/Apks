package N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.q {
    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
            r4 = this;
            N.d r5 = (N.d) r5
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r4 = r7.intValue()
            r7 = r4 & 6
            if (r7 != 0) goto L18
            boolean r7 = r6.O(r5)
            if (r7 == 0) goto L16
            r7 = 4
            goto L17
        L16:
            r7 = 2
        L17:
            r4 = r4 | r7
        L18:
            r7 = r4 & 19
            r0 = 18
            r1 = 0
            r2 = 1
            if (r7 == r0) goto L22
            r7 = r2
            goto L23
        L22:
            r7 = r1
        L23:
            r4 = r4 & r2
            boolean r4 = r6.s(r4, r7)
            if (r4 == 0) goto L4b
            O0.i$a r4 = O0.i.a.f14365a
            float r7 = N.h.l
            r0 = 0
            O0.i r4 = S.O0.h(r4, r0, r7, r2)
            r7 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r4, r7)
            float r7 = N.h.f12618k
            O0.i r4 = S.C2062f1.f(r4, r7)
            long r2 = r5.f12597c
            V0.a0$a r5 = V0.a0.f23213a
            O0.i r4 = K.C1565w.b(r4, r2, r5)
            S.C2076l.a(r4, r6, r1)
            goto L4e
        L4b:
            r6.I()
        L4e:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
