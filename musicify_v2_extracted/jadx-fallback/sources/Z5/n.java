package Z5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.Set<java.lang.String> f28176a = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28177a = null;

        static {
                Z5.l[] r0 = Z5.l.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Z5.l r1 = Z5.l.RESPECT_PERFORMANCE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Z5.l r1 = Z5.l.IGNORE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Z5.l r1 = Z5.l.RESPECT_ALL     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Z5.n.a.f28177a = r0
                return
        }
    }

    static {
            java.lang.String r0 = "image/heic"
            java.lang.String r1 = "image/heif"
            java.lang.String r2 = "image/jpeg"
            java.lang.String r3 = "image/webp"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0, r1}
            java.util.Set r0 = p042bi.n.q0(r0)
            Z5.n.f28176a = r0
            return
    }
}
