package E8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements p522zh.k<O7.d> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Ah.b f3265H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f3266L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Hh.i f3267M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.download.controller.DownloadService f3268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p379s8.g f3269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F8.b f3270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p379s8.a f3271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p418u8.c f3272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G8.x f3273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p436v8.b f3274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Oh.d f3275h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Oh.d f3276j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Xh.b<p454w8.c> f3277k;
    public final Xh.b l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.util.LinkedHashMap f3278x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f3279y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3280a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f3281b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f3282c = null;

        static {
                C8.h$a[] r0 = C8.h.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                C8.h$a r2 = C8.h.a.ON_QUEUE_RESTORED     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                C8.h$a r3 = C8.h.a.ON_ITEM_ADDED     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                C8.h$a r4 = C8.h.a.ON_ITEMS_ADDED     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                r4 = 4
                C8.h$a r5 = C8.h.a.ON_QUEUE_CONSUMED     // Catch: java.lang.NoSuchFieldError -> L2b
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r0[r5] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                r5 = 5
                C8.h$a r6 = C8.h.a.ON_QUEUE_CHANGED     // Catch: java.lang.NoSuchFieldError -> L34
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r0[r6] = r5     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                r6 = 6
                C8.h$a r7 = C8.h.a.ON_ITEM_REMOVED     // Catch: java.lang.NoSuchFieldError -> L3d
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r0[r7] = r6     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                r7 = 7
                C8.h$a r8 = C8.h.a.ON_QUEUE_CLEARED     // Catch: java.lang.NoSuchFieldError -> L46
                int r8 = r8.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r0[r8] = r7     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                r8 = 8
                C8.h$a r9 = C8.h.a.ON_COLLECTION_DOWNLOADING     // Catch: java.lang.NoSuchFieldError -> L50
                int r9 = r9.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r0[r9] = r8     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                r9 = 9
                C8.h$a r10 = C8.h.a.ON_COLLECTIONS_DOWNLOADING_REFRESH     // Catch: java.lang.NoSuchFieldError -> L5a
                int r10 = r10.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r0[r10] = r9     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                r10 = 10
                C8.h$a r11 = C8.h.a.ON_COLLECTION_DOWNLOADED     // Catch: java.lang.NoSuchFieldError -> L64
                int r11 = r11.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r0[r11] = r10     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                C8.h$a r11 = C8.h.a.ON_START_SANITIZER     // Catch: java.lang.NoSuchFieldError -> L6e
                int r11 = r11.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6e
                r12 = 11
                r0[r11] = r12     // Catch: java.lang.NoSuchFieldError -> L6e
            L6e:
                C8.h$a r11 = C8.h.a.ON_ITEM_PAUSED     // Catch: java.lang.NoSuchFieldError -> L78
                int r11 = r11.ordinal()     // Catch: java.lang.NoSuchFieldError -> L78
                r12 = 12
                r0[r11] = r12     // Catch: java.lang.NoSuchFieldError -> L78
            L78:
                C8.h$a r11 = C8.h.a.ON_DOWNLOAD_AUDIO_ANALYSIS     // Catch: java.lang.NoSuchFieldError -> L82
                int r11 = r11.ordinal()     // Catch: java.lang.NoSuchFieldError -> L82
                r12 = 13
                r0[r11] = r12     // Catch: java.lang.NoSuchFieldError -> L82
            L82:
                C8.h$a r11 = C8.h.a.ON_DOWNLOAD_LYRICS     // Catch: java.lang.NoSuchFieldError -> L8c
                int r11 = r11.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8c
                r12 = 14
                r0[r11] = r12     // Catch: java.lang.NoSuchFieldError -> L8c
            L8c:
                C8.h$a r11 = C8.h.a.NONE     // Catch: java.lang.NoSuchFieldError -> L96
                int r11 = r11.ordinal()     // Catch: java.lang.NoSuchFieldError -> L96
                r12 = 15
                r0[r11] = r12     // Catch: java.lang.NoSuchFieldError -> L96
            L96:
                E8.e.a.f3280a = r0
                C8.c$a[] r0 = C8.c.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                C8.c$a r11 = C8.c.a.DOWNLOAD_PREPARED     // Catch: java.lang.NoSuchFieldError -> La7
                int r11 = r11.ordinal()     // Catch: java.lang.NoSuchFieldError -> La7
                r0[r11] = r1     // Catch: java.lang.NoSuchFieldError -> La7
            La7:
                C8.c$a r11 = C8.c.a.DOWNLOADING_STARTED     // Catch: java.lang.NoSuchFieldError -> Laf
                int r11 = r11.ordinal()     // Catch: java.lang.NoSuchFieldError -> Laf
                r0[r11] = r2     // Catch: java.lang.NoSuchFieldError -> Laf
            Laf:
                C8.c$a r11 = C8.c.a.DOWNLOAD_PROGRESS     // Catch: java.lang.NoSuchFieldError -> Lb7
                int r11 = r11.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lb7
                r0[r11] = r3     // Catch: java.lang.NoSuchFieldError -> Lb7
            Lb7:
                C8.c$a r11 = C8.c.a.DOWNLOAD_COMPLETE     // Catch: java.lang.NoSuchFieldError -> Lbf
                int r11 = r11.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lbf
                r0[r11] = r4     // Catch: java.lang.NoSuchFieldError -> Lbf
            Lbf:
                C8.c$a r11 = C8.c.a.DOWNLOAD_CANCELED     // Catch: java.lang.NoSuchFieldError -> Lc7
                int r11 = r11.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc7
                r0[r11] = r5     // Catch: java.lang.NoSuchFieldError -> Lc7
            Lc7:
                C8.c$a r11 = C8.c.a.DOWNLOADS_CANCELED     // Catch: java.lang.NoSuchFieldError -> Lcf
                int r11 = r11.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lcf
                r0[r11] = r6     // Catch: java.lang.NoSuchFieldError -> Lcf
            Lcf:
                C8.c$a r11 = C8.c.a.ERROR     // Catch: java.lang.NoSuchFieldError -> Ld7
                int r11 = r11.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ld7
                r0[r11] = r7     // Catch: java.lang.NoSuchFieldError -> Ld7
            Ld7:
                C8.c$a r7 = C8.c.a.DOWNLOADS_RESTARTED     // Catch: java.lang.NoSuchFieldError -> Ldf
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ldf
                r0[r7] = r8     // Catch: java.lang.NoSuchFieldError -> Ldf
            Ldf:
                C8.c$a r7 = C8.c.a.DOWNLOADS_STOPPED     // Catch: java.lang.NoSuchFieldError -> Le7
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> Le7
                r0[r7] = r9     // Catch: java.lang.NoSuchFieldError -> Le7
            Le7:
                C8.c$a r7 = C8.c.a.DOWNLOAD_PAUSED     // Catch: java.lang.NoSuchFieldError -> Lef
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lef
                r0[r7] = r10     // Catch: java.lang.NoSuchFieldError -> Lef
            Lef:
                E8.e.a.f3281b = r0
                F8.h[] r0 = F8.h.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                F8.h r7 = F8.h.STORE_ERROR     // Catch: java.lang.NoSuchFieldError -> L100
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L100
                r0[r7] = r1     // Catch: java.lang.NoSuchFieldError -> L100
            L100:
                F8.h r1 = F8.h.RETRY_ITEM     // Catch: java.lang.NoSuchFieldError -> L108
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L108
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L108
            L108:
                F8.h r1 = F8.h.CANCEL_BATCH     // Catch: java.lang.NoSuchFieldError -> L110
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L110
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L110
            L110:
                F8.h r1 = F8.h.NETWORK_CONSTRAINT_ERROR     // Catch: java.lang.NoSuchFieldError -> L118
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L118
                r0[r1] = r4     // Catch: java.lang.NoSuchFieldError -> L118
            L118:
                F8.h r1 = F8.h.FREE_SPACE_CONSTRAINT_ERROR     // Catch: java.lang.NoSuchFieldError -> L120
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L120
                r0[r1] = r5     // Catch: java.lang.NoSuchFieldError -> L120
            L120:
                F8.h r1 = F8.h.IGNORE     // Catch: java.lang.NoSuchFieldError -> L128
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L128
                r0[r1] = r6     // Catch: java.lang.NoSuchFieldError -> L128
            L128:
                E8.e.a.f3282c = r0
                return
        }
    }

    public e(com.apple.android.music.download.controller.DownloadService r2, p379s8.g r3, G8.b r4, com.apple.android.music.library3.librarypin.j r5, F8.b r6, p379s8.a r7, p418u8.c r8) {
            r1 = this;
            java.lang.String r5 = "errorHandler"
            kotlin.jvm.internal.l.g(r7, r5)
            r1.<init>()
            r1.f3268a = r2
            r1.f3269b = r3
            r1.f3270c = r6
            r1.f3271d = r7
            r1.f3272e = r8
            G8.x r3 = new G8.x
            java.lang.Object r4 = r4.f5086a
            java.lang.String r4 = (java.lang.String) r4
            r3.<init>(r2, r4)
            r1.f3273f = r3
            v8.b r2 = new v8.b
            r2.<init>()
            r1.f3274g = r2
            r4 = 5
            java.util.concurrent.ExecutorService r4 = java.util.concurrent.Executors.newFixedThreadPool(r4)
            Oh.o r5 = Wh.a.f25060a
            Oh.d r5 = new Oh.d
            r5.<init>(r4)
            r1.f3275h = r5
            java.util.concurrent.ExecutorService r4 = java.util.concurrent.Executors.newSingleThreadExecutor()
            Oh.d r5 = new Oh.d
            r5.<init>(r4)
            r1.f3276j = r5
            Xh.b r4 = new Xh.b
            r4.<init>()
            r1.f3277k = r4
            Xh.b r6 = new Xh.b
            r6.<init>()
            r1.l = r6
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            r1.f3278x = r6
            java.util.concurrent.atomic.AtomicBoolean r6 = new java.util.concurrent.atomic.AtomicBoolean
            r8 = 0
            r6.<init>(r8)
            r1.f3279y = r6
            Xh.b r6 = r3.f5128a
            Kh.p r6 = r6.i(r5)
            E8.c r8 = new E8.c
            r8.<init>(r1)
            lh.f r0 = new lh.f
            r0.<init>(r1)
            r6.j(r8, r0)
            Xh.b r6 = r2.f77575e
            Kh.p r5 = r6.i(r5)
            E8.d r6 = new E8.d
            r6.<init>(r1)
            Ak.s r8 = new Ak.s
            r8.<init>(r1)
            r5.j(r6, r8)
            Oh.d r1 = r2.f77576f
            Kh.p r1 = r4.i(r1)
            r1.d(r2)
            r3.f5131d = r7
            r2.f77579j = r7
            return
    }

    @Override // p522zh.k
    public final void a(Ah.b r2) {
            r1 = this;
            java.lang.String r0 = "disposable"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.f3265H = r2
            return
    }

    @Override // p522zh.k
    public final void b() {
            r1 = this;
            Ah.b r0 = r1.f3265H
            if (r0 == 0) goto L7
            r0.dispose()
        L7:
            r0 = 0
            r1.f3265H = r0
            return
    }

    @Override // p522zh.k
    public final void c(O7.d r4) {
            r3 = this;
            O7.d r4 = (O7.d) r4
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.f14783a
            r1 = 2
            r2 = 0
            if (r0 == r1) goto L1b
            r4 = 4
            if (r0 == r4) goto L11
            return
        L11:
            Ah.b r4 = r3.f3265H
            if (r4 == 0) goto L18
            r4.dispose()
        L18:
            r3.f3265H = r2
            return
        L1b:
            int r0 = r4.f14784b
            if (r0 <= 0) goto L29
            O7.g r3 = O7.g.c()
            java.util.List<v6.a$a> r4 = r4.f14785c
            r3.d(r4)
            return
        L29:
            Ah.b r4 = r3.f3265H
            if (r4 == 0) goto L30
            r4.dispose()
        L30:
            r3.f3265H = r2
            return
    }

    public final void d() {
            r11 = this;
            v8.b r0 = r11.f3274g
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.f77578h
            r0.get()
            v8.b r0 = r11.f3274g
            r0.f()
            java.util.LinkedHashMap r0 = r11.f3278x
            r0.size()
        L11:
            v8.b r0 = r11.f3274g
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.f77578h
            boolean r0 = r0.get()
            if (r0 != 0) goto L136
            v8.b r0 = r11.f3274g
            int r0 = r0.f()
            r1 = 5
            if (r0 >= r1) goto L136
            java.util.LinkedHashMap r0 = r11.f3278x
            int r0 = r0.size()
            if (r0 >= r1) goto L136
            G8.x r1 = r11.f3273f
            monitor-enter(r1)
            android.database.Cursor r0 = r1.f5130c     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L3b
            r0.getPosition()     // Catch: java.lang.Throwable -> L37
            goto L3b
        L37:
            r0 = move-exception
            r11 = r0
            goto L134
        L3b:
            android.database.Cursor r0 = r1.f5130c     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L42
            r0.getCount()     // Catch: java.lang.Throwable -> L37
        L42:
            android.database.Cursor r0 = r1.f5130c     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L4f
            boolean r0 = r0.moveToNext()     // Catch: java.lang.Throwable -> L37
            if (r0 != 0) goto L4f
            r0 = 0
        L4d:
            r6 = r0
            goto L58
        L4f:
            android.database.Cursor r0 = r1.f5130c     // Catch: java.lang.Throwable -> L37
            H8.b r0 = G.b.g(r0)     // Catch: java.lang.Throwable -> L37
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L37
            goto L4d
        L58:
            monitor-exit(r1)
            if (r6 == 0) goto L5e
            r6.getAssetUrl()
        L5e:
            java.util.Objects.toString(r6)
            if (r6 == 0) goto L136
            G8.A r0 = G8.A.PAUSED
            int r0 = r0.a()
            int r1 = r6.f6187j
            if (r1 != r0) goto L6f
            goto L136
        L6f:
            java.util.LinkedHashMap r0 = r11.f3278x
            long r1 = r6.f6179a
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L7e
            goto L11
        L7e:
            v8.b r0 = r11.f3274g
            boolean r0 = r0.h(r6)
            if (r0 == 0) goto L87
            goto L11
        L87:
            s8.g r0 = r11.f3269b
            t8.b r1 = new t8.b
            r1.<init>(r6)
            C8.d r2 = r0.f75473a
            r2.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            monitor-enter(r2)
            java.util.HashMap<t8.b, C8.d$b> r0 = r2.f1926a     // Catch: java.lang.Throwable -> Lc7
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> Lc7
            C8.d$b r0 = (C8.d.b) r0     // Catch: java.lang.Throwable -> Lc7
            if (r0 == 0) goto La5
            r0.f1935g = r3     // Catch: java.lang.Throwable -> Lc7
            goto Lca
        La5:
            long r7 = r2.f1928c     // Catch: java.lang.Throwable -> Lc7
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 == 0) goto Lca
            C8.d$b r0 = new C8.d$b     // Catch: java.lang.Throwable -> Lc7
            r0.<init>()     // Catch: java.lang.Throwable -> Lc7
            java.util.HashMap<t8.b, C8.d$b> r5 = r2.f1926a     // Catch: java.lang.Throwable -> Lc7
            r5.put(r1, r0)     // Catch: java.lang.Throwable -> Lc7
            long r7 = r2.f1928c     // Catch: java.lang.Throwable -> Lc7
            r0.f1933e = r7     // Catch: java.lang.Throwable -> Lc7
            r0.f1934f = r7     // Catch: java.lang.Throwable -> Lc7
            C8.d$c r1 = C8.d.c.USER_INITIATED     // Catch: java.lang.Throwable -> Lc7
            r0.f1929a = r1     // Catch: java.lang.Throwable -> Lc7
            r0.f1935g = r3     // Catch: java.lang.Throwable -> Lc7
            goto Lca
        Lc7:
            r0 = move-exception
            r11 = r0
            goto L132
        Lca:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc7
            monitor-exit(r2)
            v8.b r0 = r11.f3274g
            r0.f()
            F8.b r4 = r11.f3270c
            com.apple.android.music.download.controller.DownloadService r5 = r11.f3268a
            s8.a r7 = r11.f3271d
            u8.c r8 = r11.f3272e
            java.lang.String r0 = "errorHandler"
            kotlin.jvm.internal.l.g(r7, r0)
            Mh.k r0 = p522zh.m.g(r6)
            F8.c r3 = new F8.c
            r3.<init>(r4, r5, r6, r7, r8)
            Mh.a r1 = new Mh.a
            r1.<init>(r3)
            C2.c r2 = new C2.c
            r3 = 1
            r2.<init>(r7, r3)
            zh.m r0 = p522zh.m.m(r0, r1, r2)
            Oh.d r1 = r11.f3275h
            Mh.o r0 = r0.l(r1)
            Oh.d r1 = r11.f3276j
            Mh.m r0 = r0.i(r1)
            E8.b r1 = new E8.b
            r1.<init>(r6)
            Mh.d r2 = new Mh.d
            r2.<init>(r0, r1)
            E8.g r0 = new E8.g
            r0.<init>(r11)
            E8.h r1 = new E8.h
            r1.<init>(r11, r6)
            Hh.f r0 = r2.j(r0, r1)
            long r1 = r6.f6179a
            monitor-enter(r11)
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L12f
            java.util.LinkedHashMap r2 = r11.f3278x     // Catch: java.lang.Throwable -> L12f
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> L12f
            monitor-exit(r11)
            java.util.LinkedHashMap r0 = r11.f3278x
            r0.size()
            goto L11
        L12f:
            r0 = move-exception
            monitor-exit(r11)
            throw r0
        L132:
            monitor-exit(r2)
            throw r11
        L134:
            monitor-exit(r1)
            throw r11
        L136:
            return
    }

    public final void e() {
            r4 = this;
            java.util.LinkedHashMap r0 = r4.f3278x
            monitor-enter(r0)
            java.util.LinkedHashMap r1 = r4.f3278x     // Catch: java.lang.Throwable -> L2f
            r1.size()     // Catch: java.lang.Throwable -> L2f
            java.util.LinkedHashMap r1 = r4.f3278x     // Catch: java.lang.Throwable -> L2f
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L2f
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L2f
        L12:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L31
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L2f
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Throwable -> L2f
            java.util.Objects.toString(r3)     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L2f
            Ah.b r2 = (Ah.b) r2     // Catch: java.lang.Throwable -> L2f
            r2.dispose()     // Catch: java.lang.Throwable -> L2f
            goto L12
        L2f:
            r4 = move-exception
            goto L3a
        L31:
            java.util.LinkedHashMap r4 = r4.f3278x     // Catch: java.lang.Throwable -> L2f
            r4.clear()     // Catch: java.lang.Throwable -> L2f
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r0)
            return
        L3a:
            monitor-exit(r0)
            throw r4
    }

    public final void f(C8.c r13) {
            r12 = this;
            r0 = 0
            C8.c$a r1 = r13.f1924a
            java.util.Objects.toString(r1)
            E8.a r1 = new E8.a
            r1.<init>(r12, r0)
            int[] r2 = E8.e.a.f3281b
            C8.c$a r3 = r13.f1924a
            int r3 = r3.ordinal()
            r2 = r2[r3]
            java.util.concurrent.atomic.AtomicBoolean r3 = r12.f3279y
            G8.x r4 = r12.f3273f
            java.lang.String r5 = ""
            s8.g r6 = r12.f3269b
            H8.b r7 = r13.f1925b
            r8 = 1
            r9 = 0
            r10 = 0
            switch(r2) {
                case 1: goto L21b;
                case 2: goto L1d7;
                case 3: goto L1b4;
                case 4: goto L88;
                case 5: goto L6e;
                case 6: goto L6a;
                case 7: goto L63;
                case 8: goto L44;
                case 9: goto L27;
                default: goto L26;
            }
        L26:
            goto L43
        L27:
            r1.invoke(r13)
            r3.set(r8)
            Ih.e$b r12 = r6.f75475c
            Eh.e r12 = r12.f7689b
            boolean r12 = r12.e()
            if (r12 != 0) goto L43
            Ih.e$b r12 = r6.f75475c
            w2.b r13 = new w2.b
            t8.d r0 = p398t8.d.SERVICE_PAUSED
            r13.<init>(r9, r0)
            r12.c(r13)
        L43:
            return
        L44:
            if (r7 == 0) goto L48
            long r10 = r7.f6179a
        L48:
            if (r7 == 0) goto L52
            java.lang.String r12 = r7.getId()
            if (r12 != 0) goto L51
            goto L52
        L51:
            r5 = r12
        L52:
            r1.invoke(r13)
            t8.b r12 = new t8.b
            r12.<init>(r5, r10)
            C8.d r13 = r6.f75473a
            r13.a(r12)
            r3.set(r0)
            return
        L63:
            r1.invoke(r13)
            r4.i(r13)
            return
        L6a:
            r1.invoke(r13)
            return
        L6e:
            if (r7 == 0) goto L72
            long r10 = r7.f6179a
        L72:
            if (r7 == 0) goto L7c
            java.lang.String r12 = r7.getId()
            if (r12 != 0) goto L7b
            goto L7c
        L7b:
            r5 = r12
        L7c:
            t8.b r12 = new t8.b
            r12.<init>(r5, r10)
            r6.c(r12)
            r1.invoke(r13)
            return
        L88:
            if (r7 == 0) goto L8c
            long r10 = r7.f6179a
        L8c:
            if (r7 == 0) goto L96
            java.lang.String r0 = r7.getId()
            if (r0 != 0) goto L95
            goto L96
        L95:
            r5 = r0
        L96:
            boolean r0 = r13 instanceof C8.a
            if (r0 == 0) goto L9e
            r0 = r13
            C8.a r0 = (C8.a) r0
            goto L9f
        L9e:
            r0 = r9
        L9f:
            if (r0 == 0) goto La4
            com.apple.android.music.playback.model.AudioQuality r0 = r0.f1923c
            goto La5
        La4:
            r0 = r9
        La5:
            java.util.Objects.toString(r0)
            r4.i(r13)
            t8.b r0 = new t8.b
            r0.<init>(r5, r10)
            Ih.e$b r2 = r6.f75475c
            Eh.e r2 = r2.f7689b
            boolean r2 = r2.e()
            if (r2 != 0) goto L1ad
            t8.d r2 = p398t8.d.COMPLETE
            r6.f(r0, r2)
            monitor-enter(r6)
            int r2 = r6.f75484m     // Catch: java.lang.Throwable -> L1aa
            int r2 = r2 - r8
            r6.f75484m = r2     // Catch: java.lang.Throwable -> L1aa
            Ih.e$b r2 = r6.f75475c     // Catch: java.lang.Throwable -> L1aa
            w2.b r3 = new w2.b     // Catch: java.lang.Throwable -> L1aa
            t8.d r4 = p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE     // Catch: java.lang.Throwable -> L1aa
            r3.<init>(r9, r4)     // Catch: java.lang.Throwable -> L1aa
            r2.c(r3)     // Catch: java.lang.Throwable -> L1aa
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1aa
            Ih.e$b r2 = r6.f75475c
            w2.b r3 = new w2.b
            r3.<init>(r9, r4)
            r2.c(r3)
            F.a r2 = r6.f75482j
            java.lang.String r3 = r0.getId()
            r2.remove(r3)
            C8.d r2 = r6.f75473a
            r2.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            monitor-enter(r2)
            java.util.HashMap<t8.b, C8.d$b> r5 = r2.f1926a     // Catch: java.lang.Throwable -> L1a7
            java.lang.Object r5 = r5.get(r0)     // Catch: java.lang.Throwable -> L1a7
            C8.d$b r5 = (C8.d.b) r5     // Catch: java.lang.Throwable -> L1a7
            if (r5 == 0) goto Lfb
            r5.f1938j = r3     // Catch: java.lang.Throwable -> L1a7
        Lfb:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1a7
            monitor-exit(r2)
            Ih.e$b r2 = r6.f75477e
            w2.b r3 = new w2.b
            C8.d r4 = r6.f75473a
            r4.getClass()
            monitor-enter(r4)
            java.util.HashMap r5 = new java.util.HashMap     // Catch: java.lang.Throwable -> L12f
            r5.<init>()     // Catch: java.lang.Throwable -> L12f
            java.util.HashMap<t8.b, C8.d$b> r6 = r4.f1926a     // Catch: java.lang.Throwable -> L12f
            java.lang.Object r6 = r6.get(r0)     // Catch: java.lang.Throwable -> L12f
            C8.d$b r6 = (C8.d.b) r6     // Catch: java.lang.Throwable -> L12f
            if (r6 != 0) goto L11a
            monitor-exit(r4)
            goto L19e
        L11a:
            java.util.HashMap<t8.b, C8.d$b> r7 = r4.f1926a     // Catch: java.lang.Throwable -> L12f
            r7.remove(r0)     // Catch: java.lang.Throwable -> L12f
            C8.d.c(r6, r5)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            C8.d.b(r6, r5)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            java.lang.String r7 = r6.f1932d     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            if (r7 == 0) goto L133
            java.lang.String r8 = "asset-quality"
            r5.put(r8, r7)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            goto L133
        L12f:
            r12 = move-exception
            goto L1a5
        L131:
            r6 = move-exception
            goto L197
        L133:
            long r7 = r6.f1931c     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            r9 = -1
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r9 == 0) goto L144
            java.lang.String r9 = "asset-size"
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            r5.put(r9, r7)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
        L144:
            long r7 = r6.f1933e     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r9 == 0) goto L193
            java.lang.String r9 = "enqueue-ms"
            long r10 = r6.f1934f     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            long r10 = r10 - r7
            java.lang.Long r7 = java.lang.Long.valueOf(r10)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            r5.put(r9, r7)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            java.lang.String r7 = "prepare-started-ms"
            long r8 = r6.f1935g     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            long r10 = r6.f1933e     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            long r8 = r8 - r10
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            r5.put(r7, r8)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            java.lang.String r7 = "prepare-completed-ms"
            long r8 = r6.f1936h     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            long r10 = r6.f1933e     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            long r8 = r8 - r10
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            r5.put(r7, r8)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            java.lang.String r7 = "download-started-ms"
            long r8 = r6.f1937i     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            long r10 = r6.f1933e     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            long r8 = r8 - r10
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            r5.put(r7, r8)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            java.lang.String r7 = "download-complete-ms"
            long r8 = r6.f1938j     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            long r10 = r6.f1933e     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            long r8 = r8 - r10
            java.lang.Long r6 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            r5.put(r7, r6)     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
        L193:
            r5.toString()     // Catch: java.lang.Throwable -> L12f java.lang.Exception -> L131
            goto L19a
        L197:
            r6.toString()     // Catch: java.lang.Throwable -> L12f
        L19a:
            r5.toString()     // Catch: java.lang.Throwable -> L12f
            monitor-exit(r4)
        L19e:
            r3.<init>(r0, r5)
            r2.c(r3)
            goto L1ad
        L1a5:
            monitor-exit(r4)
            throw r12
        L1a7:
            r12 = move-exception
            monitor-exit(r2)
            throw r12
        L1aa:
            r12 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1aa
            throw r12
        L1ad:
            r1.invoke(r13)
            r12.d()
            return
        L1b4:
            r12 = r13
            C8.g r12 = (C8.g) r12
            H8.b r0 = r12.f1925b
            if (r0 == 0) goto L1bd
            long r10 = r0.f6179a
        L1bd:
            r4.i(r13)
            java.lang.String r0 = java.lang.String.valueOf(r10)
            double r2 = r12.f1944e
            float r12 = (float) r2
            if (r0 != 0) goto L1ca
            goto L1d3
        L1ca:
            F.a r2 = r6.f75482j
            java.lang.Float r12 = java.lang.Float.valueOf(r12)
            r2.put(r0, r12)
        L1d3:
            r1.invoke(r13)
            return
        L1d7:
            if (r7 == 0) goto L1db
            long r10 = r7.f6179a
        L1db:
            if (r7 == 0) goto L1e5
            java.lang.String r12 = r7.getId()
            if (r12 != 0) goto L1e4
            goto L1e5
        L1e4:
            r5 = r12
        L1e5:
            r4.i(r13)
            t8.b r12 = new t8.b
            r12.<init>(r5, r10)
            Ih.e$b r0 = r6.f75475c
            Eh.e r0 = r0.f7689b
            boolean r0 = r0.e()
            if (r0 != 0) goto L217
            t8.d r0 = r6.f75483k
            t8.d r2 = p398t8.d.SERVICE_CONNECTED
            if (r0 != r2) goto L20d
            t8.d r0 = p398t8.d.SERVICE_DOWNLOADING
            r6.f75483k = r0
            Ih.e$b r0 = r6.f75475c
            w2.b r2 = new w2.b
            t8.d r3 = p398t8.d.SERVICE_DOWNLOAD_START
            r2.<init>(r9, r3)
            r0.c(r2)
        L20d:
            t8.d r0 = p398t8.d.START
            r6.f(r12, r0)
            C8.d r0 = r6.f75473a
            r0.a(r12)
        L217:
            r1.invoke(r13)
            return
        L21b:
            r12 = r13
            C8.f r12 = (C8.f) r12
            H8.b r2 = r12.f1925b
            if (r2 == 0) goto L224
            long r10 = r2.f6179a
        L224:
            if (r2 == 0) goto L22e
            java.lang.String r2 = r2.getId()
            if (r2 != 0) goto L22d
            goto L22e
        L22d:
            r5 = r2
        L22e:
            java.util.ArrayList r12 = r12.f1941c
            r12.size()
            r4.i(r13)
            t8.b r12 = new t8.b
            r12.<init>(r5, r10)
            Ih.e$b r2 = r6.f75475c
            Eh.e r2 = r2.f7689b
            boolean r2 = r2.e()
            if (r2 != 0) goto L2db
            Ih.e$b r2 = r6.f75475c
            w2.b r3 = new w2.b
            t8.d r4 = p398t8.d.REQUEST_RECEIVED
            r3.<init>(r12, r4)
            r2.c(r3)
            C8.d r2 = r6.f75473a
            r2.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            monitor-enter(r2)
            r5 = r13
            C8.f r5 = (C8.f) r5     // Catch: java.lang.Throwable -> L273
            java.util.ArrayList r6 = r5.f1941c     // Catch: java.lang.Throwable -> L273
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Throwable -> L273
            if (r6 != 0) goto L2d5
            java.util.ArrayList r5 = r5.f1941c     // Catch: java.lang.Throwable -> L273
            java.lang.Object r0 = r5.get(r0)     // Catch: java.lang.Throwable -> L273
            boolean r5 = r0 instanceof p514z8.d     // Catch: java.lang.Throwable -> L273
            if (r5 == 0) goto L276
            z8.d r0 = (p514z8.d) r0     // Catch: java.lang.Throwable -> L273
            goto L277
        L273:
            r12 = move-exception
            goto L2d9
        L276:
            r0 = r9
        L277:
            if (r0 == 0) goto L27c
            z8.a r0 = r0.f87267y     // Catch: java.lang.Throwable -> L273
            goto L27d
        L27c:
            r0 = r9
        L27d:
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L273
            java.util.HashMap<t8.b, C8.d$b> r5 = r2.f1926a     // Catch: java.lang.Throwable -> L273
            java.lang.Object r12 = r5.get(r12)     // Catch: java.lang.Throwable -> L273
            C8.d$b r12 = (C8.d.b) r12     // Catch: java.lang.Throwable -> L273
            if (r12 == 0) goto L28c
            r12.f1936h = r3     // Catch: java.lang.Throwable -> L273
        L28c:
            if (r12 == 0) goto L292
            long r3 = r0.f87254h     // Catch: java.lang.Throwable -> L273
            r12.f1931c = r3     // Catch: java.lang.Throwable -> L273
        L292:
            if (r12 == 0) goto L298
            java.lang.String r0 = r0.f87257k     // Catch: java.lang.Throwable -> L273
            r12.f1932d = r0     // Catch: java.lang.Throwable -> L273
        L298:
            H8.b r0 = r13.f1925b     // Catch: java.lang.Throwable -> L273
            if (r0 == 0) goto L2a4
            int r0 = r0.getPlaybackEndpointType()     // Catch: java.lang.Throwable -> L273
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L273
        L2a4:
            if (r9 != 0) goto L2a7
            goto L2b4
        L2a7:
            int r0 = r9.intValue()     // Catch: java.lang.Throwable -> L273
            if (r0 != r8) goto L2b4
            if (r12 == 0) goto L2d5
            C8.d$a r0 = C8.d.a.PURCHASED     // Catch: java.lang.Throwable -> L273
            r12.f1930b = r0     // Catch: java.lang.Throwable -> L273
            goto L2d5
        L2b4:
            if (r9 != 0) goto L2b7
            goto L2c5
        L2b7:
            int r0 = r9.intValue()     // Catch: java.lang.Throwable -> L273
            r3 = 2
            if (r0 != r3) goto L2c5
            if (r12 == 0) goto L2d5
            C8.d$a r0 = C8.d.a.UPLOADED     // Catch: java.lang.Throwable -> L273
            r12.f1930b = r0     // Catch: java.lang.Throwable -> L273
            goto L2d5
        L2c5:
            if (r9 != 0) goto L2c8
            goto L2d5
        L2c8:
            int r0 = r9.intValue()     // Catch: java.lang.Throwable -> L273
            r3 = 3
            if (r0 != r3) goto L2d5
            if (r12 == 0) goto L2d5
            C8.d$a r0 = C8.d.a.CATALOG     // Catch: java.lang.Throwable -> L273
            r12.f1930b = r0     // Catch: java.lang.Throwable -> L273
        L2d5:
            kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L273
            monitor-exit(r2)
            goto L2db
        L2d9:
            monitor-exit(r2)
            throw r12
        L2db:
            r1.invoke(r13)
            return
    }

    public final void g(boolean r9) {
            r8 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.f3279y
            java.util.Objects.toString(r0)
            boolean r1 = r0.get()
            if (r1 == 0) goto L17
            w8.g r1 = new w8.g
            w8.c$a r2 = w8.c.a.START
            r1.<init>(r2)
            Xh.b<w8.c> r2 = r8.f3277k
            r2.c(r1)
        L17:
            G8.x r1 = r8.f3273f
            java.util.ArrayList r2 = r1.b()
            s8.g r8 = r8.f3269b
            Ih.e$b r3 = r8.f75475c
            Eh.e r3 = r3.f7689b
            boolean r3 = r3.e()
            if (r3 != 0) goto L4c
            java.util.Iterator r2 = r2.iterator()
        L2d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L4c
            java.lang.Object r3 = r2.next()
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            t8.b r4 = new t8.b
            java.lang.String r5 = r3.getId()
            long r6 = r3.getPersistentId()
            r4.<init>(r5, r6)
            t8.d r3 = p398t8.d.IDLE
            r8.f(r4, r3)
            goto L2d
        L4c:
            C8.d r8 = r8.f75473a
            r8.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            monitor-enter(r8)
            r8.f1928c = r2     // Catch: java.lang.Throwable -> L80
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L80
            monitor-exit(r8)
            r1.getClass()
            G8.u r8 = new G8.u
            r8.<init>(r1, r9)
            Mh.j r2 = new Mh.j
            r2.<init>(r8)
            java.util.concurrent.ExecutorService r8 = r1.f5129b
            Oh.o r1 = Wh.a.f25060a
            Oh.d r1 = new Oh.d
            r1.<init>(r8)
            Mh.o r8 = r2.l(r1)
            G8.y<T> r1 = G8.y.f5143a
            G8.z<T> r2 = G8.z.f5144a
            r8.j(r1, r2)
            r0.set(r9)
            return
        L80:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
    }

    public final void h() {
            r2 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r2.f3279y
            boolean r0 = r0.get()
            if (r0 != 0) goto L14
            w8.h r0 = new w8.h
            w8.c$a r1 = w8.c.a.STOP
            r0.<init>(r1)
            Xh.b<w8.c> r2 = r2.f3277k
            r2.c(r0)
        L14:
            return
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            Ah.b r2 = r1.f3265H
            if (r2 == 0) goto Lc
            r2.dispose()
        Lc:
            r2 = 0
            r1.f3265H = r2
            return
    }
}
