package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends Z3.AbstractC2797e {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Z3.AbstractC2797e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3.U f4663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C3.K f4664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4665c;

        public a(int r1, C3.U r2) {
                r0 = this;
                r0.<init>()
                r0.f4665c = r1
                r0.f4663a = r2
                C3.K r1 = new C3.K
                r1.<init>()
                r0.f4664b = r1
                return
        }

        @Override // Z3.AbstractC2797e.f
        public final Z3.AbstractC2797e.C0311e a(Z3.C2802j r19, long r20) throws java.io.IOException {
                r18 = this;
                r0 = r18
                r1 = r19
                long r4 = r1.f28092d
                r2 = 112800(0x1b8a0, float:1.58066E-40)
                long r2 = (long) r2
                long r6 = r1.f28091c
                long r6 = r6 - r4
                long r2 = java.lang.Math.min(r2, r6)
                int r2 = (int) r2
                C3.K r3 = r0.f4664b
                r3.K(r2)
                byte[] r6 = r3.f1638a
                r7 = 0
                r1.peekFully(r6, r7, r2, r7)
                int r1 = r3.f1640c
                r6 = -1
                r10 = r6
                r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            L27:
                int r2 = r3.a()
                r12 = 188(0xbc, float:2.63E-43)
                if (r2 < r12) goto L9a
                byte[] r2 = r3.f1638a
                int r12 = r3.f1639b
            L33:
                if (r12 >= r1) goto L43
                r13 = r2[r12]
                r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r8 = 71
                if (r13 == r8) goto L48
                int r12 = r12 + 1
                goto L33
            L43:
                r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            L48:
                int r2 = r12 + 188
                if (r2 <= r1) goto L4d
                goto L9f
            L4d:
                int r6 = r0.f4665c
                long r6 = G4.L.e(r3, r12, r6)
                int r8 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
                if (r8 == 0) goto L95
                C3.U r8 = r0.f4663a
                long r6 = r8.b(r6)
                int r8 = (r6 > r20 ? 1 : (r6 == r20 ? 0 : -1))
                if (r8 <= 0) goto L7b
                int r0 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r0 != 0) goto L6d
                Z3.e$e r0 = new Z3.e$e
                r1 = -1
                r2 = r6
                r0.<init>(r1, r2, r4)
                return r0
            L6d:
                long r16 = r4 + r10
                Z3.e$e r12 = new Z3.e$e
                r13 = 0
                r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r12.<init>(r13, r14, r16)
                return r12
            L7b:
                r14 = r6
                r6 = 100000(0x186a0, double:4.94066E-319)
                long r6 = r6 + r14
                int r6 = (r6 > r20 ? 1 : (r6 == r20 ? 0 : -1))
                if (r6 <= 0) goto L93
                long r0 = (long) r12
                long r10 = r4 + r0
                Z3.e$e r6 = new Z3.e$e
                r7 = 0
                r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r6.<init>(r7, r8, r10)
                return r6
            L93:
                long r6 = (long) r12
                r10 = r6
            L95:
                r3.N(r2)
                long r6 = (long) r2
                goto L27
            L9a:
                r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            L9f:
                int r0 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r0 == 0) goto Lac
                long r16 = r4 + r6
                Z3.e$e r12 = new Z3.e$e
                r13 = -2
                r12.<init>(r13, r14, r16)
                return r12
            Lac:
                Z3.e$e r0 = Z3.AbstractC2797e.C0311e.f28070d
                return r0
        }

        @Override // Z3.AbstractC2797e.f
        public final void onSeekFinished() {
                r2 = this;
                byte[] r0 = C3.d0.f1725f
                C3.K r2 = r2.f4664b
                r2.getClass()
                int r1 = r0.length
                r2.L(r0, r1)
                return
        }
    }
}
