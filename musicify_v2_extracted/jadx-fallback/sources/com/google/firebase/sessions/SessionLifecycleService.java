package com.google.firebase.sessions;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/google/firebase/sessions/SessionLifecycleService;", "Landroid/app/Service;", "<init>", "()V", "a", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SessionLifecycleService extends android.app.Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.HandlerThread f55606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.firebase.sessions.SessionLifecycleService.a f55607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.os.Messenger f55608c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f55609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f55610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList<android.os.Messenger> f55611c;

        public a(android.os.Looper r1) {
                r0 = this;
                r0.<init>(r1)
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.f55611c = r1
                return
        }

        public final void a() {
                r3 = this;
                kg.f r0 = p229kg.f.c()
                java.lang.Class<Zg.y> r1 = Zg.y.class
                java.lang.Object r0 = r0.b(r1)
                java.lang.String r1 = "Firebase.app[SessionFirelogPublisher::class.java]"
                kotlin.jvm.internal.l.f(r0, r1)
                Zg.y r0 = (Zg.y) r0
                kg.f r1 = p229kg.f.c()
                java.lang.Class<Zg.C> r2 = Zg.C.class
                java.lang.Object r1 = r1.b(r2)
                java.lang.String r2 = "Firebase.app[SessionGenerator::class.java]"
                kotlin.jvm.internal.l.f(r1, r2)
                Zg.C r1 = (Zg.C) r1
                Zg.v r1 = r1.f28452e
                if (r1 == 0) goto L4a
                r0.a(r1)
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.ArrayList<android.os.Messenger> r1 = r3.f55611c
                r0.<init>(r1)
                java.util.Iterator r0 = r0.iterator()
            L34:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L49
                java.lang.Object r1 = r0.next()
                android.os.Messenger r1 = (android.os.Messenger) r1
                java.lang.String r2 = "it"
                kotlin.jvm.internal.l.f(r1, r2)
                r3.b(r1)
                goto L34
            L49:
                return
            L4a:
                java.lang.String r3 = "currentSession"
                kotlin.jvm.internal.l.m(r3)
                r3 = 0
                throw r3
        }

        public final void b(android.os.Messenger r3) {
                r2 = this;
                boolean r0 = r2.f55609a     // Catch: java.lang.IllegalStateException -> L40
                if (r0 == 0) goto L26
                kg.f r0 = p229kg.f.c()     // Catch: java.lang.IllegalStateException -> L40
                java.lang.Class<Zg.C> r1 = Zg.C.class
                java.lang.Object r0 = r0.b(r1)     // Catch: java.lang.IllegalStateException -> L40
                java.lang.String r1 = "Firebase.app[SessionGenerator::class.java]"
                kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.IllegalStateException -> L40
                Zg.C r0 = (Zg.C) r0     // Catch: java.lang.IllegalStateException -> L40
                Zg.v r0 = r0.f28452e     // Catch: java.lang.IllegalStateException -> L40
                if (r0 == 0) goto L1f
                java.lang.String r0 = r0.f28568a     // Catch: java.lang.IllegalStateException -> L40
                r2.d(r3, r0)     // Catch: java.lang.IllegalStateException -> L40
                return
            L1f:
                java.lang.String r2 = "currentSession"
                kotlin.jvm.internal.l.m(r2)     // Catch: java.lang.IllegalStateException -> L40
                r2 = 0
                throw r2     // Catch: java.lang.IllegalStateException -> L40
            L26:
                kg.f r0 = p229kg.f.c()     // Catch: java.lang.IllegalStateException -> L40
                java.lang.Class<Zg.t> r1 = Zg.t.class
                java.lang.Object r0 = r0.b(r1)     // Catch: java.lang.IllegalStateException -> L40
                java.lang.String r1 = "Firebase.app[SessionDatastore::class.java]"
                kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.IllegalStateException -> L40
                Zg.t r0 = (Zg.t) r0     // Catch: java.lang.IllegalStateException -> L40
                java.lang.String r0 = r0.a()     // Catch: java.lang.IllegalStateException -> L40
                if (r0 == 0) goto L40
                r2.d(r3, r0)     // Catch: java.lang.IllegalStateException -> L40
            L40:
                return
        }

        public final void c() {
                r11 = this;
                java.lang.String r0 = "Firebase.app[SessionGenerator::class.java]"
                java.lang.Class<Zg.C> r1 = Zg.C.class
                kg.f r2 = p229kg.f.c()     // Catch: java.lang.IllegalStateException -> L6b
                java.lang.Object r2 = r2.b(r1)     // Catch: java.lang.IllegalStateException -> L6b
                kotlin.jvm.internal.l.f(r2, r0)     // Catch: java.lang.IllegalStateException -> L6b
                Zg.C r2 = (Zg.C) r2     // Catch: java.lang.IllegalStateException -> L6b
                int r3 = r2.f28451d     // Catch: java.lang.IllegalStateException -> L6b
                int r3 = r3 + 1
                r2.f28451d = r3     // Catch: java.lang.IllegalStateException -> L6b
                Zg.v r4 = new Zg.v     // Catch: java.lang.IllegalStateException -> L6b
                if (r3 != 0) goto L1f
                java.lang.String r3 = r2.f28450c     // Catch: java.lang.IllegalStateException -> L6b
            L1d:
                r8 = r3
                goto L24
            L1f:
                java.lang.String r3 = r2.a()     // Catch: java.lang.IllegalStateException -> L6b
                goto L1d
            L24:
                int r7 = r2.f28451d     // Catch: java.lang.IllegalStateException -> L6b
                Zg.L r3 = r2.f28448a     // Catch: java.lang.IllegalStateException -> L6b
                r3.getClass()     // Catch: java.lang.IllegalStateException -> L6b
                long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.IllegalStateException -> L6b
                r9 = 1000(0x3e8, double:4.94E-321)
                long r5 = r5 * r9
                java.lang.String r9 = r2.f28450c     // Catch: java.lang.IllegalStateException -> L6b
                r4.<init>(r5, r7, r8, r9)     // Catch: java.lang.IllegalStateException -> L6b
                r2.f28452e = r4     // Catch: java.lang.IllegalStateException -> L6b
                r11.a()     // Catch: java.lang.IllegalStateException -> L6b
                kg.f r11 = p229kg.f.c()     // Catch: java.lang.IllegalStateException -> L6b
                java.lang.Class<Zg.t> r2 = Zg.t.class
                java.lang.Object r11 = r11.b(r2)     // Catch: java.lang.IllegalStateException -> L6b
                java.lang.String r2 = "Firebase.app[SessionDatastore::class.java]"
                kotlin.jvm.internal.l.f(r11, r2)     // Catch: java.lang.IllegalStateException -> L6b
                Zg.t r11 = (Zg.t) r11     // Catch: java.lang.IllegalStateException -> L6b
                kg.f r2 = p229kg.f.c()     // Catch: java.lang.IllegalStateException -> L6b
                java.lang.Object r1 = r2.b(r1)     // Catch: java.lang.IllegalStateException -> L6b
                kotlin.jvm.internal.l.f(r1, r0)     // Catch: java.lang.IllegalStateException -> L6b
                Zg.C r1 = (Zg.C) r1     // Catch: java.lang.IllegalStateException -> L6b
                Zg.v r0 = r1.f28452e     // Catch: java.lang.IllegalStateException -> L6b
                if (r0 == 0) goto L64
                java.lang.String r0 = r0.f28568a     // Catch: java.lang.IllegalStateException -> L6b
                r11.b(r0)     // Catch: java.lang.IllegalStateException -> L6b
                return
            L64:
                java.lang.String r11 = "currentSession"
                kotlin.jvm.internal.l.m(r11)     // Catch: java.lang.IllegalStateException -> L6b
                r11 = 0
                throw r11     // Catch: java.lang.IllegalStateException -> L6b
            L6b:
                return
        }

        public final void d(android.os.Messenger r4, java.lang.String r5) {
                r3 = this;
                android.os.Bundle r0 = new android.os.Bundle     // Catch: java.lang.Exception -> L18 android.os.DeadObjectException -> L1c
                r0.<init>()     // Catch: java.lang.Exception -> L18 android.os.DeadObjectException -> L1c
                java.lang.String r1 = "SessionUpdateExtra"
                r0.putString(r1, r5)     // Catch: java.lang.Exception -> L18 android.os.DeadObjectException -> L1c
                r5 = 3
                r1 = 0
                r2 = 0
                android.os.Message r5 = android.os.Message.obtain(r2, r5, r1, r1)     // Catch: java.lang.Exception -> L18 android.os.DeadObjectException -> L1c
                r5.setData(r0)     // Catch: java.lang.Exception -> L18 android.os.DeadObjectException -> L1c
                r4.send(r5)     // Catch: java.lang.Exception -> L18 android.os.DeadObjectException -> L1c
                return
            L18:
                java.util.Objects.toString(r4)
                goto L24
            L1c:
                java.util.Objects.toString(r4)
                java.util.ArrayList<android.os.Messenger> r3 = r3.f55611c
                r3.remove(r4)
            L24:
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r10) {
                r9 = this;
                r0 = 0
                java.lang.String r1 = "msg"
                kotlin.jvm.internal.l.g(r10, r1)
                long r1 = r9.f55610b
                long r3 = r10.getWhen()
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 <= 0) goto L14
                r10.getWhen()
                return
            L14:
                int r1 = r10.what
                r2 = 1
                if (r1 == r2) goto L4d
                r0 = 2
                if (r1 == r0) goto L43
                r0 = 4
                if (r1 == r0) goto L26
                r10.toString()
                super.handleMessage(r10)
                return
            L26:
                java.util.ArrayList<android.os.Messenger> r0 = r9.f55611c
                android.os.Messenger r1 = r10.replyTo
                r0.add(r1)
                android.os.Messenger r1 = r10.replyTo
                java.lang.String r2 = "msg.replyTo"
                kotlin.jvm.internal.l.f(r1, r2)
                r9.b(r1)
                android.os.Messenger r9 = r10.replyTo
                java.util.Objects.toString(r9)
                r10.getWhen()
                r0.size()
                return
            L43:
                r10.getWhen()
                long r0 = r10.getWhen()
                r9.f55610b = r0
                return
            L4d:
                r10.getWhen()
                boolean r1 = r9.f55609a
                if (r1 != 0) goto L5b
                r9.f55609a = r2
                r9.c()
                goto Lef
            L5b:
                long r1 = r10.getWhen()
                long r3 = r9.f55610b
                long r1 = r1 - r3
                bh.f$b r3 = p041bh.f.f36181c
                r3.getClass()
                kg.f r3 = p229kg.f.c()
                java.lang.Class<bh.f> r4 = p041bh.f.class
                java.lang.Object r3 = r3.b(r4)
                java.lang.String r4 = "Firebase.app[SessionsSettings::class.java]"
                kotlin.jvm.internal.l.f(r3, r4)
                bh.f r3 = (p041bh.f) r3
                Dg.a r4 = r3.f36183a
                java.lang.Object r4 = r4.f2865a
                android.os.Bundle r4 = (android.os.Bundle) r4
                java.lang.String r5 = "firebase_sessions_sessions_restart_timeout"
                boolean r6 = r4.containsKey(r5)
                if (r6 == 0) goto L96
                int r4 = r4.getInt(r5)
                Hj.c r5 = Hj.c.SECONDS
                long r4 = Gj.C1149a.u(r4, r5)
                Hj.a r6 = new Hj.a
                r6.<init>(r4)
                goto L97
            L96:
                r6 = r0
            L97:
                r4 = 0
                if (r6 == 0) goto Laa
                int r7 = Hj.a.f6551d
                long r6 = r6.f6552a
                int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                if (r8 <= 0) goto Laa
                boolean r8 = Hj.a.r(r6)
                if (r8 != 0) goto Laa
                goto Le4
            Laa:
                bh.b r3 = r3.f36184b
                bh.h r3 = r3.b()
                bh.e r3 = r3.f36197b
                if (r3 == 0) goto Lf6
                java.lang.Integer r3 = r3.f36178c
                if (r3 == 0) goto Lc9
                int r0 = Hj.a.f6551d
                int r0 = r3.intValue()
                Hj.c r3 = Hj.c.SECONDS
                long r6 = Gj.C1149a.u(r0, r3)
                Hj.a r0 = new Hj.a
                r0.<init>(r6)
            Lc9:
                if (r0 == 0) goto Lda
                int r3 = Hj.a.f6551d
                long r6 = r0.f6552a
                int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                if (r0 <= 0) goto Lda
                boolean r0 = Hj.a.r(r6)
                if (r0 != 0) goto Lda
                goto Le4
            Lda:
                int r0 = Hj.a.f6551d
                r0 = 30
                Hj.c r3 = Hj.c.MINUTES
                long r6 = Gj.C1149a.u(r0, r3)
            Le4:
                long r3 = Hj.a.n(r6)
                int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r0 <= 0) goto Lef
                r9.c()
            Lef:
                long r0 = r10.getWhen()
                r9.f55610b = r0
                return
            Lf6:
                java.lang.String r9 = "sessionConfigs"
                kotlin.jvm.internal.l.m(r9)
                throw r0
        }
    }

    public SessionLifecycleService() {
            r2 = this;
            r2.<init>()
            android.os.HandlerThread r0 = new android.os.HandlerThread
            java.lang.String r1 = "FirebaseSessions_HandlerThread"
            r0.<init>(r1)
            r2.f55606a = r0
            return
    }

    @Override // android.app.Service
    public final android.os.IBinder onBind(android.content.Intent r4) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            goto L36
        L4:
            r4.getAction()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 < r2) goto L14
            java.lang.Object r4 = Zg.H.a(r4)
            android.os.Messenger r4 = (android.os.Messenger) r4
            goto L1c
        L14:
            java.lang.String r1 = "ClientCallbackMessenger"
            android.os.Parcelable r4 = r4.getParcelableExtra(r1)
            android.os.Messenger r4 = (android.os.Messenger) r4
        L1c:
            if (r4 == 0) goto L2d
            r1 = 4
            r2 = 0
            android.os.Message r1 = android.os.Message.obtain(r0, r1, r2, r2)
            r1.replyTo = r4
            com.google.firebase.sessions.SessionLifecycleService$a r4 = r3.f55607b
            if (r4 == 0) goto L2d
            r4.sendMessage(r1)
        L2d:
            android.os.Messenger r3 = r3.f55608c
            if (r3 == 0) goto L36
            android.os.IBinder r3 = r3.getBinder()
            return r3
        L36:
            return r0
    }

    @Override // android.app.Service
    public final void onCreate() {
            r3 = this;
            super.onCreate()
            android.os.HandlerThread r0 = r3.f55606a
            r0.start()
            com.google.firebase.sessions.SessionLifecycleService$a r1 = new com.google.firebase.sessions.SessionLifecycleService$a
            android.os.Looper r0 = r0.getLooper()
            java.lang.String r2 = "handlerThread.looper"
            kotlin.jvm.internal.l.f(r0, r2)
            r1.<init>(r0)
            r3.f55607b = r1
            android.os.Messenger r0 = new android.os.Messenger
            com.google.firebase.sessions.SessionLifecycleService$a r1 = r3.f55607b
            r0.<init>(r1)
            r3.f55608c = r0
            return
    }

    @Override // android.app.Service
    public final void onDestroy() {
            r0 = this;
            super.onDestroy()
            android.os.HandlerThread r0 = r0.f55606a
            r0.quit()
            return
    }
}
