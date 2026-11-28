package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o4 extends p509z3.M {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final J4.o4 f8900g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.Object f8901h = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uf.E<J4.o4.a> f8902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J4.o4.a f8903f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.C7059w f8904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f8905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f8906c;

        public a(p509z3.C7059w r1, long r2, long r4) {
                r0 = this;
                r0.<init>()
                r0.f8904a = r1
                r0.f8905b = r2
                r0.f8906c = r4
                return
        }

        public final boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof J4.o4.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                J4.o4$a r8 = (J4.o4.a) r8
                long r3 = r8.f8905b
                long r5 = r7.f8905b
                int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r1 != 0) goto L27
                z3.w r1 = r7.f8904a
                z3.w r3 = r8.f8904a
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto L27
                long r3 = r7.f8906c
                long r7 = r8.f8906c
                int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
                if (r7 != 0) goto L27
                return r0
            L27:
                return r2
        }

        public final int hashCode() {
                r5 = this;
                long r0 = r5.f8905b
                r2 = 32
                long r3 = r0 >>> r2
                long r0 = r0 ^ r3
                int r0 = (int) r0
                r1 = 217(0xd9, float:3.04E-43)
                int r1 = r1 + r0
                int r1 = r1 * 31
                z3.w r0 = r5.f8904a
                int r0 = r0.hashCode()
                int r0 = r0 + r1
                int r0 = r0 * 31
                long r3 = r5.f8906c
                long r1 = r3 >>> r2
                long r1 = r1 ^ r3
                int r5 = (int) r1
                int r0 = r0 + r5
                return r0
        }
    }

    static {
            J4.o4 r0 = new J4.o4
            Uf.E$b r1 = Uf.E.f22670b
            Uf.l0 r1 = Uf.l0.f22820e
            r2 = 0
            r0.<init>(r1, r2)
            J4.o4.f8900g = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            J4.o4.f8901h = r0
            return
    }

    public o4(Uf.E<J4.o4.a> r1, J4.o4.a r2) {
            r0 = this;
            r0.<init>()
            r0.f8902e = r1
            r0.f8903f = r2
            return
    }

    @Override // p509z3.M
    public final int b(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // p509z3.M
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof J4.o4
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            J4.o4 r5 = (J4.o4) r5
            Uf.E<J4.o4$a> r1 = r5.f8902e
            Uf.E<J4.o4$a> r3 = r4.f8902e
            boolean r1 = java.util.Objects.equals(r3, r1)
            if (r1 == 0) goto L21
            J4.o4$a r4 = r4.f8903f
            J4.o4$a r5 = r5.f8903f
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    @Override // p509z3.M
    public final z3.M.b f(int r13, z3.M.b r14, boolean r15) {
            r12 = this;
            J4.o4$a r12 = r12.s(r13)
            long r0 = r12.f8905b
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            long r0 = r12.f8906c
            long r6 = C3.d0.N(r0)
            r14.getClass()
            z3.a r10 = p509z3.C7038a.f86695f
            r11 = 0
            r4 = 0
            r8 = 0
            r5 = r13
            r2 = r14
            r2.i(r3, r4, r5, r6, r8, r10, r11)
            return r2
    }

    @Override // p509z3.M
    public final int h() {
            r0 = this;
            int r0 = r0.o()
            return r0
    }

    @Override // p509z3.M
    public final int hashCode() {
            r1 = this;
            Uf.E<J4.o4$a> r0 = r1.f8902e
            J4.o4$a r1 = r1.f8903f
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    @Override // p509z3.M
    public final java.lang.Object l(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // p509z3.M
    public final z3.M.d m(int r23, z3.M.d r24, long r25) {
            r22 = this;
            J4.o4$a r0 = r22.s(r23)
            java.lang.Object r2 = J4.o4.f8901h
            z3.w r3 = r0.f8904a
            long r0 = r0.f8906c
            long r16 = C3.d0.N(r0)
            r13 = 0
            r14 = 0
            r4 = 0
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r11 = 1
            r12 = 0
            r20 = 0
            r19 = r23
            r18 = r23
            r1 = r24
            r1.b(r2, r3, r4, r5, r7, r9, r11, r12, r13, r14, r16, r18, r19, r20)
            return r24
    }

    @Override // p509z3.M
    public final int o() {
            r1 = this;
            Uf.E<J4.o4$a> r0 = r1.f8902e
            int r0 = r0.size()
            J4.o4$a r1 = r1.f8903f
            if (r1 != 0) goto Lc
            r1 = 0
            goto Ld
        Lc:
            r1 = 1
        Ld:
            int r0 = r0 + r1
            return r0
    }

    public final J4.o4 q(int r11, java.util.List<p509z3.C7059w> r12) {
            r10 = this;
            Uf.E$a r0 = new Uf.E$a
            r0.<init>()
            Uf.E<J4.o4$a> r1 = r10.f8902e
            r2 = 0
            Uf.E r3 = r1.J(r2, r11)
            r0.e(r3)
        Lf:
            int r3 = r12.size()
            if (r2 >= r3) goto L2e
            J4.o4$a r4 = new J4.o4$a
            java.lang.Object r3 = r12.get(r2)
            r5 = r3
            z3.w r5 = (p509z3.C7059w) r5
            r6 = -1
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4.<init>(r5, r6, r8)
            r0.c(r4)
            int r2 = r2 + 1
            goto Lf
        L2e:
            int r12 = r1.size()
            Uf.E r11 = r1.J(r11, r12)
            r0.e(r11)
            J4.o4 r11 = new J4.o4
            Uf.l0 r12 = r0.g()
            J4.o4$a r10 = r10.f8903f
            r11.<init>(r12, r10)
            return r11
    }

    public final long r(int r2) {
            r1 = this;
            if (r2 < 0) goto L13
            Uf.E<J4.o4$a> r1 = r1.f8902e
            int r0 = r1.size()
            if (r2 >= r0) goto L13
            java.lang.Object r1 = r1.get(r2)
            J4.o4$a r1 = (J4.o4.a) r1
            long r1 = r1.f8905b
            return r1
        L13:
            r1 = -1
            return r1
    }

    public final J4.o4.a s(int r3) {
            r2 = this;
            Uf.E<J4.o4$a> r0 = r2.f8902e
            int r1 = r0.size()
            if (r3 != r1) goto Ld
            J4.o4$a r2 = r2.f8903f
            if (r2 == 0) goto Ld
            return r2
        Ld:
            java.lang.Object r2 = r0.get(r3)
            J4.o4$a r2 = (J4.o4.a) r2
            return r2
    }
}
