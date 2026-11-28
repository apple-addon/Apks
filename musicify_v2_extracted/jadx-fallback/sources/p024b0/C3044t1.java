package p024b0;

/* JADX INFO: renamed from: b0.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3044t1 {
    public static void a(E1.L r5, p024b0.C3018k1 r6, p507z1.Q r7, p252m1.A r8, E1.X r9, boolean r10, E1.B r11) {
            if (r10 != 0) goto L4
            goto La4
        L4:
            long r0 = r5.f3072b
            int r5 = p507z1.W.f(r0)
            int r5 = r11.b(r5)
            java.lang.String r10 = p024b0.C3047u1.f34695a
            z1.P r10 = r7.f86313a
            z1.c r10 = r10.f86303a
            java.lang.String r10 = r10.f86347b
            int r10 = r10.length()
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r5 >= r10) goto L26
            U0.d r5 = r7.b(r5)
            goto L45
        L26:
            if (r5 == 0) goto L2f
            int r5 = r5 + (-1)
            U0.d r5 = r7.b(r5)
            goto L45
        L2f:
            O1.c r5 = r6.f34572g
            D1.f$a r7 = r6.f34573h
            z1.X r6 = r6.f34567b
            long r5 = p024b0.C3047u1.b(r6, r5, r7)
            U0.d r7 = new U0.d
            long r5 = r5 & r0
            int r5 = (int) r5
            float r5 = (float) r5
            r6 = 0
            r10 = 1065353216(0x3f800000, float:1.0)
            r7.<init>(r6, r6, r10, r5)
            r5 = r7
        L45:
            float r6 = r5.f21745a
            int r7 = java.lang.Float.floatToRawIntBits(r6)
            long r10 = (long) r7
            float r7 = r5.f21746b
            int r2 = java.lang.Float.floatToRawIntBits(r7)
            long r2 = (long) r2
            r4 = 32
            long r10 = r10 << r4
            long r2 = r2 & r0
            long r10 = r10 | r2
            long r10 = r8.I(r10)
            long r2 = r10 >> r4
            int r8 = (int) r2
            float r8 = java.lang.Float.intBitsToFloat(r8)
            long r10 = r10 & r0
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            int r8 = java.lang.Float.floatToRawIntBits(r8)
            long r2 = (long) r8
            int r8 = java.lang.Float.floatToRawIntBits(r10)
            long r10 = (long) r8
            long r2 = r2 << r4
            long r10 = r10 & r0
            long r10 = r10 | r2
            float r8 = r5.f21747c
            float r8 = r8 - r6
            float r5 = r5.f21748d
            float r5 = r5 - r7
            int r6 = java.lang.Float.floatToRawIntBits(r8)
            long r6 = (long) r6
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r2 = (long) r5
            long r5 = r6 << r4
            long r7 = r2 & r0
            long r5 = r5 | r7
            U0.d r5 = L0.a.e(r10, r5)
            E1.N r6 = r9.f3102a
            java.util.concurrent.atomic.AtomicReference<E1.X> r6 = r6.f3076b
            java.lang.Object r6 = r6.get()
            E1.X r6 = (E1.X) r6
            boolean r6 = kotlin.jvm.internal.l.c(r6, r9)
            if (r6 == 0) goto La4
            E1.E r6 = r9.f3103b
            r6.h(r5)
        La4:
            return
    }
}
