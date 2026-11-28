package p414u4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p414u4.h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Z3.v f76429n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public u4.b.a f76430o;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p414u4.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Z3.v f76431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Z3.v.a f76432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f76433c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f76434d;

        @Override // p414u4.f
        public final long a(Z3.C2802j r7) {
                r6 = this;
                long r0 = r6.f76434d
                r2 = 0
                int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                r2 = -1
                if (r7 < 0) goto L11
                r4 = 2
                long r0 = r0 + r4
                long r0 = -r0
                r6.f76434d = r2
                return r0
            L11:
                return r2
        }

        @Override // p414u4.f
        public final Z3.F createSeekMap() {
                r4 = this;
                long r0 = r4.f76433c
                r2 = -1
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto La
                r0 = 1
                goto Lb
            La:
                r0 = 0
            Lb:
                F3.m.y(r0)
                Z3.u r0 = new Z3.u
                Z3.v r1 = r4.f76431a
                long r2 = r4.f76433c
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p414u4.f
        public final void startSeek(long r3) {
                r2 = this;
                Z3.v$a r0 = r2.f76432b
                r1 = 1
                long[] r0 = r0.f28135a
                int r3 = C3.d0.f(r0, r3, r1)
                r3 = r0[r3]
                r2.f76434d = r3
                return
        }
    }

    @Override // p414u4.h
    public final long b(C3.K r4) {
            r3 = this;
            byte[] r3 = r4.f1638a
            r0 = 0
            r1 = r3[r0]
            r2 = -1
            if (r1 != r2) goto L24
            r1 = 2
            r3 = r3[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r1 = 4
            int r3 = r3 >> r1
            r2 = 6
            if (r3 == r2) goto L15
            r2 = 7
            if (r3 != r2) goto L1b
        L15:
            r4.O(r1)
            r4.I()
        L1b:
            int r3 = Z3.s.b(r3, r4)
            r4.N(r0)
            long r3 = (long) r3
            return r3
        L24:
            r3 = -1
            return r3
    }

    @Override // p414u4.h
    public final boolean c(C3.K r22, long r23, u4.h.a r25) {
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r25
            byte[] r3 = r1.f1638a
            Z3.v r4 = r0.f76429n
            r5 = 1
            if (r4 != 0) goto L37
            Z3.v r4 = new Z3.v
            r6 = 17
            r4.<init>(r3, r6)
            r0.f76429n = r4
            int r0 = r1.f1640c
            r1 = 9
            byte[] r0 = java.util.Arrays.copyOfRange(r3, r1, r0)
            r1 = 0
            z3.r r0 = r4.c(r0, r1)
            z3.r$a r0 = r0.a()
            java.lang.String r1 = "audio/ogg"
            java.lang.String r1 = p509z3.A.n(r1)
            r0.f86958m = r1
            z3.r r1 = new z3.r
            r1.<init>(r0)
            r2.f76465a = r1
            return r5
        L37:
            r6 = 0
            r3 = r3[r6]
            r7 = r3 & 127(0x7f, float:1.78E-43)
            r8 = 3
            if (r7 != r8) goto L76
            Z3.v$a r19 = Z3.t.a(r1)
            Z3.v r9 = new Z3.v
            long r1 = r4.f28133j
            z3.z r3 = r4.l
            int r10 = r4.f28124a
            int r11 = r4.f28125b
            int r12 = r4.f28126c
            int r13 = r4.f28127d
            int r14 = r4.f28128e
            int r15 = r4.f28130g
            int r4 = r4.f28131h
            r17 = r1
            r20 = r3
            r16 = r4
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r19, r20)
            r1 = r19
            r0.f76429n = r9
            u4.b$a r2 = new u4.b$a
            r2.<init>()
            r2.f76431a = r9
            r2.f76432b = r1
            r3 = -1
            r2.f76433c = r3
            r2.f76434d = r3
            r0.f76430o = r2
            return r5
        L76:
            r1 = -1
            if (r3 != r1) goto L89
            u4.b$a r0 = r0.f76430o
            if (r0 == 0) goto L83
            r3 = r23
            r0.f76433c = r3
            r2.f76466b = r0
        L83:
            z3.r r0 = r2.f76465a
            r0.getClass()
            return r6
        L89:
            return r5
    }

    @Override // p414u4.h
    public final void d(boolean r1) {
            r0 = this;
            super.d(r1)
            if (r1 == 0) goto La
            r1 = 0
            r0.f76429n = r1
            r0.f76430o = r1
        La:
            return
    }
}
