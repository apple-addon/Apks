package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {
    public static final void a(V0.C2545k r1, V0.U r2) {
            boolean r0 = r2 instanceof V0.U.b
            if (r0 == 0) goto Lc
            V0.U$b r2 = (V0.U.b) r2
            U0.d r2 = r2.f23206a
            V0.X.H(r1, r2)
            return
        Lc:
            boolean r0 = r2 instanceof V0.U.c
            if (r0 == 0) goto L18
            V0.U$c r2 = (V0.U.c) r2
            U0.e r2 = r2.f23207a
            V0.X.F(r1, r2)
            return
        L18:
            boolean r0 = r2 instanceof V0.U.a
            if (r0 == 0) goto L24
            V0.U$a r2 = (V0.U.a) r2
            V0.k r2 = r2.f23205a
            V0.X.B(r1, r2)
            return
        L24:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    public static void b(X0.e r11, V0.U r12, long r13) {
            X0.i r5 = X0.i.f25382a
            boolean r0 = r12 instanceof V0.U.b
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r8 = 32
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L33
            V0.U$b r12 = (V0.U.b) r12
            U0.d r12 = r12.f23206a
            float r0 = r12.f21745a
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            float r2 = r12.f21746b
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r2 = (long) r2
            long r0 = r0 << r8
            long r2 = r2 & r6
            long r0 = r0 | r2
            long r2 = c(r12)
            r9 = 3
            r7 = r4
            r8 = r5
            r5 = r2
            r3 = r0
            r0 = r11
            r1 = r13
            r0.i0(r1, r3, r5, r7, r8, r9)
            return
        L33:
            r0 = r11
            r1 = r13
            boolean r11 = r12 instanceof V0.U.c
            if (r11 == 0) goto L8b
            V0.U$c r12 = (V0.U.c) r12
            r2 = r1
            V0.k r1 = r12.f23208b
            if (r1 == 0) goto L44
            r0.R(r1, r2, r4, r5)
            return
        L44:
            r1 = r2
            U0.e r11 = r12.f23207a
            long r12 = r11.f21756h
            long r12 = r12 >> r8
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            float r13 = r11.f21749a
            int r13 = java.lang.Float.floatToRawIntBits(r13)
            long r13 = (long) r13
            float r3 = r11.f21750b
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r3 = (long) r3
            long r13 = r13 << r8
            long r3 = r3 & r6
            long r3 = r3 | r13
            float r13 = r11.b()
            float r11 = r11.a()
            int r13 = java.lang.Float.floatToRawIntBits(r13)
            long r13 = (long) r13
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            long r9 = (long) r11
            long r13 = r13 << r8
            long r9 = r9 & r6
            long r13 = r13 | r9
            int r11 = java.lang.Float.floatToRawIntBits(r12)
            long r9 = (long) r11
            int r11 = java.lang.Float.floatToRawIntBits(r12)
            long r11 = (long) r11
            long r8 = r9 << r8
            long r11 = r11 & r6
            long r7 = r8 | r11
            r10 = 0
            r9 = r5
            r5 = r13
            r0.a0(r1, r3, r5, r7, r9, r10)
            return
        L8b:
            boolean r11 = r12 instanceof V0.U.a
            if (r11 == 0) goto L99
            V0.U$a r12 = (V0.U.a) r12
            V0.k r11 = r12.f23205a
            r2 = r1
            r1 = r11
            r0.R(r1, r2, r4, r5)
            return
        L99:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
    }

    public static final long c(U0.d r6) {
            float r0 = r6.f21747c
            float r1 = r6.f21745a
            float r0 = r0 - r1
            float r1 = r6.f21748d
            float r6 = r6.f21746b
            float r1 = r1 - r6
            int r6 = java.lang.Float.floatToRawIntBits(r0)
            long r2 = (long) r6
            int r6 = java.lang.Float.floatToRawIntBits(r1)
            long r0 = (long) r6
            r6 = 32
            long r2 = r2 << r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            return r0
    }
}
