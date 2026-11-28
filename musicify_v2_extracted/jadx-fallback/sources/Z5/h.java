package Z5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28169a = null;

        static {
                j6.f[] r0 = p198j6.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                j6.f r1 = p198j6.f.FILL     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                j6.f r1 = p198j6.f.FIT     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Z5.h.a.f28169a = r0
                return
        }
    }

    public static final double a(int r4, int r5, int r6, int r7, p198j6.f r8) {
            double r0 = (double) r6
            double r2 = (double) r4
            double r0 = r0 / r2
            double r6 = (double) r7
            double r4 = (double) r5
            double r6 = r6 / r4
            int[] r4 = Z5.h.a.f28169a
            int r5 = r8.ordinal()
            r4 = r4[r5]
            r5 = 1
            if (r4 == r5) goto L1f
            r5 = 2
            if (r4 != r5) goto L19
            double r4 = java.lang.Math.min(r0, r6)
            return r4
        L19:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L1f:
            double r4 = java.lang.Math.max(r0, r6)
            return r4
    }
}
