package p229kg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.lang.Object f62892k = null;
    public static final F.C1093a l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f62893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f62894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p229kg.g f62895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p326pg.i f62896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f62897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f62898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p326pg.p<Vg.a> f62899g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Pg.b<Ng.e> f62900h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList f62901i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList f62902j;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(boolean r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.TargetApi(14)
    public static class b implements p245le.ComponentCallbacks2C5397b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final java.util.concurrent.atomic.AtomicReference<kg.f.b> f62903a = null;

        static {
                java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
                r0.<init>()
                kg.f.b.f62903a = r0
                return
        }

        @Override // p245le.ComponentCallbacks2C5397b.a
        public final void a(boolean r4) {
                r3 = this;
                java.lang.Object r3 = p229kg.f.f62892k
                monitor-enter(r3)
                java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3c
                F.a r1 = p229kg.f.l     // Catch: java.lang.Throwable -> L3c
                java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L3c
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L3c
                java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L3c
            L12:
                boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L3c
                if (r1 == 0) goto L3e
                java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L3c
                kg.f r1 = (p229kg.f) r1     // Catch: java.lang.Throwable -> L3c
                java.util.concurrent.atomic.AtomicBoolean r2 = r1.f62897e     // Catch: java.lang.Throwable -> L3c
                boolean r2 = r2.get()     // Catch: java.lang.Throwable -> L3c
                if (r2 == 0) goto L12
                java.util.concurrent.CopyOnWriteArrayList r1 = r1.f62901i     // Catch: java.lang.Throwable -> L3c
                java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L3c
            L2c:
                boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L3c
                if (r2 == 0) goto L12
                java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L3c
                kg.f$a r2 = (kg.f.a) r2     // Catch: java.lang.Throwable -> L3c
                r2.a(r4)     // Catch: java.lang.Throwable -> L3c
                goto L2c
            L3c:
                r4 = move-exception
                goto L40
            L3e:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
                return
            L40:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.TargetApi(24)
    public static class c extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final java.util.concurrent.atomic.AtomicReference<kg.f.c> f62904b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f62905a;

        static {
                java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
                r0.<init>()
                kg.f.c.f62904b = r0
                return
        }

        public c(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f62905a = r1
                return
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(android.content.Context r2, android.content.Intent r3) {
                r1 = this;
                java.lang.Object r2 = p229kg.f.f62892k
                monitor-enter(r2)
                F.a r3 = p229kg.f.l     // Catch: java.lang.Throwable -> L1f
                java.util.Collection r3 = r3.values()     // Catch: java.lang.Throwable -> L1f
                F.a$e r3 = (F.C1093a.e) r3     // Catch: java.lang.Throwable -> L1f
                java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L1f
            Lf:
                boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L1f
                if (r0 == 0) goto L21
                java.lang.Object r0 = r3.next()     // Catch: java.lang.Throwable -> L1f
                kg.f r0 = (p229kg.f) r0     // Catch: java.lang.Throwable -> L1f
                r0.e()     // Catch: java.lang.Throwable -> L1f
                goto Lf
            L1f:
                r1 = move-exception
                goto L28
            L21:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
                android.content.Context r2 = r1.f62905a
                r2.unregisterReceiver(r1)
                return
            L28:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
                throw r1
        }
    }

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p229kg.f.f62892k = r0
            F.a r0 = new F.a
            r0.<init>()
            p229kg.f.l = r0
            return
    }

    public f(android.content.Context r9, java.lang.String r10, p229kg.g r11) {
            r8 = this;
            r8.<init>()
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r8.f62897e = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>()
            r8.f62898f = r0
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r8.f62901i = r0
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r8.f62902j = r0
            r8.f62893a = r9
            p283ne.C5538m.e(r10)
            r8.f62894b = r10
            r8.f62895c = r11
            kg.a r10 = com.google.firebase.provider.FirebaseInitProvider.f55604a
            java.lang.String r0 = "Firebase"
            android.os.Trace.beginSection(r0)
            java.lang.String r0 = "ComponentDiscovery"
            android.os.Trace.beginSection(r0)
            java.lang.Class<com.google.firebase.components.ComponentDiscoveryService> r0 = com.google.firebase.components.ComponentDiscoveryService.class
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 0
            android.content.pm.PackageManager r4 = r9.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L57
            if (r4 != 0) goto L44
            goto L57
        L44:
            android.content.ComponentName r5 = new android.content.ComponentName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L57
            r5.<init>(r9, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L57
            r6 = 128(0x80, float:1.8E-43)
            android.content.pm.ServiceInfo r4 = r4.getServiceInfo(r5, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L57
            if (r4 != 0) goto L55
            java.util.Objects.toString(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L57
            goto L57
        L55:
            android.os.Bundle r3 = r4.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L57
        L57:
            if (r3 != 0) goto L5c
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            goto L93
        L5c:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Set r4 = r3.keySet()
            java.util.Iterator r4 = r4.iterator()
        L69:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L93
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r3.get(r5)
            java.lang.String r7 = "com.google.firebase.components.ComponentRegistrar"
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L69
            java.lang.String r6 = "com.google.firebase.components:"
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L69
            r6 = 31
            java.lang.String r5 = r5.substring(r6)
            r0.add(r5)
            goto L69
        L93:
            java.util.Iterator r0 = r0.iterator()
        L97:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Lac
            java.lang.Object r3 = r0.next()
            java.lang.String r3 = (java.lang.String) r3
            pg.c r4 = new pg.c
            r4.<init>(r3)
            r2.add(r4)
            goto L97
        Lac:
            android.os.Trace.endSection()
            java.lang.String r0 = "Runtime"
            android.os.Trace.beginSection(r0)
            qg.p r0 = p345qg.p.INSTANCE
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3.addAll(r2)
            com.google.firebase.FirebaseCommonRegistrar r2 = new com.google.firebase.FirebaseCommonRegistrar
            r2.<init>()
            pg.h r5 = new pg.h
            r5.<init>(r2)
            r3.add(r5)
            com.google.firebase.concurrent.ExecutorsRegistrar r2 = new com.google.firebase.concurrent.ExecutorsRegistrar
            r2.<init>()
            pg.h r5 = new pg.h
            r5.<init>(r2)
            r3.add(r5)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Class[] r5 = new java.lang.Class[r1]
            pg.a r2 = p326pg.a.c(r9, r2, r5)
            r4.add(r2)
            java.lang.Class<kg.f> r2 = p229kg.f.class
            java.lang.Class[] r5 = new java.lang.Class[r1]
            pg.a r2 = p326pg.a.c(r8, r2, r5)
            r4.add(r2)
            java.lang.Class<kg.g> r2 = p229kg.g.class
            java.lang.Class[] r5 = new java.lang.Class[r1]
            pg.a r11 = p326pg.a.c(r11, r2, r5)
            r4.add(r11)
            ch.a r11 = new ch.a
            r11.<init>()
            boolean r2 = p352r2.i.a(r9)
            if (r2 == 0) goto L11c
            java.util.concurrent.atomic.AtomicBoolean r2 = com.google.firebase.provider.FirebaseInitProvider.f55605b
            boolean r2 = r2.get()
            if (r2 == 0) goto L11c
            java.lang.Class<kg.h> r2 = p229kg.h.class
            java.lang.Class[] r1 = new java.lang.Class[r1]
            pg.a r10 = p326pg.a.c(r10, r2, r1)
            r4.add(r10)
        L11c:
            pg.i r10 = new pg.i
            r10.<init>(r0, r3, r4, r11)
            r8.f62896d = r10
            android.os.Trace.endSection()
            pg.p r11 = new pg.p
            kg.d r0 = new kg.d
            r0.<init>(r8, r9)
            r11.<init>(r0)
            r8.f62899g = r11
            java.lang.Class<Ng.e> r9 = Ng.e.class
            Pg.b r9 = r10.f(r9)
            r8.f62900h = r9
            kg.e r9 = new kg.e
            r9.<init>(r8)
            r8.a()
            java.util.concurrent.atomic.AtomicBoolean r10 = r8.f62897e
            boolean r10 = r10.get()
            if (r10 == 0) goto L158
            le.b r10 = p245le.ComponentCallbacks2C5397b.f64388e
            java.util.concurrent.atomic.AtomicBoolean r10 = r10.f64389a
            boolean r10 = r10.get()
            if (r10 == 0) goto L158
            r10 = 1
            r9.a(r10)
        L158:
            java.util.concurrent.CopyOnWriteArrayList r8 = r8.f62901i
            r8.add(r9)
            android.os.Trace.endSection()
            return
    }

    public static p229kg.f c() {
            java.lang.String r0 = "Default FirebaseApp is not initialized in this process "
            java.lang.Object r1 = p229kg.f.f62892k
            monitor-enter(r1)
            F.a r2 = p229kg.f.l     // Catch: java.lang.Throwable -> L1e
            java.lang.String r3 = "[DEFAULT]"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L1e
            kg.f r2 = (p229kg.f) r2     // Catch: java.lang.Throwable -> L1e
            if (r2 == 0) goto L20
            Pg.b<Ng.e> r0 = r2.f62900h     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L1e
            Ng.e r0 = (Ng.e) r0     // Catch: java.lang.Throwable -> L1e
            r0.c()     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1e
            return r2
        L1e:
            r0 = move-exception
            goto L3b
        L20:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1e
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L1e
            java.lang.String r0 = p384se.f.a()     // Catch: java.lang.Throwable -> L1e
            r3.append(r0)     // Catch: java.lang.Throwable -> L1e
            java.lang.String r0 = ". Make sure to call FirebaseApp.initializeApp(Context) first."
            r3.append(r0)     // Catch: java.lang.Throwable -> L1e
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L1e
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L1e
            throw r2     // Catch: java.lang.Throwable -> L1e
        L3b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1e
            throw r0
    }

    public static p229kg.f f(android.content.Context r6, p229kg.g r7) {
            java.lang.String r0 = "[DEFAULT]"
            java.util.concurrent.atomic.AtomicReference<kg.f$b> r1 = kg.f.b.f62903a
            android.content.Context r1 = r6.getApplicationContext()
            boolean r1 = r1 instanceof android.app.Application
            if (r1 != 0) goto Ld
            goto L40
        Ld:
            android.content.Context r1 = r6.getApplicationContext()
            android.app.Application r1 = (android.app.Application) r1
            java.util.concurrent.atomic.AtomicReference<kg.f$b> r2 = kg.f.b.f62903a
            java.lang.Object r3 = r2.get()
            if (r3 != 0) goto L40
            kg.f$b r3 = new kg.f$b
            r3.<init>()
        L20:
            r4 = 0
            boolean r4 = r2.compareAndSet(r4, r3)
            if (r4 == 0) goto L3a
            p245le.ComponentCallbacks2C5397b.a(r1)
            le.b r4 = p245le.ComponentCallbacks2C5397b.f64388e
            r4.getClass()
            monitor-enter(r4)
            java.util.ArrayList r1 = r4.f64391c     // Catch: java.lang.Throwable -> L37
            r1.add(r3)     // Catch: java.lang.Throwable -> L37
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L37
            goto L40
        L37:
            r6 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L37
            throw r6
        L3a:
            java.lang.Object r4 = r2.get()
            if (r4 == 0) goto L20
        L40:
            android.content.Context r1 = r6.getApplicationContext()
            if (r1 != 0) goto L47
            goto L4b
        L47:
            android.content.Context r6 = r6.getApplicationContext()
        L4b:
            java.lang.Object r1 = p229kg.f.f62892k
            monitor-enter(r1)
            F.a r2 = p229kg.f.l     // Catch: java.lang.Throwable -> L81
            boolean r3 = r2.containsKey(r0)     // Catch: java.lang.Throwable -> L81
            r3 = r3 ^ 1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L81
            r4.<init>()     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "FirebaseApp name "
            r4.append(r5)     // Catch: java.lang.Throwable -> L81
            r4.append(r0)     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = " already exists!"
            r4.append(r5)     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L81
            p283ne.C5538m.j(r4, r3)     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = "Application context cannot be null."
            p283ne.C5538m.i(r6, r3)     // Catch: java.lang.Throwable -> L81
            kg.f r3 = new kg.f     // Catch: java.lang.Throwable -> L81
            r3.<init>(r6, r0, r7)     // Catch: java.lang.Throwable -> L81
            r2.put(r0, r3)     // Catch: java.lang.Throwable -> L81
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L81
            r3.e()
            return r3
        L81:
            r6 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L81
            throw r6
    }

    public final void a() {
            r1 = this;
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.f62898f
            boolean r1 = r1.get()
            r1 = r1 ^ 1
            java.lang.String r0 = "FirebaseApp was deleted"
            p283ne.C5538m.j(r0, r1)
            return
    }

    public final <T> T b(java.lang.Class<T> r1) {
            r0 = this;
            r0.a()
            pg.i r0 = r0.f62896d
            java.lang.Object r0 = r0.a(r1)
            return r0
    }

    public final java.lang.String d() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r3.a()
            java.nio.charset.Charset r1 = java.nio.charset.Charset.defaultCharset()
            java.lang.String r2 = r3.f62894b
            byte[] r1 = r2.getBytes(r1)
            java.lang.String r1 = com.apple.android.music.library3.librarypin.j.e(r1)
            r0.append(r1)
            java.lang.String r1 = "+"
            r0.append(r1)
            r3.a()
            kg.g r3 = r3.f62895c
            java.lang.String r3 = r3.f62907b
            java.nio.charset.Charset r1 = java.nio.charset.Charset.defaultCharset()
            byte[] r3 = r3.getBytes(r1)
            java.lang.String r3 = com.apple.android.music.library3.librarypin.j.e(r3)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public final void e() {
            r6 = this;
            android.content.Context r0 = r6.f62893a
            boolean r0 = p352r2.i.a(r0)
            r1 = 0
            if (r0 != 0) goto L33
            r6.a()
            android.content.Context r6 = r6.f62893a
            java.util.concurrent.atomic.AtomicReference<kg.f$c> r0 = kg.f.c.f62904b
            java.lang.Object r2 = r0.get()
            if (r2 != 0) goto L32
            kg.f$c r2 = new kg.f$c
            r2.<init>(r6)
        L1b:
            boolean r3 = r0.compareAndSet(r1, r2)
            if (r3 == 0) goto L2c
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.USER_UNLOCKED"
            r0.<init>(r1)
            r6.registerReceiver(r2, r0)
            return
        L2c:
            java.lang.Object r3 = r0.get()
            if (r3 == 0) goto L1b
        L32:
            return
        L33:
            r6.a()
            pg.i r0 = r6.f62896d
            r6.a()
            java.lang.String r2 = "[DEFAULT]"
            java.lang.String r3 = r6.f62894b
            boolean r2 = r2.equals(r3)
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r3 = r0.f68581f
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)
        L49:
            boolean r5 = r3.compareAndSet(r1, r4)
            if (r5 == 0) goto L5f
            monitor-enter(r0)
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Throwable -> L5c
            java.util.HashMap r3 = r0.f68576a     // Catch: java.lang.Throwable -> L5c
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            r0.h(r1, r2)
            goto L65
        L5c:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            throw r6
        L5f:
            java.lang.Object r5 = r3.get()
            if (r5 == 0) goto L49
        L65:
            Pg.b<Ng.e> r6 = r6.f62900h
            java.lang.Object r6 = r6.get()
            Ng.e r6 = (Ng.e) r6
            r6.c()
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p229kg.f
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            kg.f r2 = (p229kg.f) r2
            r2.a()
            java.lang.String r1 = r1.f62894b
            java.lang.String r2 = r2.f62894b
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final boolean g() {
            r1 = this;
            r1.a()
            pg.p<Vg.a> r1 = r1.f62899g
            java.lang.Object r1 = r1.get()
            Vg.a r1 = (Vg.a) r1
            monitor-enter(r1)
            boolean r0 = r1.f24240b     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            return r0
        L10:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f62894b
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            ne.l$a r0 = new ne.l$a
            r0.<init>(r3)
            java.lang.String r1 = "name"
            java.lang.String r2 = r3.f62894b
            r0.a(r2, r1)
            java.lang.String r1 = "options"
            kg.g r3 = r3.f62895c
            r0.a(r3, r1)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
