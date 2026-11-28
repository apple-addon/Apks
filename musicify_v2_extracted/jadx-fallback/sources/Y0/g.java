package Y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final void a(X0.e r1, Y0.e r2) {
            X0.a$b r0 = r1.E1()
            V0.x r0 = r0.a()
            X0.a$b r1 = r1.E1()
            Y0.e r1 = r1.f25375b
            r2.c(r0, r1)
            return
    }

    public static final void b(Y0.e r16, V0.U r17) {
            r0 = r17
            boolean r1 = r0 instanceof V0.U.b
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r4 = 32
            if (r1 == 0) goto L44
            V0.U$b r0 = (V0.U.b) r0
            U0.d r1 = r0.f23206a
            float r5 = r1.f21745a
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r5 = (long) r5
            float r1 = r1.f21746b
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r7 = (long) r1
            long r5 = r5 << r4
            long r7 = r7 & r2
            long r5 = r5 | r7
            U0.d r0 = r0.f23206a
            float r1 = r0.f21747c
            float r7 = r0.f21745a
            float r1 = r1 - r7
            float r7 = r0.f21746b
            float r0 = r0.f21748d
            float r0 = r0 - r7
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r7 = (long) r1
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            long r7 = r7 << r4
            long r0 = r0 & r2
            long r3 = r7 | r0
            r1 = r5
            r5 = 0
            r0 = r16
            r0.k(r1, r3, r5)
            return
        L44:
            r1 = r16
            boolean r5 = r0 instanceof V0.U.a
            r6 = 0
            r7 = 1
            r8 = 0
            r9 = 0
            r11 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r13 = 0
            if (r5 == 0) goto L6b
            V0.U$a r0 = (V0.U.a) r0
            V0.k r0 = r0.f23205a
            r1.f26552k = r13
            r1.f26550i = r11
            r1.f26549h = r9
            r1.f26551j = r8
            r1.f26548g = r7
            r1.f26554n = r6
            r1.l = r0
            r1.a()
            return
        L6b:
            boolean r5 = r0 instanceof V0.U.c
            if (r5 == 0) goto Lc0
            V0.U$c r0 = (V0.U.c) r0
            V0.k r5 = r0.f23208b
            if (r5 == 0) goto L87
            r1.f26552k = r13
            r1.f26550i = r11
            r1.f26549h = r9
            r1.f26551j = r8
            r1.f26548g = r7
            r1.f26554n = r6
            r1.l = r5
            r1.a()
            return
        L87:
            U0.e r0 = r0.f23207a
            float r5 = r0.f21749a
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r5 = (long) r5
            float r7 = r0.f21750b
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r7 = (long) r7
            long r5 = r5 << r4
            long r7 = r7 & r2
            long r5 = r5 | r7
            float r7 = r0.b()
            float r8 = r0.a()
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r9 = (long) r7
            int r7 = java.lang.Float.floatToRawIntBits(r8)
            long r7 = (long) r7
            long r9 = r9 << r4
            long r2 = r2 & r7
            long r2 = r2 | r9
            long r7 = r0.f21756h
            long r7 = r7 >> r4
            int r0 = (int) r7
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r3 = r2
            r14 = r5
            r5 = r0
            r0 = r1
            r1 = r14
            r0.k(r1, r3, r5)
            return
        Lc0:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }
}
