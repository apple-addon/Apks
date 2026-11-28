package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class L implements Re.Q {
    public static final X2.s b(X2.s r1, Y2.a r2) {
            Y2.b r0 = new Y2.b
            r0.<init>(r2)
            X2.s r1 = r1.d(r0)
            return r1
    }

    public static final p506z0.InterfaceC7000t0 c(Q.k r4, p506z0.InterfaceC6988n r5, int r6) {
            java.lang.Object r0 = r5.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L11
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r5.t(r0)
        L11:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r2 = r6 & 14
            r2 = r2 ^ 6
            r3 = 4
            if (r2 <= r3) goto L20
            boolean r2 = r5.O(r4)
            if (r2 != 0) goto L24
        L20:
            r6 = r6 & 6
            if (r6 != r3) goto L26
        L24:
            r6 = 1
            goto L27
        L26:
            r6 = 0
        L27:
            java.lang.Object r2 = r5.A()
            if (r6 != 0) goto L2f
            if (r2 != r1) goto L38
        L2f:
            Q.f r2 = new Q.f
            r6 = 0
            r2.<init>(r4, r0, r6)
            r5.t(r2)
        L38:
            oi.p r2 = (p308oi.p) r2
            p506z0.V.g(r4, r2, r5)
            return r0
    }

    public static final boolean d(java.lang.String r1) {
            java.lang.String r0 = "method"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "GET"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L17
            java.lang.String r0 = "HEAD"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L17
            r1 = 1
            return r1
        L17:
            r1 = 0
            return r1
    }

    public static long e(C3.K r7, int r8, int r9) {
            r7.N(r8)
            int r8 = r7.a()
            r0 = 5
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r8 >= r0) goto L10
            return r1
        L10:
            int r8 = r7.m()
            r0 = 8388608(0x800000, float:1.1754944E-38)
            r0 = r0 & r8
            if (r0 == 0) goto L1a
            return r1
        L1a:
            r0 = 2096896(0x1fff00, float:2.938377E-39)
            r0 = r0 & r8
            int r0 = r0 >> 8
            if (r0 == r9) goto L23
            return r1
        L23:
            r8 = r8 & 32
            if (r8 == 0) goto L70
            int r8 = r7.A()
            r9 = 7
            if (r8 < r9) goto L70
            int r8 = r7.a()
            if (r8 < r9) goto L70
            int r8 = r7.A()
            r0 = 16
            r8 = r8 & r0
            if (r8 != r0) goto L70
            r8 = 6
            byte[] r0 = new byte[r8]
            r1 = 0
            r7.k(r0, r1, r8)
            r7 = r0[r1]
            long r7 = (long) r7
            r1 = 255(0xff, double:1.26E-321)
            long r7 = r7 & r1
            r3 = 25
            long r7 = r7 << r3
            r3 = 1
            r4 = r0[r3]
            long r4 = (long) r4
            long r4 = r4 & r1
            r6 = 17
            long r4 = r4 << r6
            long r7 = r7 | r4
            r4 = 2
            r4 = r0[r4]
            long r4 = (long) r4
            long r4 = r4 & r1
            r6 = 9
            long r4 = r4 << r6
            long r7 = r7 | r4
            r4 = 3
            r4 = r0[r4]
            long r4 = (long) r4
            long r4 = r4 & r1
            long r3 = r4 << r3
            long r7 = r7 | r3
            r3 = 4
            r0 = r0[r3]
            long r3 = (long) r0
            long r0 = r3 & r1
            long r0 = r0 >> r9
            long r7 = r7 | r0
            return r7
        L70:
            return r1
    }

    public static final java.lang.String f(float r5) {
            boolean r0 = java.lang.Float.isNaN(r5)
            if (r0 == 0) goto L9
            java.lang.String r5 = "NaN"
            return r5
        L9:
            boolean r0 = java.lang.Float.isInfinite(r5)
            if (r0 == 0) goto L1a
            r0 = 0
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 >= 0) goto L17
            java.lang.String r5 = "-Infinity"
            return r5
        L17:
            java.lang.String r5 = "Infinity"
            return r5
        L1a:
            r0 = 0
            r1 = 1
            int r0 = java.lang.Math.max(r1, r0)
            r1 = 1092616192(0x41200000, float:10.0)
            double r1 = (double) r1
            double r3 = (double) r0
            double r1 = java.lang.Math.pow(r1, r3)
            float r1 = (float) r1
            float r5 = r5 * r1
            int r2 = (int) r5
            float r3 = (float) r2
            float r5 = r5 - r3
            r3 = 1056964608(0x3f000000, float:0.5)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L35
            int r2 = r2 + 1
        L35:
            float r5 = (float) r2
            float r5 = r5 / r1
            if (r0 <= 0) goto L3e
            java.lang.String r5 = java.lang.String.valueOf(r5)
            return r5
        L3e:
            int r5 = (int) r5
            java.lang.String r5 = java.lang.String.valueOf(r5)
            return r5
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.o0()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }
}
