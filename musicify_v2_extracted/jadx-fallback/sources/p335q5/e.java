package p335q5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements p316p5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f69376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f69377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p5.c.a f69378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f69379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f69380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p020ai.t f69381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f69382g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p335q5.d f69383a;

        public a() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f69383a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends android.database.sqlite.SQLiteOpenHelper {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ int f69384h = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f69385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q5.e.a f69386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p5.c.a f69387c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f69388d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f69389e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final p355r5.a f69390f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f69391g;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends java.lang.RuntimeException {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final q5.e.b.EnumC0813b f69392a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.lang.Throwable f69393b;

            public a(q5.e.b.EnumC0813b r2, java.lang.Throwable r3) {
                    r1 = this;
                    java.lang.String r0 = "callbackName"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r1.<init>(r3)
                    r1.f69392a = r2
                    r1.f69393b = r3
                    return
            }

            @Override // java.lang.Throwable
            public final java.lang.Throwable getCause() {
                    r0 = this;
                    java.lang.Throwable r0 = r0.f69393b
                    return r0
            }
        }

        /* JADX INFO: renamed from: q5.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final enum EnumC0813b extends java.lang.Enum<q5.e.b.EnumC0813b> {
            private static final /* synthetic */ p169hi.a $ENTRIES = null;
            private static final /* synthetic */ q5.e.b.EnumC0813b[] $VALUES = null;
            public static final q5.e.b.EnumC0813b ON_CONFIGURE = null;
            public static final q5.e.b.EnumC0813b ON_CREATE = null;
            public static final q5.e.b.EnumC0813b ON_DOWNGRADE = null;
            public static final q5.e.b.EnumC0813b ON_OPEN = null;
            public static final q5.e.b.EnumC0813b ON_UPGRADE = null;

            static {
                    q5.e$b$b r0 = new q5.e$b$b
                    java.lang.String r1 = "ON_CONFIGURE"
                    r2 = 0
                    r0.<init>(r1, r2)
                    q5.e.b.EnumC0813b.ON_CONFIGURE = r0
                    q5.e$b$b r1 = new q5.e$b$b
                    java.lang.String r2 = "ON_CREATE"
                    r3 = 1
                    r1.<init>(r2, r3)
                    q5.e.b.EnumC0813b.ON_CREATE = r1
                    q5.e$b$b r2 = new q5.e$b$b
                    java.lang.String r3 = "ON_UPGRADE"
                    r4 = 2
                    r2.<init>(r3, r4)
                    q5.e.b.EnumC0813b.ON_UPGRADE = r2
                    q5.e$b$b r3 = new q5.e$b$b
                    java.lang.String r4 = "ON_DOWNGRADE"
                    r5 = 3
                    r3.<init>(r4, r5)
                    q5.e.b.EnumC0813b.ON_DOWNGRADE = r3
                    q5.e$b$b r4 = new q5.e$b$b
                    java.lang.String r5 = "ON_OPEN"
                    r6 = 4
                    r4.<init>(r5, r6)
                    q5.e.b.EnumC0813b.ON_OPEN = r4
                    q5.e$b$b[] r0 = new q5.e.b.EnumC0813b[]{r0, r1, r2, r3, r4}
                    q5.e.b.EnumC0813b.$VALUES = r0
                    hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                    q5.e.b.EnumC0813b.$ENTRIES = r0
                    return
            }

            public EnumC0813b() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public static q5.e.b.EnumC0813b valueOf(java.lang.String r1) {
                    java.lang.Class<q5.e$b$b> r0 = q5.e.b.EnumC0813b.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    q5.e$b$b r1 = (q5.e.b.EnumC0813b) r1
                    return r1
            }

            public static q5.e.b.EnumC0813b[] values() {
                    q5.e$b$b[] r0 = q5.e.b.EnumC0813b.$VALUES
                    java.lang.Object r0 = r0.clone()
                    q5.e$b$b[] r0 = (q5.e.b.EnumC0813b[]) r0
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c {
            public static p335q5.d a(q5.e.a r2, android.database.sqlite.SQLiteDatabase r3) {
                    java.lang.String r0 = "refHolder"
                    kotlin.jvm.internal.l.g(r2, r0)
                    q5.d r0 = r2.f69383a
                    if (r0 == 0) goto L13
                    android.database.sqlite.SQLiteDatabase r1 = r0.f69375a
                    boolean r1 = r1.equals(r3)
                    if (r1 != 0) goto L12
                    goto L13
                L12:
                    return r0
                L13:
                    q5.d r0 = new q5.d
                    r0.<init>(r3)
                    r2.f69383a = r0
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f69394a = null;

            static {
                    q5.e$b$b[] r0 = q5.e.b.EnumC0813b.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    q5.e$b$b r1 = q5.e.b.EnumC0813b.ON_CONFIGURE     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    q5.e$b$b r1 = q5.e.b.EnumC0813b.ON_CREATE     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    q5.e$b$b r1 = q5.e.b.EnumC0813b.ON_UPGRADE     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    q5.e$b$b r1 = q5.e.b.EnumC0813b.ON_DOWNGRADE     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    q5.e$b$b r1 = q5.e.b.EnumC0813b.ON_OPEN     // Catch: java.lang.NoSuchFieldError -> L34
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                    r2 = 5
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
                L34:
                    q5.e.b.d.f69394a = r0
                    return
            }
        }

        public b(android.content.Context r8, java.lang.String r9, q5.e.a r10, p5.c.a r11, boolean r12) {
                r7 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.String r0 = "callback"
                kotlin.jvm.internal.l.g(r11, r0)
                q5.f r6 = new q5.f
                r6.<init>(r11, r10)
                r4 = 0
                int r5 = r11.f68097a
                r1 = r7
                r2 = r8
                r3 = r9
                r1.<init>(r2, r3, r4, r5, r6)
                r1.f69385a = r2
                r1.f69386b = r10
                r1.f69387c = r11
                r1.f69388d = r12
                r5.a r7 = new r5.a
                if (r3 != 0) goto L32
                java.util.UUID r8 = java.util.UUID.randomUUID()
                java.lang.String r9 = r8.toString()
                java.lang.String r8 = "toString(...)"
                kotlin.jvm.internal.l.f(r9, r8)
                goto L33
            L32:
                r9 = r3
            L33:
                java.io.File r8 = r2.getCacheDir()
                r10 = 0
                r7.<init>(r9, r8, r10)
                r1.f69390f = r7
                return
        }

        public final p316p5.b a(boolean r4) {
                r3 = this;
                r5.a r0 = r3.f69390f
                boolean r1 = r3.f69391g     // Catch: java.lang.Throwable -> Lf
                r2 = 0
                if (r1 != 0) goto L11
                java.lang.String r1 = r3.getDatabaseName()     // Catch: java.lang.Throwable -> Lf
                if (r1 == 0) goto L11
                r1 = 1
                goto L12
            Lf:
                r3 = move-exception
                goto L34
            L11:
                r1 = r2
            L12:
                r0.a(r1)     // Catch: java.lang.Throwable -> Lf
                r3.f69389e = r2     // Catch: java.lang.Throwable -> Lf
                android.database.sqlite.SQLiteDatabase r1 = r3.b(r4)     // Catch: java.lang.Throwable -> Lf
                boolean r2 = r3.f69389e     // Catch: java.lang.Throwable -> Lf
                if (r2 == 0) goto L2a
                r3.close()     // Catch: java.lang.Throwable -> Lf
                p5.b r3 = r3.a(r4)     // Catch: java.lang.Throwable -> Lf
                r0.b()
                return r3
            L2a:
                q5.e$a r3 = r3.f69386b     // Catch: java.lang.Throwable -> Lf
                q5.d r3 = q5.e.b.c.a(r3, r1)     // Catch: java.lang.Throwable -> Lf
                r0.b()
                return r3
            L34:
                r0.b()
                throw r3
        }

        public final android.database.sqlite.SQLiteDatabase b(boolean r6) {
                r5 = this;
                java.lang.String r0 = r5.getDatabaseName()
                boolean r1 = r5.f69391g
                android.content.Context r2 = r5.f69385a
                if (r0 == 0) goto L22
                if (r1 != 0) goto L22
                java.io.File r1 = r2.getDatabasePath(r0)
                java.io.File r1 = r1.getParentFile()
                if (r1 == 0) goto L22
                r1.mkdirs()
                boolean r3 = r1.isDirectory()
                if (r3 != 0) goto L22
                r1.toString()
            L22:
                if (r6 == 0) goto L2c
                android.database.sqlite.SQLiteDatabase r1 = r5.getWritableDatabase()     // Catch: java.lang.Throwable -> L34
                kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L34
                return r1
            L2c:
                android.database.sqlite.SQLiteDatabase r1 = r5.getReadableDatabase()     // Catch: java.lang.Throwable -> L34
                kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L34
                return r1
            L34:
                r3 = 500(0x1f4, double:2.47E-321)
                java.lang.Thread.sleep(r3)     // Catch: java.lang.InterruptedException -> L39
            L39:
                if (r6 == 0) goto L45
                android.database.sqlite.SQLiteDatabase r1 = r5.getWritableDatabase()     // Catch: java.lang.Throwable -> L43
                kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L43
                goto L4c
            L43:
                r1 = move-exception
                goto L4d
            L45:
                android.database.sqlite.SQLiteDatabase r1 = r5.getReadableDatabase()     // Catch: java.lang.Throwable -> L43
                kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L43
            L4c:
                return r1
            L4d:
                boolean r3 = r1 instanceof q5.e.b.a
                if (r3 == 0) goto L7b
                q5.e$b$a r1 = (q5.e.b.a) r1
                int[] r3 = q5.e.b.d.f69394a
                q5.e$b$b r4 = r1.f69392a
                int r4 = r4.ordinal()
                r3 = r3[r4]
                r4 = 1
                java.lang.Throwable r1 = r1.f69393b
                if (r3 == r4) goto L7a
                r4 = 2
                if (r3 == r4) goto L7a
                r4 = 3
                if (r3 == r4) goto L7a
                r4 = 4
                if (r3 == r4) goto L7a
                r4 = 5
                if (r3 != r4) goto L74
                boolean r3 = r1 instanceof android.database.sqlite.SQLiteException
                if (r3 == 0) goto L73
                goto L7b
            L73:
                throw r1
            L74:
                ai.n r5 = new ai.n
                r5.<init>()
                throw r5
            L7a:
                throw r1
            L7b:
                boolean r3 = r1 instanceof android.database.sqlite.SQLiteException
                if (r3 == 0) goto L9f
                if (r0 == 0) goto L9f
                boolean r3 = r5.f69388d
                if (r3 == 0) goto L9f
                r2.deleteDatabase(r0)
                if (r6 == 0) goto L94
                android.database.sqlite.SQLiteDatabase r5 = r5.getWritableDatabase()     // Catch: q5.e.b.a -> L92
                kotlin.jvm.internal.l.d(r5)     // Catch: q5.e.b.a -> L92
                goto L9b
            L92:
                r5 = move-exception
                goto L9c
            L94:
                android.database.sqlite.SQLiteDatabase r5 = r5.getReadableDatabase()     // Catch: q5.e.b.a -> L92
                kotlin.jvm.internal.l.d(r5)     // Catch: q5.e.b.a -> L92
            L9b:
                return r5
            L9c:
                java.lang.Throwable r5 = r5.f69393b
                throw r5
            L9f:
                throw r1
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public final void close() {
                r3 = this;
                r5.a r0 = r3.f69390f
                boolean r1 = r0.f74822a     // Catch: java.lang.Throwable -> L16
                r0.a(r1)     // Catch: java.lang.Throwable -> L16
                super.close()     // Catch: java.lang.Throwable -> L16
                q5.e$a r1 = r3.f69386b     // Catch: java.lang.Throwable -> L16
                r2 = 0
                r1.f69383a = r2     // Catch: java.lang.Throwable -> L16
                r1 = 0
                r3.f69391g = r1     // Catch: java.lang.Throwable -> L16
                r0.b()
                return
            L16:
                r3 = move-exception
                r0.b()
                throw r3
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onConfigure(android.database.sqlite.SQLiteDatabase r4) {
                r3 = this;
                java.lang.String r0 = "db"
                kotlin.jvm.internal.l.g(r4, r0)
                boolean r0 = r3.f69389e
                p5.c$a r1 = r3.f69387c
                if (r0 != 0) goto L17
                int r0 = r1.f68097a
                int r2 = r4.getVersion()
                if (r0 == r2) goto L17
                r0 = 1
                r4.setMaxSqlCacheSize(r0)
            L17:
                q5.e$a r3 = r3.f69386b     // Catch: java.lang.Throwable -> L20
                q5.e.b.c.a(r3, r4)     // Catch: java.lang.Throwable -> L20
                r1.getClass()     // Catch: java.lang.Throwable -> L20
                return
            L20:
                r3 = move-exception
                q5.e$b$a r4 = new q5.e$b$a
                q5.e$b$b r0 = q5.e.b.EnumC0813b.ON_CONFIGURE
                r4.<init>(r0, r3)
                throw r4
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(android.database.sqlite.SQLiteDatabase r2) {
                r1 = this;
                java.lang.String r0 = "sqLiteDatabase"
                kotlin.jvm.internal.l.g(r2, r0)
                p5.c$a r0 = r1.f69387c     // Catch: java.lang.Throwable -> L11
                q5.e$a r1 = r1.f69386b     // Catch: java.lang.Throwable -> L11
                q5.d r1 = q5.e.b.c.a(r1, r2)     // Catch: java.lang.Throwable -> L11
                r0.b(r1)     // Catch: java.lang.Throwable -> L11
                return
            L11:
                r1 = move-exception
                q5.e$b$a r2 = new q5.e$b$a
                q5.e$b$b r0 = q5.e.b.EnumC0813b.ON_CREATE
                r2.<init>(r0, r1)
                throw r2
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(android.database.sqlite.SQLiteDatabase r2, int r3, int r4) {
                r1 = this;
                java.lang.String r0 = "db"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 1
                r1.f69389e = r0
                p5.c$a r0 = r1.f69387c     // Catch: java.lang.Throwable -> L14
                q5.e$a r1 = r1.f69386b     // Catch: java.lang.Throwable -> L14
                q5.d r1 = q5.e.b.c.a(r1, r2)     // Catch: java.lang.Throwable -> L14
                r0.c(r1, r3, r4)     // Catch: java.lang.Throwable -> L14
                return
            L14:
                r1 = move-exception
                q5.e$b$a r2 = new q5.e$b$a
                q5.e$b$b r3 = q5.e.b.EnumC0813b.ON_DOWNGRADE
                r2.<init>(r3, r1)
                throw r2
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onOpen(android.database.sqlite.SQLiteDatabase r3) {
                r2 = this;
                java.lang.String r0 = "db"
                kotlin.jvm.internal.l.g(r3, r0)
                boolean r0 = r2.f69389e
                if (r0 != 0) goto L1e
                p5.c$a r0 = r2.f69387c     // Catch: java.lang.Throwable -> L15
                q5.e$a r1 = r2.f69386b     // Catch: java.lang.Throwable -> L15
                q5.d r3 = q5.e.b.c.a(r1, r3)     // Catch: java.lang.Throwable -> L15
                r0.d(r3)     // Catch: java.lang.Throwable -> L15
                goto L1e
            L15:
                r2 = move-exception
                q5.e$b$a r3 = new q5.e$b$a
                q5.e$b$b r0 = q5.e.b.EnumC0813b.ON_OPEN
                r3.<init>(r0, r2)
                throw r3
            L1e:
                r3 = 1
                r2.f69391g = r3
                return
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(android.database.sqlite.SQLiteDatabase r2, int r3, int r4) {
                r1 = this;
                java.lang.String r0 = "sqLiteDatabase"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 1
                r1.f69389e = r0
                p5.c$a r0 = r1.f69387c     // Catch: java.lang.Throwable -> L14
                q5.e$a r1 = r1.f69386b     // Catch: java.lang.Throwable -> L14
                q5.d r1 = q5.e.b.c.a(r1, r2)     // Catch: java.lang.Throwable -> L14
                r0.e(r1, r3, r4)     // Catch: java.lang.Throwable -> L14
                return
            L14:
                r1 = move-exception
                q5.e$b$a r2 = new q5.e$b$a
                q5.e$b$b r3 = q5.e.b.EnumC0813b.ON_UPGRADE
                r2.<init>(r3, r1)
                throw r2
        }
    }

    public e(android.content.Context r2, java.lang.String r3, p5.c.a r4, boolean r5, boolean r6) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f69376a = r2
            r1.f69377b = r3
            r1.f69378c = r4
            r1.f69379d = r5
            r1.f69380e = r6
            Fj.m r2 = new Fj.m
            r3 = 14
            r2.<init>(r1, r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.f69381f = r2
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r1 = this;
            ai.t r1 = r1.f69381f
            boolean r0 = r1.isInitialized()
            if (r0 == 0) goto L11
            java.lang.Object r1 = r1.getValue()
            q5.e$b r1 = (q5.e.b) r1
            r1.close()
        L11:
            return
    }

    @Override // p316p5.c
    public final java.lang.String getDatabaseName() {
            r0 = this;
            java.lang.String r0 = r0.f69377b
            return r0
    }

    @Override // p316p5.c
    public final p316p5.b getWritableDatabase() {
            r1 = this;
            ai.t r1 = r1.f69381f
            java.lang.Object r1 = r1.getValue()
            q5.e$b r1 = (q5.e.b) r1
            r0 = 1
            p5.b r1 = r1.a(r0)
            return r1
    }

    @Override // p316p5.c
    public final void setWriteAheadLoggingEnabled(boolean r3) {
            r2 = this;
            ai.t r0 = r2.f69381f
            boolean r1 = r0.isInitialized()
            if (r1 == 0) goto L11
            java.lang.Object r0 = r0.getValue()
            q5.e$b r0 = (q5.e.b) r0
            r0.setWriteAheadLoggingEnabled(r3)
        L11:
            r2.f69382g = r3
            return
    }
}
