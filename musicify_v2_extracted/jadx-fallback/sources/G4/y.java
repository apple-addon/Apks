package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y extends Z3.AbstractC2797e {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Z3.AbstractC2797e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3.U f5006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C3.K f5007b;

        public a(C3.U r1) {
                r0 = this;
                r0.<init>()
                r0.f5006a = r1
                C3.K r1 = new C3.K
                r1.<init>()
                r0.f5007b = r1
                return
        }

        @Override // Z3.AbstractC2797e.f
        public final Z3.AbstractC2797e.C0311e a(Z3.C2802j r17, long r18) throws java.io.IOException {
                r16 = this;
                r0 = r16
                r1 = r17
                long r4 = r1.f28092d
                long r2 = r1.f28091c
                long r2 = r2 - r4
                r6 = 20000(0x4e20, double:9.8813E-320)
                long r2 = java.lang.Math.min(r6, r2)
                int r2 = (int) r2
                C3.K r3 = r0.f5007b
                r3.K(r2)
                byte[] r6 = r3.f1638a
                r7 = 0
                r1.peekFully(r6, r7, r2, r7)
                r1 = -1
                r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r2 = r1
                r10 = r6
            L23:
                int r8 = r3.a()
                r9 = 4
                if (r8 < r9) goto L118
                byte[] r8 = r3.f1638a
                int r12 = r3.f1639b
                int r8 = G4.y.d(r8, r12)
                r12 = 1
                r13 = 442(0x1ba, float:6.2E-43)
                if (r8 == r13) goto L3b
                r3.O(r12)
                goto L23
            L3b:
                r3.O(r9)
                long r14 = G4.z.c(r3)
                int r1 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
                if (r1 == 0) goto L8a
                C3.U r1 = r0.f5006a
                long r14 = r1.b(r14)
                int r1 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
                if (r1 <= 0) goto L6b
                int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                if (r0 != 0) goto L5c
                Z3.e$e r0 = new Z3.e$e
                r1 = -1
                r2 = r14
                r0.<init>(r1, r2, r4)
                return r0
            L5c:
                long r0 = (long) r2
                long r10 = r4 + r0
                Z3.e$e r6 = new Z3.e$e
                r7 = 0
                r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r6.<init>(r7, r8, r10)
                return r6
            L6b:
                r1 = r14
                r10 = 100000(0x186a0, double:4.94066E-319)
                long r14 = r1 + r10
                int r8 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
                if (r8 <= 0) goto L86
                int r0 = r3.f1639b
                long r0 = (long) r0
                long r10 = r4 + r0
                Z3.e$e r6 = new Z3.e$e
                r7 = 0
                r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r6.<init>(r7, r8, r10)
                return r6
            L86:
                int r8 = r3.f1639b
                r10 = r1
                r2 = r8
            L8a:
                int r1 = r3.f1640c
                int r8 = r3.a()
                r14 = 10
                if (r8 >= r14) goto L99
                r3.N(r1)
                goto L114
            L99:
                r8 = 9
                r3.O(r8)
                int r8 = r3.A()
                r8 = r8 & 7
                int r14 = r3.a()
                if (r14 >= r8) goto Lae
                r3.N(r1)
                goto L114
            Lae:
                r3.O(r8)
                int r8 = r3.a()
                if (r8 >= r9) goto Lbb
                r3.N(r1)
                goto L114
            Lbb:
                byte[] r8 = r3.f1638a
                int r14 = r3.f1639b
                int r8 = G4.y.d(r8, r14)
                r14 = 443(0x1bb, float:6.21E-43)
                if (r8 != r14) goto Ldb
                r3.O(r9)
                int r8 = r3.H()
                int r14 = r3.a()
                if (r14 >= r8) goto Ld8
                r3.N(r1)
                goto L114
            Ld8:
                r3.O(r8)
            Ldb:
                int r8 = r3.a()
                if (r8 < r9) goto L114
                byte[] r8 = r3.f1638a
                int r14 = r3.f1639b
                int r8 = G4.y.d(r8, r14)
                if (r8 == r13) goto L114
                r14 = 441(0x1b9, float:6.18E-43)
                if (r8 != r14) goto Lf0
                goto L114
            Lf0:
                int r8 = r8 >>> 8
                if (r8 == r12) goto Lf5
                goto L114
            Lf5:
                r3.O(r9)
                int r8 = r3.a()
                r14 = 2
                if (r8 >= r14) goto L103
                r3.N(r1)
                goto L114
            L103:
                int r8 = r3.H()
                int r14 = r3.f1640c
                int r15 = r3.f1639b
                int r15 = r15 + r8
                int r8 = java.lang.Math.min(r14, r15)
                r3.N(r8)
                goto Ldb
            L114:
                int r1 = r3.f1639b
                goto L23
            L118:
                int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                if (r0 == 0) goto L126
                long r0 = (long) r1
                long r12 = r4 + r0
                Z3.e$e r8 = new Z3.e$e
                r9 = -2
                r8.<init>(r9, r10, r12)
                return r8
            L126:
                Z3.e$e r0 = Z3.AbstractC2797e.C0311e.f28070d
                return r0
        }

        @Override // Z3.AbstractC2797e.f
        public final void onSeekFinished() {
                r2 = this;
                byte[] r0 = C3.d0.f1725f
                C3.K r2 = r2.f5007b
                r2.getClass()
                int r1 = r0.length
                r2.L(r0, r1)
                return
        }
    }

    public static int d(byte[] r2, int r3) {
            r0 = r2[r3]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 24
            int r1 = r3 + 1
            r1 = r2[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 16
            r0 = r0 | r1
            int r1 = r3 + 2
            r1 = r2[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            r0 = r0 | r1
            int r3 = r3 + 3
            r2 = r2[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r2 = r2 | r0
            return r2
    }
}
