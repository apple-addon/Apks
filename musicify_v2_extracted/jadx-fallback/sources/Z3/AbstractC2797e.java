package Z3;

/* JADX INFO: renamed from: Z3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2797e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z3.AbstractC2797e.a f28052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3.AbstractC2797e.f f28053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z3.AbstractC2797e.c f28054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28055d;

    /* JADX INFO: renamed from: Z3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Z3.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z3.AbstractC2797e.d f28056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f28057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f28058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f28059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f28060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f28061f;

        public a(Z3.AbstractC2797e.d r1, long r2, long r4, long r6, long r8, long r10) {
                r0 = this;
                r0.<init>()
                r0.f28056a = r1
                r0.f28057b = r2
                r0.f28058c = r4
                r0.f28059d = r6
                r0.f28060e = r8
                r0.f28061f = r10
                return
        }

        @Override // Z3.F
        public final long getDurationUs() {
                r2 = this;
                long r0 = r2.f28057b
                return r0
        }

        @Override // Z3.F
        public final Z3.F.a getSeekPoints(long r14) {
                r13 = this;
                Z3.e$d r0 = r13.f28056a
                long r1 = r0.timeUsToTargetTime(r14)
                long r5 = r13.f28058c
                long r7 = r13.f28059d
                r3 = 0
                long r9 = r13.f28060e
                long r11 = r13.f28061f
                long r0 = Z3.AbstractC2797e.c.a(r1, r3, r5, r7, r9, r11)
                Z3.F$a r13 = new Z3.F$a
                Z3.G r2 = new Z3.G
                r2.<init>(r14, r0)
                r13.<init>(r2, r2)
                return r13
        }

        @Override // Z3.F
        public final boolean isSeekable() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: renamed from: Z3.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Z3.AbstractC2797e.d {
        @Override // Z3.AbstractC2797e.d
        public final long timeUsToTargetTime(long r1) {
                r0 = this;
                return r1
        }
    }

    /* JADX INFO: renamed from: Z3.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f28062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f28063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f28064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f28065d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f28066e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f28067f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f28068g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f28069h;

        public c(long r1, long r3, long r5, long r7, long r9, long r11) {
                r0 = this;
                r0.<init>()
                r0.f28062a = r1
                r0.f28063b = r3
                r1 = r3
                r3 = 0
                r0.f28065d = r3
                r0.f28066e = r5
                r0.f28067f = r7
                r0.f28068g = r9
                r0.f28064c = r11
                long r1 = a(r1, r3, r5, r7, r9, r11)
                r0.f28069h = r1
                return
        }

        public static long a(long r4, long r6, long r8, long r10, long r12, long r14) {
                r0 = 1
                long r2 = r10 + r0
                int r2 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
                if (r2 >= 0) goto L27
                long r2 = r6 + r0
                int r2 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r2 < 0) goto Lf
                goto L27
            Lf:
                long r4 = r4 - r6
                long r2 = r12 - r10
                float r2 = (float) r2
                long r8 = r8 - r6
                float r6 = (float) r8
                float r2 = r2 / r6
                float r4 = (float) r4
                float r4 = r4 * r2
                long r4 = (long) r4
                r6 = 20
                long r6 = r4 / r6
                long r4 = r4 + r10
                long r4 = r4 - r14
                long r8 = r4 - r6
                long r12 = r12 - r0
                long r4 = C3.d0.k(r8, r10, r12)
                return r4
            L27:
                return r10
        }
    }

    /* JADX INFO: renamed from: Z3.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        long timeUsToTargetTime(long r1);
    }

    /* JADX INFO: renamed from: Z3.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0311e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Z3.AbstractC2797e.C0311e f28070d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f28072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f28073c;

        static {
                Z3.e$e r0 = new Z3.e$e
                r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r4 = -1
                r1 = -3
                r0.<init>(r1, r2, r4)
                Z3.AbstractC2797e.C0311e.f28070d = r0
                return
        }

        public C0311e(int r1, long r2, long r4) {
                r0 = this;
                r0.<init>()
                r0.f28071a = r1
                r0.f28072b = r2
                r0.f28073c = r4
                return
        }
    }

    /* JADX INFO: renamed from: Z3.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        Z3.AbstractC2797e.C0311e a(Z3.C2802j r1, long r2) throws java.io.IOException;

        default void onSeekFinished() {
                r0 = this;
                return
        }
    }

    public AbstractC2797e(Z3.AbstractC2797e.d r1, Z3.AbstractC2797e.f r2, long r3, long r5, long r7, long r9, long r11, int r13) {
            r0 = this;
            r0.<init>()
            r0.f28053b = r2
            r0.f28055d = r13
            r2 = r1
            Z3.e$a r1 = new Z3.e$a
            r1.<init>(r2, r3, r5, r7, r9, r11)
            r0.f28052a = r1
            return
    }

    public static int b(Z3.C2802j r2, long r3, Z3.E r5) {
            long r0 = r2.f28092d
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 != 0) goto L8
            r2 = 0
            return r2
        L8:
            r5.f27974a = r3
            r2 = 1
            return r2
    }

    public final int a(Z3.C2802j r30, Z3.E r31) throws java.io.IOException {
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = r31
        L6:
            Z3.e$c r3 = r0.f28054c
            r3.getClass()
            long r4 = r3.f28067f
            long r6 = r3.f28068g
            long r8 = r3.f28069h
            long r6 = r6 - r4
            int r10 = r0.f28055d
            long r10 = (long) r10
            int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            r7 = 0
            Z3.e$f r10 = r0.f28053b
            if (r6 > 0) goto L26
            r0.f28054c = r7
            r10.onSeekFinished()
            int r0 = b(r1, r4, r2)
            return r0
        L26:
            long r4 = r1.f28092d
            long r4 = r8 - r4
            r11 = 0
            int r6 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r6 < 0) goto Lc6
            r13 = 262144(0x40000, double:1.295163E-318)
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 > 0) goto Lc6
            int r4 = (int) r4
            r5 = 0
            r1.h(r4, r5)
            r1.f28094f = r5
            r15 = r11
            long r11 = r3.f28063b
            Z3.e$e r4 = r10.a(r1, r11)
            r6 = -3
            int r11 = r4.f28071a
            if (r11 == r6) goto Lbc
            r6 = -2
            long r8 = r4.f28072b
            r17 = r13
            long r13 = r4.f28073c
            if (r11 == r6) goto L9a
            r4 = -1
            if (r11 == r4) goto L7a
            if (r11 != 0) goto L72
            long r3 = r1.f28092d
            long r3 = r13 - r3
            int r6 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r6 < 0) goto L68
            int r6 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r6 > 0) goto L68
            int r3 = (int) r3
            r1.h(r3, r5)
        L68:
            r0.f28054c = r7
            r10.onSeekFinished()
            int r0 = b(r1, r13, r2)
            return r0
        L72:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Invalid case"
            r0.<init>(r1)
            throw r0
        L7a:
            r3.f28066e = r8
            r3.f28068g = r13
            long r4 = r3.f28065d
            long r6 = r3.f28067f
            long r10 = r3.f28064c
            r19 = r4
            long r4 = r3.f28063b
            r17 = r4
            r23 = r6
            r21 = r8
            r27 = r10
            r25 = r13
            long r4 = Z3.AbstractC2797e.c.a(r17, r19, r21, r23, r25, r27)
            r3.f28069h = r4
            goto L6
        L9a:
            r4 = r8
            r6 = r13
            r3.f28065d = r4
            r3.f28067f = r6
            long r8 = r3.f28066e
            long r10 = r3.f28068g
            long r12 = r3.f28064c
            long r14 = r3.f28063b
            r19 = r4
            r23 = r6
            r21 = r8
            r25 = r10
            r27 = r12
            r17 = r14
            long r4 = Z3.AbstractC2797e.c.a(r17, r19, r21, r23, r25, r27)
            r3.f28069h = r4
            goto L6
        Lbc:
            r0.f28054c = r7
            r10.onSeekFinished()
            int r0 = b(r1, r8, r2)
            return r0
        Lc6:
            int r0 = b(r1, r8, r2)
            return r0
    }

    public final void c(long r17) {
            r16 = this;
            r0 = r16
            r2 = r17
            Z3.e$c r1 = r0.f28054c
            if (r1 == 0) goto Lf
            long r4 = r1.f28062a
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto Lf
            return
        Lf:
            Z3.e$c r1 = new Z3.e$c
            Z3.e$a r4 = r0.f28052a
            Z3.e$d r5 = r4.f28056a
            long r5 = r5.timeUsToTargetTime(r2)
            long r10 = r4.f28060e
            long r12 = r4.f28061f
            r8 = r5
            long r6 = r4.f28058c
            long r4 = r4.f28059d
            r14 = r8
            r8 = r4
            r4 = r14
            r1.<init>(r2, r4, r6, r8, r10, r12)
            r0.f28054c = r1
            return
    }
}
