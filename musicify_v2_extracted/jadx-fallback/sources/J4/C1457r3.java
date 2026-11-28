package J4;

/* JADX INFO: renamed from: J4.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1457r3 implements J4.i4.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p509z3.C7059w f8982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8983b;

    public /* synthetic */ C1457r3(p509z3.C7059w r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f8982a = r1
            r0.f8983b = r2
            return
    }

    @Override // J4.i4.f
    public final java.lang.Object g(J4.G2 r7, J4.C1452q2.e r8, int r9) {
            r6 = this;
            z3.w r9 = r6.f8982a
            Uf.l0 r2 = Uf.E.E(r9)
            boolean r6 = r6.f8983b
            if (r6 == 0) goto Ld
            r9 = -1
        Lb:
            r3 = r9
            goto L14
        Ld:
            J4.n4 r9 = r7.f8095t
            int r9 = r9.Z()
            goto Lb
        L14:
            if (r6 == 0) goto L1f
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L1b:
            r4 = r0
            r0 = r7
            r1 = r8
            goto L26
        L1f:
            J4.n4 r6 = r7.f8095t
            long r0 = r6.getCurrentPosition()
            goto L1b
        L26:
            Zf.q r6 = r0.x(r1, r2, r3, r4)
            return r6
    }
}
