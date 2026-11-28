package p331q0;

/* JADX INFO: renamed from: q0.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5786u implements p308oi.q {
    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14, java.lang.Object r15) {
            r12 = this;
            r0 = r13
            q0.E0 r0 = (p331q0.E0) r0
            r10 = r14
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Integer r15 = (java.lang.Integer) r15
            int r12 = r15.intValue()
            r13 = r12 & 6
            if (r13 != 0) goto L23
            r13 = r12 & 8
            if (r13 != 0) goto L19
            boolean r13 = r10.O(r0)
            goto L1d
        L19:
            boolean r13 = r10.C(r0)
        L1d:
            if (r13 == 0) goto L21
            r13 = 4
            goto L22
        L21:
            r13 = 2
        L22:
            r12 = r12 | r13
        L23:
            r13 = r12 & 19
            r14 = 18
            if (r13 == r14) goto L2b
            r13 = 1
            goto L2c
        L2b:
            r13 = 0
        L2c:
            r14 = r12 & 1
            boolean r13 = r10.s(r14, r13)
            if (r13 == 0) goto L43
            r11 = r12 & 14
            r7 = 0
            r9 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            p331q0.W0.c(r0, r1, r2, r3, r5, r7, r9, r10, r11)
            goto L46
        L43:
            r10.I()
        L46:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
