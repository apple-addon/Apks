package androidx.room;

/* JADX INFO: renamed from: androidx.room.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2967a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f33719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33720b;

    /* JADX INFO: renamed from: androidx.room.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0400a implements p295o5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p295o5.b f33721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.room.u f33722b;

        public C0400a(androidx.room.u r2, p295o5.b r3) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = "actual"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.f33722b = r2
                r1.f33721a = r3
                return
        }

        @Override // p295o5.b
        public final p295o5.a a(java.lang.String r8) {
                r7 = this;
                java.lang.String r0 = "fileName"
                kotlin.jvm.internal.l.g(r8, r0)
                androidx.room.u r0 = r7.f33722b
                java.lang.String r1 = ":memory:"
                boolean r2 = r8.equals(r1)
                if (r2 != 0) goto L1e
                androidx.room.c r2 = r0.f33804c
                android.content.Context r2 = r2.f33725a
                java.io.File r8 = r2.getDatabasePath(r8)
                java.lang.String r8 = r8.getAbsolutePath()
                kotlin.jvm.internal.l.d(r8)
            L1e:
                e5.b r2 = new e5.b
                boolean r3 = r0.f33719a
                r4 = 1
                r5 = 0
                if (r3 != 0) goto L32
                boolean r3 = r0.f33720b
                if (r3 != 0) goto L32
                boolean r1 = r8.equals(r1)
                if (r1 != 0) goto L32
                r1 = r4
                goto L33
            L32:
                r1 = r5
            L33:
                r2.<init>(r8, r1)
                java.util.concurrent.locks.ReentrantLock r1 = r2.f57118a
                r1.lock()
                e5.c r2 = r2.f57119b
                if (r2 == 0) goto L47
                r2.a()     // Catch: java.lang.Throwable -> L43
                goto L47
            L43:
                r7 = move-exception
                r4 = r5
                goto Lb2
            L47:
                r3 = 0
                boolean r6 = r0.f33720b     // Catch: java.lang.Throwable -> L9e
                if (r6 != 0) goto L96
                o5.b r7 = r7.f33721a     // Catch: java.lang.Throwable -> L9e
                o5.a r7 = r7.a(r8)     // Catch: java.lang.Throwable -> L9e
                boolean r6 = r0.f33719a     // Catch: java.lang.Throwable -> L9e
                if (r6 != 0) goto L62
                r0.f33720b = r4     // Catch: java.lang.Throwable -> L5e
                androidx.room.AbstractC2967a.a(r0, r7)     // Catch: java.lang.Throwable -> L5e
                r0.f33720b = r5     // Catch: java.lang.Throwable -> L9e
                goto L81
            L5e:
                r7 = move-exception
                r0.f33720b = r5     // Catch: java.lang.Throwable -> L9e
                throw r7     // Catch: java.lang.Throwable -> L9e
            L62:
                androidx.room.c r5 = r0.d()     // Catch: java.lang.Throwable -> L9e
                androidx.room.w$d r5 = r5.f33731g     // Catch: java.lang.Throwable -> L9e
                androidx.room.w$d r6 = androidx.room.w.d.WRITE_AHEAD_LOGGING     // Catch: java.lang.Throwable -> L9e
                if (r5 != r6) goto L72
                java.lang.String r5 = "PRAGMA synchronous = NORMAL"
                H1.a.j(r5, r7)     // Catch: java.lang.Throwable -> L9e
                goto L77
            L72:
                java.lang.String r5 = "PRAGMA synchronous = FULL"
                H1.a.j(r5, r7)     // Catch: java.lang.Throwable -> L9e
            L77:
                androidx.room.AbstractC2967a.b(r7)     // Catch: java.lang.Throwable -> L9e
                androidx.room.x r0 = r0.e()     // Catch: java.lang.Throwable -> L9e
                r0.onOpen(r7)     // Catch: java.lang.Throwable -> L9e
            L81:
                if (r2 == 0) goto L92
                java.nio.channels.FileChannel r0 = r2.f57121b     // Catch: java.lang.Throwable -> Lb1
                if (r0 != 0) goto L88
                goto L92
            L88:
                r0.close()     // Catch: java.lang.Throwable -> L8e
                r2.f57121b = r3     // Catch: java.lang.Throwable -> Lb1
                goto L92
            L8e:
                r7 = move-exception
                r2.f57121b = r3     // Catch: java.lang.Throwable -> Lb1
                throw r7     // Catch: java.lang.Throwable -> Lb1
            L92:
                r1.unlock()
                return r7
            L96:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L9e
                java.lang.String r0 = "Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?"
                r7.<init>(r0)     // Catch: java.lang.Throwable -> L9e
                throw r7     // Catch: java.lang.Throwable -> L9e
            L9e:
                r7 = move-exception
                if (r2 == 0) goto Lb0
                java.nio.channels.FileChannel r0 = r2.f57121b     // Catch: java.lang.Throwable -> Lb1
                if (r0 != 0) goto La6
                goto Lb0
            La6:
                r0.close()     // Catch: java.lang.Throwable -> Lac
                r2.f57121b = r3     // Catch: java.lang.Throwable -> Lb1
                goto Lb0
            Lac:
                r7 = move-exception
                r2.f57121b = r3     // Catch: java.lang.Throwable -> Lb1
                throw r7     // Catch: java.lang.Throwable -> Lb1
            Lb0:
                throw r7     // Catch: java.lang.Throwable -> Lb1
            Lb1:
                r7 = move-exception
            Lb2:
                if (r4 == 0) goto Lb7
                throw r7     // Catch: java.lang.Throwable -> Lb5
            Lb5:
                r7 = move-exception
                goto Ld0
            Lb7:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb5
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb5
                java.lang.String r3 = "Unable to open database '"
                r2.<init>(r3)     // Catch: java.lang.Throwable -> Lb5
                r2.append(r8)     // Catch: java.lang.Throwable -> Lb5
                java.lang.String r8 = "'. Was a proper path / name used in Room's database builder?"
                r2.append(r8)     // Catch: java.lang.Throwable -> Lb5
                java.lang.String r8 = r2.toString()     // Catch: java.lang.Throwable -> Lb5
                r0.<init>(r8, r7)     // Catch: java.lang.Throwable -> Lb5
                throw r0     // Catch: java.lang.Throwable -> Lb5
            Ld0:
                r1.unlock()
                throw r7
        }
    }

    /* JADX INFO: renamed from: androidx.room.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33723a = null;

        static {
                androidx.room.w$d[] r0 = androidx.room.w.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.room.w$d r1 = androidx.room.w.d.TRUNCATE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.room.w$d r1 = androidx.room.w.d.WRITE_AHEAD_LOGGING     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.room.AbstractC2967a.b.f33723a = r0
                return
        }
    }

    public AbstractC2967a() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final void a(androidx.room.u r4, p295o5.a r5) {
            java.lang.String r0 = "PRAGMA user_version = "
            androidx.room.c r1 = r4.f33804c
            androidx.room.w$d r1 = r1.f33731g
            androidx.room.w$d r2 = androidx.room.w.d.WRITE_AHEAD_LOGGING
            if (r1 != r2) goto L10
            java.lang.String r1 = "PRAGMA journal_mode = WAL"
            H1.a.j(r1, r5)
            goto L15
        L10:
            java.lang.String r1 = "PRAGMA journal_mode = TRUNCATE"
            H1.a.j(r1, r5)
        L15:
            androidx.room.c r1 = r4.d()
            androidx.room.w$d r1 = r1.f33731g
            if (r1 != r2) goto L23
            java.lang.String r1 = "PRAGMA synchronous = NORMAL"
            H1.a.j(r1, r5)
            goto L28
        L23:
            java.lang.String r1 = "PRAGMA synchronous = FULL"
            H1.a.j(r1, r5)
        L28:
            b(r5)
            java.lang.String r1 = "PRAGMA user_version"
            o5.c r1 = r5.J0(r1)
            r1.H0()     // Catch: java.lang.Throwable -> L90
            r2 = 0
            long r2 = r1.n0(r2)     // Catch: java.lang.Throwable -> L90
            int r2 = (int) r2
            r1.close()
            androidx.room.x r1 = r4.f33805d
            int r3 = r1.getVersion()
            if (r2 == r3) goto L8c
            java.lang.String r3 = "BEGIN EXCLUSIVE TRANSACTION"
            H1.a.j(r3, r5)
            if (r2 != 0) goto L52
            r4.f(r5)     // Catch: java.lang.Throwable -> L50
            goto L59
        L50:
            r0 = move-exception
            goto L6f
        L52:
            int r3 = r1.getVersion()     // Catch: java.lang.Throwable -> L50
            r4.g(r5, r2, r3)     // Catch: java.lang.Throwable -> L50
        L59:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L50
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L50
            int r0 = r1.getVersion()     // Catch: java.lang.Throwable -> L50
            r2.append(r0)     // Catch: java.lang.Throwable -> L50
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L50
            H1.a.j(r0, r5)     // Catch: java.lang.Throwable -> L50
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L50
            goto L73
        L6f:
            ai.q$a r0 = p020ai.r.a(r0)
        L73:
            boolean r1 = r0 instanceof ai.q.a
            if (r1 != 0) goto L7f
            r1 = r0
            kotlin.Unit r1 = (kotlin.Unit) r1
            java.lang.String r1 = "END TRANSACTION"
            H1.a.j(r1, r5)
        L7f:
            java.lang.Throwable r0 = p020ai.q.a(r0)
            if (r0 != 0) goto L86
            goto L8c
        L86:
            java.lang.String r4 = "ROLLBACK TRANSACTION"
            H1.a.j(r4, r5)
            throw r0
        L8c:
            r4.h(r5)
            return
        L90:
            r4 = move-exception
            throw r4     // Catch: java.lang.Throwable -> L92
        L92:
            r5 = move-exception
            N5.b0.b(r1, r4)
            throw r5
    }

    public static void b(p295o5.a r5) {
            java.lang.String r0 = "PRAGMA busy_timeout"
            o5.c r0 = r5.J0(r0)
            r0.H0()     // Catch: java.lang.Throwable -> L1d
            r1 = 0
            long r1 = r0.n0(r1)     // Catch: java.lang.Throwable -> L1d
            r0.close()
            r3 = 3000(0xbb8, double:1.482E-320)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L1c
            java.lang.String r0 = "PRAGMA busy_timeout = 3000"
            H1.a.j(r0, r5)
        L1c:
            return
        L1d:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> L1f
        L1f:
            r1 = move-exception
            N5.b0.b(r0, r5)
            throw r1
    }

    public abstract java.util.List<androidx.room.w.b> c();

    public abstract androidx.room.C2969c d();

    public abstract androidx.room.x e();

    public final void f(p295o5.a r8) {
            r7 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"
            o5.c r0 = r8.J0(r0)
            boolean r1 = r0.H0()     // Catch: java.lang.Throwable -> L1e
            r2 = 0
            if (r1 == 0) goto L20
            long r3 = r0.n0(r2)     // Catch: java.lang.Throwable -> L1e
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L20
            r2 = 1
            goto L20
        L1e:
            r7 = move-exception
            goto L86
        L20:
            r0.close()
            androidx.room.x r0 = r7.e()
            r0.createAllTables(r8)
            if (r2 != 0) goto L53
            androidx.room.x r0 = r7.e()
            androidx.room.x$a r0 = r0.onValidateSchema(r8)
            boolean r1 = r0.f33846a
            if (r1 == 0) goto L39
            goto L53
        L39:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "Pre-packaged database has an invalid schema: "
            r8.<init>(r1)
            java.lang.String r0 = r0.f33847b
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L53:
            r7.i(r8)
            androidx.room.x r0 = r7.e()
            r0.onCreate(r8)
            java.util.List r7 = r7.c()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L67:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L85
            java.lang.Object r0 = r7.next()
            androidx.room.w$b r0 = (androidx.room.w.b) r0
            r0.getClass()
            boolean r0 = r8 instanceof p137g5.a
            if (r0 == 0) goto L67
            r0 = r8
            g5.a r0 = (p137g5.a) r0
            java.lang.String r1 = "db"
            p5.b r0 = r0.f58609a
            kotlin.jvm.internal.l.g(r0, r1)
            goto L67
        L85:
            return
        L86:
            throw r7     // Catch: java.lang.Throwable -> L87
        L87:
            r8 = move-exception
            N5.b0.b(r0, r7)
            throw r8
    }

    public final void g(p295o5.a r12, int r13, int r14) {
            r11 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r12, r0)
            androidx.room.c r0 = r11.d()
            androidx.room.w$e r0 = r0.f33728d
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = 1
            r2 = 0
            if (r13 != r14) goto L18
            bi.x r0 = p042bi.x.f36258a
            goto La4
        L18:
            if (r14 <= r13) goto L1c
            r3 = r1
            goto L1d
        L1c:
            r3 = r2
        L1d:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = r13
        L23:
            if (r3 == 0) goto L28
            if (r5 >= r14) goto La3
            goto L2a
        L28:
            if (r5 <= r14) goto La3
        L2a:
            java.util.LinkedHashMap r6 = r0.f33829a
            r7 = 0
            if (r3 == 0) goto L47
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            java.lang.Object r6 = r6.get(r8)
            java.util.TreeMap r6 = (java.util.TreeMap) r6
            if (r6 != 0) goto L3d
        L3b:
            r9 = r7
            goto L5d
        L3d:
            java.util.NavigableSet r8 = r6.descendingKeySet()
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r6, r8)
            goto L5d
        L47:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            java.lang.Object r6 = r6.get(r8)
            java.util.TreeMap r6 = (java.util.TreeMap) r6
            if (r6 != 0) goto L54
            goto L3b
        L54:
            java.util.Set r8 = r6.keySet()
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r6, r8)
        L5d:
            if (r9 != 0) goto L60
            goto La1
        L60:
            java.lang.Object r6 = r9.component1()
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r8 = r9.component2()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L70:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L9e
            java.lang.Object r9 = r8.next()
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            if (r3 == 0) goto L89
            int r10 = r5 + 1
            if (r10 > r9) goto L70
            if (r9 > r14) goto L70
            goto L8d
        L89:
            if (r14 > r9) goto L70
            if (r9 >= r5) goto L70
        L8d:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r9)
            java.lang.Object r5 = r6.get(r5)
            kotlin.jvm.internal.l.d(r5)
            r4.add(r5)
            r6 = r1
            r5 = r9
            goto L9f
        L9e:
            r6 = r2
        L9f:
            if (r6 != 0) goto L23
        La1:
            r0 = r7
            goto La4
        La3:
            r0 = r4
        La4:
            if (r0 == 0) goto Lf4
            androidx.room.x r13 = r11.e()
            r13.onPreMigrate(r12)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r13 = r0.iterator()
        Lb3:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto Lc3
            java.lang.Object r14 = r13.next()
            h5.a r14 = (p157h5.a) r14
            r14.a(r12)
            goto Lb3
        Lc3:
            androidx.room.x r13 = r11.e()
            androidx.room.x$a r13 = r13.onValidateSchema(r12)
            boolean r14 = r13.f33846a
            if (r14 == 0) goto Lda
            androidx.room.x r13 = r11.e()
            r13.onPostMigrate(r12)
            r11.i(r12)
            return
        Lda:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r14 = "Migration didn't properly handle: "
            r12.<init>(r14)
            java.lang.String r13 = r13.f33847b
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        Lf4:
            androidx.room.c r0 = r11.d()
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r0, r3)
            r3 = 0
            if (r13 <= r14) goto L105
            boolean r4 = r0.l
            if (r4 == 0) goto L105
            goto L118
        L105:
            boolean r4 = r0.f33735k
            if (r4 == 0) goto L118
            java.util.Set<java.lang.Integer> r0 = r0.f33736m
            if (r0 == 0) goto L117
            java.lang.Integer r4 = java.lang.Integer.valueOf(r13)
            boolean r0 = r0.contains(r4)
            if (r0 != 0) goto L118
        L117:
            r3 = 1
        L118:
            if (r3 != 0) goto L1ed
            androidx.room.c r13 = r11.d()
            boolean r13 = r13.f33742s
            if (r13 == 0) goto L1b6
            java.lang.String r13 = "SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'"
            o5.c r13 = r12.J0(r13)
            ci.b r14 = Bd.c.i()     // Catch: java.lang.Throwable -> L15e
        L12c:
            boolean r0 = r13.H0()     // Catch: java.lang.Throwable -> L15e
            if (r0 == 0) goto L160
            java.lang.String r0 = r13.y0(r2)     // Catch: java.lang.Throwable -> L15e
            java.lang.String r3 = "sqlite_"
            boolean r3 = Gj.w.E(r0, r3, r2)     // Catch: java.lang.Throwable -> L15e
            if (r3 != 0) goto L12c
            java.lang.String r3 = "android_metadata"
            boolean r3 = r0.equals(r3)     // Catch: java.lang.Throwable -> L15e
            if (r3 == 0) goto L147
            goto L12c
        L147:
            java.lang.String r3 = r13.y0(r1)     // Catch: java.lang.Throwable -> L15e
            java.lang.String r4 = "view"
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)     // Catch: java.lang.Throwable -> L15e
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L15e
            kotlin.Pair r4 = new kotlin.Pair     // Catch: java.lang.Throwable -> L15e
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L15e
            r14.add(r4)     // Catch: java.lang.Throwable -> L15e
            goto L12c
        L15e:
            r11 = move-exception
            goto L1b0
        L160:
            ci.b r14 = Bd.c.d(r14)     // Catch: java.lang.Throwable -> L15e
            r13.close()
            java.util.ListIterator r13 = r14.listIterator(r2)
        L16b:
            r14 = r13
            ci.b$b r14 = (p064ci.b.C0454b) r14
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L1bd
            java.lang.Object r14 = r14.next()
            kotlin.Pair r14 = (kotlin.Pair) r14
            java.lang.Object r0 = r14.component1()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r14 = r14.component2()
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L19e
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r1 = "DROP VIEW IF EXISTS "
            r14.<init>(r1)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            H1.a.j(r14, r12)
            goto L16b
        L19e:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r1 = "DROP TABLE IF EXISTS "
            r14.<init>(r1)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            H1.a.j(r14, r12)
            goto L16b
        L1b0:
            throw r11     // Catch: java.lang.Throwable -> L1b1
        L1b1:
            r12 = move-exception
            N5.b0.b(r13, r11)
            throw r12
        L1b6:
            androidx.room.x r13 = r11.e()
            r13.dropAllTables(r12)
        L1bd:
            java.util.List r13 = r11.c()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
        L1c7:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L1e5
            java.lang.Object r14 = r13.next()
            androidx.room.w$b r14 = (androidx.room.w.b) r14
            r14.getClass()
            boolean r14 = r12 instanceof p137g5.a
            if (r14 == 0) goto L1c7
            r14 = r12
            g5.a r14 = (p137g5.a) r14
            java.lang.String r0 = "db"
            p5.b r14 = r14.f58609a
            kotlin.jvm.internal.l.g(r14, r0)
            goto L1c7
        L1e5:
            androidx.room.x r11 = r11.e()
            r11.createAllTables(r12)
            return
        L1ed:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "A migration from "
            r12.<init>(r0)
            r12.append(r13)
            java.lang.String r13 = " to "
            r12.append(r13)
            r12.append(r14)
            java.lang.String r13 = " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions."
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }

    public final void h(p295o5.a r10) {
            r9 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "Pre-packaged database has an invalid schema: "
            java.lang.String r1 = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'"
            o5.c r1 = r10.J0(r1)
            boolean r2 = r1.H0()     // Catch: java.lang.Throwable -> L21
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L24
            long r5 = r1.n0(r4)     // Catch: java.lang.Throwable -> L21
            r7 = 0
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 == 0) goto L24
            r2 = r3
            goto L25
        L21:
            r9 = move-exception
            goto L111
        L24:
            r2 = r4
        L25:
            r1.close()
            if (r2 == 0) goto L8d
            java.lang.String r0 = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"
            o5.c r0 = r10.J0(r0)
            boolean r1 = r0.H0()     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L3d
            java.lang.String r1 = r0.y0(r4)     // Catch: java.lang.Throwable -> L3b
            goto L3e
        L3b:
            r9 = move-exception
            goto L87
        L3d:
            r1 = 0
        L3e:
            r0.close()
            androidx.room.x r0 = r9.e()
            java.lang.String r0 = r0.getIdentityHash()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto Ldb
            androidx.room.x r0 = r9.e()
            java.lang.String r0 = r0.getLegacyIdentityHash()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L5f
            goto Ldb
        L5f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: "
            r0.<init>(r2)
            androidx.room.x r9 = r9.e()
            java.lang.String r9 = r9.getIdentityHash()
            r0.append(r9)
            java.lang.String r9 = ", found: "
            r0.append(r9)
            r0.append(r1)
            java.lang.String r9 = r0.toString()
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L87:
            throw r9     // Catch: java.lang.Throwable -> L88
        L88:
            r10 = move-exception
            N5.b0.b(r0, r9)
            throw r10
        L8d:
            java.lang.String r1 = "BEGIN EXCLUSIVE TRANSACTION"
            H1.a.j(r1, r10)
            androidx.room.x r1 = r9.e()     // Catch: java.lang.Throwable -> Lab
            androidx.room.x$a r1 = r1.onValidateSchema(r10)     // Catch: java.lang.Throwable -> Lab
            boolean r2 = r1.f33846a     // Catch: java.lang.Throwable -> Lab
            if (r2 == 0) goto Lad
            androidx.room.x r0 = r9.e()     // Catch: java.lang.Throwable -> Lab
            r0.onPostMigrate(r10)     // Catch: java.lang.Throwable -> Lab
            r9.i(r10)     // Catch: java.lang.Throwable -> Lab
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lab
            goto Lc9
        Lab:
            r0 = move-exception
            goto Lc5
        Lad:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lab
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lab
            r4.<init>(r0)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r0 = r1.f33847b     // Catch: java.lang.Throwable -> Lab
            r4.append(r0)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> Lab
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lab
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Lab
            throw r2     // Catch: java.lang.Throwable -> Lab
        Lc5:
            ai.q$a r0 = p020ai.r.a(r0)
        Lc9:
            boolean r1 = r0 instanceof ai.q.a
            if (r1 != 0) goto Ld5
            r1 = r0
            kotlin.Unit r1 = (kotlin.Unit) r1
            java.lang.String r1 = "END TRANSACTION"
            H1.a.j(r1, r10)
        Ld5:
            java.lang.Throwable r0 = p020ai.q.a(r0)
            if (r0 != 0) goto L10b
        Ldb:
            androidx.room.x r0 = r9.e()
            r0.onOpen(r10)
            java.util.List r0 = r9.c()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        Lec:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L108
            java.lang.Object r1 = r0.next()
            androidx.room.w$b r1 = (androidx.room.w.b) r1
            r1.getClass()
            boolean r2 = r10 instanceof p137g5.a
            if (r2 == 0) goto Lec
            r2 = r10
            g5.a r2 = (p137g5.a) r2
            p5.b r2 = r2.f58609a
            r1.a(r2)
            goto Lec
        L108:
            r9.f33719a = r3
            return
        L10b:
            java.lang.String r9 = "ROLLBACK TRANSACTION"
            H1.a.j(r9, r10)
            throw r0
        L111:
            throw r9     // Catch: java.lang.Throwable -> L112
        L112:
            r10 = move-exception
            N5.b0.b(r1, r9)
            throw r10
    }

    public final void i(p295o5.a r3) {
            r2 = this;
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"
            H1.a.j(r0, r3)
            androidx.room.x r2 = r2.e()
            java.lang.String r2 = r2.getIdentityHash()
            java.lang.String r0 = "hash"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '"
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = "')"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            H1.a.j(r2, r3)
            return
    }
}
