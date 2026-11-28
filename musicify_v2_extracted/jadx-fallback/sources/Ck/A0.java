package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2199a = null;

        static {
                O.D0[] r0 = O.D0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                O.D0 r1 = O.D0.Vertical     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                O.D0 r1 = O.D0.Horizontal     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Ck.A0.a.f2199a = r0
                return
        }
    }

    public static final long a(O.D0 r6, int r7) {
            java.lang.String r0 = "orientation"
            kotlin.jvm.internal.l.g(r6, r0)
            int[] r0 = Ck.A0.a.f2199a
            int r6 = r6.ordinal()
            r6 = r0[r6]
            r0 = 1
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r3 = 32
            r4 = 0
            if (r6 == r0) goto L28
            r0 = 2
            if (r6 != r0) goto L22
            long r6 = (long) r7
            long r6 = r6 << r3
            long r3 = (long) r4
            long r0 = r3 & r1
            long r6 = r6 | r0
            return r6
        L22:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L28:
            long r4 = (long) r4
            long r3 = r4 << r3
            long r6 = (long) r7
            long r6 = r6 & r1
            long r6 = r6 | r3
            return r6
    }

    public static final float b(long r2, O.D0 r4) {
            java.lang.String r0 = "orientation"
            kotlin.jvm.internal.l.g(r4, r0)
            int[] r0 = Ck.A0.a.f2199a
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 1
            if (r4 == r0) goto L22
            r0 = 2
            if (r4 != r0) goto L1c
            r4 = 32
            long r2 = r2 >> r4
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
        L1c:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L22:
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    public static final long c(long r5, long r7) {
            r0 = 32
            long r1 = r5 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r2 = r7 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r2 = r2 + r1
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r3
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            long r6 = r7 & r3
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r6 = r6 + r5
            int r5 = java.lang.Float.floatToRawIntBits(r2)
            long r7 = (long) r5
            int r5 = java.lang.Float.floatToRawIntBits(r6)
            long r5 = (long) r5
            long r7 = r7 << r0
            long r5 = r5 & r3
            long r5 = r5 | r7
            return r5
    }

    public static final long d(long r6, O.D0 r8) {
            java.lang.String r0 = "orientation"
            kotlin.jvm.internal.l.g(r8, r0)
            int[] r0 = Ck.A0.a.f2199a
            int r8 = r8.ordinal()
            r8 = r0[r8]
            r0 = 1
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r3 = 32
            if (r8 == r0) goto L3e
            r0 = 2
            if (r8 != r0) goto L38
            long r4 = r6 >> r3
            int r8 = (int) r4
            float r8 = java.lang.Float.intBitsToFloat(r8)
            float r8 = -r8
            long r6 = r6 & r1
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            int r7 = java.lang.Float.floatToRawIntBits(r8)
            long r7 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
        L31:
            long r4 = (long) r6
            long r6 = r7 << r3
            long r0 = r4 & r1
            long r6 = r6 | r0
            return r6
        L38:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L3e:
            long r4 = r6 >> r3
            int r8 = (int) r4
            float r8 = java.lang.Float.intBitsToFloat(r8)
            long r6 = r6 & r1
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r6 = -r6
            int r7 = java.lang.Float.floatToRawIntBits(r8)
            long r7 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            goto L31
    }
}
