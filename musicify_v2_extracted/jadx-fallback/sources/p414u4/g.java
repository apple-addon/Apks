package p414u4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends p414u4.h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f76450o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final byte[] f76451p = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f76452n;

    static {
            r0 = 8
            byte[] r1 = new byte[r0]
            r1 = {x0012: FILL_ARRAY_DATA , data: [79, 112, 117, 115, 72, 101, 97, 100} // fill-array
            p414u4.g.f76450o = r1
            byte[] r0 = new byte[r0]
            r0 = {x001a: FILL_ARRAY_DATA , data: [79, 112, 117, 115, 84, 97, 103, 115} // fill-array
            p414u4.g.f76451p = r0
            return
    }

    public static boolean e(C3.K r4, byte[] r5) {
            int r0 = r4.a()
            int r1 = r5.length
            r2 = 0
            if (r0 >= r1) goto L9
            return r2
        L9:
            int r0 = r4.f1639b
            int r1 = r5.length
            byte[] r1 = new byte[r1]
            int r3 = r5.length
            r4.k(r1, r2, r3)
            r4.N(r0)
            boolean r4 = java.util.Arrays.equals(r1, r5)
            return r4
    }

    @Override // p414u4.h
    public final long b(C3.K r5) {
            r4 = this;
            byte[] r5 = r5.f1638a
            r0 = 0
            r1 = r5[r0]
            int r2 = r5.length
            r3 = 1
            if (r2 <= r3) goto Lb
            r0 = r5[r3]
        Lb:
            long r0 = Nj.K.f(r1, r0)
            int r4 = r4.f76461i
            long r4 = (long) r4
            long r4 = r4 * r0
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r4 / r0
            return r4
    }

    @Override // p414u4.h
    public final boolean c(C3.K r2, long r3, u4.h.a r5) throws p509z3.B {
            r1 = this;
            byte[] r3 = p414u4.g.f76450o
            boolean r3 = e(r2, r3)
            r4 = 1
            if (r3 == 0) goto L46
            byte[] r1 = r2.f1638a
            int r2 = r2.f1640c
            byte[] r1 = java.util.Arrays.copyOf(r1, r2)
            r2 = 9
            r2 = r1[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            java.util.ArrayList r1 = Nj.K.d(r1)
            z3.r r3 = r5.f76465a
            if (r3 == 0) goto L20
            goto L70
        L20:
            z3.r$a r3 = new z3.r$a
            r3.<init>()
            java.lang.String r0 = "audio/ogg"
            java.lang.String r0 = p509z3.A.n(r0)
            r3.f86958m = r0
            java.lang.String r0 = "audio/opus"
            java.lang.String r0 = p509z3.A.n(r0)
            r3.f86959n = r0
            r3.f86931F = r2
            r2 = 48000(0xbb80, float:6.7262E-41)
            r3.f86932G = r2
            r3.f86962q = r1
            z3.r r1 = new z3.r
            r1.<init>(r3)
            r5.f76465a = r1
            return r4
        L46:
            byte[] r3 = p414u4.g.f76451p
            boolean r3 = e(r2, r3)
            r0 = 0
            if (r3 == 0) goto L89
            z3.r r3 = r5.f76465a
            r3.getClass()
            boolean r3 = r1.f76452n
            if (r3 == 0) goto L59
            goto L70
        L59:
            r1.f76452n = r4
            r1 = 8
            r2.O(r1)
            Z3.P$a r1 = Z3.P.c(r2, r0, r0)
            java.lang.String[] r1 = r1.f28010a
            Uf.l0 r1 = Uf.E.A(r1)
            z3.z r1 = Z3.P.b(r1)
            if (r1 != 0) goto L71
        L70:
            return r4
        L71:
            z3.r r2 = r5.f76465a
            z3.r$a r2 = r2.a()
            z3.r r3 = r5.f76465a
            z3.z r3 = r3.l
            z3.z r1 = r1.b(r3)
            r2.f86957k = r1
            z3.r r1 = new z3.r
            r1.<init>(r2)
            r5.f76465a = r1
            return r4
        L89:
            z3.r r1 = r5.f76465a
            r1.getClass()
            return r0
    }

    @Override // p414u4.h
    public final void d(boolean r1) {
            r0 = this;
            super.d(r1)
            if (r1 == 0) goto L8
            r1 = 0
            r0.f76452n = r1
        L8:
            return
    }
}
