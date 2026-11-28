package Qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Qg.g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final java.lang.Object f15835m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p229kg.f f15836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Tg.c f15837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Sg.c f15838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Qg.n f15839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p326pg.p<Sg.b> f15840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Qg.l f15841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Object f15842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f15843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p345qg.o f15844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.String f15845j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.HashSet f15846k;
    public final java.util.ArrayList l;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15847a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f15848b = null;

        static {
                Tg.f$b[] r0 = Tg.f.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Qg.f.a.f15848b = r0
                r1 = 1
                Tg.f$b r2 = Tg.f.b.OK     // Catch: java.lang.NoSuchFieldError -> L12
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                r0 = 2
                int[] r2 = Qg.f.a.f15848b     // Catch: java.lang.NoSuchFieldError -> L1d
                Tg.f$b r3 = Tg.f.b.BAD_CONFIG     // Catch: java.lang.NoSuchFieldError -> L1d
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r2 = Qg.f.a.f15848b     // Catch: java.lang.NoSuchFieldError -> L28
                Tg.f$b r3 = Tg.f.b.AUTH_ERROR     // Catch: java.lang.NoSuchFieldError -> L28
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r4 = 3
                r2[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                Tg.d$a[] r2 = Tg.d.a.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                Qg.f.a.f15847a = r2
                Tg.d$a r3 = Tg.d.a.OK     // Catch: java.lang.NoSuchFieldError -> L39
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L39
                r2[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L39
            L39:
                int[] r1 = Qg.f.a.f15847a     // Catch: java.lang.NoSuchFieldError -> L43
                Tg.d$a r2 = Tg.d.a.BAD_CONFIG     // Catch: java.lang.NoSuchFieldError -> L43
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r1[r2] = r0     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                return
        }
    }

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Qg.f.f15835m = r0
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r1 = 1
            r0.<init>(r1)
            return
    }

    @android.annotation.SuppressLint({"ThreadPoolCreation"})
    public f() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @android.annotation.SuppressLint({"ThreadPoolCreation"})
    public f(p229kg.f r6, Pg.b r7, java.util.concurrent.ExecutorService r8, p345qg.o r9) {
            r5 = this;
            Tg.c r0 = new Tg.c
            r6.a()
            android.content.Context r1 = r6.f62893a
            r0.<init>(r1, r7)
            Sg.c r7 = new Sg.c
            r7.<init>(r6)
            Oc.c r1 = Oc.c.f14928b
            if (r1 != 0) goto L1b
            Oc.c r1 = new Oc.c
            r2 = 3
            r1.<init>(r2)
            Oc.c.f14928b = r1
        L1b:
            Oc.c r1 = Oc.c.f14928b
            Qg.n r2 = Qg.n.f15856d
            if (r2 != 0) goto L28
            Qg.n r2 = new Qg.n
            r2.<init>(r1)
            Qg.n.f15856d = r2
        L28:
            Qg.n r1 = Qg.n.f15856d
            pg.p r2 = new pg.p
            Qg.c r3 = new Qg.c
            r3.<init>(r6)
            r2.<init>(r3)
            Qg.l r3 = new Qg.l
            r3.<init>()
            r5.<init>()
            java.lang.Object r4 = new java.lang.Object
            r4.<init>()
            r5.f15842g = r4
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            r5.f15846k = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5.l = r4
            r5.f15836a = r6
            r5.f15837b = r0
            r5.f15838c = r7
            r5.f15839d = r1
            r5.f15840e = r2
            r5.f15841f = r3
            r5.f15843h = r8
            r5.f15844i = r9
            return
    }

    public final void a() {
            r5 = this;
            java.lang.Object r0 = Qg.f.f15835m
            monitor-enter(r0)
            kg.f r1 = r5.f15836a     // Catch: java.lang.Throwable -> L45
            r1.a()     // Catch: java.lang.Throwable -> L45
            android.content.Context r1 = r1.f62893a     // Catch: java.lang.Throwable -> L45
            Qg.b r1 = Qg.b.c(r1)     // Catch: java.lang.Throwable -> L45
            Sg.c r2 = r5.f15838c     // Catch: java.lang.Throwable -> L3d
            Sg.a r2 = r2.c()     // Catch: java.lang.Throwable -> L3d
            Sg.c$a r3 = Sg.c.a.NOT_GENERATED     // Catch: java.lang.Throwable -> L3d
            Sg.c$a r4 = r2.f20627c     // Catch: java.lang.Throwable -> L3d
            if (r4 == r3) goto L21
            Sg.c$a r3 = Sg.c.a.ATTEMPT_MIGRATION     // Catch: java.lang.Throwable -> L3d
            if (r4 != r3) goto L1f
            goto L21
        L1f:
            r3 = 0
            goto L22
        L21:
            r3 = 1
        L22:
            if (r3 == 0) goto L3f
            java.lang.String r3 = r5.d(r2)     // Catch: java.lang.Throwable -> L3d
            Sg.c r4 = r5.f15838c     // Catch: java.lang.Throwable -> L3d
            Sg.a$a r2 = r2.h()     // Catch: java.lang.Throwable -> L3d
            r2.f20633a = r3     // Catch: java.lang.Throwable -> L3d
            Sg.c$a r3 = Sg.c.a.UNREGISTERED     // Catch: java.lang.Throwable -> L3d
            r2.b(r3)     // Catch: java.lang.Throwable -> L3d
            Sg.a r2 = r2.a()     // Catch: java.lang.Throwable -> L3d
            r4.b(r2)     // Catch: java.lang.Throwable -> L3d
            goto L3f
        L3d:
            r5 = move-exception
            goto L57
        L3f:
            if (r1 == 0) goto L47
            r1.d()     // Catch: java.lang.Throwable -> L45
            goto L47
        L45:
            r5 = move-exception
            goto L5d
        L47:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L45
            r5.g(r2)
            qg.o r0 = r5.f15844i
            Qg.e r1 = new Qg.e
            r2 = 0
            r1.<init>(r5, r2)
            r0.execute(r1)
            return
        L57:
            if (r1 == 0) goto L5c
            r1.d()     // Catch: java.lang.Throwable -> L45
        L5c:
            throw r5     // Catch: java.lang.Throwable -> L45
        L5d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L45
            throw r5
    }

    public final Sg.a b(Sg.a r15) throws Qg.h {
            r14 = this;
            kg.f r0 = r14.f15836a
            r0.a()
            kg.g r0 = r0.f62895c
            java.lang.String r0 = r0.f62906a
            java.lang.String r1 = r15.f20626b
            kg.f r2 = r14.f15836a
            r2.a()
            kg.g r2 = r2.f62895c
            java.lang.String r2 = r2.f62912g
            java.lang.String r3 = r15.f20629e
            Tg.c r4 = r14.f15837b
            Tg.e r5 = r4.f21531c
            boolean r6 = r5.a()
            java.lang.String r7 = "Firebase Installations Service is unavailable. Please try again later."
            if (r6 == 0) goto L155
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "projects/"
            r6.<init>(r8)
            r6.append(r2)
            java.lang.String r8 = "/installations/"
            r6.append(r8)
            r6.append(r1)
            java.lang.String r1 = "/authTokens:generate"
            r6.append(r1)
            java.lang.String r1 = r6.toString()
            java.net.URL r1 = Tg.c.a(r1)
            r6 = 0
            r8 = r6
        L43:
            r9 = 1
            if (r8 > r9) goto L14f
            r10 = 32771(0x8003, float:4.5922E-41)
            android.net.TrafficStats.setThreadStatsTag(r10)
            java.net.HttpURLConnection r10 = r4.c(r1, r0)
            java.lang.String r11 = "POST"
            r10.setRequestMethod(r11)     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            java.lang.String r11 = "Authorization"
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            r12.<init>()     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            java.lang.String r13 = "FIS_v2 "
            r12.append(r13)     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            r12.append(r3)     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            r10.addRequestProperty(r11, r12)     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            r10.setDoOutput(r9)     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            Tg.c.h(r10)     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            int r11 = r10.getResponseCode()     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            r5.b(r11)     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            r12 = 200(0xc8, float:2.8E-43)
            if (r11 < r12) goto L82
            r12 = 300(0x12c, float:4.2E-43)
            if (r11 >= r12) goto L82
            r12 = r9
            goto L83
        L82:
            r12 = r6
        L83:
            r13 = 0
            if (r12 == 0) goto L91
            Tg.b r0 = Tg.c.f(r10)     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
        L8a:
            r10.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            goto Ld6
        L91:
            Tg.c.b(r10, r13, r0, r2)     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            r12 = 401(0x191, float:5.62E-43)
            if (r11 == r12) goto Lc9
            r12 = 404(0x194, float:5.66E-43)
            if (r11 != r12) goto L9d
            goto Lc9
        L9d:
            r12 = 429(0x1ad, float:6.01E-43)
            if (r11 == r12) goto Lc1
            r12 = 500(0x1f4, float:7.0E-43)
            if (r11 < r12) goto Lb1
            r12 = 600(0x258, float:8.41E-43)
            if (r11 >= r12) goto Lb1
        La9:
            r10.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            goto L14b
        Lb1:
            Tg.b$a r11 = Tg.f.a()     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            Tg.f$b r12 = Tg.f.b.BAD_CONFIG     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            r11.f21526c = r12     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            Tg.b r0 = r11.a()     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            goto L8a
        Lbe:
            r14 = move-exception
            goto L144
        Lc1:
            Qg.h r9 = new Qg.h     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            java.lang.String r11 = "Firebase servers have received too many requests from this client in a short period of time. Please try again later."
            r9.<init>(r11)     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            throw r9     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
        Lc9:
            Tg.b$a r11 = Tg.f.a()     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            Tg.f$b r12 = Tg.f.b.AUTH_ERROR     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            r11.f21526c = r12     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            Tg.b r0 = r11.a()     // Catch: java.lang.Throwable -> La9 java.lang.Throwable -> La9 java.lang.Throwable -> Lbe
            goto L8a
        Ld6:
            int[] r1 = Qg.f.a.f15848b
            Tg.f$b r2 = r0.f21523c
            int r2 = r2.ordinal()
            r1 = r1[r2]
            if (r1 == r9) goto L115
            r0 = 2
            if (r1 == r0) goto L103
            r0 = 3
            if (r1 != r0) goto Lfd
            monitor-enter(r14)
            r14.f15845j = r13     // Catch: java.lang.Throwable -> Lfa
            monitor-exit(r14)
            Sg.a$a r14 = r15.h()
            Sg.c$a r15 = Sg.c.a.NOT_GENERATED
            r14.b(r15)
            Sg.a r14 = r14.a()
            return r14
        Lfa:
            r15 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> Lfa
            throw r15
        Lfd:
            Qg.h r14 = new Qg.h
            r14.<init>(r7)
            throw r14
        L103:
            Sg.a$a r14 = r15.h()
            java.lang.String r15 = "BAD CONFIG"
            r14.f20639g = r15
            Sg.c$a r15 = Sg.c.a.REGISTER_ERROR
            r14.b(r15)
            Sg.a r14 = r14.a()
            return r14
        L115:
            Qg.n r14 = r14.f15839d
            r14.getClass()
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
            Oc.c r14 = r14.f15857a
            r14.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            long r1 = r1.toSeconds(r2)
            Sg.a$a r14 = r15.h()
            java.lang.String r15 = r0.f21521a
            r14.f20635c = r15
            long r3 = r0.f21522b
            java.lang.Long r15 = java.lang.Long.valueOf(r3)
            r14.f20637e = r15
            java.lang.Long r15 = java.lang.Long.valueOf(r1)
            r14.f20638f = r15
            Sg.a r14 = r14.a()
            return r14
        L144:
            r10.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            throw r14
        L14b:
            int r8 = r8 + 1
            goto L43
        L14f:
            Qg.h r14 = new Qg.h
            r14.<init>(r7)
            throw r14
        L155:
            Qg.h r14 = new Qg.h
            r14.<init>(r7)
            throw r14
    }

    public final void c() {
            r4 = this;
            kg.f r4 = r4.f15836a
            r4.a()
            kg.g r0 = r4.f62895c
            java.lang.String r0 = r0.f62907b
            java.lang.String r1 = "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options."
            p283ne.C5538m.f(r0, r1)
            r4.a()
            kg.g r0 = r4.f62895c
            java.lang.String r0 = r0.f62912g
            java.lang.String r2 = "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options."
            p283ne.C5538m.f(r0, r2)
            r4.a()
            kg.g r0 = r4.f62895c
            java.lang.String r0 = r0.f62906a
            java.lang.String r2 = "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options."
            p283ne.C5538m.f(r0, r2)
            r4.a()
            kg.g r0 = r4.f62895c
            java.lang.String r0 = r0.f62907b
            java.util.regex.Pattern r3 = Qg.n.f15855c
            java.lang.String r3 = ":"
            boolean r0 = r0.contains(r3)
            p283ne.C5538m.a(r1, r0)
            r4.a()
            kg.g r4 = r4.f62895c
            java.lang.String r4 = r4.f62906a
            java.util.regex.Pattern r0 = Qg.n.f15855c
            java.util.regex.Matcher r4 = r0.matcher(r4)
            boolean r4 = r4.matches()
            p283ne.C5538m.a(r2, r4)
            return
    }

    public final java.lang.String d(Sg.a r6) {
            r5 = this;
            kg.f r0 = r5.f15836a
            r0.a()
            java.lang.String r0 = r0.f62894b
            java.lang.String r1 = "CHIME_ANDROID_SDK"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1e
            kg.f r0 = r5.f15836a
            r0.a()
            java.lang.String r1 = "[DEFAULT]"
            java.lang.String r0 = r0.f62894b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5d
        L1e:
            Sg.c$a r6 = r6.f20627c
            Sg.c$a r0 = Sg.c.a.ATTEMPT_MIGRATION
            if (r6 != r0) goto L5d
            pg.p<Sg.b> r6 = r5.f15840e
            java.lang.Object r6 = r6.get()
            Sg.b r6 = (Sg.b) r6
            android.content.SharedPreferences r0 = r6.f20641a
            monitor-enter(r0)
            android.content.SharedPreferences r1 = r6.f20641a     // Catch: java.lang.Throwable -> L40
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L40
            android.content.SharedPreferences r2 = r6.f20641a     // Catch: java.lang.Throwable -> L58
            java.lang.String r3 = "|S|id"
            r4 = 0
            java.lang.String r2 = r2.getString(r3, r4)     // Catch: java.lang.Throwable -> L58
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            if (r2 == 0) goto L42
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L40
            goto L47
        L40:
            r5 = move-exception
            goto L5b
        L42:
            java.lang.String r2 = r6.a()     // Catch: java.lang.Throwable -> L40
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L40
        L47:
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            if (r6 == 0) goto L57
            Qg.l r5 = r5.f15841f
            r5.getClass()
            java.lang.String r5 = Qg.l.a()
            return r5
        L57:
            return r2
        L58:
            r5 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            throw r5     // Catch: java.lang.Throwable -> L40
        L5b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L40
            throw r5
        L5d:
            Qg.l r5 = r5.f15841f
            r5.getClass()
            java.lang.String r5 = Qg.l.a()
            return r5
    }

    public final Sg.a e(Sg.a r23) throws Qg.h {
            r22 = this;
            r0 = r22
            r1 = r23
            java.lang.String r2 = r1.f20626b
            r4 = 0
            if (r2 == 0) goto L6a
            int r2 = r2.length()
            r5 = 11
            if (r2 != r5) goto L6a
            pg.p<Sg.b> r2 = r0.f15840e
            java.lang.Object r2 = r2.get()
            Sg.b r2 = (Sg.b) r2
            android.content.SharedPreferences r5 = r2.f20641a
            monitor-enter(r5)
            java.lang.String[] r6 = Sg.b.f20640c     // Catch: java.lang.Throwable -> L61
            r7 = 0
        L1f:
            r8 = 4
            if (r7 >= r8) goto L66
            r8 = r6[r7]     // Catch: java.lang.Throwable -> L61
            java.lang.String r9 = r2.f20642b     // Catch: java.lang.Throwable -> L61
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            java.lang.String r11 = "|T|"
            r10.<init>(r11)     // Catch: java.lang.Throwable -> L61
            r10.append(r9)     // Catch: java.lang.Throwable -> L61
            java.lang.String r9 = "|"
            r10.append(r9)     // Catch: java.lang.Throwable -> L61
            r10.append(r8)     // Catch: java.lang.Throwable -> L61
            java.lang.String r8 = r10.toString()     // Catch: java.lang.Throwable -> L61
            android.content.SharedPreferences r9 = r2.f20641a     // Catch: java.lang.Throwable -> L61
            java.lang.String r8 = r9.getString(r8, r4)     // Catch: java.lang.Throwable -> L61
            if (r8 == 0) goto L63
            boolean r9 = r8.isEmpty()     // Catch: java.lang.Throwable -> L61
            if (r9 != 0) goto L63
            java.lang.String r2 = "{"
            boolean r2 = r8.startsWith(r2)     // Catch: java.lang.Throwable -> L61
            if (r2 == 0) goto L5e
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L5f java.lang.Throwable -> L61
            r2.<init>(r8)     // Catch: org.json.JSONException -> L5f java.lang.Throwable -> L61
            java.lang.String r6 = "token"
            java.lang.String r4 = r2.getString(r6)     // Catch: org.json.JSONException -> L5f java.lang.Throwable -> L61
            goto L5f
        L5e:
            r4 = r8
        L5f:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            goto L6a
        L61:
            r0 = move-exception
            goto L68
        L63:
            int r7 = r7 + 1
            goto L1f
        L66:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            goto L6a
        L68:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            throw r0
        L6a:
            Tg.c r2 = r0.f15837b
            kg.f r5 = r0.f15836a
            r5.a()
            kg.g r5 = r5.f62895c
            java.lang.String r5 = r5.f62906a
            java.lang.String r6 = r1.f20626b
            kg.f r7 = r0.f15836a
            r7.a()
            kg.g r7 = r7.f62895c
            java.lang.String r7 = r7.f62912g
            kg.f r8 = r0.f15836a
            r8.a()
            kg.g r8 = r8.f62895c
            java.lang.String r8 = r8.f62907b
            Tg.e r9 = r2.f21531c
            boolean r10 = r9.a()
            java.lang.String r11 = "Firebase Installations Service is unavailable. Please try again later."
            if (r10 == 0) goto L19b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r12 = "projects/"
            r10.<init>(r12)
            r10.append(r7)
            java.lang.String r12 = "/installations"
            r10.append(r12)
            java.lang.String r10 = r10.toString()
            java.net.URL r10 = Tg.c.a(r10)
            r12 = 0
        Lab:
            r13 = 1
            if (r12 > r13) goto L195
            r14 = 32769(0x8001, float:4.5919E-41)
            android.net.TrafficStats.setThreadStatsTag(r14)
            java.net.HttpURLConnection r14 = r2.c(r10, r5)
            java.lang.String r15 = "POST"
            r14.setRequestMethod(r15)     // Catch: java.lang.Throwable -> Lc8 java.lang.Throwable -> Lfc
            r14.setDoOutput(r13)     // Catch: java.lang.Throwable -> Lc8 java.lang.Throwable -> Lfc
            if (r4 == 0) goto Lcb
            java.lang.String r15 = "x-goog-fis-android-iid-migration-auth"
            r14.addRequestProperty(r15, r4)     // Catch: java.lang.Throwable -> Lc8 java.lang.Throwable -> Lfc
            goto Lcb
        Lc8:
            r0 = move-exception
            goto L18a
        Lcb:
            Tg.c.g(r14, r6, r8)     // Catch: java.lang.Throwable -> Lc8 java.lang.Throwable -> Lfc
            int r15 = r14.getResponseCode()     // Catch: java.lang.Throwable -> Lc8 java.lang.Throwable -> Lfc
            r9.b(r15)     // Catch: java.lang.Throwable -> Lc8 java.lang.Throwable -> Lfc
            r3 = 200(0xc8, float:2.8E-43)
            if (r15 < r3) goto Ldf
            r3 = 300(0x12c, float:4.2E-43)
            if (r15 >= r3) goto Ldf
            r3 = r13
            goto Le0
        Ldf:
            r3 = 0
        Le0:
            if (r3 == 0) goto Led
            Tg.a r2 = Tg.c.e(r14)     // Catch: java.lang.Throwable -> Lc8 java.lang.Throwable -> Lfc
            r14.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            goto L11b
        Led:
            Tg.c.b(r14, r8, r5, r7)     // Catch: java.lang.Throwable -> Lc8 java.lang.Throwable -> Lfc java.lang.Throwable -> Lfc
            r3 = 429(0x1ad, float:6.01E-43)
            if (r15 == r3) goto L182
            r3 = 500(0x1f4, float:7.0E-43)
            if (r15 < r3) goto L104
            r3 = 600(0x258, float:8.41E-43)
            if (r15 >= r3) goto L104
        Lfc:
            r14.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            goto L191
        L104:
            Tg.d$a r21 = Tg.d.a.BAD_CONFIG     // Catch: java.lang.Throwable -> Lc8 java.lang.Throwable -> Lfc java.lang.Throwable -> Lfc
            Tg.a r16 = new Tg.a     // Catch: java.lang.Throwable -> Lc8 java.lang.Throwable -> Lfc java.lang.Throwable -> Lfc
            r18 = 0
            r17 = 0
            r20 = 0
            r19 = 0
            r16.<init>(r17, r18, r19, r20, r21)     // Catch: java.lang.Throwable -> Lc8 java.lang.Throwable -> Lfc java.lang.Throwable -> Lfc
            r14.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            r2 = r16
        L11b:
            int[] r3 = Qg.f.a.f15847a
            Tg.d$a r4 = r2.f21520e
            int r4 = r4.ordinal()
            r3 = r3[r4]
            if (r3 == r13) goto L144
            r0 = 2
            if (r3 != r0) goto L13c
            Sg.a$a r0 = r1.h()
            java.lang.String r1 = "BAD CONFIG"
            r0.f20639g = r1
            Sg.c$a r1 = Sg.c.a.REGISTER_ERROR
            r0.b(r1)
            Sg.a r0 = r0.a()
            return r0
        L13c:
            Qg.h r0 = new Qg.h
            java.lang.String r1 = "Firebase Installations Service is unavailable. Please try again later."
            r0.<init>(r1)
            throw r0
        L144:
            java.lang.String r3 = r2.f21517b
            java.lang.String r4 = r2.f21518c
            Qg.n r0 = r0.f15839d
            r0.getClass()
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS
            Oc.c r0 = r0.f15857a
            r0.getClass()
            long r6 = java.lang.System.currentTimeMillis()
            long r5 = r5.toSeconds(r6)
            Tg.b r0 = r2.f21519d
            java.lang.String r2 = r0.f21521a
            long r7 = r0.f21522b
            Sg.a$a r0 = r1.h()
            r0.f20633a = r3
            Sg.c$a r1 = Sg.c.a.REGISTERED
            r0.b(r1)
            r0.f20635c = r2
            r0.f20636d = r4
            java.lang.Long r1 = java.lang.Long.valueOf(r7)
            r0.f20637e = r1
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            r0.f20638f = r1
            Sg.a r0 = r0.a()
            return r0
        L182:
            Qg.h r3 = new Qg.h     // Catch: java.lang.Throwable -> Lc8 java.lang.Throwable -> Lfc java.lang.Throwable -> Lfc
            java.lang.String r13 = "Firebase servers have received too many requests from this client in a short period of time. Please try again later."
            r3.<init>(r13)     // Catch: java.lang.Throwable -> Lc8 java.lang.Throwable -> Lfc java.lang.Throwable -> Lfc
            throw r3     // Catch: java.lang.Throwable -> Lc8 java.lang.Throwable -> Lfc java.lang.Throwable -> Lfc
        L18a:
            r14.disconnect()
            android.net.TrafficStats.clearThreadStatsTag()
            throw r0
        L191:
            int r12 = r12 + 1
            goto Lab
        L195:
            Qg.h r0 = new Qg.h
            r0.<init>(r11)
            throw r0
        L19b:
            Qg.h r0 = new Qg.h
            r0.<init>(r11)
            throw r0
    }

    public final void f(java.lang.Exception r3) {
            r2 = this;
            java.lang.Object r0 = r2.f15842g
            monitor-enter(r0)
            java.util.ArrayList r2 = r2.l     // Catch: java.lang.Throwable -> L1f
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L1f
        L9:
            boolean r1 = r2.hasNext()     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L21
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L1f
            Qg.m r1 = (Qg.m) r1     // Catch: java.lang.Throwable -> L1f
            boolean r1 = r1.a(r3)     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L9
            r2.remove()     // Catch: java.lang.Throwable -> L1f
            goto L9
        L1f:
            r2 = move-exception
            goto L23
        L21:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            throw r2
    }

    public final void g(Sg.a r3) {
            r2 = this;
            java.lang.Object r0 = r2.f15842g
            monitor-enter(r0)
            java.util.ArrayList r2 = r2.l     // Catch: java.lang.Throwable -> L1f
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L1f
        L9:
            boolean r1 = r2.hasNext()     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L21
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L1f
            Qg.m r1 = (Qg.m) r1     // Catch: java.lang.Throwable -> L1f
            boolean r1 = r1.b(r3)     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L9
            r2.remove()     // Catch: java.lang.Throwable -> L1f
            goto L9
        L1f:
            r2 = move-exception
            goto L23
        L21:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            throw r2
    }

    @Override // Qg.g
    public final Ve.F getId() {
            r4 = this;
            r4.c()
            monitor-enter(r4)
            java.lang.String r0 = r4.f15845j     // Catch: java.lang.Throwable -> L32
            monitor-exit(r4)
            if (r0 == 0) goto Le
            Ve.F r4 = Ve.n.e(r0)
            return r4
        Le:
            Ve.l r0 = new Ve.l
            r0.<init>()
            Qg.j r1 = new Qg.j
            r1.<init>(r0)
            java.lang.Object r2 = r4.f15842g
            monitor-enter(r2)
            java.util.ArrayList r3 = r4.l     // Catch: java.lang.Throwable -> L2f
            r3.add(r1)     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            Ve.F r0 = r0.f24187a
            java.util.concurrent.ExecutorService r1 = r4.f15843h
            A3.b r2 = new A3.b
            r3 = 2
            r2.<init>(r4, r3)
            r1.execute(r2)
            return r0
        L2f:
            r4 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            throw r4
        L32:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L32
            throw r0
    }

    @Override // Qg.g
    public final Ve.F getToken() {
            r4 = this;
            r4.c()
            Ve.l r0 = new Ve.l
            r0.<init>()
            Qg.i r1 = new Qg.i
            Qg.n r2 = r4.f15839d
            r1.<init>(r2, r0)
            java.lang.Object r2 = r4.f15842g
            monitor-enter(r2)
            java.util.ArrayList r3 = r4.l     // Catch: java.lang.Throwable -> L26
            r3.add(r1)     // Catch: java.lang.Throwable -> L26
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L26
            Qg.d r1 = new Qg.d
            r2 = 0
            r1.<init>(r4, r2)
            java.util.concurrent.ExecutorService r4 = r4.f15843h
            r4.execute(r1)
            Ve.F r4 = r0.f24187a
            return r4
        L26:
            r4 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L26
            throw r4
    }
}
