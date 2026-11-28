package p251m0;

/* JADX INFO: renamed from: m0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C5422b {

    /* JADX INFO: renamed from: m0.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64678a = null;

        static {
                l0.p1[] r0 = p233l0.p1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                l0.p1 r1 = p233l0.p1.Start     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                l0.p1 r1 = p233l0.p1.End     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                p251m0.C5422b.a.f64678a = r0
                return
        }
    }

    public static final p233l0.p1 a(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            if (r2 >= 0) goto Lb
            r2 = 0
            return r2
        Lb:
            if (r2 != 0) goto L10
            l0.p1 r2 = p233l0.p1.Start
            return r2
        L10:
            l0.p1 r2 = p233l0.p1.End
            return r2
    }

    public static long b(int r4, p233l0.p1 r5) {
            r0 = -1
            if (r5 != 0) goto L5
            r5 = r0
            goto Ld
        L5:
            int[] r1 = p251m0.C5422b.a.f64678a
            int r5 = r5.ordinal()
            r5 = r1[r5]
        Ld:
            if (r5 == r0) goto L1d
            r0 = 1
            if (r5 == r0) goto L1c
            r1 = 2
            if (r5 != r1) goto L16
            goto L1d
        L16:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L1c:
            r0 = 0
        L1d:
            long r4 = (long) r4
            r1 = 32
            long r4 = r4 << r1
            long r0 = (long) r0
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r4 = r4 | r0
            return r4
    }
}
