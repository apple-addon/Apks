package p251m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64674a = null;

        static {
                l0.s0[] r0 = p233l0.EnumC5304s0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                l0.s0 r1 = p233l0.EnumC5304s0.Untransformed     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                l0.s0 r1 = p233l0.EnumC5304s0.Deletion     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                l0.s0 r1 = p233l0.EnumC5304s0.Replacement     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                l0.s0 r1 = p233l0.EnumC5304s0.Insertion     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                m0.K.a.f64674a = r0
                return
        }
    }

    public static final long a(int r10, int r11, p233l0.m1 r12) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r2 = 32
            r3 = -1
            if (r10 != r3) goto L10
            long r10 = (long) r11
            long r10 = r10 << r2
            long r2 = (long) r3
            long r0 = r0 & r2
            long r10 = r10 | r0
            return r10
        L10:
            r4 = 0
            r5 = 1
            if (r10 <= r11) goto L16
            r11 = r5
            goto L17
        L16:
            r11 = r4
        L17:
            z0.M r6 = r12.f63328d
            if (r6 == 0) goto L26
            java.lang.Object r6 = r6.getValue()
            l0.m1$b r6 = (l0.m1.b) r6
            if (r6 == 0) goto L26
            l0.D0 r6 = r6.f63332b
            goto L27
        L26:
            r6 = 0
        L27:
            if (r6 == 0) goto L2e
            long r6 = r6.a(r10, r4)
            goto L32
        L2e:
            long r6 = Nj.C1727u0.d(r10, r10)
        L32:
            long r8 = r12.f(r6)
            boolean r12 = p507z1.W.d(r6)
            if (r12 == 0) goto L45
            boolean r12 = p507z1.W.d(r8)
            if (r12 == 0) goto L45
            l0.s0 r12 = p233l0.EnumC5304s0.Untransformed
            goto L65
        L45:
            boolean r12 = p507z1.W.d(r6)
            if (r12 != 0) goto L54
            boolean r12 = p507z1.W.d(r8)
            if (r12 != 0) goto L54
            l0.s0 r12 = p233l0.EnumC5304s0.Replacement
            goto L65
        L54:
            boolean r12 = p507z1.W.d(r6)
            if (r12 == 0) goto L63
            boolean r12 = p507z1.W.d(r8)
            if (r12 != 0) goto L63
            l0.s0 r12 = p233l0.EnumC5304s0.Insertion
            goto L65
        L63:
            l0.s0 r12 = p233l0.EnumC5304s0.Deletion
        L65:
            int[] r4 = m0.K.a.f64674a
            int r12 = r12.ordinal()
            r12 = r4[r12]
            if (r12 == r5) goto Lc8
            r4 = 2
            if (r12 == r4) goto Lc2
            r3 = 3
            if (r12 == r3) goto Lac
            r3 = 4
            if (r12 != r3) goto La6
            if (r11 == 0) goto L90
            long r11 = r8 >> r2
            int r11 = (int) r11
            if (r10 != r11) goto L86
            l0.p1 r11 = p233l0.p1.Start
            long r10 = p251m0.C5422b.b(r10, r11)
            return r10
        L86:
            long r10 = r8 & r0
            int r10 = (int) r10
            l0.p1 r11 = p233l0.p1.End
            long r10 = p251m0.C5422b.b(r10, r11)
            return r10
        L90:
            long r11 = r8 & r0
            int r11 = (int) r11
            if (r10 != r11) goto L9c
            l0.p1 r11 = p233l0.p1.End
            long r10 = p251m0.C5422b.b(r10, r11)
            return r10
        L9c:
            long r10 = r8 >> r2
            int r10 = (int) r10
            l0.p1 r11 = p233l0.p1.Start
            long r10 = p251m0.C5422b.b(r10, r11)
            return r10
        La6:
            ai.n r10 = new ai.n
            r10.<init>()
            throw r10
        Lac:
            if (r11 == 0) goto Lb8
            long r10 = r8 & r0
            int r10 = (int) r10
            l0.p1 r11 = p233l0.p1.Start
            long r10 = p251m0.C5422b.b(r10, r11)
            return r10
        Lb8:
            long r10 = r8 >> r2
            int r10 = (int) r10
            l0.p1 r11 = p233l0.p1.End
            long r10 = p251m0.C5422b.b(r10, r11)
            return r10
        Lc2:
            long r10 = (long) r10
            long r10 = r10 << r2
            long r2 = (long) r3
            long r0 = r0 & r2
            long r10 = r10 | r0
            return r10
        Lc8:
            if (r11 == 0) goto Lcd
            l0.p1 r11 = p233l0.p1.Start
            goto Lcf
        Lcd:
            l0.p1 r11 = p233l0.p1.End
        Lcf:
            long r10 = p251m0.C5422b.b(r10, r11)
            return r10
    }
}
