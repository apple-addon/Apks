package C8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.HashMap<p398t8.b, C8.d.b> f1926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.HashMap<p398t8.b, java.lang.Long> f1927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1928c;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<C8.d.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ C8.d.a[] $VALUES = null;
        public static final C8.d.a CATALOG = null;
        public static final C8.d.a PURCHASED = null;
        public static final C8.d.a UPLOADED = null;

        static {
                C8.d$a r0 = new C8.d$a
                java.lang.String r1 = "PURCHASED"
                r2 = 0
                r0.<init>(r1, r2)
                C8.d.a.PURCHASED = r0
                C8.d$a r1 = new C8.d$a
                java.lang.String r2 = "UPLOADED"
                r3 = 1
                r1.<init>(r2, r3)
                C8.d.a.UPLOADED = r1
                C8.d$a r2 = new C8.d$a
                java.lang.String r3 = "CATALOG"
                r4 = 2
                r2.<init>(r3, r4)
                C8.d.a.CATALOG = r2
                C8.d$a[] r0 = new C8.d.a[]{r0, r1, r2}
                C8.d.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                C8.d.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static C8.d.a valueOf(java.lang.String r1) {
                java.lang.Class<C8.d$a> r0 = C8.d.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                C8.d$a r1 = (C8.d.a) r1
                return r1
        }

        public static C8.d.a[] values() {
                C8.d$a[] r0 = C8.d.a.$VALUES
                java.lang.Object r0 = r0.clone()
                C8.d$a[] r0 = (C8.d.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C8.d.c f1929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C8.d.a f1930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f1931c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.String f1932d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1933e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f1934f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f1935g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f1936h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f1937i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f1938j;

        public b() {
                r2 = this;
                r2.<init>()
                r0 = -1
                r2.f1931c = r0
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r2.f1933e = r0
                r2.f1934f = r0
                r2.f1935g = r0
                r2.f1936h = r0
                r2.f1937i = r0
                r2.f1938j = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<C8.d.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ C8.d.c[] $VALUES = null;
        public static final C8.d.c AUTOMATIC = null;
        public static final C8.d.c SMART = null;
        public static final C8.d.c USER_INITIATED = null;

        static {
                C8.d$c r0 = new C8.d$c
                java.lang.String r1 = "USER_INITIATED"
                r2 = 0
                r0.<init>(r1, r2)
                C8.d.c.USER_INITIATED = r0
                C8.d$c r1 = new C8.d$c
                java.lang.String r2 = "AUTOMATIC"
                r3 = 1
                r1.<init>(r2, r3)
                C8.d.c.AUTOMATIC = r1
                C8.d$c r2 = new C8.d$c
                java.lang.String r3 = "SMART"
                r4 = 2
                r2.<init>(r3, r4)
                C8.d.c.SMART = r2
                C8.d$c[] r0 = new C8.d.c[]{r0, r1, r2}
                C8.d.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                C8.d.c.$ENTRIES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static C8.d.c valueOf(java.lang.String r1) {
                java.lang.Class<C8.d$c> r0 = C8.d.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                C8.d$c r1 = (C8.d.c) r1
                return r1
        }

        public static C8.d.c[] values() {
                C8.d$c[] r0 = C8.d.c.$VALUES
                java.lang.Object r0 = r0.clone()
                C8.d$c[] r0 = (C8.d.c[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: C8.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0019d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1939a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f1940b = null;

        static {
                C8.d$c[] r0 = C8.d.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                C8.d$c r2 = C8.d.c.USER_INITIATED     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                C8.d$c r3 = C8.d.c.AUTOMATIC     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                C8.d$c r4 = C8.d.c.SMART     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                C8.d.C0019d.f1939a = r0
                C8.d$a[] r0 = C8.d.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                C8.d$a r4 = C8.d.a.PURCHASED     // Catch: java.lang.NoSuchFieldError -> L33
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r0[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                C8.d$a r1 = C8.d.a.UPLOADED     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                C8.d$a r1 = C8.d.a.CATALOG     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                C8.d.C0019d.f1940b = r0
                return
        }
    }

    public static void b(C8.d.b r2, java.util.HashMap r3) {
            C8.d$a r2 = r2.f1930b
            if (r2 != 0) goto L6
            r2 = -1
            goto Le
        L6:
            int[] r0 = C8.d.C0019d.f1940b
            int r2 = r2.ordinal()
            r2 = r0[r2]
        Le:
            r0 = 1
            java.lang.String r1 = "asset-type"
            if (r2 == r0) goto L26
            r0 = 2
            if (r2 == r0) goto L20
            r0 = 3
            if (r2 == r0) goto L1a
            return
        L1a:
            java.lang.String r2 = "catalog"
            r3.put(r1, r2)
            return
        L20:
            java.lang.String r2 = "uploaded"
            r3.put(r1, r2)
            return
        L26:
            java.lang.String r2 = "purchased"
            r3.put(r1, r2)
            return
    }

    public static void c(C8.d.b r3, java.util.HashMap r4) {
            C8.d$c r3 = r3.f1929a
            if (r3 != 0) goto L6
            r3 = -1
            goto Le
        L6:
            int[] r0 = C8.d.C0019d.f1939a
            int r3 = r3.ordinal()
            r3 = r0[r3]
        Le:
            r0 = 1
            java.lang.String r1 = "user-initiated"
            java.lang.String r2 = "download-trigger"
            if (r3 == r0) goto L2b
            r0 = 2
            if (r3 == r0) goto L25
            r0 = 3
            if (r3 == r0) goto L1f
            r4.put(r2, r1)
            return
        L1f:
            java.lang.String r3 = "smart"
            r4.put(r2, r3)
            return
        L25:
            java.lang.String r3 = "automatic"
            r4.put(r2, r3)
            return
        L2b:
            r4.put(r2, r1)
            return
    }

    public final void a(p398t8.b r4) {
            r3 = this;
            long r0 = android.os.SystemClock.elapsedRealtime()
            monitor-enter(r3)
            java.util.HashMap<t8.b, C8.d$b> r2 = r3.f1926a     // Catch: java.lang.Throwable -> L15
            java.lang.Object r4 = r2.get(r4)     // Catch: java.lang.Throwable -> L15
            C8.d$b r4 = (C8.d.b) r4     // Catch: java.lang.Throwable -> L15
            if (r4 == 0) goto L11
            r4.f1937i = r0     // Catch: java.lang.Throwable -> L15
        L11:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L15
            monitor-exit(r3)
            return
        L15:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
    }
}
