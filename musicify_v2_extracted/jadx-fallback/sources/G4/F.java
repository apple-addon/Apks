package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<p509z3.r> f4660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3.M[] f4661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D3.j f4662c;

    public F(java.util.List r3) {
            r2 = this;
            r2.<init>()
            r2.f4660a = r3
            int r3 = r3.size()
            Z3.M[] r3 = new Z3.M[r3]
            r2.f4661b = r3
            D3.j r3 = new D3.j
            G4.E r0 = new G4.E
            r1 = 0
            r0.<init>(r2, r1)
            r3.<init>(r0)
            r2.f4662c = r3
            return
    }

    public final void a(Z3.InterfaceC2808p r9, G4.K.c r10) {
            r8 = this;
            r0 = 0
            r1 = r0
        L2:
            Z3.M[] r2 = r8.f4661b
            int r3 = r2.length
            if (r1 >= r3) goto L6e
            r10.a()
            r10.b()
            int r3 = r10.f4710d
            r4 = 3
            Z3.M r3 = r9.track(r3, r4)
            java.util.List<z3.r> r4 = r8.f4660a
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
            java.lang.String r6 = r4.f86902a
            if (r6 == 0) goto L3c
            goto L41
        L3c:
            r10.b()
            java.lang.String r6 = r10.f4711e
        L41:
            z3.r$a r7 = new z3.r$a
            r7.<init>()
            r7.f86947a = r6
            java.lang.String r6 = "video/mp2t"
            java.lang.String r6 = p509z3.A.n(r6)
            r7.f86958m = r6
            java.lang.String r5 = p509z3.A.n(r5)
            r7.f86959n = r5
            int r5 = r4.f86906e
            r7.f86951e = r5
            java.lang.String r5 = r4.f86905d
            r7.f86950d = r5
            int r5 = r4.f86890L
            r7.f86936K = r5
            java.util.List<byte[]> r4 = r4.f86918r
            r7.f86962q = r4
            J3.C1365w.a(r7, r3)
            r2[r1] = r3
            int r1 = r1 + 1
            goto L2
        L6e:
            return
    }
}
