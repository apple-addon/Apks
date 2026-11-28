package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J0 implements p308oi.p {
    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            Z2.V r1 = (Z2.V) r1
            X2.s$b r2 = (X2.s.b) r2
            boolean r0 = r2 instanceof p135g3.E
            if (r0 != 0) goto L23
            boolean r0 = r2 instanceof p135g3.r
            if (r0 != 0) goto L23
            boolean r0 = r2 instanceof Z2.I
            if (r0 != 0) goto L23
            boolean r0 = r2 instanceof Z2.C2756h
            if (r0 == 0) goto L15
            goto L23
        L15:
            X2.s r0 = r1.f27688b
            X2.s r0 = r0.d(r2)
            Z2.V r2 = new Z2.V
            X2.s r1 = r1.f27687a
            r2.<init>(r1, r0)
            return r2
        L23:
            X2.s r0 = r1.f27687a
            X2.s r0 = r0.d(r2)
            Z2.V r2 = new Z2.V
            X2.s r1 = r1.f27688b
            r2.<init>(r0, r1)
            return r2
    }
}
