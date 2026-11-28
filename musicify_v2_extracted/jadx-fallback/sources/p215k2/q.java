package p215k2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Object f61811b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static java.lang.String f61812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static java.util.HashSet f61813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.Object f61814e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static k2.q.c f61815f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.app.NotificationManager f61816a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements k2.q.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f61817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.app.Notification f61818b;

        public a(java.lang.String r1, android.app.Notification r2) {
                r0 = this;
                r0.<init>()
                r0.f61817a = r1
                r0.f61818b = r2
                return
        }

        @Override // k2.q.d
        public final void a(p045c.a r2) throws android.os.RemoteException {
                r1 = this;
                android.app.Notification r0 = r1.f61818b
                java.lang.String r1 = r1.f61817a
                r2.V0(r1, r0)
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "NotifyTask[packageName:"
                r0.<init>(r1)
                java.lang.String r2 = r2.f61817a
                java.lang.String r1 = ", id:41251, tag:null]"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.ComponentName f61819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.os.IBinder f61820b;

        public b(android.content.ComponentName r1, android.os.IBinder r2) {
                r0 = this;
                r0.<init>()
                r0.f61819a = r1
                r0.f61820b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements android.os.Handler.Callback, android.content.ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f61821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.os.Handler f61822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.HashMap f61823c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.util.HashSet f61824d;

        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final android.content.ComponentName f61825a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f61826b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public p045c.a f61827c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final java.util.ArrayDeque<k2.q.d> f61828d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f61829e;

            public a(android.content.ComponentName r3) {
                    r2 = this;
                    r2.<init>()
                    r0 = 0
                    r2.f61826b = r0
                    java.util.ArrayDeque r1 = new java.util.ArrayDeque
                    r1.<init>()
                    r2.f61828d = r1
                    r2.f61829e = r0
                    r2.f61825a = r3
                    return
            }
        }

        public c(android.content.Context r2) {
                r1 = this;
                r1.<init>()
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r1.f61823c = r0
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                r1.f61824d = r0
                r1.f61821a = r2
                android.os.HandlerThread r2 = new android.os.HandlerThread
                java.lang.String r0 = "NotificationManagerCompat"
                r2.<init>(r0)
                r2.start()
                android.os.Handler r0 = new android.os.Handler
                android.os.Looper r2 = r2.getLooper()
                r0.<init>(r2, r1)
                r1.f61822b = r0
                return
        }

        public final void a(k2.q.c.a r7) {
                r6 = this;
                java.lang.String r0 = "NotifManCompat"
                r1 = 3
                boolean r2 = android.util.Log.isLoggable(r0, r1)
                android.content.ComponentName r3 = r7.f61825a
                if (r2 == 0) goto L13
                java.util.Objects.toString(r3)
                java.util.ArrayDeque<k2.q$d> r2 = r7.f61828d
                r2.size()
            L13:
                java.util.ArrayDeque<k2.q$d> r2 = r7.f61828d
                boolean r2 = r2.isEmpty()
                if (r2 == 0) goto L1c
                goto L7f
            L1c:
                boolean r2 = r7.f61826b
                if (r2 == 0) goto L22
                r2 = 1
                goto L45
            L22:
                android.content.Intent r2 = new android.content.Intent
                java.lang.String r4 = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL"
                r2.<init>(r4)
                android.content.Intent r2 = r2.setComponent(r3)
                r4 = 33
                android.content.Context r5 = r6.f61821a
                boolean r2 = r5.bindService(r2, r6, r4)
                r7.f61826b = r2
                if (r2 == 0) goto L3d
                r2 = 0
                r7.f61829e = r2
                goto L43
            L3d:
                java.util.Objects.toString(r3)
                r5.unbindService(r6)
            L43:
                boolean r2 = r7.f61826b
            L45:
                if (r2 == 0) goto L80
                c.a r2 = r7.f61827c
                if (r2 != 0) goto L4c
                goto L80
            L4c:
                java.util.ArrayDeque<k2.q$d> r2 = r7.f61828d
                java.lang.Object r4 = r2.peek()
                k2.q$d r4 = (k2.q.d) r4
                if (r4 != 0) goto L57
                goto L76
            L57:
                boolean r5 = android.util.Log.isLoggable(r0, r1)     // Catch: android.os.RemoteException -> L69 android.os.DeadObjectException -> L6d
                if (r5 == 0) goto L60
                r4.toString()     // Catch: android.os.RemoteException -> L69 android.os.DeadObjectException -> L6d
            L60:
                c.a r5 = r7.f61827c     // Catch: android.os.RemoteException -> L69 android.os.DeadObjectException -> L6d
                r4.a(r5)     // Catch: android.os.RemoteException -> L69 android.os.DeadObjectException -> L6d
                r2.remove()     // Catch: android.os.RemoteException -> L69 android.os.DeadObjectException -> L6d
                goto L4c
            L69:
                java.util.Objects.toString(r3)
                goto L76
            L6d:
                boolean r0 = android.util.Log.isLoggable(r0, r1)
                if (r0 == 0) goto L76
                java.util.Objects.toString(r3)
            L76:
                boolean r0 = r2.isEmpty()
                if (r0 != 0) goto L7f
                r6.b(r7)
            L7f:
                return
            L80:
                r6.b(r7)
                return
        }

        public final void b(k2.q.c.a r6) {
                r5 = this;
                android.os.Handler r5 = r5.f61822b
                r0 = 3
                android.content.ComponentName r1 = r6.f61825a
                boolean r2 = r5.hasMessages(r0, r1)
                if (r2 == 0) goto Lc
                return
            Lc:
                int r2 = r6.f61829e
                int r3 = r2 + 1
                r6.f61829e = r3
                r4 = 6
                if (r3 <= r4) goto L21
                java.util.ArrayDeque<k2.q$d> r5 = r6.f61828d
                r5.size()
                java.util.Objects.toString(r1)
                r5.clear()
                return
            L21:
                r6 = 1
                int r6 = r6 << r2
                int r6 = r6 * 1000
                java.lang.String r2 = "NotifManCompat"
                android.util.Log.isLoggable(r2, r0)
                android.os.Message r0 = r5.obtainMessage(r0, r1)
                long r1 = (long) r6
                r5.sendMessageDelayed(r0, r1)
                return
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(android.os.Message r12) {
                r11 = this;
                r0 = 1
                int r1 = r12.what
                r2 = 0
                r3 = 0
                r4 = 3
                if (r1 == 0) goto L73
                if (r1 == r0) goto L3e
                r5 = 2
                if (r1 == r5) goto L22
                if (r1 == r4) goto L10
                return r3
            L10:
                java.lang.Object r12 = r12.obj
                android.content.ComponentName r12 = (android.content.ComponentName) r12
                java.util.HashMap r1 = r11.f61823c
                java.lang.Object r12 = r1.get(r12)
                k2.q$c$a r12 = (k2.q.c.a) r12
                if (r12 == 0) goto L1aa
                r11.a(r12)
                return r0
            L22:
                java.lang.Object r12 = r12.obj
                android.content.ComponentName r12 = (android.content.ComponentName) r12
                java.util.HashMap r1 = r11.f61823c
                java.lang.Object r12 = r1.get(r12)
                k2.q$c$a r12 = (k2.q.c.a) r12
                if (r12 == 0) goto L1aa
                boolean r1 = r12.f61826b
                if (r1 == 0) goto L3b
                android.content.Context r1 = r11.f61821a
                r1.unbindService(r11)
                r12.f61826b = r3
            L3b:
                r12.f61827c = r2
                return r0
            L3e:
                java.lang.Object r12 = r12.obj
                k2.q$b r12 = (k2.q.b) r12
                android.content.ComponentName r1 = r12.f61819a
                android.os.IBinder r12 = r12.f61820b
                java.util.HashMap r4 = r11.f61823c
                java.lang.Object r1 = r4.get(r1)
                k2.q$c$a r1 = (k2.q.c.a) r1
                if (r1 == 0) goto L1aa
                int r4 = p045c.a.AbstractBinderC0443a.f36356f
                if (r12 != 0) goto L55
                goto L6b
            L55:
                java.lang.String r2 = p045c.a.f36355d
                android.os.IInterface r2 = r12.queryLocalInterface(r2)
                if (r2 == 0) goto L64
                boolean r4 = r2 instanceof p045c.a
                if (r4 == 0) goto L64
                c.a r2 = (p045c.a) r2
                goto L6b
            L64:
                c.a$a$a r2 = new c.a$a$a
                r2.<init>()
                r2.f36357f = r12
            L6b:
                r1.f61827c = r2
                r1.f61829e = r3
                r11.a(r1)
                return r0
            L73:
                java.lang.Object r12 = r12.obj
                k2.q$d r12 = (k2.q.d) r12
                android.content.Context r1 = r11.f61821a
                android.content.ContentResolver r1 = r1.getContentResolver()
                java.lang.String r5 = "enabled_notification_listeners"
                java.lang.String r1 = android.provider.Settings.Secure.getString(r1, r5)
                java.lang.Object r5 = p215k2.q.f61811b
                monitor-enter(r5)
                if (r1 == 0) goto Lba
                java.lang.String r6 = p215k2.q.f61812c     // Catch: java.lang.Throwable -> Lb1
                boolean r6 = r1.equals(r6)     // Catch: java.lang.Throwable -> Lb1
                if (r6 != 0) goto Lba
                java.lang.String r6 = ":"
                r7 = -1
                java.lang.String[] r6 = r1.split(r6, r7)     // Catch: java.lang.Throwable -> Lb1
                java.util.HashSet r7 = new java.util.HashSet     // Catch: java.lang.Throwable -> Lb1
                int r8 = r6.length     // Catch: java.lang.Throwable -> Lb1
                r7.<init>(r8)     // Catch: java.lang.Throwable -> Lb1
                int r8 = r6.length     // Catch: java.lang.Throwable -> Lb1
                r9 = r3
            L9f:
                if (r9 >= r8) goto Lb6
                r10 = r6[r9]     // Catch: java.lang.Throwable -> Lb1
                android.content.ComponentName r10 = android.content.ComponentName.unflattenFromString(r10)     // Catch: java.lang.Throwable -> Lb1
                if (r10 == 0) goto Lb4
                java.lang.String r10 = r10.getPackageName()     // Catch: java.lang.Throwable -> Lb1
                r7.add(r10)     // Catch: java.lang.Throwable -> Lb1
                goto Lb4
            Lb1:
                r11 = move-exception
                goto L1ab
            Lb4:
                int r9 = r9 + r0
                goto L9f
            Lb6:
                p215k2.q.f61813d = r7     // Catch: java.lang.Throwable -> Lb1
                p215k2.q.f61812c = r1     // Catch: java.lang.Throwable -> Lb1
            Lba:
                java.util.HashSet r1 = p215k2.q.f61813d     // Catch: java.lang.Throwable -> Lb1
                monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb1
                java.util.HashSet r5 = r11.f61824d
                boolean r5 = r1.equals(r5)
                if (r5 == 0) goto Lc7
                goto L18b
            Lc7:
                r11.f61824d = r1
                android.content.Context r5 = r11.f61821a
                android.content.pm.PackageManager r5 = r5.getPackageManager()
                android.content.Intent r6 = new android.content.Intent
                r6.<init>()
                java.lang.String r7 = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL"
                android.content.Intent r6 = r6.setAction(r7)
                java.util.List r5 = r5.queryIntentServices(r6, r3)
                java.util.HashSet r6 = new java.util.HashSet
                r6.<init>()
                java.util.Iterator r5 = r5.iterator()
            Le7:
                boolean r7 = r5.hasNext()
                if (r7 == 0) goto L117
                java.lang.Object r7 = r5.next()
                android.content.pm.ResolveInfo r7 = (android.content.pm.ResolveInfo) r7
                android.content.pm.ServiceInfo r8 = r7.serviceInfo
                java.lang.String r8 = r8.packageName
                boolean r8 = r1.contains(r8)
                if (r8 != 0) goto Lfe
                goto Le7
            Lfe:
                android.content.ComponentName r8 = new android.content.ComponentName
                android.content.pm.ServiceInfo r9 = r7.serviceInfo
                java.lang.String r10 = r9.packageName
                java.lang.String r9 = r9.name
                r8.<init>(r10, r9)
                android.content.pm.ServiceInfo r7 = r7.serviceInfo
                java.lang.String r7 = r7.permission
                if (r7 == 0) goto L113
                r8.toString()
                goto Le7
            L113:
                r6.add(r8)
                goto Le7
            L117:
                java.util.Iterator r1 = r6.iterator()
            L11b:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L145
                java.lang.Object r5 = r1.next()
                android.content.ComponentName r5 = (android.content.ComponentName) r5
                java.util.HashMap r7 = r11.f61823c
                boolean r7 = r7.containsKey(r5)
                if (r7 != 0) goto L11b
                java.lang.String r7 = "NotifManCompat"
                boolean r7 = android.util.Log.isLoggable(r7, r4)
                if (r7 == 0) goto L13a
                java.util.Objects.toString(r5)
            L13a:
                java.util.HashMap r7 = r11.f61823c
                k2.q$c$a r8 = new k2.q$c$a
                r8.<init>(r5)
                r7.put(r5, r8)
                goto L11b
            L145:
                java.util.HashMap r1 = r11.f61823c
                java.util.Set r1 = r1.entrySet()
                java.util.Iterator r1 = r1.iterator()
            L14f:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L18b
                java.lang.Object r5 = r1.next()
                java.util.Map$Entry r5 = (java.util.Map.Entry) r5
                java.lang.Object r7 = r5.getKey()
                boolean r7 = r6.contains(r7)
                if (r7 != 0) goto L14f
                java.lang.String r7 = "NotifManCompat"
                boolean r7 = android.util.Log.isLoggable(r7, r4)
                if (r7 == 0) goto L174
                java.lang.Object r7 = r5.getKey()
                java.util.Objects.toString(r7)
            L174:
                java.lang.Object r5 = r5.getValue()
                k2.q$c$a r5 = (k2.q.c.a) r5
                boolean r7 = r5.f61826b
                if (r7 == 0) goto L185
                android.content.Context r7 = r11.f61821a
                r7.unbindService(r11)
                r5.f61826b = r3
            L185:
                r5.f61827c = r2
                r1.remove()
                goto L14f
            L18b:
                java.util.HashMap r1 = r11.f61823c
                java.util.Collection r1 = r1.values()
                java.util.Iterator r1 = r1.iterator()
            L195:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L1aa
                java.lang.Object r2 = r1.next()
                k2.q$c$a r2 = (k2.q.c.a) r2
                java.util.ArrayDeque<k2.q$d> r3 = r2.f61828d
                r3.add(r12)
                r11.a(r2)
                goto L195
            L1aa:
                return r0
            L1ab:
                monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb1
                throw r11
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(android.content.ComponentName r3, android.os.IBinder r4) {
                r2 = this;
                java.lang.String r0 = "NotifManCompat"
                r1 = 3
                boolean r0 = android.util.Log.isLoggable(r0, r1)
                if (r0 == 0) goto Lc
                java.util.Objects.toString(r3)
            Lc:
                android.os.Handler r2 = r2.f61822b
                k2.q$b r0 = new k2.q$b
                r0.<init>(r3, r4)
                r3 = 1
                android.os.Message r2 = r2.obtainMessage(r3, r0)
                r2.sendToTarget()
                return
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(android.content.ComponentName r3) {
                r2 = this;
                java.lang.String r0 = "NotifManCompat"
                r1 = 3
                boolean r0 = android.util.Log.isLoggable(r0, r1)
                if (r0 == 0) goto Lc
                java.util.Objects.toString(r3)
            Lc:
                android.os.Handler r2 = r2.f61822b
                r0 = 2
                android.os.Message r2 = r2.obtainMessage(r0, r3)
                r2.sendToTarget()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void a(p045c.a r1) throws android.os.RemoteException;
    }

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p215k2.q.f61811b = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            p215k2.q.f61813d = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p215k2.q.f61814e = r0
            return
    }

    public q(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "notification"
            java.lang.Object r2 = r2.getSystemService(r0)
            android.app.NotificationManager r2 = (android.app.NotificationManager) r2
            r1.f61816a = r2
            return
    }
}
