package p251m0;

/* JADX INFO: renamed from: m0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5426f {

    /* JADX INFO: renamed from: m0.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64700a = null;

        static {
                b0.F0[] r0 = p024b0.F0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                b0.F0 r1 = p024b0.F0.Cursor     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                b0.F0 r1 = p024b0.F0.SelectionStart     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                b0.F0 r1 = p024b0.F0.SelectionEnd     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                p251m0.C5426f.a.f64700a = r0
                return
        }
    }

    public static final long a(p233l0.m1 r10, p251m0.q r11, p233l0.l1 r12, long r13) {
            long r0 = r11.n()
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r2 = r2 & r0
            r4 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L15
            goto Lff
        L15:
            k0.b r2 = r10.d()
            java.lang.CharSequence r2 = r2.f61738c
            int r2 = r2.length()
            if (r2 != 0) goto L23
            goto Lff
        L23:
            k0.b r10 = r10.d()
            long r2 = r10.f61739d
            b0.F0 r10 = r11.l()
            r11 = -1
            if (r10 != 0) goto L32
            r10 = r11
            goto L3a
        L32:
            int[] r6 = p251m0.C5426f.a.f64700a
            int r10 = r10.ordinal()
            r10 = r6[r10]
        L3a:
            if (r10 == r11) goto Lff
            r11 = 1
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r8 = 2
            r9 = 32
            if (r10 == r11) goto L58
            if (r10 == r8) goto L58
            r11 = 3
            if (r10 != r11) goto L52
            int r10 = p507z1.W.f86328c
            long r10 = r2 & r6
        L50:
            int r10 = (int) r10
            goto L5d
        L52:
            ai.n r10 = new ai.n
            r10.<init>()
            throw r10
        L58:
            int r10 = p507z1.W.f86328c
            long r10 = r2 >> r9
            goto L50
        L5d:
            z1.Q r11 = r12.c()
            if (r11 != 0) goto L65
            goto Lff
        L65:
            long r0 = r0 >> r9
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            z1.s r1 = r11.f86314b
            int r10 = r1.d(r10)
            float r2 = r11.f(r10)
            float r11 = r11.g(r10)
            float r3 = java.lang.Math.min(r2, r11)
            float r11 = java.lang.Math.max(r2, r11)
            float r11 = p425ui.j.g(r0, r3, r11)
            r2 = 0
            boolean r2 = O1.l.b(r13, r2)
            if (r2 != 0) goto L9b
            float r0 = r0 - r11
            float r0 = java.lang.Math.abs(r0)
            long r13 = r13 >> r9
            int r13 = (int) r13
            int r13 = r13 / r8
            float r13 = (float) r13
            int r13 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r13 <= 0) goto L9b
            goto Lff
        L9b:
            float r13 = r1.f(r10)
            float r10 = r1.b(r10)
            float r10 = r10 - r13
            float r14 = (float) r8
            float r10 = r10 / r14
            float r10 = r10 + r13
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            long r13 = (long) r11
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r10 = (long) r10
            long r13 = r13 << r9
            long r10 = r10 & r6
            long r10 = r10 | r13
            m1.A r13 = r12.e()
            r14 = 0
            if (r13 == 0) goto Lcd
            boolean r0 = r13.b()
            if (r0 == 0) goto Lc2
            goto Lc3
        Lc2:
            r13 = r14
        Lc3:
            if (r13 == 0) goto Lcd
            U0.d r13 = p311p0.Y.b(r13)
            long r10 = com.apple.android.music.library3.N0.e(r10, r13)
        Lcd:
            m1.A r13 = r12.e()
            if (r13 == 0) goto Lfe
            boolean r0 = r13.b()
            if (r0 == 0) goto Lda
            goto Ldb
        Lda:
            r13 = r14
        Ldb:
            if (r13 == 0) goto Lfe
            z0.C0 r12 = r12.f63319d
            java.lang.Object r12 = r12.getValue()
            m1.A r12 = (p252m1.A) r12
            if (r12 == 0) goto Lfa
            boolean r0 = r12.b()
            if (r0 == 0) goto Lee
            goto Lef
        Lee:
            r12 = r14
        Lef:
            if (r12 == 0) goto Lfa
            long r12 = r12.q(r13, r10)
            U0.c r14 = new U0.c
            r14.<init>(r12)
        Lfa:
            if (r14 == 0) goto Lfe
            long r10 = r14.f21743a
        Lfe:
            return r10
        Lff:
            return r4
    }
}
