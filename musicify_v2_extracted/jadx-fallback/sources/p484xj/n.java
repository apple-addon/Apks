package p484xj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f84138a = null;

        static {
                uj.p0[] r0 = p426uj.p0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                uj.p0 r1 = p426uj.p0.INVARIANT     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                uj.p0 r1 = p426uj.p0.IN_VARIANCE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                uj.p0 r1 = p426uj.p0.OUT_VARIANCE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                xj.n.a.f84138a = r0
                return
        }
    }

    public static final p484xj.q a(p426uj.p0 r1) {
            int[] r0 = xj.n.a.f84138a
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L1d
            r0 = 2
            if (r1 == r0) goto L1a
            r0 = 3
            if (r1 != r0) goto L14
            xj.q r1 = p484xj.q.OUT
            return r1
        L14:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L1a:
            xj.q r1 = p484xj.q.IN
            return r1
        L1d:
            xj.q r1 = p484xj.q.INV
            return r1
    }
}
