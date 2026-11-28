package N8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile Hd.b f13269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static N8.j f13270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.util.concurrent.ConcurrentLinkedQueue f13271j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static java.lang.String f13272k;
    public static java.lang.String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static java.lang.String f13273m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f13274n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f13275o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile F.C1093a<java.lang.String, java.lang.String> f13276p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ScheduledExecutorService f13277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N8.n f13278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public N8.m f13279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N8.j.e f13280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N8.j.f f13281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N8.j.a f13282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final N8.j.b f13283g;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N8.j f13284a;

        public a(N8.j r1) {
                r0 = this;
                r0.<init>()
                r0.f13284a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                N8.j r0 = r0.f13284a
                N8.j.a(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N8.j f13285a;

        public b(N8.j r1) {
                r0 = this;
                r0.<init>()
                r0.f13285a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                Hd.b r0 = N8.j.f13269h
                N8.j r2 = r2.f13285a
                N8.n r2 = r2.f13278b
                java.util.LinkedHashMap r0 = r2.b()
                r0.size()
                java.util.LinkedHashMap r0 = r2.b()
                int r0 = r0.size()
                r1 = 500(0x1f4, float:7.0E-43)
                if (r0 <= r1) goto L35
                android.database.sqlite.SQLiteDatabase r2 = r2.getWritableDatabase()
                r2.beginTransaction()
                java.lang.String r0 = "events"
                r1 = 0
                r2.delete(r0, r1, r1)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L32
                r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L32
                r2.endTransaction()
                return
            L2d:
                r0 = move-exception
                r2.endTransaction()
                throw r0
            L32:
                r2.endTransaction()
            L35:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Dh.e<java.lang.Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.figarometrics.events.Event f13286a;

        public c(com.apple.android.music.figarometrics.events.Event r1) {
                r0 = this;
                r0.<init>()
                r0.f13286a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Throwable r1) throws java.lang.Throwable {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                java.util.concurrent.ConcurrentLinkedQueue r1 = N8.j.f13271j
                com.apple.android.music.figarometrics.events.Event r0 = r0.f13286a
                r1.add(r0)
                r1.size()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements Dh.g<java.util.Map, com.apple.android.music.figarometrics.events.Event> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.figarometrics.events.Event f13287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ N8.j f13288b;

        public d(N8.j r1, com.apple.android.music.figarometrics.events.Event r2) {
                r0 = this;
                r0.<init>()
                r0.f13288b = r1
                r0.f13287a = r2
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final com.apple.android.music.figarometrics.events.Event mo3apply(java.util.Map r15) throws java.lang.Throwable {
                r14 = this;
                java.util.Map r15 = (java.util.Map) r15
                com.apple.android.music.figarometrics.events.Event r0 = r14.f13287a
                java.lang.String r1 = "xp_amp_music_cs_unidentified"
                java.lang.String r2 = "topic"
                if (r15 == 0) goto L129
                java.util.HashMap r3 = r0.getEventData()
                r3.putAll(r15)
                java.util.HashMap r15 = r0.getEventData()
                java.lang.Object r15 = r15.get(r2)
                N8.j r14 = r14.f13288b
                java.lang.String r3 = "xp_its_music_main"
                if (r15 != 0) goto L2b
                java.util.HashMap r15 = r0.getEventData()
                N8.m r4 = r14.f13279c
                r4.getClass()
                r15.put(r2, r3)
            L2b:
                boolean r15 = r0.hasBeenDuped()
                if (r15 != 0) goto Le3
                java.util.HashMap r15 = r0.getEventData()
                java.lang.Object r15 = r15.get(r2)
                N8.m r4 = r14.f13279c
                r4.getClass()
                boolean r15 = r15.equals(r3)
                if (r15 == 0) goto Le3
                F.a<java.lang.String, java.lang.String> r15 = N8.j.f13276p
                r3 = 1
                r4 = 0
                if (r15 == 0) goto L4c
                r15 = r3
                goto L4d
            L4c:
                r15 = r4
            L4d:
                if (r15 != 0) goto Le3
                com.apple.android.music.figarometrics.events.Event$EventType r15 = r0.getEventType()
                if (r15 != 0) goto L57
                goto Le3
            L57:
                com.apple.android.music.figarometrics.events.Event r15 = com.apple.android.music.figarometrics.events.Event.duplicateEvent(r0)
                java.util.Date r5 = new java.util.Date
                r5.<init>()
                java.text.SimpleDateFormat r6 = new java.text.SimpleDateFormat
                java.lang.String r7 = "dd-MM-yyyy"
                r6.<init>(r7)
                java.lang.String r5 = r6.format(r5)
                lb.a r7 = Oc.c.h()
                Ck.b0 r7 = r7.a()
                java.lang.Object r7 = r7.f2301a
                android.content.Context r7 = (android.content.Context) r7
                java.lang.String r8 = O8.a.a(r7)
                boolean r8 = r5.equals(r8)
                if (r8 != 0) goto L94
                android.content.SharedPreferences r8 = O8.a.C0148a.a(r7)
                android.content.SharedPreferences$Editor r8 = r8.edit()
                java.lang.String r9 = "key_private_client_id_timestamp_day"
                r8.putString(r9, r5)
                r8.apply()
                O8.a.b(r7, r4)
            L94:
                android.content.SharedPreferences r5 = O8.a.C0148a.a(r7)
                java.lang.String r8 = "key_private_client_id_event_count"
                int r4 = r5.getInt(r8, r4)
                java.util.UUID r5 = java.util.UUID.randomUUID()
                java.util.HashMap r8 = r15.getEventData()     // Catch: java.text.ParseException -> Lbd
                java.lang.String r9 = "eventTime"
                java.lang.String r10 = O8.a.a(r7)     // Catch: java.text.ParseException -> Lbd
                java.util.Date r6 = r6.parse(r10)     // Catch: java.text.ParseException -> Lbd
                long r10 = r6.getTime()     // Catch: java.text.ParseException -> Lbd
                long r12 = (long) r4     // Catch: java.text.ParseException -> Lbd
                long r10 = r10 + r12
                java.lang.Long r6 = java.lang.Long.valueOf(r10)     // Catch: java.text.ParseException -> Lbd
                r8.put(r9, r6)     // Catch: java.text.ParseException -> Lbd
            Lbd:
                java.util.HashMap r6 = r15.getEventData()
                java.lang.String r8 = "clientId"
                java.lang.String r9 = ""
                r6.put(r8, r9)
                java.util.HashMap r6 = r15.getEventData()
                java.lang.String r8 = "clientEventId"
                java.lang.String r5 = r5.toString()
                r6.put(r8, r5)
                java.util.HashMap r5 = r15.getEventData()
                r5.put(r2, r1)
                r14.d(r15)
                int r4 = r4 + r3
                O8.a.b(r7, r4)
            Le3:
                java.util.HashMap r15 = r0.getEventData()
                java.lang.Object r15 = r15.get(r2)
                N8.m r3 = r14.f13279c
                java.util.HashMap r3 = r3.f13300f
                if (r3 == 0) goto L129
                boolean r3 = r3.containsKey(r15)
                if (r3 == 0) goto L129
                N8.m r3 = r14.f13279c
                java.util.HashMap r3 = r3.f13300f
                java.lang.Object r3 = r3.get(r15)
                java.util.List r3 = (java.util.List) r3
                int r3 = r3.size()
                if (r3 <= 0) goto L129
                N8.m r14 = r14.f13279c
                java.util.HashMap r14 = r14.f13300f
                java.lang.Object r14 = r14.get(r15)
                java.util.List r14 = (java.util.List) r14
                java.util.Iterator r14 = r14.iterator()
            L115:
                boolean r15 = r14.hasNext()
                if (r15 == 0) goto L129
                java.lang.Object r15 = r14.next()
                java.lang.String r15 = (java.lang.String) r15
                java.util.HashMap r3 = r0.getEventData()
                r3.remove(r15)
                goto L115
            L129:
                java.util.HashMap r14 = r0.getEventData()
                java.lang.String r15 = "dsId"
                boolean r14 = r14.containsKey(r15)
                if (r14 == 0) goto L14a
                java.util.HashMap r14 = r0.getEventData()
                java.lang.Object r14 = r14.get(r2)
                boolean r14 = r14.equals(r1)
                if (r14 == 0) goto L14a
                java.util.HashMap r14 = r0.getEventData()
                r14.remove(r15)
            L14a:
                java.util.HashMap r14 = r0.getEventData()
                java.lang.String r15 = "userAgent"
                boolean r14 = r14.containsKey(r15)
                if (r14 != 0) goto L164
                java.util.HashMap r14 = r0.getEventData()
                Oc.c.h()
                java.lang.String r1 = p243lb.a.j()
                r14.put(r15, r1)
            L164:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements Dh.g<com.apple.android.music.figarometrics.events.Event, com.apple.android.music.figarometrics.events.Event> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N8.j f13289a;

        public e(N8.j r1) {
                r0 = this;
                r0.<init>()
                r0.f13289a = r1
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final com.apple.android.music.figarometrics.events.Event mo3apply(com.apple.android.music.figarometrics.events.Event r2) throws java.lang.Throwable {
                r1 = this;
                com.apple.android.music.figarometrics.events.Event r2 = (com.apple.android.music.figarometrics.events.Event) r2
                Hd.b r0 = N8.j.f13269h     // Catch: java.lang.IllegalStateException -> Lf
                r2.toString()     // Catch: java.lang.IllegalStateException -> Lf
                N8.j r1 = r1.f13289a     // Catch: java.lang.IllegalStateException -> Lf
                N8.n r1 = r1.f13278b     // Catch: java.lang.IllegalStateException -> Lf
                r1.c(r2)     // Catch: java.lang.IllegalStateException -> Lf
                return r2
            Lf:
                Hd.b r1 = N8.j.f13269h
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N8.j f13290a;

        public f(N8.j r1) {
                r0 = this;
                r0.<init>()
                r0.f13290a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                boolean r0 = N8.j.f13274n
                if (r0 == 0) goto L5
                return
            L5:
                N8.j r1 = r1.f13290a
                N8.j.a(r1)
                return
        }
    }

    static {
            java.util.concurrent.ConcurrentLinkedQueue r0 = new java.util.concurrent.ConcurrentLinkedQueue
            r0.<init>()
            N8.j.f13271j = r0
            r0 = 0
            N8.j.f13275o = r0
            return
    }

    public j() {
            r5 = this;
            r5.<init>()
            java.util.concurrent.ScheduledExecutorService r0 = java.util.concurrent.Executors.newSingleThreadScheduledExecutor()
            r5.f13277a = r0
            N8.j$e r0 = new N8.j$e
            r0.<init>(r5)
            r5.f13280d = r0
            N8.j$f r0 = new N8.j$f
            r0.<init>(r5)
            r5.f13281e = r0
            N8.j$a r0 = new N8.j$a
            r0.<init>(r5)
            r5.f13282f = r0
            N8.j$b r0 = new N8.j$b
            r0.<init>(r5)
            r5.f13283g = r0
            lb.a r0 = Oc.c.h()
            Ck.b0 r0 = r0.a()
            java.lang.Object r0 = r0.f2301a
            android.content.Context r0 = (android.content.Context) r0
            android.content.pm.PackageManager r1 = r0.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4e
            java.lang.String r2 = r0.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4e
            N8.j.f13272k = r2     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4e
            r3 = 0
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r2, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4e
            java.lang.String r2 = r1.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4e
            N8.j.l = r2     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4e
            long r1 = r1.getLongVersionCode()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4e
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4e
            N8.j.f13273m = r1     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4e
        L4e:
            N8.n r1 = new N8.n
            java.lang.String r2 = "events.db"
            r3 = 0
            r4 = 1
            r1.<init>(r0, r2, r3, r4)
            r5.f13278b = r1
            D1.v.e()
            Pb.a r1 = p243lb.b.c()
            N8.g r2 = new N8.g
            r2.<init>(r5, r0)
            r1.f15360b = r2
            N8.h r5 = new N8.h
            r5.<init>()
            r1.f15361c = r5
            r1.b()
            return
    }

    public static void a(N8.j r13) {
            N8.m r0 = r13.f13279c
            if (r0 == 0) goto L2a4
            boolean r0 = N8.m.f13294h
            if (r0 != 0) goto L2a4
            boolean r0 = N8.m.f13293g
            if (r0 == 0) goto Le
            goto L2a4
        Le:
            lb.a r0 = Oc.c.h()
            Ck.b0 r0 = r0.a()
            java.lang.Object r0 = r0.f2301a
            android.content.Context r0 = (android.content.Context) r0
            java.util.Objects.toString(r0)
            mb.a r1 = p262mb.a.f()
            mb.b r1 = (p262mb.b) r1
            boolean r0 = r1.g(r0)
            if (r0 != 0) goto L2b
            goto L2a4
        L2b:
            N8.n r0 = r13.f13278b
            java.util.LinkedHashMap r0 = r0.b()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L39
            goto L2a4
        L39:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Set r2 = r0.keySet()
            java.util.Iterator r2 = r2.iterator()
        L46:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L90
            java.lang.Object r3 = r2.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.Object r4 = r0.get(r3)
            java.util.Map r4 = (java.util.Map) r4
            java.lang.String r5 = "topic"
            java.lang.Object r5 = r4.get(r5)
            java.lang.String r6 = "xp_ase_music"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L67
            goto L46
        L67:
            if (r5 != 0) goto L71
            N8.m r6 = r13.f13279c
            r6.getClass()
            java.lang.String r6 = "xp_its_music_main"
            goto L75
        L71:
            java.lang.String r6 = r5.toString()
        L75:
            java.util.Objects.toString(r5)
            boolean r5 = r1.containsKey(r6)
            if (r5 != 0) goto L86
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            r1.put(r6, r5)
        L86:
            java.lang.Object r5 = r1.get(r6)
            java.util.Map r5 = (java.util.Map) r5
            r5.put(r3, r4)
            goto L46
        L90:
            N8.m r0 = r13.f13279c
            r0.getClass()
            r1.isEmpty()
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L2a4
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r0 = r0.iterator()
        La6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2a4
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            java.util.Map r1 = (java.util.Map) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Set r4 = r1.keySet()
            java.util.Iterator r4 = r4.iterator()
            r5 = 0
        Lcc:
            r6 = r5
        Lcd:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto Lf5
            java.lang.Object r7 = r4.next()
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r6 != 0) goto Le0
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
        Le0:
            java.lang.Object r8 = r1.get(r7)
            java.util.Map r8 = (java.util.Map) r8
            r6.put(r7, r8)
            int r7 = r6.size()
            r8 = 25
            if (r7 < r8) goto Lcd
            r3.add(r6)
            goto Lcc
        Lf5:
            if (r6 == 0) goto Lfa
            r3.add(r6)
        Lfa:
            r1.size()
            r3.size()
            java.util.Iterator r1 = r3.iterator()
        L104:
            boolean r3 = r1.hasNext()
            r4 = 0
            if (r3 == 0) goto L2a0
            java.lang.Object r3 = r1.next()
            java.util.Map r3 = (java.util.Map) r3
            r3.size()
            Hd.b r5 = N8.j.f13269h
            if (r5 != 0) goto L119
            goto L148
        L119:
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L148
            com.apple.mediaservices.amsfacade.MetricsClientId r5 = com.apple.mediaservices.amsfacade.MetricsClientId.INSTANCE     // Catch: java.lang.Exception -> L148
            java.lang.String r5 = r5.getCachedId()     // Catch: java.lang.Exception -> L148
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 == 0) goto L128
            goto L148
        L128:
            java.util.Collection r6 = r3.values()
            java.util.Iterator r6 = r6.iterator()
        L130:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L148
            java.lang.Object r7 = r6.next()
            java.util.Map r7 = (java.util.Map) r7
            java.lang.String r8 = "clientId"
            boolean r9 = r7.containsKey(r8)
            if (r9 == 0) goto L130
            r7.put(r8, r5)
            goto L130
        L148:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            long r6 = com.apple.android.music.figarometrics.events.Event.getTimeStamp()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "postTime"
            r5.put(r7, r6)
            java.lang.String r6 = "deliveryVersion"
            java.lang.String r7 = "1.0"
            r5.put(r6, r7)
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r6.putAll(r5)
            boolean r7 = r3.isEmpty()
            if (r7 != 0) goto L104
            java.util.Collection r7 = r3.values()
            java.lang.String r8 = "events"
            r5.put(r8, r7)
            lb.a r7 = Oc.c.h()
            Ck.b0 r7 = r7.a()
            java.lang.Object r7 = r7.f2301a
            android.content.Context r7 = (android.content.Context) r7
            android.content.SharedPreferences r7 = O8.a.C0148a.a(r7)
            java.lang.String r9 = "key_save_page_render_metrics_disk"
            boolean r7 = r7.getBoolean(r9, r4)
            if (r7 == 0) goto L24a
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.util.Collection r9 = r3.values()
            java.util.Iterator r9 = r9.iterator()
        L19d:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L1c6
            java.lang.Object r10 = r9.next()
            java.util.Map r10 = (java.util.Map) r10
            java.lang.String r11 = "eventType"
            java.lang.Object r12 = r10.get(r11)
            java.util.Objects.toString(r12)
            java.lang.Object r11 = r10.get(r11)
            com.apple.android.music.figarometrics.events.Event$EventType r12 = com.apple.android.music.figarometrics.events.Event.EventType.pageRender
            java.lang.String r12 = r12.name()
            boolean r11 = r11.equals(r12)
            if (r11 == 0) goto L19d
            r7.putAll(r10)
            goto L19d
        L1c6:
            r7.size()
            boolean r9 = r7.isEmpty()
            if (r9 != 0) goto L24a
            r6.put(r8, r7)
            java.lang.String r6 = O8.b.d(r6)
            java.io.File r7 = new java.io.File     // Catch: java.lang.Exception -> L24a
            java.io.File r8 = android.os.Environment.getExternalStorageDirectory()     // Catch: java.lang.Exception -> L24a
            java.lang.String r8 = r8.getAbsolutePath()     // Catch: java.lang.Exception -> L24a
            java.lang.String r9 = java.io.File.separator     // Catch: java.lang.Exception -> L24a
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L24a
            r10.<init>()     // Catch: java.lang.Exception -> L24a
            r10.append(r8)     // Catch: java.lang.Exception -> L24a
            r10.append(r9)     // Catch: java.lang.Exception -> L24a
            java.lang.String r8 = "Fuse"
            r10.append(r8)     // Catch: java.lang.Exception -> L24a
            r10.append(r9)     // Catch: java.lang.Exception -> L24a
            java.lang.String r8 = "PerfPageRender"
            r10.append(r8)     // Catch: java.lang.Exception -> L24a
            java.lang.String r8 = r10.toString()     // Catch: java.lang.Exception -> L24a
            r7.<init>(r8)     // Catch: java.lang.Exception -> L24a
            boolean r8 = r7.exists()     // Catch: java.lang.Exception -> L24a
            if (r8 != 0) goto L20a
            r7.mkdirs()     // Catch: java.lang.Exception -> L24a
        L20a:
            java.io.File[] r8 = r7.listFiles()     // Catch: java.lang.Exception -> L24a
            if (r8 == 0) goto L215
            java.io.File[] r4 = r7.listFiles()     // Catch: java.lang.Exception -> L24a
            int r4 = r4.length     // Catch: java.lang.Exception -> L24a
        L215:
            java.io.File r8 = new java.io.File     // Catch: java.lang.Exception -> L24a
            java.lang.String r7 = r7.getAbsolutePath()     // Catch: java.lang.Exception -> L24a
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L24a
            r10.<init>()     // Catch: java.lang.Exception -> L24a
            r10.append(r7)     // Catch: java.lang.Exception -> L24a
            r10.append(r9)     // Catch: java.lang.Exception -> L24a
            java.lang.String r7 = "perf_metrics_page_render"
            r10.append(r7)     // Catch: java.lang.Exception -> L24a
            r10.append(r4)     // Catch: java.lang.Exception -> L24a
            java.lang.String r4 = ".json"
            r10.append(r4)     // Catch: java.lang.Exception -> L24a
            java.lang.String r4 = r10.toString()     // Catch: java.lang.Exception -> L24a
            r8.<init>(r4)     // Catch: java.lang.Exception -> L24a
            java.io.BufferedWriter r4 = new java.io.BufferedWriter     // Catch: java.lang.Exception -> L24a
            java.io.FileWriter r7 = new java.io.FileWriter     // Catch: java.lang.Exception -> L24a
            r7.<init>(r8)     // Catch: java.lang.Exception -> L24a
            r4.<init>(r7)     // Catch: java.lang.Exception -> L24a
            r4.write(r6)     // Catch: java.lang.Exception -> L24a
            r4.close()     // Catch: java.lang.Exception -> L24a
        L24a:
            java.lang.String r4 = O8.b.d(r5)
            java.lang.String r5 = "xp_amp_music_cs_unidentified"
            boolean r5 = r2.equals(r5)
            java.util.HashSet r6 = new java.util.HashSet
            r6.<init>()
            if (r5 == 0) goto L265
            java.lang.String r7 = "X-Dsid"
            r6.add(r7)
            java.lang.String r7 = "X-Token"
            r6.add(r7)
        L265:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            N8.m r8 = r13.f13279c
            java.lang.String r8 = r8.f13295a
            r7.append(r8)
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "url"
            kotlin.jvm.internal.l.g(r7, r8)
            N8.o r8 = new N8.o
            r8.<init>(r7, r4, r5, r6)
            Mh.a r4 = new Mh.a
            r4.<init>(r8)
            Cg.a r5 = new Cg.a
            r6 = 2
            r5.<init>(r6)
            Mh.l r4 = r4.h(r5)
            N8.k r5 = new N8.k
            r5.<init>(r13, r2, r3)
            N8.l r3 = new N8.l
            r3.<init>()
            r4.j(r5, r3)
            goto L104
        L2a0:
            N8.j.f13274n = r4
            goto La6
        L2a4:
            return
    }

    public static synchronized N8.j c() {
            java.lang.Class<N8.j> r0 = N8.j.class
            monitor-enter(r0)
            N8.j r1 = N8.j.f13270i     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            N8.j r1 = new N8.j     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            N8.j.f13270i = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r1 = move-exception
            goto L15
        L11:
            N8.j r1 = N8.j.f13270i     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return r1
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }

    public p522zh.m<java.util.Map<java.lang.String, java.lang.Object>> b(com.apple.android.music.figarometrics.events.Event.EventType r2) {
            r1 = this;
            N8.i r2 = new N8.i
            r0 = 0
            r2.<init>(r1, r0)
            Mh.j r1 = new Mh.j
            r1.<init>(r2)
            Oh.f r2 = Wh.a.f25062c
            Mh.o r1 = r1.l(r2)
            return r1
    }

    public final void d(com.apple.android.music.figarometrics.events.Event r4) {
            r3 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = r4.getEventType()
            java.util.Objects.toString(r0)
            N8.m r0 = r3.f13279c
            java.util.Objects.toString(r0)
            boolean r0 = r3.e(r4)
            if (r0 == 0) goto L64
            N8.m r0 = r3.f13279c
            java.util.Map r0 = r0.f13297c
            if (r0 == 0) goto L1f
            java.util.HashMap r1 = r4.getEventData()
            r1.putAll(r0)
        L1f:
            F.a<java.lang.String, java.lang.String> r0 = N8.j.f13276p
            if (r0 == 0) goto L2e
            java.util.HashMap r0 = r4.getEventData()
            F.a<java.lang.String, java.lang.String> r1 = N8.j.f13276p
            java.lang.String r2 = "subscriptions"
            r0.put(r2, r1)
        L2e:
            com.apple.android.music.figarometrics.events.Event$EventType r0 = r4.getEventType()
            zh.m r0 = r3.b(r0)
            N8.j$d r1 = new N8.j$d
            r1.<init>(r3, r4)
            Mh.l r0 = r0.h(r1)
            Oh.f r1 = Wh.a.f25062c
            Mh.m r0 = r0.i(r1)
            java.util.concurrent.ScheduledExecutorService r1 = r3.f13277a
            Oh.d r2 = new Oh.d
            r2.<init>(r1)
            Mh.o r0 = r0.l(r2)
            N8.j$e r3 = r3.f13280d
            Mh.l r3 = r0.h(r3)
            G4.f r0 = new G4.f
            r1 = 2
            r0.<init>(r1)
            N8.j$c r1 = new N8.j$c
            r1.<init>(r4)
            r3.j(r0, r1)
        L64:
            return
    }

    public synchronized boolean e(com.apple.android.music.figarometrics.events.Event r3) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = N8.m.f13293g     // Catch: java.lang.Throwable -> L20
            r1 = 0
            if (r0 == 0) goto L8
            monitor-exit(r2)
            return r1
        L8:
            if (r3 != 0) goto Lc
            monitor-exit(r2)
            return r1
        Lc:
            N8.n r0 = r2.f13278b     // Catch: java.lang.Throwable -> L20
            if (r0 != 0) goto L12
            monitor-exit(r2)
            return r1
        L12:
            N8.m r0 = r2.f13279c     // Catch: java.lang.Throwable -> L20
            if (r0 != 0) goto L22
            java.util.concurrent.ConcurrentLinkedQueue r0 = N8.j.f13271j     // Catch: java.lang.Throwable -> L20
            r0.add(r3)     // Catch: java.lang.Throwable -> L20
            r0.size()     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)
            return r1
        L20:
            r3 = move-exception
            goto L2f
        L22:
            java.lang.String r3 = r0.f13295a     // Catch: java.lang.Throwable -> L20
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L2c
            monitor-exit(r2)
            return r1
        L2c:
            monitor-exit(r2)
            r2 = 1
            return r2
        L2f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r3
    }
}
