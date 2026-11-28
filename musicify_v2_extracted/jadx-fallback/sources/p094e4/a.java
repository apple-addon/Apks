package p094e4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Z3.AbstractC2797e {

    /* JADX INFO: renamed from: e4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0668a implements Z3.AbstractC2797e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z3.v f57097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Z3.s.a f57099c;

        public C0668a(Z3.v r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f57097a = r1
                r0.f57098b = r2
                Z3.s$a r1 = new Z3.s$a
                r1.<init>()
                r0.f57099c = r1
                return
        }

        @Override // Z3.AbstractC2797e.f
        public final Z3.AbstractC2797e.C0311e a(Z3.C2802j r19, long r20) throws java.io.IOException {
                r18 = this;
                r0 = r19
                long r4 = r0.f28092d
                long r2 = r18.b(r19)
                long r10 = r0.getPeekPosition()
                r1 = r18
                Z3.v r6 = r1.f57097a
                int r6 = r6.f28126c
                r7 = 6
                int r6 = java.lang.Math.max(r7, r6)
                r7 = 0
                r0.c(r6, r7)
                long r14 = r18.b(r19)
                long r16 = r0.getPeekPosition()
                int r0 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
                if (r0 > 0) goto L37
                int r0 = (r14 > r20 ? 1 : (r14 == r20 ? 0 : -1))
                if (r0 <= 0) goto L37
                Z3.e$e r6 = new Z3.e$e
                r7 = 0
                r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r6.<init>(r7, r8, r10)
                return r6
            L37:
                int r0 = (r14 > r20 ? 1 : (r14 == r20 ? 0 : -1))
                if (r0 > 0) goto L42
                Z3.e$e r12 = new Z3.e$e
                r13 = -2
                r12.<init>(r13, r14, r16)
                return r12
            L42:
                Z3.e$e r0 = new Z3.e$e
                r1 = -1
                r0.<init>(r1, r2, r4)
                return r0
        }

        public final long b(Z3.C2802j r19) throws java.io.IOException {
                r18 = this;
                r0 = r18
                r1 = r19
            L4:
                long r2 = r1.getPeekPosition()
                long r4 = r1.f28091c
                r6 = 6
                long r8 = r4 - r6
                int r2 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                Z3.s$a r3 = r0.f57099c
                r8 = 0
                Z3.v r9 = r0.f57097a
                if (r2 >= 0) goto L6f
                long r10 = r1.getPeekPosition()
                C3.K r2 = new C3.K
                r12 = 17
                r2.<init>(r12)
                byte[] r12 = r2.f1638a
                r13 = 2
                r1.peekFully(r12, r8, r13, r8)
                java.nio.ByteOrder r12 = java.nio.ByteOrder.BIG_ENDIAN
                char r12 = r2.g(r8, r12)
                int r14 = r0.f57098b
                if (r12 == r14) goto L3f
                r1.f28094f = r8
                long r12 = r1.f28092d
                long r10 = r10 - r12
                int r2 = (int) r10
                r1.c(r2, r8)
                r16 = r6
                r2 = r8
                goto L68
            L3f:
                byte[] r12 = r2.f1638a
                r16 = r6
                r15 = r8
            L44:
                r6 = 15
                if (r15 >= r6) goto L56
                int r6 = r13 + r15
                int r7 = 15 - r15
                int r6 = r1.e(r12, r6, r7)
                r7 = -1
                if (r6 != r7) goto L54
                goto L56
            L54:
                int r15 = r15 + r6
                goto L44
            L56:
                int r15 = r15 + 2
                r2.M(r15)
                r1.f28094f = r8
                long r6 = r1.f28092d
                long r10 = r10 - r6
                int r6 = (int) r10
                r1.c(r6, r8)
                boolean r2 = Z3.s.a(r2, r9, r14, r3)
            L68:
                if (r2 != 0) goto L71
                r2 = 1
                r1.c(r2, r8)
                goto L4
            L6f:
                r16 = r6
            L71:
                long r6 = r1.getPeekPosition()
                long r10 = r4 - r16
                int r0 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
                if (r0 < 0) goto L87
                long r2 = r1.getPeekPosition()
                long r4 = r4 - r2
                int r0 = (int) r4
                r1.c(r0, r8)
                long r0 = r9.f28133j
                return r0
            L87:
                long r0 = r3.f28121a
                return r0
        }
    }
}
