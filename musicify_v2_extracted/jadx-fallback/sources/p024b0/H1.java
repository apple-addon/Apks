package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34252a = null;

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
                b0.H1.a.f34252a = r0
                return
        }
    }

    public static final U0.d a(m1.y0.a r1, int r2, E1.Y r3, p507z1.Q r4, boolean r5, int r6) {
            if (r4 == 0) goto Ld
            E1.B r3 = r3.f3105b
            int r2 = r3.b(r2)
            U0.d r2 = r4.c(r2)
            goto Lf
        Ld:
            U0.d r2 = U0.d.f21744e
        Lf:
            float r3 = p024b0.C3036q1.f34639a
            int r1 = r1.x0(r3)
            float r3 = r2.f21745a
            if (r5 == 0) goto L1e
            float r4 = (float) r6
            float r4 = r4 - r3
            float r0 = (float) r1
            float r4 = r4 - r0
            goto L1f
        L1e:
            r4 = r3
        L1f:
            if (r5 == 0) goto L24
            float r1 = (float) r6
            float r1 = r1 - r3
            goto L26
        L24:
            float r1 = (float) r1
            float r1 = r1 + r3
        L26:
            r3 = 10
            U0.d r1 = U0.d.b(r2, r4, r1, r3)
            return r1
    }
}
