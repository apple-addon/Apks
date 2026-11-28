package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<p509z3.r> f4714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3.M[] f4715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D3.j f4716c;

    public N(java.util.List r3) {
            r2 = this;
            r2.<init>()
            r2.f4714a = r3
            int r3 = r3.size()
            Z3.M[] r3 = new Z3.M[r3]
            r2.f4715b = r3
            D3.j r3 = new D3.j
            G4.M r0 = new G4.M
            r1 = 0
            r0.<init>(r2, r1)
            r3.<init>(r0)
            r2.f4716c = r3
            r2 = 3
            r3.c(r2)
            return
    }

    public final void a(long r5, C3.K r7) {
            r4 = this;
            int r0 = r7.a()
            r1 = 9
            if (r0 >= r1) goto L9
            goto L26
        L9:
            int r0 = r7.m()
            int r1 = r7.m()
            int r2 = r7.A()
            r3 = 434(0x1b2, float:6.08E-43)
            if (r0 != r3) goto L26
            r0 = 1195456820(0x47413934, float:49465.203)
            if (r1 != r0) goto L26
            r0 = 3
            if (r2 != r0) goto L26
            D3.j r4 = r4.f4716c
            r4.a(r5, r7)
        L26:
            return
    }

    public final void b(Z3.InterfaceC2808p r9, G4.K.c r10) {
            r8 = this;
            r0 = 0
            r1 = r0
        L2:
            Z3.M[] r2 = r8.f4715b
            int r3 = r2.length
            if (r1 >= r3) goto L69
            r10.a()
            r10.b()
            int r3 = r10.f4710d
            r4 = 3
            Z3.M r3 = r9.track(r3, r4)
            java.util.List<z3.r> r4 = r8.f4714a
            java.lang.Object r4 = r4.get(r1)
            z3.r r4 = (p509z3.r) r4
            java.lang.String r5 = r4.f86915o
            java.lang.String r6 = "application/cea-608"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L31
            java.lang.String r6 = "application/cea-708"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L2f
            goto L31
        L2f:
            r6 = r0
            goto L32
        L31:
            r6 = 1
        L32:
            java.lang.String r7 = "Invalid closed caption MIME type provided: %s"
            F3.m.q(r6, r7, r5)
            z3.r$a r6 = new z3.r$a
            r6.<init>()
            r10.b()
            java.lang.String r7 = r10.f4711e
            r6.f86947a = r7
            java.lang.String r7 = "video/mp2t"
            java.lang.String r7 = p509z3.A.n(r7)
            r6.f86958m = r7
            java.lang.String r5 = p509z3.A.n(r5)
            r6.f86959n = r5
            int r5 = r4.f86906e
            r6.f86951e = r5
            java.lang.String r5 = r4.f86905d
            r6.f86950d = r5
            int r5 = r4.f86890L
            r6.f86936K = r5
            java.util.List<byte[]> r4 = r4.f86918r
            r6.f86962q = r4
            J3.C1365w.a(r6, r3)
            r2[r1] = r3
            int r1 = r1 + 1
            goto L2
        L69:
            return
    }
}
