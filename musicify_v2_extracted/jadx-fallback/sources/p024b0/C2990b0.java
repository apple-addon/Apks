package p024b0;

/* JADX INFO: renamed from: b0.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2990b0 implements p308oi.q {
    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            r1 = this;
            oi.p r2 = (p308oi.p) r2
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r1 = r4.intValue()
            r4 = r1 & 6
            if (r4 != 0) goto L18
            boolean r4 = r3.C(r2)
            if (r4 == 0) goto L16
            r4 = 4
            goto L17
        L16:
            r4 = 2
        L17:
            r1 = r1 | r4
        L18:
            r4 = r1 & 19
            r0 = 18
            if (r4 == r0) goto L20
            r4 = 1
            goto L21
        L20:
            r4 = 0
        L21:
            r0 = r1 & 1
            boolean r4 = r3.s(r0, r4)
            if (r4 == 0) goto L33
            r1 = r1 & 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.invoke(r3, r1)
            goto L36
        L33:
            r3.I()
        L36:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
