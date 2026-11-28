package p008a6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements java.io.Closeable, java.io.Flushable {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final Gj.n f28780Q = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f28781H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f28782L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final p008a6.c f28783M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk.z f28784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wk.z f28786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wk.z f28787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wk.z f28788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.LinkedHashMap<java.lang.String, p008a6.b.C0331b> f28789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Uj.C2505d f28790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f28791h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28792j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public wk.B f28793k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f28794x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f28795y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p008a6.b.C0331b f28796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f28797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f28798c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p008a6.b f28799d;

        public a(p008a6.b r1, p008a6.b.C0331b r2) {
                r0 = this;
                r0.<init>()
                r0.f28799d = r1
                r0.f28796a = r2
                r1.getClass()
                r1 = 2
                boolean[] r1 = new boolean[r1]
                r0.f28798c = r1
                return
        }

        public final void a(boolean r3) {
                r2 = this;
                a6.b r0 = r2.f28799d
                monitor-enter(r0)
                boolean r1 = r2.f28797b     // Catch: java.lang.Throwable -> L15
                if (r1 != 0) goto L1e
                a6.b$b r1 = r2.f28796a     // Catch: java.lang.Throwable -> L15
                a6.b$a r1 = r1.f28806g     // Catch: java.lang.Throwable -> L15
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)     // Catch: java.lang.Throwable -> L15
                if (r1 == 0) goto L17
                p008a6.b.a(r0, r2, r3)     // Catch: java.lang.Throwable -> L15
                goto L17
            L15:
                r2 = move-exception
                goto L26
            L17:
                r3 = 1
                r2.f28797b = r3     // Catch: java.lang.Throwable -> L15
                kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L15
                monitor-exit(r0)
                return
            L1e:
                java.lang.String r2 = "editor is closed"
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L15
                r3.<init>(r2)     // Catch: java.lang.Throwable -> L15
                throw r3     // Catch: java.lang.Throwable -> L15
            L26:
                monitor-exit(r0)
                throw r2
        }

        public final wk.z b(int r4) {
                r3 = this;
                a6.b r0 = r3.f28799d
                monitor-enter(r0)
                boolean r1 = r3.f28797b     // Catch: java.lang.Throwable -> L2a
                if (r1 != 0) goto L2c
                boolean[] r1 = r3.f28798c     // Catch: java.lang.Throwable -> L2a
                r2 = 1
                r1[r4] = r2     // Catch: java.lang.Throwable -> L2a
                a6.b$b r3 = r3.f28796a     // Catch: java.lang.Throwable -> L2a
                java.util.ArrayList<wk.z> r3 = r3.f28803d     // Catch: java.lang.Throwable -> L2a
                java.lang.Object r3 = r3.get(r4)     // Catch: java.lang.Throwable -> L2a
                a6.c r4 = r0.f28783M     // Catch: java.lang.Throwable -> L2a
                r1 = r3
                wk.z r1 = (wk.z) r1     // Catch: java.lang.Throwable -> L2a
                boolean r2 = r4.c(r1)     // Catch: java.lang.Throwable -> L2a
                if (r2 != 0) goto L26
                wk.G r4 = r4.h(r1)     // Catch: java.lang.Throwable -> L2a
                p276n6.g.a(r4)     // Catch: java.lang.Throwable -> L2a
            L26:
                wk.z r3 = (wk.z) r3     // Catch: java.lang.Throwable -> L2a
                monitor-exit(r0)
                return r3
            L2a:
                r3 = move-exception
                goto L34
            L2c:
                java.lang.String r3 = "editor is closed"
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2a
                r4.<init>(r3)     // Catch: java.lang.Throwable -> L2a
                throw r4     // Catch: java.lang.Throwable -> L2a
            L34:
                monitor-exit(r0)
                throw r3
        }
    }

    /* JADX INFO: renamed from: a6.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0331b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f28800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f28801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList<wk.z> f28802c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.ArrayList<wk.z> f28803d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f28804e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f28805f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public a6.b.a f28806g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f28807h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ p008a6.b f28808i;

        public C0331b(p008a6.b r6, java.lang.String r7) {
                r5 = this;
                r5.<init>()
                r5.f28808i = r6
                r5.f28800a = r7
                r6.getClass()
                r0 = 2
                long[] r1 = new long[r0]
                r5.f28801b = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r6.getClass()
                r1.<init>(r0)
                r5.f28802c = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r6.getClass()
                r1.<init>(r0)
                r5.f28803d = r1
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r7)
                r7 = 46
                r1.append(r7)
                int r7 = r1.length()
                r6.getClass()
                r6 = 0
            L35:
                if (r6 >= r0) goto L67
                r1.append(r6)
                java.util.ArrayList<wk.z> r2 = r5.f28802c
                a6.b r3 = r5.f28808i
                wk.z r3 = r3.f28784a
                java.lang.String r4 = r1.toString()
                wk.z r3 = r3.n(r4)
                r2.add(r3)
                java.lang.String r2 = ".tmp"
                r1.append(r2)
                java.util.ArrayList<wk.z> r2 = r5.f28803d
                a6.b r3 = r5.f28808i
                wk.z r3 = r3.f28784a
                java.lang.String r4 = r1.toString()
                wk.z r3 = r3.n(r4)
                r2.add(r3)
                r1.setLength(r7)
                int r6 = r6 + 1
                goto L35
            L67:
                return
        }

        public final a6.b.c a() {
                r7 = this;
                boolean r0 = r7.f28804e
                r1 = 0
                if (r0 != 0) goto L6
                goto L3b
            L6:
                a6.b$a r0 = r7.f28806g
                if (r0 != 0) goto L3b
                boolean r0 = r7.f28805f
                if (r0 == 0) goto Lf
                goto L3b
            Lf:
                java.util.ArrayList<wk.z> r0 = r7.f28802c
                int r2 = r0.size()
                r3 = 0
            L16:
                a6.b r4 = r7.f28808i
                if (r3 >= r2) goto L2f
                java.lang.Object r5 = r0.get(r3)
                wk.z r5 = (wk.z) r5
                a6.c r6 = r4.f28783M
                boolean r5 = r6.c(r5)
                if (r5 != 0) goto L2c
                r4.n(r7)     // Catch: java.io.IOException -> L3b
                return r1
            L2c:
                int r3 = r3 + 1
                goto L16
            L2f:
                int r0 = r7.f28807h
                int r0 = r0 + 1
                r7.f28807h = r0
                a6.b$c r0 = new a6.b$c
                r0.<init>(r4, r7)
                return r0
            L3b:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements java.io.Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p008a6.b.C0331b f28809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f28810b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p008a6.b f28811c;

        public c(p008a6.b r1, p008a6.b.C0331b r2) {
                r0 = this;
                r0.<init>()
                r0.f28811c = r1
                r0.f28809a = r2
                return
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
                r2 = this;
                boolean r0 = r2.f28810b
                if (r0 != 0) goto L24
                r0 = 1
                r2.f28810b = r0
                a6.b r0 = r2.f28811c
                monitor-enter(r0)
                a6.b$b r2 = r2.f28809a     // Catch: java.lang.Throwable -> L21
                int r1 = r2.f28807h     // Catch: java.lang.Throwable -> L21
                int r1 = r1 + (-1)
                r2.f28807h = r1     // Catch: java.lang.Throwable -> L21
                if (r1 != 0) goto L1d
                boolean r1 = r2.f28805f     // Catch: java.lang.Throwable -> L21
                if (r1 == 0) goto L1d
                Gj.n r1 = p008a6.b.f28780Q     // Catch: java.lang.Throwable -> L21
                r0.n(r2)     // Catch: java.lang.Throwable -> L21
            L1d:
                kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L21
                monitor-exit(r0)
                return
            L21:
                r2 = move-exception
                monitor-exit(r0)
                throw r2
            L24:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "coil.disk.DiskLruCache$launchCleanup$1", f = "DiskLruCache.kt", l = {}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p008a6.b f28812a;

        public d(p008a6.b r1, kotlin.coroutines.Continuation<? super a6.b.d> r2) {
                r0 = this;
                r0.f28812a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                a6.b$d r1 = new a6.b$d
                a6.b r0 = r0.f28812a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                a6.b$d r0 = (a6.b.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                a6.b r2 = r2.f28812a
                monitor-enter(r2)
                boolean r3 = r2.f28794x     // Catch: java.lang.Throwable -> L38
                if (r3 == 0) goto L3a
                boolean r3 = r2.f28795y     // Catch: java.lang.Throwable -> L38
                if (r3 == 0) goto L11
                goto L3a
            L11:
                r3 = 1
                r2.o()     // Catch: java.io.IOException -> L16 java.lang.Throwable -> L38
                goto L18
            L16:
                r2.f28781H = r3     // Catch: java.lang.Throwable -> L38
            L18:
                int r0 = r2.f28792j     // Catch: java.io.IOException -> L27 java.lang.Throwable -> L38
                r1 = 2000(0x7d0, float:2.803E-42)
                if (r0 < r1) goto L20
                r0 = r3
                goto L21
            L20:
                r0 = 0
            L21:
                if (r0 == 0) goto L34
                r2.r()     // Catch: java.io.IOException -> L27 java.lang.Throwable -> L38
                goto L34
            L27:
                r2.f28782L = r3     // Catch: java.lang.Throwable -> L38
                wk.e r3 = new wk.e     // Catch: java.lang.Throwable -> L38
                r3.<init>()     // Catch: java.lang.Throwable -> L38
                wk.B r3 = wk.v.a(r3)     // Catch: java.lang.Throwable -> L38
                r2.f28793k = r3     // Catch: java.lang.Throwable -> L38
            L34:
                monitor-exit(r2)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
            L38:
                r3 = move-exception
                goto L3e
            L3a:
                kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L38
                monitor-exit(r2)
                return r3
            L3e:
                monitor-exit(r2)
                throw r3
        }
    }

    static {
            Gj.n r0 = new Gj.n
            java.lang.String r1 = "[a-z0-9_-]{1,120}"
            r0.<init>(r1)
            p008a6.b.f28780Q = r0
            return
    }

    public b(long r3, Xj.b r5, wk.t r6, wk.z r7) {
            r2 = this;
            r2.<init>()
            r2.f28784a = r7
            r2.f28785b = r3
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 <= 0) goto L4b
            java.lang.String r3 = "journal"
            wk.z r3 = r7.n(r3)
            r2.f28786c = r3
            java.lang.String r3 = "journal.tmp"
            wk.z r3 = r7.n(r3)
            r2.f28787d = r3
            java.lang.String r3 = "journal.bkp"
            wk.z r3 = r7.n(r3)
            r2.f28788e = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r4 = 0
            r7 = 1061158912(0x3f400000, float:0.75)
            r0 = 1
            r3.<init>(r4, r7, r0)
            r2.f28789f = r3
            Nj.L0 r3 = Gj.p.c()
            r4 = 0
            Nj.C r4 = r5.v0(r0, r4)
            ei.e r3 = ei.e.a.C0675a.c(r3, r4)
            Uj.d r3 = Nj.H.a(r3)
            r2.f28790g = r3
            a6.c r3 = new a6.c
            r3.<init>(r6)
            r2.f28783M = r3
            return
        L4b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "maxSize <= 0"
            r2.<init>(r3)
            throw r2
    }

    public static final void a(p008a6.b r9, a6.b.a r10, boolean r11) {
            monitor-enter(r9)
            a6.b$b r0 = r10.f28796a     // Catch: java.lang.Throwable -> L31
            a6.b$a r1 = r0.f28806g     // Catch: java.lang.Throwable -> L31
            boolean r1 = kotlin.jvm.internal.l.c(r1, r10)     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L11a
            r1 = 0
            r2 = 2
            if (r11 == 0) goto L91
            boolean r3 = r0.f28805f     // Catch: java.lang.Throwable -> L31
            if (r3 != 0) goto L91
            r3 = r1
        L14:
            if (r3 >= r2) goto L37
            boolean[] r4 = r10.f28798c     // Catch: java.lang.Throwable -> L31
            boolean r4 = r4[r3]     // Catch: java.lang.Throwable -> L31
            if (r4 == 0) goto L34
            a6.c r4 = r9.f28783M     // Catch: java.lang.Throwable -> L31
            java.util.ArrayList<wk.z> r5 = r0.f28803d     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = r5.get(r3)     // Catch: java.lang.Throwable -> L31
            wk.z r5 = (wk.z) r5     // Catch: java.lang.Throwable -> L31
            boolean r4 = r4.c(r5)     // Catch: java.lang.Throwable -> L31
            if (r4 != 0) goto L34
            r10.a(r1)     // Catch: java.lang.Throwable -> L31
            monitor-exit(r9)
            return
        L31:
            r10 = move-exception
            goto L122
        L34:
            int r3 = r3 + 1
            goto L14
        L37:
            r10 = r1
        L38:
            if (r10 >= r2) goto La4
            java.util.ArrayList<wk.z> r3 = r0.f28803d     // Catch: java.lang.Throwable -> L31
            java.lang.Object r3 = r3.get(r10)     // Catch: java.lang.Throwable -> L31
            wk.z r3 = (wk.z) r3     // Catch: java.lang.Throwable -> L31
            java.util.ArrayList<wk.z> r4 = r0.f28802c     // Catch: java.lang.Throwable -> L31
            java.lang.Object r4 = r4.get(r10)     // Catch: java.lang.Throwable -> L31
            wk.z r4 = (wk.z) r4     // Catch: java.lang.Throwable -> L31
            a6.c r5 = r9.f28783M     // Catch: java.lang.Throwable -> L31
            boolean r5 = r5.c(r3)     // Catch: java.lang.Throwable -> L31
            if (r5 == 0) goto L58
            a6.c r5 = r9.f28783M     // Catch: java.lang.Throwable -> L31
            r5.j(r3, r4)     // Catch: java.lang.Throwable -> L31
            goto L6f
        L58:
            a6.c r3 = r9.f28783M     // Catch: java.lang.Throwable -> L31
            java.util.ArrayList<wk.z> r5 = r0.f28802c     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = r5.get(r10)     // Catch: java.lang.Throwable -> L31
            wk.z r5 = (wk.z) r5     // Catch: java.lang.Throwable -> L31
            boolean r6 = r3.c(r5)     // Catch: java.lang.Throwable -> L31
            if (r6 != 0) goto L6f
            wk.G r3 = r3.h(r5)     // Catch: java.lang.Throwable -> L31
            p276n6.g.a(r3)     // Catch: java.lang.Throwable -> L31
        L6f:
            long[] r3 = r0.f28801b     // Catch: java.lang.Throwable -> L31
            r5 = r3[r10]     // Catch: java.lang.Throwable -> L31
            a6.c r3 = r9.f28783M     // Catch: java.lang.Throwable -> L31
            wk.k r3 = r3.e(r4)     // Catch: java.lang.Throwable -> L31
            java.lang.Long r3 = r3.f82429d     // Catch: java.lang.Throwable -> L31
            if (r3 == 0) goto L82
            long r3 = r3.longValue()     // Catch: java.lang.Throwable -> L31
            goto L84
        L82:
            r3 = 0
        L84:
            long[] r7 = r0.f28801b     // Catch: java.lang.Throwable -> L31
            r7[r10] = r3     // Catch: java.lang.Throwable -> L31
            long r7 = r9.f28791h     // Catch: java.lang.Throwable -> L31
            long r7 = r7 - r5
            long r7 = r7 + r3
            r9.f28791h = r7     // Catch: java.lang.Throwable -> L31
            int r10 = r10 + 1
            goto L38
        L91:
            r10 = r1
        L92:
            if (r10 >= r2) goto La4
            a6.c r3 = r9.f28783M     // Catch: java.lang.Throwable -> L31
            java.util.ArrayList<wk.z> r4 = r0.f28803d     // Catch: java.lang.Throwable -> L31
            java.lang.Object r4 = r4.get(r10)     // Catch: java.lang.Throwable -> L31
            wk.z r4 = (wk.z) r4     // Catch: java.lang.Throwable -> L31
            r3.b(r4)     // Catch: java.lang.Throwable -> L31
            int r10 = r10 + 1
            goto L92
        La4:
            r10 = 0
            r0.f28806g = r10     // Catch: java.lang.Throwable -> L31
            boolean r10 = r0.f28805f     // Catch: java.lang.Throwable -> L31
            if (r10 == 0) goto Lb0
            r9.n(r0)     // Catch: java.lang.Throwable -> L31
            monitor-exit(r9)
            return
        Lb0:
            int r10 = r9.f28792j     // Catch: java.lang.Throwable -> L31
            r2 = 1
            int r10 = r10 + r2
            r9.f28792j = r10     // Catch: java.lang.Throwable -> L31
            wk.B r10 = r9.f28793k     // Catch: java.lang.Throwable -> L31
            kotlin.jvm.internal.l.d(r10)     // Catch: java.lang.Throwable -> L31
            r3 = 32
            r4 = 10
            if (r11 != 0) goto Lde
            boolean r11 = r0.f28804e     // Catch: java.lang.Throwable -> L31
            if (r11 == 0) goto Lc6
            goto Lde
        Lc6:
            java.util.LinkedHashMap<java.lang.String, a6.b$b> r11 = r9.f28789f     // Catch: java.lang.Throwable -> L31
            java.lang.String r5 = r0.f28800a     // Catch: java.lang.Throwable -> L31
            r11.remove(r5)     // Catch: java.lang.Throwable -> L31
            java.lang.String r11 = "REMOVE"
            r10.P(r11)     // Catch: java.lang.Throwable -> L31
            r10.k0(r3)     // Catch: java.lang.Throwable -> L31
            java.lang.String r11 = r0.f28800a     // Catch: java.lang.Throwable -> L31
            r10.P(r11)     // Catch: java.lang.Throwable -> L31
            r10.k0(r4)     // Catch: java.lang.Throwable -> L31
            goto L101
        Lde:
            r0.f28804e = r2     // Catch: java.lang.Throwable -> L31
            java.lang.String r11 = "CLEAN"
            r10.P(r11)     // Catch: java.lang.Throwable -> L31
            r10.k0(r3)     // Catch: java.lang.Throwable -> L31
            java.lang.String r11 = r0.f28800a     // Catch: java.lang.Throwable -> L31
            r10.P(r11)     // Catch: java.lang.Throwable -> L31
            long[] r11 = r0.f28801b     // Catch: java.lang.Throwable -> L31
            int r0 = r11.length     // Catch: java.lang.Throwable -> L31
            r5 = r1
        Lf1:
            if (r5 >= r0) goto Lfe
            r6 = r11[r5]     // Catch: java.lang.Throwable -> L31
            r10.k0(r3)     // Catch: java.lang.Throwable -> L31
            r10.Z(r6)     // Catch: java.lang.Throwable -> L31
            int r5 = r5 + 1
            goto Lf1
        Lfe:
            r10.k0(r4)     // Catch: java.lang.Throwable -> L31
        L101:
            r10.flush()     // Catch: java.lang.Throwable -> L31
            long r10 = r9.f28791h     // Catch: java.lang.Throwable -> L31
            long r3 = r9.f28785b     // Catch: java.lang.Throwable -> L31
            int r10 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r10 > 0) goto L115
            int r10 = r9.f28792j     // Catch: java.lang.Throwable -> L31
            r11 = 2000(0x7d0, float:2.803E-42)
            if (r10 < r11) goto L113
            r1 = r2
        L113:
            if (r1 == 0) goto L118
        L115:
            r9.i()     // Catch: java.lang.Throwable -> L31
        L118:
            monitor-exit(r9)
            return
        L11a:
            java.lang.String r10 = "Check failed."
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L31
            r11.<init>(r10)     // Catch: java.lang.Throwable -> L31
            throw r11     // Catch: java.lang.Throwable -> L31
        L122:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L31
            throw r10
    }

    public static void p(java.lang.String r2) {
            Gj.n r0 = p008a6.b.f28780Q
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

    public final synchronized a6.b.a b(java.lang.String r5) {
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.f28795y     // Catch: java.lang.Throwable -> L5c
            if (r0 != 0) goto L6c
            p(r5)     // Catch: java.lang.Throwable -> L5c
            r4.h()     // Catch: java.lang.Throwable -> L5c
            java.util.LinkedHashMap<java.lang.String, a6.b$b> r0 = r4.f28789f     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> L5c
            a6.b$b r0 = (p008a6.b.C0331b) r0     // Catch: java.lang.Throwable -> L5c
            r1 = 0
            if (r0 == 0) goto L19
            a6.b$a r2 = r0.f28806g     // Catch: java.lang.Throwable -> L5c
            goto L1a
        L19:
            r2 = r1
        L1a:
            if (r2 == 0) goto L1e
            monitor-exit(r4)
            return r1
        L1e:
            if (r0 == 0) goto L26
            int r2 = r0.f28807h     // Catch: java.lang.Throwable -> L5c
            if (r2 == 0) goto L26
            monitor-exit(r4)
            return r1
        L26:
            boolean r2 = r4.f28781H     // Catch: java.lang.Throwable -> L5c
            if (r2 != 0) goto L67
            boolean r2 = r4.f28782L     // Catch: java.lang.Throwable -> L5c
            if (r2 == 0) goto L2f
            goto L67
        L2f:
            wk.B r2 = r4.f28793k     // Catch: java.lang.Throwable -> L5c
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r3 = "DIRTY"
            r2.P(r3)     // Catch: java.lang.Throwable -> L5c
            r3 = 32
            r2.k0(r3)     // Catch: java.lang.Throwable -> L5c
            r2.P(r5)     // Catch: java.lang.Throwable -> L5c
            r3 = 10
            r2.k0(r3)     // Catch: java.lang.Throwable -> L5c
            r2.flush()     // Catch: java.lang.Throwable -> L5c
            boolean r2 = r4.l     // Catch: java.lang.Throwable -> L5c
            if (r2 == 0) goto L4f
            monitor-exit(r4)
            return r1
        L4f:
            if (r0 != 0) goto L5e
            a6.b$b r0 = new a6.b$b     // Catch: java.lang.Throwable -> L5c
            r0.<init>(r4, r5)     // Catch: java.lang.Throwable -> L5c
            java.util.LinkedHashMap<java.lang.String, a6.b$b> r1 = r4.f28789f     // Catch: java.lang.Throwable -> L5c
            r1.put(r5, r0)     // Catch: java.lang.Throwable -> L5c
            goto L5e
        L5c:
            r5 = move-exception
            goto L74
        L5e:
            a6.b$a r5 = new a6.b$a     // Catch: java.lang.Throwable -> L5c
            r5.<init>(r4, r0)     // Catch: java.lang.Throwable -> L5c
            r0.f28806g = r5     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r4)
            return r5
        L67:
            r4.i()     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r4)
            return r1
        L6c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = "cache is closed"
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L5c
            throw r5     // Catch: java.lang.Throwable -> L5c
        L74:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5c
            throw r5
    }

    public final synchronized a6.b.c c(java.lang.String r5) {
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.f28795y     // Catch: java.lang.Throwable -> L47
            if (r0 != 0) goto L4e
            p(r5)     // Catch: java.lang.Throwable -> L47
            r4.h()     // Catch: java.lang.Throwable -> L47
            java.util.LinkedHashMap<java.lang.String, a6.b$b> r0 = r4.f28789f     // Catch: java.lang.Throwable -> L47
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> L47
            a6.b$b r0 = (p008a6.b.C0331b) r0     // Catch: java.lang.Throwable -> L47
            if (r0 == 0) goto L4b
            a6.b$c r0 = r0.a()     // Catch: java.lang.Throwable -> L47
            if (r0 != 0) goto L1c
            goto L4b
        L1c:
            int r1 = r4.f28792j     // Catch: java.lang.Throwable -> L47
            r2 = 1
            int r1 = r1 + r2
            r4.f28792j = r1     // Catch: java.lang.Throwable -> L47
            wk.B r1 = r4.f28793k     // Catch: java.lang.Throwable -> L47
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L47
            java.lang.String r3 = "READ"
            r1.P(r3)     // Catch: java.lang.Throwable -> L47
            r3 = 32
            r1.k0(r3)     // Catch: java.lang.Throwable -> L47
            r1.P(r5)     // Catch: java.lang.Throwable -> L47
            r5 = 10
            r1.k0(r5)     // Catch: java.lang.Throwable -> L47
            int r5 = r4.f28792j     // Catch: java.lang.Throwable -> L47
            r1 = 2000(0x7d0, float:2.803E-42)
            if (r5 < r1) goto L40
            goto L41
        L40:
            r2 = 0
        L41:
            if (r2 == 0) goto L49
            r4.i()     // Catch: java.lang.Throwable -> L47
            goto L49
        L47:
            r5 = move-exception
            goto L56
        L49:
            monitor-exit(r4)
            return r0
        L4b:
            monitor-exit(r4)
            r4 = 0
            return r4
        L4e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L47
            java.lang.String r0 = "cache is closed"
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L47
            throw r5     // Catch: java.lang.Throwable -> L47
        L56:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
            throw r5
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
            r7 = this;
            monitor-enter(r7)
            boolean r0 = r7.f28794x     // Catch: java.lang.Throwable -> L32
            r1 = 1
            if (r0 == 0) goto L4b
            boolean r0 = r7.f28795y     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto Lb
            goto L4b
        Lb:
            java.util.LinkedHashMap<java.lang.String, a6.b$b> r0 = r7.f28789f     // Catch: java.lang.Throwable -> L32
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L32
            r2 = 0
            a6.b$b[] r3 = new p008a6.b.C0331b[r2]     // Catch: java.lang.Throwable -> L32
            java.lang.Object[] r0 = r0.toArray(r3)     // Catch: java.lang.Throwable -> L32
            a6.b$b[] r0 = (p008a6.b.C0331b[]) r0     // Catch: java.lang.Throwable -> L32
            int r3 = r0.length     // Catch: java.lang.Throwable -> L32
        L1b:
            if (r2 >= r3) goto L34
            r4 = r0[r2]     // Catch: java.lang.Throwable -> L32
            a6.b$a r4 = r4.f28806g     // Catch: java.lang.Throwable -> L32
            if (r4 == 0) goto L2f
            a6.b$b r5 = r4.f28796a     // Catch: java.lang.Throwable -> L32
            a6.b$a r6 = r5.f28806g     // Catch: java.lang.Throwable -> L32
            boolean r4 = kotlin.jvm.internal.l.c(r6, r4)     // Catch: java.lang.Throwable -> L32
            if (r4 == 0) goto L2f
            r5.f28805f = r1     // Catch: java.lang.Throwable -> L32
        L2f:
            int r2 = r2 + 1
            goto L1b
        L32:
            r0 = move-exception
            goto L4f
        L34:
            r7.o()     // Catch: java.lang.Throwable -> L32
            Uj.d r0 = r7.f28790g     // Catch: java.lang.Throwable -> L32
            r2 = 0
            Nj.H.d(r0, r2)     // Catch: java.lang.Throwable -> L32
            wk.B r0 = r7.f28793k     // Catch: java.lang.Throwable -> L32
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L32
            r0.close()     // Catch: java.lang.Throwable -> L32
            r7.f28793k = r2     // Catch: java.lang.Throwable -> L32
            r7.f28795y = r1     // Catch: java.lang.Throwable -> L32
            monitor-exit(r7)
            return
        L4b:
            r7.f28795y = r1     // Catch: java.lang.Throwable -> L32
            monitor-exit(r7)
            return
        L4f:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L32
            throw r0
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f28794x     // Catch: java.lang.Throwable -> L18
            if (r0 != 0) goto L7
            monitor-exit(r2)
            return
        L7:
            boolean r0 = r2.f28795y     // Catch: java.lang.Throwable -> L18
            if (r0 != 0) goto L1a
            r2.o()     // Catch: java.lang.Throwable -> L18
            wk.B r0 = r2.f28793k     // Catch: java.lang.Throwable -> L18
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L18
            r0.flush()     // Catch: java.lang.Throwable -> L18
            monitor-exit(r2)
            return
        L18:
            r0 = move-exception
            goto L22
        L1a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L18
            java.lang.String r1 = "cache is closed"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L18
            throw r0     // Catch: java.lang.Throwable -> L18
        L22:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r0
    }

    public final synchronized void h() {
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.f28794x     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L7
            monitor-exit(r4)
            return
        L7:
            a6.c r0 = r4.f28783M     // Catch: java.lang.Throwable -> L2a
            wk.z r1 = r4.f28787d     // Catch: java.lang.Throwable -> L2a
            r0.b(r1)     // Catch: java.lang.Throwable -> L2a
            a6.c r0 = r4.f28783M     // Catch: java.lang.Throwable -> L2a
            wk.z r1 = r4.f28788e     // Catch: java.lang.Throwable -> L2a
            boolean r0 = r0.c(r1)     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L35
            a6.c r0 = r4.f28783M     // Catch: java.lang.Throwable -> L2a
            wk.z r1 = r4.f28786c     // Catch: java.lang.Throwable -> L2a
            boolean r0 = r0.c(r1)     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L2c
            a6.c r0 = r4.f28783M     // Catch: java.lang.Throwable -> L2a
            wk.z r1 = r4.f28788e     // Catch: java.lang.Throwable -> L2a
            r0.b(r1)     // Catch: java.lang.Throwable -> L2a
            goto L35
        L2a:
            r0 = move-exception
            goto L63
        L2c:
            a6.c r0 = r4.f28783M     // Catch: java.lang.Throwable -> L2a
            wk.z r1 = r4.f28788e     // Catch: java.lang.Throwable -> L2a
            wk.z r2 = r4.f28786c     // Catch: java.lang.Throwable -> L2a
            r0.j(r1, r2)     // Catch: java.lang.Throwable -> L2a
        L35:
            a6.c r0 = r4.f28783M     // Catch: java.lang.Throwable -> L2a
            wk.z r1 = r4.f28786c     // Catch: java.lang.Throwable -> L2a
            boolean r0 = r0.c(r1)     // Catch: java.lang.Throwable -> L2a
            r1 = 1
            if (r0 == 0) goto L5c
            r4.l()     // Catch: java.lang.Throwable -> L2a java.io.IOException -> L4a
            r4.k()     // Catch: java.lang.Throwable -> L2a java.io.IOException -> L4a
            r4.f28794x = r1     // Catch: java.lang.Throwable -> L2a java.io.IOException -> L4a
            monitor-exit(r4)
            return
        L4a:
            r0 = 0
            r4.close()     // Catch: java.lang.Throwable -> L58
            a6.c r2 = r4.f28783M     // Catch: java.lang.Throwable -> L58
            wk.z r3 = r4.f28784a     // Catch: java.lang.Throwable -> L58
            D1.c.i(r2, r3)     // Catch: java.lang.Throwable -> L58
            r4.f28795y = r0     // Catch: java.lang.Throwable -> L2a
            goto L5c
        L58:
            r1 = move-exception
            r4.f28795y = r0     // Catch: java.lang.Throwable -> L2a
            throw r1     // Catch: java.lang.Throwable -> L2a
        L5c:
            r4.r()     // Catch: java.lang.Throwable -> L2a
            r4.f28794x = r1     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r4)
            return
        L63:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2a
            throw r0
    }

    public final void i() {
            r3 = this;
            a6.b$d r0 = new a6.b$d
            r1 = 0
            r0.<init>(r3, r1)
            r2 = 3
            Uj.d r3 = r3.f28790g
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
    }

    public final wk.B j() {
            r4 = this;
            java.lang.String r0 = "file"
            a6.c r1 = r4.f28783M
            r1.getClass()
            wk.z r2 = r4.f28786c
            kotlin.jvm.internal.l.g(r2, r0)
            r1.getClass()
            kotlin.jvm.internal.l.g(r2, r0)
            wk.t r0 = r1.f28813b
            r0.getClass()
            java.io.File r0 = r2.o()
            java.util.logging.Logger r1 = wk.w.f82450a
            java.io.FileOutputStream r1 = new java.io.FileOutputStream
            r2 = 1
            r1.<init>(r0, r2)
            wk.y r0 = new wk.y
            wk.J r2 = new wk.J
            r2.<init>()
            r0.<init>(r1, r2)
            a6.e r1 = new a6.e
            a6.d r2 = new a6.d
            r3 = 0
            r2.<init>(r4, r3)
            r1.<init>(r0, r2)
            wk.B r4 = wk.v.a(r1)
            return r4
    }

    public final void k() {
            r9 = this;
            java.util.LinkedHashMap<java.lang.String, a6.b$b> r0 = r9.f28789f
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        Lc:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L4c
            java.lang.Object r3 = r0.next()
            a6.b$b r3 = (p008a6.b.C0331b) r3
            a6.b$a r4 = r3.f28806g
            r5 = 2
            r6 = 0
            if (r4 != 0) goto L28
        L1e:
            if (r6 >= r5) goto Lc
            long[] r4 = r3.f28801b
            r7 = r4[r6]
            long r1 = r1 + r7
            int r6 = r6 + 1
            goto L1e
        L28:
            r4 = 0
            r3.f28806g = r4
        L2b:
            if (r6 >= r5) goto L48
            java.util.ArrayList<wk.z> r4 = r3.f28802c
            java.lang.Object r4 = r4.get(r6)
            wk.z r4 = (wk.z) r4
            a6.c r7 = r9.f28783M
            r7.b(r4)
            java.util.ArrayList<wk.z> r4 = r3.f28803d
            java.lang.Object r4 = r4.get(r6)
            wk.z r4 = (wk.z) r4
            r7.b(r4)
            int r6 = r6 + 1
            goto L2b
        L48:
            r0.remove()
            goto Lc
        L4c:
            r9.f28791h = r1
            return
    }

    public final void l() {
            r13 = this;
            java.lang.String r0 = ", "
            java.lang.String r1 = "unexpected journal header: ["
            a6.c r2 = r13.f28783M
            wk.z r3 = r13.f28786c
            wk.I r2 = r2.i(r3)
            wk.C r2 = wk.v.b(r2)
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r5 = 0
            java.lang.String r6 = r2.o(r3)     // Catch: java.lang.Throwable -> L61
            java.lang.String r7 = r2.o(r3)     // Catch: java.lang.Throwable -> L61
            java.lang.String r8 = r2.o(r3)     // Catch: java.lang.Throwable -> L61
            java.lang.String r9 = r2.o(r3)     // Catch: java.lang.Throwable -> L61
            java.lang.String r10 = r2.o(r3)     // Catch: java.lang.Throwable -> L61
            java.lang.String r11 = "libcore.io.DiskLruCache"
            boolean r11 = r11.equals(r6)     // Catch: java.lang.Throwable -> L61
            if (r11 == 0) goto L84
            java.lang.String r11 = "1"
            boolean r11 = r11.equals(r7)     // Catch: java.lang.Throwable -> L61
            if (r11 == 0) goto L84
            r11 = 1
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L61
            boolean r11 = kotlin.jvm.internal.l.c(r11, r8)     // Catch: java.lang.Throwable -> L61
            if (r11 == 0) goto L84
            r11 = 2
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L61
            boolean r11 = kotlin.jvm.internal.l.c(r11, r9)     // Catch: java.lang.Throwable -> L61
            if (r11 == 0) goto L84
            int r11 = r10.length()     // Catch: java.lang.Throwable -> L61
            if (r11 > 0) goto L84
            r0 = 0
        L57:
            java.lang.String r1 = r2.o(r3)     // Catch: java.lang.Throwable -> L61 java.io.EOFException -> L63
            r13.m(r1)     // Catch: java.lang.Throwable -> L61 java.io.EOFException -> L63
            int r0 = r0 + 1
            goto L57
        L61:
            r13 = move-exception
            goto Lb3
        L63:
            java.util.LinkedHashMap<java.lang.String, a6.b$b> r1 = r13.f28789f     // Catch: java.lang.Throwable -> L61
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L61
            int r0 = r0 - r1
            r13.f28792j = r0     // Catch: java.lang.Throwable -> L61
            boolean r0 = r2.a()     // Catch: java.lang.Throwable -> L61
            if (r0 != 0) goto L76
            r13.r()     // Catch: java.lang.Throwable -> L61
            goto L7c
        L76:
            wk.B r0 = r13.j()     // Catch: java.lang.Throwable -> L61
            r13.f28793k = r0     // Catch: java.lang.Throwable -> L61
        L7c:
            kotlin.Unit r13 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L61
            r2.close()     // Catch: java.lang.Throwable -> L82
            goto Lbe
        L82:
            r5 = move-exception
            goto Lbe
        L84:
            java.io.IOException r13 = new java.io.IOException     // Catch: java.lang.Throwable -> L61
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L61
            r3.append(r6)     // Catch: java.lang.Throwable -> L61
            r3.append(r0)     // Catch: java.lang.Throwable -> L61
            r3.append(r7)     // Catch: java.lang.Throwable -> L61
            r3.append(r0)     // Catch: java.lang.Throwable -> L61
            r3.append(r8)     // Catch: java.lang.Throwable -> L61
            r3.append(r0)     // Catch: java.lang.Throwable -> L61
            r3.append(r9)     // Catch: java.lang.Throwable -> L61
            r3.append(r0)     // Catch: java.lang.Throwable -> L61
            r3.append(r10)     // Catch: java.lang.Throwable -> L61
            r0 = 93
            r3.append(r0)     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L61
            r13.<init>(r0)     // Catch: java.lang.Throwable -> L61
            throw r13     // Catch: java.lang.Throwable -> L61
        Lb3:
            r2.close()     // Catch: java.lang.Throwable -> Lb7
            goto Lbb
        Lb7:
            r0 = move-exception
            L0.a.g(r13, r0)
        Lbb:
            r12 = r5
            r5 = r13
            r13 = r12
        Lbe:
            if (r5 != 0) goto Lc4
            kotlin.jvm.internal.l.d(r13)
            return
        Lc4:
            throw r5
    }

    public final void m(java.lang.String r13) {
            r12 = this;
            r0 = 1
            r1 = 32
            r2 = 0
            r3 = 6
            int r4 = Gj.A.N(r13, r1, r2, r3)
            java.lang.String r5 = "unexpected journal line: "
            r6 = -1
            if (r4 == r6) goto Lda
            int r7 = r4 + 1
            r8 = 4
            int r9 = Gj.A.N(r13, r1, r7, r8)
            java.util.LinkedHashMap<java.lang.String, a6.b$b> r10 = r12.f28789f
            java.lang.String r11 = "substring(...)"
            if (r9 != r6) goto L30
            java.lang.String r7 = r13.substring(r7)
            kotlin.jvm.internal.l.f(r7, r11)
            if (r4 != r3) goto L37
            java.lang.String r3 = "REMOVE"
            boolean r3 = Gj.w.E(r13, r3, r2)
            if (r3 == 0) goto L37
            r10.remove(r7)
            return
        L30:
            java.lang.String r7 = r13.substring(r7, r9)
            kotlin.jvm.internal.l.f(r7, r11)
        L37:
            java.lang.Object r3 = r10.get(r7)
            if (r3 != 0) goto L45
            a6.b$b r3 = new a6.b$b
            r3.<init>(r12, r7)
            r10.put(r7, r3)
        L45:
            a6.b$b r3 = (p008a6.b.C0331b) r3
            r7 = 5
            if (r9 == r6) goto Laf
            if (r4 != r7) goto Laf
            java.lang.String r10 = "CLEAN"
            boolean r10 = Gj.w.E(r13, r10, r2)
            if (r10 == 0) goto Laf
            int r9 = r9 + r0
            java.lang.String r12 = r13.substring(r9)
            kotlin.jvm.internal.l.f(r12, r11)
            char[] r13 = new char[r0]
            r13[r2] = r1
            java.util.List r12 = Gj.A.b0(r12, r13)
            r3.f28804e = r0
            r13 = 0
            r3.f28806g = r13
            int r13 = r12.size()
            a6.b r1 = r3.f28808i
            r1.getClass()
            r1 = 2
            if (r13 != r1) goto L9d
            int r13 = r12.size()     // Catch: java.lang.NumberFormatException -> L8b
        L79:
            if (r2 >= r13) goto Lcf
            long[] r1 = r3.f28801b     // Catch: java.lang.NumberFormatException -> L8b
            java.lang.Object r4 = r12.get(r2)     // Catch: java.lang.NumberFormatException -> L8b
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.NumberFormatException -> L8b
            long r6 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> L8b
            r1[r2] = r6     // Catch: java.lang.NumberFormatException -> L8b
            int r2 = r2 + r0
            goto L79
        L8b:
            java.io.IOException r13 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r5)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            r13.<init>(r12)
            throw r13
        L9d:
            java.io.IOException r13 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r5)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            r13.<init>(r12)
            throw r13
        Laf:
            if (r9 != r6) goto Lc3
            if (r4 != r7) goto Lc3
            java.lang.String r0 = "DIRTY"
            boolean r0 = Gj.w.E(r13, r0, r2)
            if (r0 == 0) goto Lc3
            a6.b$a r13 = new a6.b$a
            r13.<init>(r12, r3)
            r3.f28806g = r13
            return
        Lc3:
            if (r9 != r6) goto Ld0
            if (r4 != r8) goto Ld0
            java.lang.String r12 = "READ"
            boolean r12 = Gj.w.E(r13, r12, r2)
            if (r12 == 0) goto Ld0
        Lcf:
            return
        Ld0:
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r13 = r5.concat(r13)
            r12.<init>(r13)
            throw r12
        Lda:
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r13 = r5.concat(r13)
            r12.<init>(r13)
            throw r12
    }

    public final void n(p008a6.b.C0331b r11) {
            r10 = this;
            int r0 = r11.f28807h
            r1 = 10
            r2 = 32
            java.lang.String r3 = r11.f28800a
            if (r0 <= 0) goto L1f
            wk.B r0 = r10.f28793k
            if (r0 == 0) goto L1f
            java.lang.String r4 = "DIRTY"
            r0.P(r4)
            r0.k0(r2)
            r0.P(r3)
            r0.k0(r1)
            r0.flush()
        L1f:
            int r0 = r11.f28807h
            r4 = 1
            if (r0 > 0) goto L70
            a6.b$a r0 = r11.f28806g
            if (r0 == 0) goto L29
            goto L70
        L29:
            r0 = 0
        L2a:
            r5 = 2
            if (r0 >= r5) goto L4a
            java.util.ArrayList<wk.z> r5 = r11.f28802c
            java.lang.Object r5 = r5.get(r0)
            wk.z r5 = (wk.z) r5
            a6.c r6 = r10.f28783M
            r6.b(r5)
            long r5 = r10.f28791h
            long[] r7 = r11.f28801b
            r8 = r7[r0]
            long r5 = r5 - r8
            r10.f28791h = r5
            r5 = 0
            r7[r0] = r5
            int r0 = r0 + 1
            goto L2a
        L4a:
            int r11 = r10.f28792j
            int r11 = r11 + r4
            r10.f28792j = r11
            wk.B r11 = r10.f28793k
            if (r11 == 0) goto L61
            java.lang.String r0 = "REMOVE"
            r11.P(r0)
            r11.k0(r2)
            r11.P(r3)
            r11.k0(r1)
        L61:
            java.util.LinkedHashMap<java.lang.String, a6.b$b> r11 = r10.f28789f
            r11.remove(r3)
            int r11 = r10.f28792j
            r0 = 2000(0x7d0, float:2.803E-42)
            if (r11 < r0) goto L6f
            r10.i()
        L6f:
            return
        L70:
            r11.f28805f = r4
            return
    }

    public final void o() {
            r4 = this;
        L0:
            long r0 = r4.f28791h
            long r2 = r4.f28785b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L27
            java.util.LinkedHashMap<java.lang.String, a6.b$b> r0 = r4.f28789f
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            a6.b$b r1 = (p008a6.b.C0331b) r1
            boolean r2 = r1.f28805f
            if (r2 != 0) goto L12
            r4.n(r1)
            goto L0
        L26:
            return
        L27:
            r0 = 0
            r4.f28781H = r0
            return
    }

    public final synchronized void r() {
            r12 = this;
            monitor-enter(r12)
            wk.B r0 = r12.f28793k     // Catch: java.lang.Throwable -> L9
            if (r0 == 0) goto Lc
            r0.close()     // Catch: java.lang.Throwable -> L9
            goto Lc
        L9:
            r0 = move-exception
            goto Le4
        Lc:
            a6.c r0 = r12.f28783M     // Catch: java.lang.Throwable -> L9
            wk.z r1 = r12.f28787d     // Catch: java.lang.Throwable -> L9
            wk.G r0 = r0.h(r1)     // Catch: java.lang.Throwable -> L9
            wk.B r0 = wk.v.a(r0)     // Catch: java.lang.Throwable -> L9
            r1 = 0
            r2 = 0
            java.lang.String r3 = "libcore.io.DiskLruCache"
            r0.P(r3)     // Catch: java.lang.Throwable -> L6c
            r3 = 10
            r0.k0(r3)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r4 = "1"
            r0.P(r4)     // Catch: java.lang.Throwable -> L6c
            r0.k0(r3)     // Catch: java.lang.Throwable -> L6c
            r4 = 1
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L6c
            r0.Z(r4)     // Catch: java.lang.Throwable -> L6c
            r0.k0(r3)     // Catch: java.lang.Throwable -> L6c
            r4 = 2
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L6c
            r0.Z(r4)     // Catch: java.lang.Throwable -> L6c
            r0.k0(r3)     // Catch: java.lang.Throwable -> L6c
            r0.k0(r3)     // Catch: java.lang.Throwable -> L6c
            java.util.LinkedHashMap<java.lang.String, a6.b$b> r4 = r12.f28789f     // Catch: java.lang.Throwable -> L6c
            java.util.Collection r4 = r4.values()     // Catch: java.lang.Throwable -> L6c
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L6c
        L49:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L6c
            if (r5 == 0) goto L90
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L6c
            a6.b$b r5 = (p008a6.b.C0331b) r5     // Catch: java.lang.Throwable -> L6c
            a6.b$a r6 = r5.f28806g     // Catch: java.lang.Throwable -> L6c
            r7 = 32
            if (r6 == 0) goto L6e
            java.lang.String r6 = "DIRTY"
            r0.P(r6)     // Catch: java.lang.Throwable -> L6c
            r0.k0(r7)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r5 = r5.f28800a     // Catch: java.lang.Throwable -> L6c
            r0.P(r5)     // Catch: java.lang.Throwable -> L6c
            r0.k0(r3)     // Catch: java.lang.Throwable -> L6c
            goto L49
        L6c:
            r3 = move-exception
            goto L98
        L6e:
            java.lang.String r6 = "CLEAN"
            r0.P(r6)     // Catch: java.lang.Throwable -> L6c
            r0.k0(r7)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r6 = r5.f28800a     // Catch: java.lang.Throwable -> L6c
            r0.P(r6)     // Catch: java.lang.Throwable -> L6c
            long[] r5 = r5.f28801b     // Catch: java.lang.Throwable -> L6c
            int r6 = r5.length     // Catch: java.lang.Throwable -> L6c
            r8 = r1
        L7f:
            if (r8 >= r6) goto L8c
            r9 = r5[r8]     // Catch: java.lang.Throwable -> L6c
            r0.k0(r7)     // Catch: java.lang.Throwable -> L6c
            r0.Z(r9)     // Catch: java.lang.Throwable -> L6c
            int r8 = r8 + 1
            goto L7f
        L8c:
            r0.k0(r3)     // Catch: java.lang.Throwable -> L6c
            goto L49
        L90:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L6c
            r0.close()     // Catch: java.lang.Throwable -> L96
            goto La3
        L96:
            r2 = move-exception
            goto La3
        L98:
            r0.close()     // Catch: java.lang.Throwable -> L9c
            goto La0
        L9c:
            r0 = move-exception
            L0.a.g(r3, r0)     // Catch: java.lang.Throwable -> L9
        La0:
            r11 = r3
            r3 = r2
            r2 = r11
        La3:
            if (r2 != 0) goto Le3
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Throwable -> L9
            a6.c r0 = r12.f28783M     // Catch: java.lang.Throwable -> L9
            wk.z r2 = r12.f28786c     // Catch: java.lang.Throwable -> L9
            boolean r0 = r0.c(r2)     // Catch: java.lang.Throwable -> L9
            if (r0 == 0) goto Lcc
            a6.c r0 = r12.f28783M     // Catch: java.lang.Throwable -> L9
            wk.z r2 = r12.f28786c     // Catch: java.lang.Throwable -> L9
            wk.z r3 = r12.f28788e     // Catch: java.lang.Throwable -> L9
            r0.j(r2, r3)     // Catch: java.lang.Throwable -> L9
            a6.c r0 = r12.f28783M     // Catch: java.lang.Throwable -> L9
            wk.z r2 = r12.f28787d     // Catch: java.lang.Throwable -> L9
            wk.z r3 = r12.f28786c     // Catch: java.lang.Throwable -> L9
            r0.j(r2, r3)     // Catch: java.lang.Throwable -> L9
            a6.c r0 = r12.f28783M     // Catch: java.lang.Throwable -> L9
            wk.z r2 = r12.f28788e     // Catch: java.lang.Throwable -> L9
            r0.b(r2)     // Catch: java.lang.Throwable -> L9
            goto Ld5
        Lcc:
            a6.c r0 = r12.f28783M     // Catch: java.lang.Throwable -> L9
            wk.z r2 = r12.f28787d     // Catch: java.lang.Throwable -> L9
            wk.z r3 = r12.f28786c     // Catch: java.lang.Throwable -> L9
            r0.j(r2, r3)     // Catch: java.lang.Throwable -> L9
        Ld5:
            wk.B r0 = r12.j()     // Catch: java.lang.Throwable -> L9
            r12.f28793k = r0     // Catch: java.lang.Throwable -> L9
            r12.f28792j = r1     // Catch: java.lang.Throwable -> L9
            r12.l = r1     // Catch: java.lang.Throwable -> L9
            r12.f28782L = r1     // Catch: java.lang.Throwable -> L9
            monitor-exit(r12)
            return
        Le3:
            throw r2     // Catch: java.lang.Throwable -> L9
        Le4:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L9
            throw r0
    }
}
