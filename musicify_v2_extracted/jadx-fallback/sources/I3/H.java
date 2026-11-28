package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements C3.C1004w.a, J4.i4.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6984c;

    public /* synthetic */ H(int r1, int r2, J4.A1.a r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f6983b = r4
            r0.f6982a = r2
            r0.f6984c = r3
            return
    }

    public /* synthetic */ H(z3.F.d r1, z3.F.d r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f6982a = r3
            r0.f6983b = r1
            r0.f6984c = r2
            return
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r7, J4.C1452q2.e r8, int r9) {
            r6 = this;
            J4.b2 r7 = (J4.C1377b2) r7
            J4.q2$e r2 = r7.z(r8)
            J4.A1$b$b r0 = r7.f8440H
            J4.A1$b r1 = r7.f8439G
            java.lang.Object r9 = r6.f6983b
            r3 = r9
            java.lang.String r3 = (java.lang.String) r3
            int r4 = r6.f6982a
            java.lang.Object r6 = r6.f6984c
            r5 = r6
            J4.A1$a r5 = (J4.A1.a) r5
            Zf.q r6 = r0.l(r1, r2, r3, r4, r5)
            J4.a2 r9 = new J4.a2
            r9.<init>(r7, r6, r8, r4)
            J4.U1 r8 = new J4.U1
            r8.<init>(r7)
            r6.o(r9, r8)
            return r6
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r3) {
            r2 = this;
            z3.F$c r3 = (z3.F.c) r3
            int r0 = r2.f6982a
            r3.onPositionDiscontinuity(r0)
            java.lang.Object r1 = r2.f6983b
            z3.F$d r1 = (z3.F.d) r1
            java.lang.Object r2 = r2.f6984c
            z3.F$d r2 = (z3.F.d) r2
            r3.onPositionDiscontinuity(r1, r2, r0)
            return
    }
}
