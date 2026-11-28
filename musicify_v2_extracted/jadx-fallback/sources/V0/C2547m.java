package V0;

/* JADX INFO: renamed from: V0.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2547m {

    /* JADX INFO: renamed from: V0.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23291a = null;

        static {
                V0.X$a[] r0 = V0.X.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                V0.X$a r1 = V0.X.a.CounterClockwise     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                V0.X$a r1 = V0.X.a.Clockwise     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                V0.C2547m.a.f23291a = r0
                return
        }
    }

    public static final V0.C2545k a() {
            V0.k r0 = new V0.k
            r1 = 0
            r0.<init>(r1)
            return r0
    }

    public static final android.graphics.Path.Direction b(V0.X.a r1) {
            int[] r0 = V0.C2547m.a.f23291a
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L17
            r0 = 2
            if (r1 != r0) goto L11
            android.graphics.Path$Direction r1 = android.graphics.Path.Direction.CW
            return r1
        L11:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L17:
            android.graphics.Path$Direction r1 = android.graphics.Path.Direction.CCW
            return r1
    }

    public static final void c(java.lang.String r1) {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
    }
}
