package lk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements java.io.Closeable, java.io.Flushable {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final Gj.n f64558U = null;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final java.lang.String f64559V = null;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final java.lang.String f64560W = null;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final java.lang.String f64561X = null;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final java.lang.String f64562Y = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f64563H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f64564L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public long f64565M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final mk.c f64566Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final lk.f f64567T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.File f64568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f64569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.io.File f64570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.io.File f64571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.io.File f64572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f64573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public wk.B f64574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.LinkedHashMap<java.lang.String, lk.d.b> f64575h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f64576j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f64577k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f64578x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f64579y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final lk.d.b f64580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f64581b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f64582c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ lk.d f64583d;

        /* JADX INFO: renamed from: lk.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0765a extends kotlin.jvm.internal.n implements p308oi.l<java.io.IOException, kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ lk.d f64584a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ lk.d.a f64585b;

            public C0765a(lk.d r1, lk.d.a r2) {
                    r0 = this;
                    r0.f64584a = r1
                    r0.f64585b = r2
                    r1 = 1
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.l
            public final kotlin.Unit invoke(java.io.IOException r2) {
                    r1 = this;
                    java.io.IOException r2 = (java.io.IOException) r2
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.l.g(r2, r0)
                    lk.d r2 = r1.f64584a
                    lk.d$a r1 = r1.f64585b
                    monitor-enter(r2)
                    r1.c()     // Catch: java.lang.Throwable -> L13
                    monitor-exit(r2)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
                L13:
                    r1 = move-exception
                    monitor-exit(r2)
                    throw r1
            }
        }

        public a(lk.d r1, lk.d.b r2) {
                r0 = this;
                r0.<init>()
                r0.f64583d = r1
                r0.f64580a = r2
                boolean r2 = r2.f64590e
                if (r2 == 0) goto Ld
                r1 = 0
                goto L13
            Ld:
                r1.getClass()
                r1 = 2
                boolean[] r1 = new boolean[r1]
            L13:
                r0.f64581b = r1
                return
        }

        public final void a() throws java.io.IOException {
                r2 = this;
                lk.d r0 = r2.f64583d
                monitor-enter(r0)
                boolean r1 = r2.f64582c     // Catch: java.lang.Throwable -> L16
                if (r1 != 0) goto L1f
                lk.d$b r1 = r2.f64580a     // Catch: java.lang.Throwable -> L16
                lk.d$a r1 = r1.f64592g     // Catch: java.lang.Throwable -> L16
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)     // Catch: java.lang.Throwable -> L16
                if (r1 == 0) goto L18
                r1 = 0
                r0.b(r2, r1)     // Catch: java.lang.Throwable -> L16
                goto L18
            L16:
                r2 = move-exception
                goto L27
            L18:
                r1 = 1
                r2.f64582c = r1     // Catch: java.lang.Throwable -> L16
                kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L16
                monitor-exit(r0)
                return
            L1f:
                java.lang.String r2 = "Check failed."
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L16
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L16
                throw r1     // Catch: java.lang.Throwable -> L16
            L27:
                monitor-exit(r0)
                throw r2
        }

        public final void b() throws java.io.IOException {
                r3 = this;
                lk.d r0 = r3.f64583d
                monitor-enter(r0)
                boolean r1 = r3.f64582c     // Catch: java.lang.Throwable -> L16
                if (r1 != 0) goto L1e
                lk.d$b r1 = r3.f64580a     // Catch: java.lang.Throwable -> L16
                lk.d$a r1 = r1.f64592g     // Catch: java.lang.Throwable -> L16
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)     // Catch: java.lang.Throwable -> L16
                r2 = 1
                if (r1 == 0) goto L18
                r0.b(r3, r2)     // Catch: java.lang.Throwable -> L16
                goto L18
            L16:
                r3 = move-exception
                goto L26
            L18:
                r3.f64582c = r2     // Catch: java.lang.Throwable -> L16
                kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L16
                monitor-exit(r0)
                return
            L1e:
                java.lang.String r3 = "Check failed."
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L16
                r1.<init>(r3)     // Catch: java.lang.Throwable -> L16
                throw r1     // Catch: java.lang.Throwable -> L16
            L26:
                monitor-exit(r0)
                throw r3
        }

        public final void c() {
                r3 = this;
                lk.d$b r0 = r3.f64580a
                lk.d$a r1 = r0.f64592g
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 == 0) goto L18
                lk.d r1 = r3.f64583d
                boolean r2 = r1.l
                if (r2 == 0) goto L15
                r0 = 0
                r1.b(r3, r0)
                return
            L15:
                r3 = 1
                r0.f64591f = r3
            L18:
                return
        }

        public final wk.G d(int r6) {
                r5 = this;
                lk.d r0 = r5.f64583d
                monitor-enter(r0)
                boolean r1 = r5.f64582c     // Catch: java.lang.Throwable -> L27
                if (r1 != 0) goto L76
                lk.d$b r1 = r5.f64580a     // Catch: java.lang.Throwable -> L27
                lk.d$a r1 = r1.f64592g     // Catch: java.lang.Throwable -> L27
                boolean r1 = kotlin.jvm.internal.l.c(r1, r5)     // Catch: java.lang.Throwable -> L27
                if (r1 != 0) goto L18
                wk.e r5 = new wk.e     // Catch: java.lang.Throwable -> L27
                r5.<init>()     // Catch: java.lang.Throwable -> L27
                monitor-exit(r0)
                return r5
            L18:
                lk.d$b r1 = r5.f64580a     // Catch: java.lang.Throwable -> L27
                boolean r1 = r1.f64590e     // Catch: java.lang.Throwable -> L27
                if (r1 != 0) goto L29
                boolean[] r1 = r5.f64581b     // Catch: java.lang.Throwable -> L27
                kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L27
                r2 = 1
                r1[r6] = r2     // Catch: java.lang.Throwable -> L27
                goto L29
            L27:
                r5 = move-exception
                goto L7e
            L29:
                lk.d$b r1 = r5.f64580a     // Catch: java.lang.Throwable -> L27
                java.util.ArrayList r1 = r1.f64589d     // Catch: java.lang.Throwable -> L27
                java.lang.Object r6 = r1.get(r6)     // Catch: java.lang.Throwable -> L27
                java.io.File r6 = (java.io.File) r6     // Catch: java.lang.Throwable -> L27
                java.lang.String r1 = "file"
                kotlin.jvm.internal.l.g(r6, r1)     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L6f
                r1 = 0
                java.util.logging.Logger r2 = wk.w.f82450a     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L4b
                java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L4b
                r2.<init>(r6, r1)     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L4b
                wk.y r3 = new wk.y     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L4b
                wk.J r4 = new wk.J     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L4b
                r4.<init>()     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L4b
                r3.<init>(r2, r4)     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L4b
                goto L63
            L4b:
                java.io.File r2 = r6.getParentFile()     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L6f
                r2.mkdirs()     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L6f
                java.util.logging.Logger r2 = wk.w.f82450a     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L6f
                java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L6f
                r2.<init>(r6, r1)     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L6f
                wk.y r3 = new wk.y     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L6f
                wk.J r6 = new wk.J     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L6f
                r6.<init>()     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L6f
                r3.<init>(r2, r6)     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L6f
            L63:
                lk.g r6 = new lk.g     // Catch: java.lang.Throwable -> L27
                lk.d$a$a r1 = new lk.d$a$a     // Catch: java.lang.Throwable -> L27
                r1.<init>(r0, r5)     // Catch: java.lang.Throwable -> L27
                r6.<init>(r3, r1)     // Catch: java.lang.Throwable -> L27
                monitor-exit(r0)
                return r6
            L6f:
                wk.e r5 = new wk.e     // Catch: java.lang.Throwable -> L27
                r5.<init>()     // Catch: java.lang.Throwable -> L27
                monitor-exit(r0)
                return r5
            L76:
                java.lang.String r5 = "Check failed."
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L27
                r6.<init>(r5)     // Catch: java.lang.Throwable -> L27
                throw r6     // Catch: java.lang.Throwable -> L27
            L7e:
                monitor-exit(r0)
                throw r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f64586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f64587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f64588c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.ArrayList f64589d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f64590e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f64591f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public lk.d.a f64592g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f64593h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f64594i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ lk.d f64595j;

        public b(lk.d r7, java.lang.String r8) {
                r6 = this;
                r6.<init>()
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r8, r0)
                r6.f64595j = r7
                r6.f64586a = r8
                r7.getClass()
                r7 = 2
                long[] r0 = new long[r7]
                r6.f64587b = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r6.f64588c = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r6.f64589d = r0
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>(r8)
                r8 = 46
                r0.append(r8)
                int r8 = r0.length()
                r1 = 0
            L31:
                if (r1 >= r7) goto L65
                r0.append(r1)
                java.util.ArrayList r2 = r6.f64588c
                java.io.File r3 = new java.io.File
                lk.d r4 = r6.f64595j
                java.io.File r4 = r4.f64568a
                java.lang.String r5 = r0.toString()
                r3.<init>(r4, r5)
                r2.add(r3)
                java.lang.String r2 = ".tmp"
                r0.append(r2)
                java.util.ArrayList r2 = r6.f64589d
                java.io.File r3 = new java.io.File
                lk.d r4 = r6.f64595j
                java.io.File r4 = r4.f64568a
                java.lang.String r5 = r0.toString()
                r3.<init>(r4, r5)
                r2.add(r3)
                r0.setLength(r8)
                int r1 = r1 + 1
                goto L31
            L65:
                return
        }

        public final lk.d.c a() {
                r9 = this;
                byte[] r0 = kk.b.f62957a
                boolean r0 = r9.f64590e
                if (r0 != 0) goto L8
                goto L7e
            L8:
                lk.d r0 = r9.f64595j
                boolean r1 = r0.l
                if (r1 != 0) goto L17
                lk.d$a r1 = r9.f64592g
                if (r1 != 0) goto L7e
                boolean r1 = r9.f64591f
                if (r1 == 0) goto L17
                goto L7e
            L17:
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                long[] r1 = r9.f64587b
                java.lang.Object r1 = r1.clone()
                r8 = r1
                long[] r8 = (long[]) r8
                r1 = 0
            L26:
                r2 = 2
                if (r1 >= r2) goto L5b
                java.util.ArrayList r2 = r9.f64588c     // Catch: java.io.FileNotFoundException -> L67
                java.lang.Object r2 = r2.get(r1)     // Catch: java.io.FileNotFoundException -> L67
                java.io.File r2 = (java.io.File) r2     // Catch: java.io.FileNotFoundException -> L67
                java.lang.String r3 = "file"
                kotlin.jvm.internal.l.g(r2, r3)     // Catch: java.io.FileNotFoundException -> L67
                java.util.logging.Logger r3 = wk.w.f82450a     // Catch: java.io.FileNotFoundException -> L67
                wk.r r3 = new wk.r     // Catch: java.io.FileNotFoundException -> L67
                java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L67
                r4.<init>(r2)     // Catch: java.io.FileNotFoundException -> L67
                wk.J$a r2 = wk.J.f82393d     // Catch: java.io.FileNotFoundException -> L67
                r3.<init>(r4, r2)     // Catch: java.io.FileNotFoundException -> L67
                boolean r2 = r0.l     // Catch: java.io.FileNotFoundException -> L67
                if (r2 == 0) goto L49
                goto L55
            L49:
                int r2 = r9.f64593h     // Catch: java.io.FileNotFoundException -> L67
                int r2 = r2 + 1
                r9.f64593h = r2     // Catch: java.io.FileNotFoundException -> L67
                lk.e r2 = new lk.e     // Catch: java.io.FileNotFoundException -> L67
                r2.<init>(r3, r0, r9)     // Catch: java.io.FileNotFoundException -> L67
                r3 = r2
            L55:
                r7.add(r3)     // Catch: java.io.FileNotFoundException -> L67
                int r1 = r1 + 1
                goto L26
            L5b:
                lk.d$c r2 = new lk.d$c     // Catch: java.io.FileNotFoundException -> L67
                lk.d r3 = r9.f64595j     // Catch: java.io.FileNotFoundException -> L67
                java.lang.String r4 = r9.f64586a     // Catch: java.io.FileNotFoundException -> L67
                long r5 = r9.f64594i     // Catch: java.io.FileNotFoundException -> L67
                r2.<init>(r3, r4, r5, r7, r8)     // Catch: java.io.FileNotFoundException -> L67
                return r2
            L67:
                java.util.Iterator r1 = r7.iterator()
            L6b:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L7b
                java.lang.Object r2 = r1.next()
                wk.I r2 = (wk.I) r2
                kk.b.d(r2)
                goto L6b
            L7b:
                r0.o(r9)     // Catch: java.io.IOException -> L7e
            L7e:
                r9 = 0
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements java.io.Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f64596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f64597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f64598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ lk.d f64599d;

        public c(lk.d r2, java.lang.String r3, long r4, java.util.ArrayList r6, long[] r7) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "lengths"
                kotlin.jvm.internal.l.g(r7, r0)
                r1.f64599d = r2
                r1.f64596a = r3
                r1.f64597b = r4
                r1.f64598c = r6
                return
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
                r1 = this;
                java.util.ArrayList r1 = r1.f64598c
                java.util.Iterator r1 = r1.iterator()
            L6:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L16
                java.lang.Object r0 = r1.next()
                wk.I r0 = (wk.I) r0
                kk.b.d(r0)
                goto L6
            L16:
                return
        }
    }

    static {
            Gj.n r0 = new Gj.n
            java.lang.String r1 = "[a-z0-9_-]{1,120}"
            r0.<init>(r1)
            lk.d.f64558U = r0
            java.lang.String r0 = "CLEAN"
            lk.d.f64559V = r0
            java.lang.String r0 = "DIRTY"
            lk.d.f64560W = r0
            java.lang.String r0 = "REMOVE"
            lk.d.f64561X = r0
            java.lang.String r0 = "READ"
            lk.d.f64562Y = r0
            return
    }

    public d(java.io.File r5, long r6, mk.d r8) {
            r4 = this;
            java.lang.String r0 = "taskRunner"
            kotlin.jvm.internal.l.g(r8, r0)
            r4.<init>()
            r4.f64568a = r5
            r4.f64569b = r6
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r1 = 1
            r2 = 0
            r3 = 1061158912(0x3f400000, float:0.75)
            r0.<init>(r2, r3, r1)
            r4.f64575h = r0
            mk.c r8 = r8.e()
            r4.f64566Q = r8
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = kk.b.f62963g
            java.lang.String r1 = " Cache"
            java.lang.String r8 = J3.B.a(r8, r0, r1)
            lk.f r0 = new lk.f
            r0.<init>(r4, r8)
            r4.f64567T = r0
            r0 = 0
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 <= 0) goto L53
            java.io.File r6 = new java.io.File
            java.lang.String r7 = "journal"
            r6.<init>(r5, r7)
            r4.f64570c = r6
            java.io.File r6 = new java.io.File
            java.lang.String r7 = "journal.tmp"
            r6.<init>(r5, r7)
            r4.f64571d = r6
            java.io.File r6 = new java.io.File
            java.lang.String r7 = "journal.bkp"
            r6.<init>(r5, r7)
            r4.f64572e = r6
            return
        L53:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "maxSize <= 0"
            r4.<init>(r5)
            throw r4
    }

    public static void r(java.lang.String r2) {
            Gj.n r0 = lk.d.f64558U
            boolean r0 = r0.e(r2)
            if (r0 == 0) goto L9
            return
        L9:
            java.lang.String r0 = "keys must match regex [a-z0-9_-]{1,120}: \""
            r1 = 34
            java.lang.String r2 = J3.J.c(r1, r0, r2)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
    }

    public final synchronized void a() {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f64579y     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L7
            monitor-exit(r2)
            return
        L7:
            java.lang.String r0 = "cache is closed"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lf
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1     // Catch: java.lang.Throwable -> Lf
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }

    public final synchronized void b(lk.d.a r10, boolean r11) throws java.io.IOException {
            r9 = this;
            monitor-enter(r9)
            java.lang.String r0 = "editor"
            kotlin.jvm.internal.l.g(r10, r0)     // Catch: java.lang.Throwable -> L3c
            lk.d$b r0 = r10.f64580a     // Catch: java.lang.Throwable -> L3c
            lk.d$a r1 = r0.f64592g     // Catch: java.lang.Throwable -> L3c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r10)     // Catch: java.lang.Throwable -> L3c
            if (r1 == 0) goto L13d
            r1 = 2
            r2 = 0
            if (r11 == 0) goto L5c
            boolean r3 = r0.f64590e     // Catch: java.lang.Throwable -> L3c
            if (r3 != 0) goto L5c
            r3 = r2
        L19:
            if (r3 >= r1) goto L5c
            boolean[] r4 = r10.f64581b     // Catch: java.lang.Throwable -> L3c
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Throwable -> L3c
            boolean r4 = r4[r3]     // Catch: java.lang.Throwable -> L3c
            if (r4 == 0) goto L42
            java.util.ArrayList r4 = r0.f64589d     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r4 = r4.get(r3)     // Catch: java.lang.Throwable -> L3c
            java.io.File r4 = (java.io.File) r4     // Catch: java.lang.Throwable -> L3c
            java.lang.String r5 = "file"
            kotlin.jvm.internal.l.g(r4, r5)     // Catch: java.lang.Throwable -> L3c
            boolean r4 = r4.exists()     // Catch: java.lang.Throwable -> L3c
            if (r4 != 0) goto L3f
            r10.a()     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r9)
            return
        L3c:
            r10 = move-exception
            goto L145
        L3f:
            int r3 = r3 + 1
            goto L19
        L42:
            r10.a()     // Catch: java.lang.Throwable -> L3c
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3c
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3c
            r11.<init>()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = "Newly created entry didn't create value for index "
            r11.append(r0)     // Catch: java.lang.Throwable -> L3c
            r11.append(r3)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L3c
            r10.<init>(r11)     // Catch: java.lang.Throwable -> L3c
            throw r10     // Catch: java.lang.Throwable -> L3c
        L5c:
            r10 = r2
        L5d:
            if (r10 >= r1) goto Lbc
            java.util.ArrayList r3 = r0.f64589d     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r3 = r3.get(r10)     // Catch: java.lang.Throwable -> L3c
            java.io.File r3 = (java.io.File) r3     // Catch: java.lang.Throwable -> L3c
            if (r11 == 0) goto L93
            boolean r4 = r0.f64591f     // Catch: java.lang.Throwable -> L3c
            if (r4 != 0) goto L93
            rk.a r4 = rk.a.f75151a     // Catch: java.lang.Throwable -> L3c
            boolean r5 = r4.c(r3)     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto Lb9
            java.util.ArrayList r5 = r0.f64588c     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r5 = r5.get(r10)     // Catch: java.lang.Throwable -> L3c
            java.io.File r5 = (java.io.File) r5     // Catch: java.lang.Throwable -> L3c
            r4.d(r3, r5)     // Catch: java.lang.Throwable -> L3c
            long[] r3 = r0.f64587b     // Catch: java.lang.Throwable -> L3c
            r3 = r3[r10]     // Catch: java.lang.Throwable -> L3c
            long r5 = r5.length()     // Catch: java.lang.Throwable -> L3c
            long[] r7 = r0.f64587b     // Catch: java.lang.Throwable -> L3c
            r7[r10] = r5     // Catch: java.lang.Throwable -> L3c
            long r7 = r9.f64573f     // Catch: java.lang.Throwable -> L3c
            long r7 = r7 - r3
            long r7 = r7 + r5
            r9.f64573f = r7     // Catch: java.lang.Throwable -> L3c
            goto Lb9
        L93:
            java.lang.String r4 = "file"
            kotlin.jvm.internal.l.g(r3, r4)     // Catch: java.lang.Throwable -> L3c
            boolean r4 = r3.delete()     // Catch: java.lang.Throwable -> L3c
            if (r4 != 0) goto Lb9
            boolean r4 = r3.exists()     // Catch: java.lang.Throwable -> L3c
            if (r4 != 0) goto La5
            goto Lb9
        La5:
            java.io.IOException r10 = new java.io.IOException     // Catch: java.lang.Throwable -> L3c
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = "failed to delete "
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L3c
            r11.append(r3)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L3c
            r10.<init>(r11)     // Catch: java.lang.Throwable -> L3c
            throw r10     // Catch: java.lang.Throwable -> L3c
        Lb9:
            int r10 = r10 + 1
            goto L5d
        Lbc:
            r10 = 0
            r0.f64592g = r10     // Catch: java.lang.Throwable -> L3c
            boolean r10 = r0.f64591f     // Catch: java.lang.Throwable -> L3c
            if (r10 == 0) goto Lc8
            r9.o(r0)     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r9)
            return
        Lc8:
            int r10 = r9.f64576j     // Catch: java.lang.Throwable -> L3c
            r1 = 1
            int r10 = r10 + r1
            r9.f64576j = r10     // Catch: java.lang.Throwable -> L3c
            wk.B r10 = r9.f64574g     // Catch: java.lang.Throwable -> L3c
            kotlin.jvm.internal.l.d(r10)     // Catch: java.lang.Throwable -> L3c
            boolean r3 = r0.f64590e     // Catch: java.lang.Throwable -> L3c
            r4 = 32
            r5 = 10
            if (r3 != 0) goto Lf6
            if (r11 == 0) goto Lde
            goto Lf6
        Lde:
            java.util.LinkedHashMap<java.lang.String, lk.d$b> r11 = r9.f64575h     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = r0.f64586a     // Catch: java.lang.Throwable -> L3c
            r11.remove(r1)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r11 = lk.d.f64561X     // Catch: java.lang.Throwable -> L3c
            r10.P(r11)     // Catch: java.lang.Throwable -> L3c
            r10.k0(r4)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r11 = r0.f64586a     // Catch: java.lang.Throwable -> L3c
            r10.P(r11)     // Catch: java.lang.Throwable -> L3c
            r10.k0(r5)     // Catch: java.lang.Throwable -> L3c
            goto L123
        Lf6:
            r0.f64590e = r1     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = lk.d.f64559V     // Catch: java.lang.Throwable -> L3c
            r10.P(r1)     // Catch: java.lang.Throwable -> L3c
            r10.k0(r4)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = r0.f64586a     // Catch: java.lang.Throwable -> L3c
            r10.P(r1)     // Catch: java.lang.Throwable -> L3c
            long[] r1 = r0.f64587b     // Catch: java.lang.Throwable -> L3c
            int r3 = r1.length     // Catch: java.lang.Throwable -> L3c
        L108:
            if (r2 >= r3) goto L115
            r6 = r1[r2]     // Catch: java.lang.Throwable -> L3c
            r10.k0(r4)     // Catch: java.lang.Throwable -> L3c
            r10.Z(r6)     // Catch: java.lang.Throwable -> L3c
            int r2 = r2 + 1
            goto L108
        L115:
            r10.k0(r5)     // Catch: java.lang.Throwable -> L3c
            if (r11 == 0) goto L123
            long r1 = r9.f64565M     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r3 = r3 + r1
            r9.f64565M = r3     // Catch: java.lang.Throwable -> L3c
            r0.f64594i = r1     // Catch: java.lang.Throwable -> L3c
        L123:
            r10.flush()     // Catch: java.lang.Throwable -> L3c
            long r10 = r9.f64573f     // Catch: java.lang.Throwable -> L3c
            long r0 = r9.f64569b     // Catch: java.lang.Throwable -> L3c
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 > 0) goto L134
            boolean r10 = r9.j()     // Catch: java.lang.Throwable -> L3c
            if (r10 == 0) goto L13b
        L134:
            mk.c r10 = r9.f64566Q     // Catch: java.lang.Throwable -> L3c
            lk.f r11 = r9.f64567T     // Catch: java.lang.Throwable -> L3c
            mk.c.d(r10, r11)     // Catch: java.lang.Throwable -> L3c
        L13b:
            monitor-exit(r9)
            return
        L13d:
            java.lang.String r10 = "Check failed."
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3c
            r11.<init>(r10)     // Catch: java.lang.Throwable -> L3c
            throw r11     // Catch: java.lang.Throwable -> L3c
        L145:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L3c
            throw r10
    }

    public final synchronized lk.d.a c(long r6, java.lang.String r8) throws java.io.IOException {
            r5 = this;
            monitor-enter(r5)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r8, r0)     // Catch: java.lang.Throwable -> L70
            r5.i()     // Catch: java.lang.Throwable -> L70
            r5.a()     // Catch: java.lang.Throwable -> L70
            r(r8)     // Catch: java.lang.Throwable -> L70
            java.util.LinkedHashMap<java.lang.String, lk.d$b> r0 = r5.f64575h     // Catch: java.lang.Throwable -> L70
            java.lang.Object r0 = r0.get(r8)     // Catch: java.lang.Throwable -> L70
            lk.d$b r0 = (lk.d.b) r0     // Catch: java.lang.Throwable -> L70
            r1 = -1
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            r2 = 0
            if (r1 == 0) goto L28
            if (r0 == 0) goto L26
            long r3 = r0.f64594i     // Catch: java.lang.Throwable -> L70
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 == 0) goto L28
        L26:
            monitor-exit(r5)
            return r2
        L28:
            if (r0 == 0) goto L2d
            lk.d$a r6 = r0.f64592g     // Catch: java.lang.Throwable -> L70
            goto L2e
        L2d:
            r6 = r2
        L2e:
            if (r6 == 0) goto L32
            monitor-exit(r5)
            return r2
        L32:
            if (r0 == 0) goto L3a
            int r6 = r0.f64593h     // Catch: java.lang.Throwable -> L70
            if (r6 == 0) goto L3a
            monitor-exit(r5)
            return r2
        L3a:
            boolean r6 = r5.f64563H     // Catch: java.lang.Throwable -> L70
            if (r6 != 0) goto L7b
            boolean r6 = r5.f64564L     // Catch: java.lang.Throwable -> L70
            if (r6 == 0) goto L43
            goto L7b
        L43:
            wk.B r6 = r5.f64574g     // Catch: java.lang.Throwable -> L70
            kotlin.jvm.internal.l.d(r6)     // Catch: java.lang.Throwable -> L70
            java.lang.String r7 = lk.d.f64560W     // Catch: java.lang.Throwable -> L70
            r6.P(r7)     // Catch: java.lang.Throwable -> L70
            r7 = 32
            r6.k0(r7)     // Catch: java.lang.Throwable -> L70
            r6.P(r8)     // Catch: java.lang.Throwable -> L70
            r7 = 10
            r6.k0(r7)     // Catch: java.lang.Throwable -> L70
            r6.flush()     // Catch: java.lang.Throwable -> L70
            boolean r6 = r5.f64577k     // Catch: java.lang.Throwable -> L70
            if (r6 == 0) goto L63
            monitor-exit(r5)
            return r2
        L63:
            if (r0 != 0) goto L72
            lk.d$b r0 = new lk.d$b     // Catch: java.lang.Throwable -> L70
            r0.<init>(r5, r8)     // Catch: java.lang.Throwable -> L70
            java.util.LinkedHashMap<java.lang.String, lk.d$b> r6 = r5.f64575h     // Catch: java.lang.Throwable -> L70
            r6.put(r8, r0)     // Catch: java.lang.Throwable -> L70
            goto L72
        L70:
            r6 = move-exception
            goto L84
        L72:
            lk.d$a r6 = new lk.d$a     // Catch: java.lang.Throwable -> L70
            r6.<init>(r5, r0)     // Catch: java.lang.Throwable -> L70
            r0.f64592g = r6     // Catch: java.lang.Throwable -> L70
            monitor-exit(r5)
            return r6
        L7b:
            mk.c r6 = r5.f64566Q     // Catch: java.lang.Throwable -> L70
            lk.f r7 = r5.f64567T     // Catch: java.lang.Throwable -> L70
            mk.c.d(r6, r7)     // Catch: java.lang.Throwable -> L70
            monitor-exit(r5)
            return r2
        L84:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L70
            throw r6
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws java.io.IOException {
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.f64578x     // Catch: java.lang.Throwable -> L2c
            r1 = 1
            if (r0 == 0) goto L43
            boolean r0 = r5.f64579y     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto Lb
            goto L43
        Lb:
            java.util.LinkedHashMap<java.lang.String, lk.d$b> r0 = r5.f64575h     // Catch: java.lang.Throwable -> L2c
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L2c
            java.lang.String r2 = "lruEntries.values"
            kotlin.jvm.internal.l.f(r0, r2)     // Catch: java.lang.Throwable -> L2c
            r2 = 0
            lk.d$b[] r3 = new lk.d.b[r2]     // Catch: java.lang.Throwable -> L2c
            java.lang.Object[] r0 = r0.toArray(r3)     // Catch: java.lang.Throwable -> L2c
            lk.d$b[] r0 = (lk.d.b[]) r0     // Catch: java.lang.Throwable -> L2c
            int r3 = r0.length     // Catch: java.lang.Throwable -> L2c
        L20:
            if (r2 >= r3) goto L31
            r4 = r0[r2]     // Catch: java.lang.Throwable -> L2c
            lk.d$a r4 = r4.f64592g     // Catch: java.lang.Throwable -> L2c
            if (r4 == 0) goto L2e
            r4.c()     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2c:
            r0 = move-exception
            goto L47
        L2e:
            int r2 = r2 + 1
            goto L20
        L31:
            r5.p()     // Catch: java.lang.Throwable -> L2c
            wk.B r0 = r5.f64574g     // Catch: java.lang.Throwable -> L2c
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L2c
            r0.close()     // Catch: java.lang.Throwable -> L2c
            r0 = 0
            r5.f64574g = r0     // Catch: java.lang.Throwable -> L2c
            r5.f64579y = r1     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r5)
            return
        L43:
            r5.f64579y = r1     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r5)
            return
        L47:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2c
            throw r0
    }

    @Override // java.io.Flushable
    public final synchronized void flush() throws java.io.IOException {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f64578x     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L7
            monitor-exit(r1)
            return
        L7:
            r1.a()     // Catch: java.lang.Throwable -> L17
            r1.p()     // Catch: java.lang.Throwable -> L17
            wk.B r0 = r1.f64574g     // Catch: java.lang.Throwable -> L17
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L17
            r0.flush()     // Catch: java.lang.Throwable -> L17
            monitor-exit(r1)
            return
        L17:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            throw r0
    }

    public final synchronized lk.d.c h(java.lang.String r4) throws java.io.IOException {
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)     // Catch: java.lang.Throwable -> L4f
            r3.i()     // Catch: java.lang.Throwable -> L4f
            r3.a()     // Catch: java.lang.Throwable -> L4f
            r(r4)     // Catch: java.lang.Throwable -> L4f
            java.util.LinkedHashMap<java.lang.String, lk.d$b> r0 = r3.f64575h     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L4f
            lk.d$b r0 = (lk.d.b) r0     // Catch: java.lang.Throwable -> L4f
            r1 = 0
            if (r0 != 0) goto L1c
            monitor-exit(r3)
            return r1
        L1c:
            lk.d$c r0 = r0.a()     // Catch: java.lang.Throwable -> L4f
            if (r0 != 0) goto L24
            monitor-exit(r3)
            return r1
        L24:
            int r1 = r3.f64576j     // Catch: java.lang.Throwable -> L4f
            int r1 = r1 + 1
            r3.f64576j = r1     // Catch: java.lang.Throwable -> L4f
            wk.B r1 = r3.f64574g     // Catch: java.lang.Throwable -> L4f
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r2 = lk.d.f64562Y     // Catch: java.lang.Throwable -> L4f
            r1.P(r2)     // Catch: java.lang.Throwable -> L4f
            r2 = 32
            r1.k0(r2)     // Catch: java.lang.Throwable -> L4f
            r1.P(r4)     // Catch: java.lang.Throwable -> L4f
            r4 = 10
            r1.k0(r4)     // Catch: java.lang.Throwable -> L4f
            boolean r4 = r3.j()     // Catch: java.lang.Throwable -> L4f
            if (r4 == 0) goto L51
            mk.c r4 = r3.f64566Q     // Catch: java.lang.Throwable -> L4f
            lk.f r1 = r3.f64567T     // Catch: java.lang.Throwable -> L4f
            mk.c.d(r4, r1)     // Catch: java.lang.Throwable -> L4f
            goto L51
        L4f:
            r4 = move-exception
            goto L53
        L51:
            monitor-exit(r3)
            return r0
        L53:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4f
            throw r4
    }

    public final synchronized void i() throws java.io.IOException {
            r7 = this;
            java.lang.String r0 = "DiskLruCache "
            monitor-enter(r7)
            byte[] r1 = kk.b.f62957a     // Catch: java.lang.Throwable -> L23
            boolean r1 = r7.f64578x     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto Lb
            monitor-exit(r7)
            return
        Lb:
            rk.a r1 = rk.a.f75151a     // Catch: java.lang.Throwable -> L23
            java.io.File r2 = r7.f64572e     // Catch: java.lang.Throwable -> L23
            boolean r2 = r1.c(r2)     // Catch: java.lang.Throwable -> L23
            if (r2 == 0) goto L2d
            java.io.File r2 = r7.f64570c     // Catch: java.lang.Throwable -> L23
            boolean r2 = r1.c(r2)     // Catch: java.lang.Throwable -> L23
            if (r2 == 0) goto L26
            java.io.File r2 = r7.f64572e     // Catch: java.lang.Throwable -> L23
            r1.a(r2)     // Catch: java.lang.Throwable -> L23
            goto L2d
        L23:
            r0 = move-exception
            goto Laf
        L26:
            java.io.File r2 = r7.f64572e     // Catch: java.lang.Throwable -> L23
            java.io.File r3 = r7.f64570c     // Catch: java.lang.Throwable -> L23
            r1.d(r2, r3)     // Catch: java.lang.Throwable -> L23
        L2d:
            java.io.File r2 = r7.f64572e     // Catch: java.lang.Throwable -> L23
            java.lang.String r3 = "file"
            kotlin.jvm.internal.l.g(r2, r3)     // Catch: java.lang.Throwable -> L23
            wk.y r3 = r1.e(r2)     // Catch: java.lang.Throwable -> L23
            r4 = 0
            r5 = 1
            r1.a(r2)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L44
            r3.close()     // Catch: java.lang.Throwable -> L23
            r1 = r5
            goto L4d
        L42:
            r0 = move-exception
            goto La9
        L44:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L42
            r3.close()     // Catch: java.lang.Throwable -> L23
            r1.a(r2)     // Catch: java.lang.Throwable -> L23
            r1 = r4
        L4d:
            r7.l = r1     // Catch: java.lang.Throwable -> L23
            java.io.File r1 = r7.f64570c     // Catch: java.lang.Throwable -> L23
            java.lang.String r2 = "file"
            kotlin.jvm.internal.l.g(r1, r2)     // Catch: java.lang.Throwable -> L23
            boolean r1 = r1.exists()     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto La2
            r7.l()     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L66
            r7.k()     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L66
            r7.f64578x = r5     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L66
            monitor-exit(r7)
            return
        L66:
            r1 = move-exception
            sk.h r2 = sk.h.f75819a     // Catch: java.lang.Throwable -> L23
            sk.h r2 = sk.h.f75819a     // Catch: java.lang.Throwable -> L23
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L23
            java.io.File r0 = r7.f64568a     // Catch: java.lang.Throwable -> L23
            r3.append(r0)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = " is corrupt: "
            r3.append(r0)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = r1.getMessage()     // Catch: java.lang.Throwable -> L23
            r3.append(r0)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = ", removing"
            r3.append(r0)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L23
            r2.getClass()     // Catch: java.lang.Throwable -> L23
            r2 = 5
            sk.h.g(r2, r0, r1)     // Catch: java.lang.Throwable -> L23
            r7.close()     // Catch: java.lang.Throwable -> L9e
            rk.a r0 = rk.a.f75151a     // Catch: java.lang.Throwable -> L9e
            java.io.File r1 = r7.f64568a     // Catch: java.lang.Throwable -> L9e
            r0.b(r1)     // Catch: java.lang.Throwable -> L9e
            r7.f64579y = r4     // Catch: java.lang.Throwable -> L23
            goto La2
        L9e:
            r0 = move-exception
            r7.f64579y = r4     // Catch: java.lang.Throwable -> L23
            throw r0     // Catch: java.lang.Throwable -> L23
        La2:
            r7.n()     // Catch: java.lang.Throwable -> L23
            r7.f64578x = r5     // Catch: java.lang.Throwable -> L23
            monitor-exit(r7)
            return
        La9:
            throw r0     // Catch: java.lang.Throwable -> Laa
        Laa:
            r1 = move-exception
            Bd.c.g(r3, r0)     // Catch: java.lang.Throwable -> L23
            throw r1     // Catch: java.lang.Throwable -> L23
        Laf:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L23
            throw r0
    }

    public final boolean j() {
            r2 = this;
            int r0 = r2.f64576j
            r1 = 2000(0x7d0, float:2.803E-42)
            if (r0 < r1) goto L10
            java.util.LinkedHashMap<java.lang.String, lk.d$b> r2 = r2.f64575h
            int r2 = r2.size()
            if (r0 < r2) goto L10
            r2 = 1
            return r2
        L10:
            r2 = 0
            return r2
    }

    public final void k() throws java.io.IOException {
            r10 = this;
            java.io.File r0 = r10.f64571d
            rk.a r1 = rk.a.f75151a
            r1.a(r0)
            java.util.LinkedHashMap<java.lang.String, lk.d$b> r0 = r10.f64575h
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L11:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L58
            java.lang.Object r2 = r0.next()
            java.lang.String r3 = "i.next()"
            kotlin.jvm.internal.l.f(r2, r3)
            lk.d$b r2 = (lk.d.b) r2
            lk.d$a r3 = r2.f64592g
            r4 = 2
            r5 = 0
            if (r3 != 0) goto L36
        L28:
            if (r5 >= r4) goto L11
            long r6 = r10.f64573f
            long[] r3 = r2.f64587b
            r8 = r3[r5]
            long r6 = r6 + r8
            r10.f64573f = r6
            int r5 = r5 + 1
            goto L28
        L36:
            r3 = 0
            r2.f64592g = r3
        L39:
            if (r5 >= r4) goto L54
            java.util.ArrayList r3 = r2.f64588c
            java.lang.Object r3 = r3.get(r5)
            java.io.File r3 = (java.io.File) r3
            r1.a(r3)
            java.util.ArrayList r3 = r2.f64589d
            java.lang.Object r3 = r3.get(r5)
            java.io.File r3 = (java.io.File) r3
            r1.a(r3)
            int r5 = r5 + 1
            goto L39
        L54:
            r0.remove()
            goto L11
        L58:
            return
    }

    public final void l() throws java.io.IOException {
            r15 = this;
            r0 = 1
            r1 = 2
            java.lang.String r2 = ", "
            java.lang.String r3 = "unexpected journal header: ["
            java.io.File r4 = r15.f64570c
            java.lang.String r5 = "file"
            kotlin.jvm.internal.l.g(r4, r5)
            java.util.logging.Logger r6 = wk.w.f82450a
            wk.r r6 = new wk.r
            java.io.FileInputStream r7 = new java.io.FileInputStream
            r7.<init>(r4)
            wk.J$a r8 = wk.J.f82393d
            r6.<init>(r7, r8)
            wk.C r6 = wk.v.b(r6)
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.String r9 = r6.o(r7)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r10 = r6.o(r7)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r11 = r6.o(r7)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r12 = r6.o(r7)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r13 = r6.o(r7)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r14 = "libcore.io.DiskLruCache"
            boolean r14 = r14.equals(r9)     // Catch: java.lang.Throwable -> L6f
            if (r14 == 0) goto Lc8
            java.lang.String r14 = "1"
            boolean r14 = r14.equals(r10)     // Catch: java.lang.Throwable -> L6f
            if (r14 == 0) goto Lc8
            r14 = 201105(0x31191, float:2.81808E-40)
            java.lang.String r14 = java.lang.String.valueOf(r14)     // Catch: java.lang.Throwable -> L6f
            boolean r11 = kotlin.jvm.internal.l.c(r14, r11)     // Catch: java.lang.Throwable -> L6f
            if (r11 == 0) goto Lc8
            java.lang.String r11 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L6f
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)     // Catch: java.lang.Throwable -> L6f
            if (r11 == 0) goto Lc8
            int r11 = r13.length()     // Catch: java.lang.Throwable -> L6f
            if (r11 > 0) goto Lc8
            r2 = 0
        L66:
            java.lang.String r3 = r6.o(r7)     // Catch: java.lang.Throwable -> L6f java.io.EOFException -> L72
            r15.m(r3)     // Catch: java.lang.Throwable -> L6f java.io.EOFException -> L72
            int r2 = r2 + r0
            goto L66
        L6f:
            r15 = move-exception
            goto Lf1
        L72:
            java.util.LinkedHashMap<java.lang.String, lk.d$b> r3 = r15.f64575h     // Catch: java.lang.Throwable -> L6f
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L6f
            int r2 = r2 - r3
            r15.f64576j = r2     // Catch: java.lang.Throwable -> L6f
            boolean r2 = r6.a()     // Catch: java.lang.Throwable -> L6f
            if (r2 != 0) goto L85
            r15.n()     // Catch: java.lang.Throwable -> L6f
            goto Lc2
        L85:
            kotlin.jvm.internal.l.g(r4, r5)     // Catch: java.lang.Throwable -> L6f
            java.util.logging.Logger r2 = wk.w.f82450a     // Catch: java.lang.Throwable -> L6f java.io.FileNotFoundException -> L9a
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L6f java.io.FileNotFoundException -> L9a
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L6f java.io.FileNotFoundException -> L9a
            wk.y r3 = new wk.y     // Catch: java.lang.Throwable -> L6f java.io.FileNotFoundException -> L9a
            wk.J r5 = new wk.J     // Catch: java.lang.Throwable -> L6f java.io.FileNotFoundException -> L9a
            r5.<init>()     // Catch: java.lang.Throwable -> L6f java.io.FileNotFoundException -> L9a
            r3.<init>(r2, r5)     // Catch: java.lang.Throwable -> L6f java.io.FileNotFoundException -> L9a
            goto Lb2
        L9a:
            java.io.File r2 = r4.getParentFile()     // Catch: java.lang.Throwable -> L6f
            r2.mkdirs()     // Catch: java.lang.Throwable -> L6f
            java.util.logging.Logger r2 = wk.w.f82450a     // Catch: java.lang.Throwable -> L6f
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L6f
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L6f
            wk.y r3 = new wk.y     // Catch: java.lang.Throwable -> L6f
            wk.J r0 = new wk.J     // Catch: java.lang.Throwable -> L6f
            r0.<init>()     // Catch: java.lang.Throwable -> L6f
            r3.<init>(r2, r0)     // Catch: java.lang.Throwable -> L6f
        Lb2:
            lk.g r0 = new lk.g     // Catch: java.lang.Throwable -> L6f
            V0.g0 r2 = new V0.g0     // Catch: java.lang.Throwable -> L6f
            r2.<init>(r15, r1)     // Catch: java.lang.Throwable -> L6f
            r0.<init>(r3, r2)     // Catch: java.lang.Throwable -> L6f
            wk.B r0 = wk.v.a(r0)     // Catch: java.lang.Throwable -> L6f
            r15.f64574g = r0     // Catch: java.lang.Throwable -> L6f
        Lc2:
            kotlin.Unit r15 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L6f
            r6.close()
            return
        Lc8:
            java.io.IOException r15 = new java.io.IOException     // Catch: java.lang.Throwable -> L6f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6f
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L6f
            r0.append(r9)     // Catch: java.lang.Throwable -> L6f
            r0.append(r2)     // Catch: java.lang.Throwable -> L6f
            r0.append(r10)     // Catch: java.lang.Throwable -> L6f
            r0.append(r2)     // Catch: java.lang.Throwable -> L6f
            r0.append(r12)     // Catch: java.lang.Throwable -> L6f
            r0.append(r2)     // Catch: java.lang.Throwable -> L6f
            r0.append(r13)     // Catch: java.lang.Throwable -> L6f
            r1 = 93
            r0.append(r1)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L6f
            r15.<init>(r0)     // Catch: java.lang.Throwable -> L6f
            throw r15     // Catch: java.lang.Throwable -> L6f
        Lf1:
            throw r15     // Catch: java.lang.Throwable -> Lf2
        Lf2:
            r0 = move-exception
            Bd.c.g(r6, r15)
            throw r0
    }

    public final void m(java.lang.String r13) throws java.io.IOException {
            r12 = this;
            r0 = 1
            r1 = 32
            r2 = 0
            r3 = 6
            int r3 = Gj.A.N(r13, r1, r2, r3)
            java.lang.String r4 = "unexpected journal line: "
            r5 = -1
            if (r3 == r5) goto Leb
            int r6 = r3 + 1
            r7 = 4
            int r7 = Gj.A.N(r13, r1, r6, r7)
            java.util.LinkedHashMap<java.lang.String, lk.d$b> r8 = r12.f64575h
            java.lang.String r9 = "this as java.lang.String).substring(startIndex)"
            if (r7 != r5) goto L34
            java.lang.String r6 = r13.substring(r6)
            kotlin.jvm.internal.l.f(r6, r9)
            java.lang.String r10 = lk.d.f64561X
            int r11 = r10.length()
            if (r3 != r11) goto L3d
            boolean r10 = Gj.w.E(r13, r10, r2)
            if (r10 == 0) goto L3d
            r8.remove(r6)
            return
        L34:
            java.lang.String r6 = r13.substring(r6, r7)
            java.lang.String r10 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.l.f(r6, r10)
        L3d:
            java.lang.Object r10 = r8.get(r6)
            lk.d$b r10 = (lk.d.b) r10
            if (r10 != 0) goto L4d
            lk.d$b r10 = new lk.d$b
            r10.<init>(r12, r6)
            r8.put(r6, r10)
        L4d:
            if (r7 == r5) goto Lb8
            java.lang.String r6 = lk.d.f64559V
            int r8 = r6.length()
            if (r3 != r8) goto Lb8
            boolean r6 = Gj.w.E(r13, r6, r2)
            if (r6 == 0) goto Lb8
            int r7 = r7 + r0
            java.lang.String r12 = r13.substring(r7)
            kotlin.jvm.internal.l.f(r12, r9)
            char[] r13 = new char[r0]
            r13[r2] = r1
            java.util.List r12 = Gj.A.b0(r12, r13)
            r10.f64590e = r0
            r13 = 0
            r10.f64592g = r13
            int r13 = r12.size()
            lk.d r1 = r10.f64595j
            r1.getClass()
            r1 = 2
            if (r13 != r1) goto La6
            int r13 = r12.size()     // Catch: java.lang.NumberFormatException -> L94
        L82:
            if (r2 >= r13) goto Le0
            long[] r1 = r10.f64587b     // Catch: java.lang.NumberFormatException -> L94
            java.lang.Object r3 = r12.get(r2)     // Catch: java.lang.NumberFormatException -> L94
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.NumberFormatException -> L94
            long r5 = java.lang.Long.parseLong(r3)     // Catch: java.lang.NumberFormatException -> L94
            r1[r2] = r5     // Catch: java.lang.NumberFormatException -> L94
            int r2 = r2 + r0
            goto L82
        L94:
            java.io.IOException r13 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            r13.<init>(r12)
            throw r13
        La6:
            java.io.IOException r13 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            r13.<init>(r12)
            throw r13
        Lb8:
            if (r7 != r5) goto Ld0
            java.lang.String r0 = lk.d.f64560W
            int r1 = r0.length()
            if (r3 != r1) goto Ld0
            boolean r0 = Gj.w.E(r13, r0, r2)
            if (r0 == 0) goto Ld0
            lk.d$a r13 = new lk.d$a
            r13.<init>(r12, r10)
            r10.f64592g = r13
            return
        Ld0:
            if (r7 != r5) goto Le1
            java.lang.String r12 = lk.d.f64562Y
            int r0 = r12.length()
            if (r3 != r0) goto Le1
            boolean r12 = Gj.w.E(r13, r12, r2)
            if (r12 == 0) goto Le1
        Le0:
            return
        Le1:
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r13 = r4.concat(r13)
            r12.<init>(r13)
            throw r12
        Leb:
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r13 = r4.concat(r13)
            r12.<init>(r13)
            throw r12
    }

    public final synchronized void n() throws java.io.IOException {
            r12 = this;
            r0 = 1
            r1 = 2
            monitor-enter(r12)
            wk.B r2 = r12.f64574g     // Catch: java.lang.Throwable -> Lb
            if (r2 == 0) goto Le
            r2.close()     // Catch: java.lang.Throwable -> Lb
            goto Le
        Lb:
            r0 = move-exception
            goto L12a
        Le:
            java.io.File r2 = r12.f64571d     // Catch: java.lang.Throwable -> Lb
            java.lang.String r3 = "file"
            kotlin.jvm.internal.l.g(r2, r3)     // Catch: java.lang.Throwable -> Lb
            r3 = 0
            java.util.logging.Logger r4 = wk.w.f82450a     // Catch: java.lang.Throwable -> Lb java.io.FileNotFoundException -> L28
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Lb java.io.FileNotFoundException -> L28
            r4.<init>(r2, r3)     // Catch: java.lang.Throwable -> Lb java.io.FileNotFoundException -> L28
            wk.y r5 = new wk.y     // Catch: java.lang.Throwable -> Lb java.io.FileNotFoundException -> L28
            wk.J r6 = new wk.J     // Catch: java.lang.Throwable -> Lb java.io.FileNotFoundException -> L28
            r6.<init>()     // Catch: java.lang.Throwable -> Lb java.io.FileNotFoundException -> L28
            r5.<init>(r4, r6)     // Catch: java.lang.Throwable -> Lb java.io.FileNotFoundException -> L28
            goto L40
        L28:
            java.io.File r4 = r2.getParentFile()     // Catch: java.lang.Throwable -> Lb
            r4.mkdirs()     // Catch: java.lang.Throwable -> Lb
            java.util.logging.Logger r4 = wk.w.f82450a     // Catch: java.lang.Throwable -> Lb
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Lb
            r4.<init>(r2, r3)     // Catch: java.lang.Throwable -> Lb
            wk.y r5 = new wk.y     // Catch: java.lang.Throwable -> Lb
            wk.J r2 = new wk.J     // Catch: java.lang.Throwable -> Lb
            r2.<init>()     // Catch: java.lang.Throwable -> Lb
            r5.<init>(r4, r2)     // Catch: java.lang.Throwable -> Lb
        L40:
            wk.B r2 = wk.v.a(r5)     // Catch: java.lang.Throwable -> Lb
            java.lang.String r4 = "libcore.io.DiskLruCache"
            r2.P(r4)     // Catch: java.lang.Throwable -> L97
            r4 = 10
            r2.k0(r4)     // Catch: java.lang.Throwable -> L97
            java.lang.String r5 = "1"
            r2.P(r5)     // Catch: java.lang.Throwable -> L97
            r2.k0(r4)     // Catch: java.lang.Throwable -> L97
            r5 = 201105(0x31191, float:2.81808E-40)
            long r5 = (long) r5     // Catch: java.lang.Throwable -> L97
            r2.Z(r5)     // Catch: java.lang.Throwable -> L97
            r2.k0(r4)     // Catch: java.lang.Throwable -> L97
            long r5 = (long) r1     // Catch: java.lang.Throwable -> L97
            r2.Z(r5)     // Catch: java.lang.Throwable -> L97
            r2.k0(r4)     // Catch: java.lang.Throwable -> L97
            r2.k0(r4)     // Catch: java.lang.Throwable -> L97
            java.util.LinkedHashMap<java.lang.String, lk.d$b> r5 = r12.f64575h     // Catch: java.lang.Throwable -> L97
            java.util.Collection r5 = r5.values()     // Catch: java.lang.Throwable -> L97
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L97
        L74:
            boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> L97
            if (r6 == 0) goto Lbb
            java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> L97
            lk.d$b r6 = (lk.d.b) r6     // Catch: java.lang.Throwable -> L97
            lk.d$a r7 = r6.f64592g     // Catch: java.lang.Throwable -> L97
            r8 = 32
            if (r7 == 0) goto L9a
            java.lang.String r7 = lk.d.f64560W     // Catch: java.lang.Throwable -> L97
            r2.P(r7)     // Catch: java.lang.Throwable -> L97
            r2.k0(r8)     // Catch: java.lang.Throwable -> L97
            java.lang.String r6 = r6.f64586a     // Catch: java.lang.Throwable -> L97
            r2.P(r6)     // Catch: java.lang.Throwable -> L97
            r2.k0(r4)     // Catch: java.lang.Throwable -> L97
            goto L74
        L97:
            r0 = move-exception
            goto L124
        L9a:
            java.lang.String r7 = lk.d.f64559V     // Catch: java.lang.Throwable -> L97
            r2.P(r7)     // Catch: java.lang.Throwable -> L97
            r2.k0(r8)     // Catch: java.lang.Throwable -> L97
            java.lang.String r7 = r6.f64586a     // Catch: java.lang.Throwable -> L97
            r2.P(r7)     // Catch: java.lang.Throwable -> L97
            long[] r6 = r6.f64587b     // Catch: java.lang.Throwable -> L97
            int r7 = r6.length     // Catch: java.lang.Throwable -> L97
            r9 = r3
        Lab:
            if (r9 >= r7) goto Lb7
            r10 = r6[r9]     // Catch: java.lang.Throwable -> L97
            r2.k0(r8)     // Catch: java.lang.Throwable -> L97
            r2.Z(r10)     // Catch: java.lang.Throwable -> L97
            int r9 = r9 + r0
            goto Lab
        Lb7:
            r2.k0(r4)     // Catch: java.lang.Throwable -> L97
            goto L74
        Lbb:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L97
            r2.close()     // Catch: java.lang.Throwable -> Lb
            rk.a r2 = rk.a.f75151a     // Catch: java.lang.Throwable -> Lb
            java.io.File r4 = r12.f64570c     // Catch: java.lang.Throwable -> Lb
            boolean r4 = r2.c(r4)     // Catch: java.lang.Throwable -> Lb
            if (r4 == 0) goto Ld1
            java.io.File r4 = r12.f64570c     // Catch: java.lang.Throwable -> Lb
            java.io.File r5 = r12.f64572e     // Catch: java.lang.Throwable -> Lb
            r2.d(r4, r5)     // Catch: java.lang.Throwable -> Lb
        Ld1:
            java.io.File r4 = r12.f64571d     // Catch: java.lang.Throwable -> Lb
            java.io.File r5 = r12.f64570c     // Catch: java.lang.Throwable -> Lb
            r2.d(r4, r5)     // Catch: java.lang.Throwable -> Lb
            java.io.File r4 = r12.f64572e     // Catch: java.lang.Throwable -> Lb
            r2.a(r4)     // Catch: java.lang.Throwable -> Lb
            java.io.File r2 = r12.f64570c     // Catch: java.lang.Throwable -> Lb
            java.lang.String r4 = "file"
            kotlin.jvm.internal.l.g(r2, r4)     // Catch: java.lang.Throwable -> Lb
            java.util.logging.Logger r4 = wk.w.f82450a     // Catch: java.lang.Throwable -> Lb java.io.FileNotFoundException -> Lf6
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Lb java.io.FileNotFoundException -> Lf6
            r4.<init>(r2, r0)     // Catch: java.lang.Throwable -> Lb java.io.FileNotFoundException -> Lf6
            wk.y r5 = new wk.y     // Catch: java.lang.Throwable -> Lb java.io.FileNotFoundException -> Lf6
            wk.J r6 = new wk.J     // Catch: java.lang.Throwable -> Lb java.io.FileNotFoundException -> Lf6
            r6.<init>()     // Catch: java.lang.Throwable -> Lb java.io.FileNotFoundException -> Lf6
            r5.<init>(r4, r6)     // Catch: java.lang.Throwable -> Lb java.io.FileNotFoundException -> Lf6
            goto L10e
        Lf6:
            java.io.File r4 = r2.getParentFile()     // Catch: java.lang.Throwable -> Lb
            r4.mkdirs()     // Catch: java.lang.Throwable -> Lb
            java.util.logging.Logger r4 = wk.w.f82450a     // Catch: java.lang.Throwable -> Lb
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Lb
            r4.<init>(r2, r0)     // Catch: java.lang.Throwable -> Lb
            wk.y r5 = new wk.y     // Catch: java.lang.Throwable -> Lb
            wk.J r0 = new wk.J     // Catch: java.lang.Throwable -> Lb
            r0.<init>()     // Catch: java.lang.Throwable -> Lb
            r5.<init>(r4, r0)     // Catch: java.lang.Throwable -> Lb
        L10e:
            lk.g r0 = new lk.g     // Catch: java.lang.Throwable -> Lb
            V0.g0 r2 = new V0.g0     // Catch: java.lang.Throwable -> Lb
            r2.<init>(r12, r1)     // Catch: java.lang.Throwable -> Lb
            r0.<init>(r5, r2)     // Catch: java.lang.Throwable -> Lb
            wk.B r0 = wk.v.a(r0)     // Catch: java.lang.Throwable -> Lb
            r12.f64574g = r0     // Catch: java.lang.Throwable -> Lb
            r12.f64577k = r3     // Catch: java.lang.Throwable -> Lb
            r12.f64564L = r3     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r12)
            return
        L124:
            throw r0     // Catch: java.lang.Throwable -> L125
        L125:
            r1 = move-exception
            Bd.c.g(r2, r0)     // Catch: java.lang.Throwable -> Lb
            throw r1     // Catch: java.lang.Throwable -> Lb
        L12a:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    public final void o(lk.d.b r11) throws java.io.IOException {
            r10 = this;
            java.lang.String r0 = "entry"
            kotlin.jvm.internal.l.g(r11, r0)
            boolean r0 = r10.l
            r1 = 10
            r2 = 32
            r3 = 1
            java.lang.String r4 = r11.f64586a
            if (r0 != 0) goto L34
            int r0 = r11.f64593h
            if (r0 <= 0) goto L29
            wk.B r0 = r10.f64574g
            if (r0 == 0) goto L29
            java.lang.String r5 = lk.d.f64560W
            r0.P(r5)
            r0.k0(r2)
            r0.P(r4)
            r0.k0(r1)
            r0.flush()
        L29:
            int r0 = r11.f64593h
            if (r0 > 0) goto L31
            lk.d$a r0 = r11.f64592g
            if (r0 == 0) goto L34
        L31:
            r11.f64591f = r3
            return
        L34:
            lk.d$a r0 = r11.f64592g
            if (r0 == 0) goto L3b
            r0.c()
        L3b:
            r0 = 0
        L3c:
            r5 = 2
            if (r0 >= r5) goto L75
            java.util.ArrayList r5 = r11.f64588c
            java.lang.Object r5 = r5.get(r0)
            java.io.File r5 = (java.io.File) r5
            java.lang.String r6 = "file"
            kotlin.jvm.internal.l.g(r5, r6)
            boolean r6 = r5.delete()
            if (r6 != 0) goto L65
            boolean r6 = r5.exists()
            if (r6 != 0) goto L59
            goto L65
        L59:
            java.io.IOException r10 = new java.io.IOException
            java.lang.String r11 = "failed to delete "
            java.lang.String r11 = J3.G.b(r5, r11)
            r10.<init>(r11)
            throw r10
        L65:
            long r5 = r10.f64573f
            long[] r7 = r11.f64587b
            r8 = r7[r0]
            long r5 = r5 - r8
            r10.f64573f = r5
            r5 = 0
            r7[r0] = r5
            int r0 = r0 + 1
            goto L3c
        L75:
            int r11 = r10.f64576j
            int r11 = r11 + r3
            r10.f64576j = r11
            wk.B r11 = r10.f64574g
            if (r11 == 0) goto L8c
            java.lang.String r0 = lk.d.f64561X
            r11.P(r0)
            r11.k0(r2)
            r11.P(r4)
            r11.k0(r1)
        L8c:
            java.util.LinkedHashMap<java.lang.String, lk.d$b> r11 = r10.f64575h
            r11.remove(r4)
            boolean r11 = r10.j()
            if (r11 == 0) goto L9e
            mk.c r11 = r10.f64566Q
            lk.f r10 = r10.f64567T
            mk.c.d(r11, r10)
        L9e:
            return
    }

    public final void p() throws java.io.IOException {
            r4 = this;
        L0:
            long r0 = r4.f64573f
            long r2 = r4.f64569b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L27
            java.util.LinkedHashMap<java.lang.String, lk.d$b> r0 = r4.f64575h
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            lk.d$b r1 = (lk.d.b) r1
            boolean r2 = r1.f64591f
            if (r2 != 0) goto L12
            r4.o(r1)
            goto L0
        L26:
            return
        L27:
            r0 = 0
            r4.f64563H = r0
            return
    }
}
