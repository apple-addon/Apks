package P5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.ComponentName f15301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4.f f15302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15303c;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15304a = null;

        static {
                M5.s[] r0 = M5.s.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                P5.b.a.f15304a = r0
                M5.s r1 = M5.s.NOT_REQUIRED     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = P5.b.a.f15304a     // Catch: java.lang.NoSuchFieldError -> L1d
                M5.s r1 = M5.s.CONNECTED     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = P5.b.a.f15304a     // Catch: java.lang.NoSuchFieldError -> L28
                M5.s r1 = M5.s.UNMETERED     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = P5.b.a.f15304a     // Catch: java.lang.NoSuchFieldError -> L33
                M5.s r1 = M5.s.NOT_ROAMING     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = P5.b.a.f15304a     // Catch: java.lang.NoSuchFieldError -> L3e
                M5.s r1 = M5.s.METERED     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                return
        }
    }

    static {
            java.lang.String r0 = "SystemJobInfoConverter"
            M5.r.b(r0)
            return
    }

    public b(android.content.Context r2, C4.f r3, boolean r4) {
            r1 = this;
            r1.<init>()
            r1.f15302b = r3
            android.content.Context r2 = r2.getApplicationContext()
            android.content.ComponentName r3 = new android.content.ComponentName
            java.lang.Class<androidx.work.impl.background.systemjob.SystemJobService> r0 = androidx.work.impl.background.systemjob.SystemJobService.class
            r3.<init>(r2, r0)
            r1.f15301a = r3
            r1.f15303c = r4
            return
    }
}
