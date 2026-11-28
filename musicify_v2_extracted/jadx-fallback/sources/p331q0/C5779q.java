package p331q0;

/* JADX INFO: renamed from: q0.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5779q implements p308oi.p {
    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r2 = r4.intValue()
            r4 = r2 & 3
            r0 = 2
            r1 = 1
            if (r4 == r0) goto L10
            r4 = r1
            goto L11
        L10:
            r4 = 0
        L11:
            r2 = r2 & r1
            boolean r2 = r3.s(r2, r4)
            if (r2 == 0) goto L19
            goto L1c
        L19:
            r3.I()
        L1c:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
