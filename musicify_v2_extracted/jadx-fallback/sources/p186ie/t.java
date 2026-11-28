package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements android.content.ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Messenger f59824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p186ie.u f59825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayDeque f59826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.util.SparseArray f59827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p186ie.z f59828f;

    public t(p186ie.z r4) {
            r3 = this;
            r3.<init>()
            r3.f59828f = r4
            r4 = 0
            r3.f59823a = r4
            android.os.Messenger r4 = new android.os.Messenger
            He.b r0 = new He.b
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            ie.s r2 = new ie.s
            r2.<init>(r3)
            r0.<init>(r1, r2)
            android.os.Looper.getMainLooper()
            r4.<init>(r0)
            r3.f59824b = r4
            java.util.ArrayDeque r4 = new java.util.ArrayDeque
            r4.<init>()
            r3.f59826d = r4
            android.util.SparseArray r4 = new android.util.SparseArray
            r4.<init>()
            r3.f59827e = r4
            return
    }

    public final synchronized void a(java.lang.String r2) {
            r1 = this;
            monitor-enter(r1)
            r0 = 0
            r1.b(r2, r0)     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)
            return
        L7:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r2
        L9:
            r2 = move-exception
            goto L7
    }

    public final synchronized void b(java.lang.String r6, java.lang.SecurityException r7) {
            r5 = this;
            monitor-enter(r5)
            java.lang.String r0 = "MessengerIpcClient"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto L16
            java.lang.String r0 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> L14
            java.lang.String r2 = "Disconnected: "
            r2.concat(r0)     // Catch: java.lang.Throwable -> L14
            goto L16
        L14:
            r6 = move-exception
            goto L7f
        L16:
            int r0 = r5.f59823a     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto L79
            r2 = 1
            r3 = 4
            r4 = 2
            if (r0 == r2) goto L29
            if (r0 == r4) goto L29
            if (r0 == r1) goto L25
            monitor-exit(r5)
            return
        L25:
            r5.f59823a = r3     // Catch: java.lang.Throwable -> L14
            monitor-exit(r5)
            return
        L29:
            java.lang.String r0 = "MessengerIpcClient"
            android.util.Log.isLoggable(r0, r4)     // Catch: java.lang.Throwable -> L14
            r5.f59823a = r3     // Catch: java.lang.Throwable -> L14
            ie.z r0 = r5.f59828f     // Catch: java.lang.Throwable -> L14
            re.a r1 = p364re.a.b()     // Catch: java.lang.Throwable -> L14
            android.content.Context r0 = r0.f59836a     // Catch: java.lang.Throwable -> L14
            r1.c(r0, r5)     // Catch: java.lang.Throwable -> L14
            ie.x r0 = new ie.x     // Catch: java.lang.Throwable -> L14
            r0.<init>(r6, r7)     // Catch: java.lang.Throwable -> L14
            java.util.ArrayDeque r6 = r5.f59826d     // Catch: java.lang.Throwable -> L14
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L14
        L46:
            boolean r7 = r6.hasNext()     // Catch: java.lang.Throwable -> L14
            if (r7 == 0) goto L56
            java.lang.Object r7 = r6.next()     // Catch: java.lang.Throwable -> L14
            ie.w r7 = (p186ie.w) r7     // Catch: java.lang.Throwable -> L14
            r7.c(r0)     // Catch: java.lang.Throwable -> L14
            goto L46
        L56:
            java.util.ArrayDeque r6 = r5.f59826d     // Catch: java.lang.Throwable -> L14
            r6.clear()     // Catch: java.lang.Throwable -> L14
            r6 = 0
        L5c:
            android.util.SparseArray r7 = r5.f59827e     // Catch: java.lang.Throwable -> L14
            int r7 = r7.size()     // Catch: java.lang.Throwable -> L14
            if (r6 >= r7) goto L72
            android.util.SparseArray r7 = r5.f59827e     // Catch: java.lang.Throwable -> L14
            java.lang.Object r7 = r7.valueAt(r6)     // Catch: java.lang.Throwable -> L14
            ie.w r7 = (p186ie.w) r7     // Catch: java.lang.Throwable -> L14
            r7.c(r0)     // Catch: java.lang.Throwable -> L14
            int r6 = r6 + 1
            goto L5c
        L72:
            android.util.SparseArray r6 = r5.f59827e     // Catch: java.lang.Throwable -> L14
            r6.clear()     // Catch: java.lang.Throwable -> L14
            monitor-exit(r5)
            return
        L79:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
            r6.<init>()     // Catch: java.lang.Throwable -> L14
            throw r6     // Catch: java.lang.Throwable -> L14
        L7f:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L14
            throw r6
    }

    public final synchronized void c() {
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.f59823a     // Catch: java.lang.Throwable -> L2b
            r1 = 2
            if (r0 != r1) goto L2d
            java.util.ArrayDeque r0 = r2.f59826d     // Catch: java.lang.Throwable -> L2b
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L2b
            if (r0 == 0) goto L2d
            android.util.SparseArray r0 = r2.f59827e     // Catch: java.lang.Throwable -> L2b
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L2b
            if (r0 != 0) goto L2d
            java.lang.String r0 = "MessengerIpcClient"
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L2b
            r0 = 3
            r2.f59823a = r0     // Catch: java.lang.Throwable -> L2b
            ie.z r0 = r2.f59828f     // Catch: java.lang.Throwable -> L2b
            re.a r1 = p364re.a.b()     // Catch: java.lang.Throwable -> L2b
            android.content.Context r0 = r0.f59836a     // Catch: java.lang.Throwable -> L2b
            r1.c(r0, r2)     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r2)
            return
        L2b:
            r0 = move-exception
            goto L2f
        L2d:
            monitor-exit(r2)
            return
        L2f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2b
            throw r0
    }

    public final synchronized boolean d(p186ie.w r6) {
            r5 = this;
            monitor-enter(r5)
            int r0 = r5.f59823a     // Catch: java.lang.Throwable -> L22
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L2b
            if (r0 == r2) goto L24
            if (r0 == r1) goto Le
            monitor-exit(r5)
            r5 = 0
            return r5
        Le:
            java.util.ArrayDeque r0 = r5.f59826d     // Catch: java.lang.Throwable -> L22
            r0.add(r6)     // Catch: java.lang.Throwable -> L22
            ie.z r6 = r5.f59828f     // Catch: java.lang.Throwable -> L22
            java.util.concurrent.ScheduledExecutorService r6 = r6.f59837b     // Catch: java.lang.Throwable -> L22
            ie.p r0 = new ie.p     // Catch: java.lang.Throwable -> L22
            r1 = 0
            r0.<init>(r5, r1)     // Catch: java.lang.Throwable -> L22
            r6.execute(r0)     // Catch: java.lang.Throwable -> L22
            monitor-exit(r5)
            return r2
        L22:
            r6 = move-exception
            goto L7b
        L24:
            java.util.ArrayDeque r0 = r5.f59826d     // Catch: java.lang.Throwable -> L22
            r0.add(r6)     // Catch: java.lang.Throwable -> L22
            monitor-exit(r5)
            return r2
        L2b:
            java.util.ArrayDeque r0 = r5.f59826d     // Catch: java.lang.Throwable -> L22
            r0.add(r6)     // Catch: java.lang.Throwable -> L22
            int r6 = r5.f59823a     // Catch: java.lang.Throwable -> L22
            if (r6 != 0) goto L75
            java.lang.String r6 = "MessengerIpcClient"
            android.util.Log.isLoggable(r6, r1)     // Catch: java.lang.Throwable -> L22
            r5.f59823a = r2     // Catch: java.lang.Throwable -> L22
            android.content.Intent r6 = new android.content.Intent     // Catch: java.lang.Throwable -> L22
            java.lang.String r0 = "com.google.android.c2dm.intent.REGISTER"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L22
            java.lang.String r0 = "com.google.android.gms"
            r6.setPackage(r0)     // Catch: java.lang.Throwable -> L22
            re.a r0 = p364re.a.b()     // Catch: java.lang.Throwable -> L22 java.lang.SecurityException -> L5b
            ie.z r1 = r5.f59828f     // Catch: java.lang.Throwable -> L22 java.lang.SecurityException -> L5b
            android.content.Context r1 = r1.f59836a     // Catch: java.lang.Throwable -> L22 java.lang.SecurityException -> L5b
            boolean r6 = r0.a(r1, r6, r5, r2)     // Catch: java.lang.Throwable -> L22 java.lang.SecurityException -> L5b
            if (r6 != 0) goto L5d
            java.lang.String r6 = "Unable to bind to service"
            r5.a(r6)     // Catch: java.lang.Throwable -> L22 java.lang.SecurityException -> L5b
            goto L73
        L5b:
            r6 = move-exception
            goto L6e
        L5d:
            ie.z r6 = r5.f59828f     // Catch: java.lang.Throwable -> L22
            java.util.concurrent.ScheduledExecutorService r6 = r6.f59837b     // Catch: java.lang.Throwable -> L22
            ie.q r0 = new ie.q     // Catch: java.lang.Throwable -> L22
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L22
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L22
            r3 = 30
            r6.schedule(r0, r3, r1)     // Catch: java.lang.Throwable -> L22
            goto L73
        L6e:
            java.lang.String r0 = "Unable to bind to service"
            r5.b(r0, r6)     // Catch: java.lang.Throwable -> L22
        L73:
            monitor-exit(r5)
            return r2
        L75:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L22
            r6.<init>()     // Catch: java.lang.Throwable -> L22
            throw r6     // Catch: java.lang.Throwable -> L22
        L7b:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L22
            throw r6
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName r2, android.os.IBinder r3) {
            r1 = this;
            java.lang.String r2 = "MessengerIpcClient"
            r0 = 2
            android.util.Log.isLoggable(r2, r0)
            ie.z r2 = r1.f59828f
            java.util.concurrent.ScheduledExecutorService r2 = r2.f59837b
            Re.l2 r0 = new Re.l2
            r0.<init>(r1, r3)
            r2.execute(r0)
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName r2) {
            r1 = this;
            java.lang.String r2 = "MessengerIpcClient"
            r0 = 2
            android.util.Log.isLoggable(r2, r0)
            ie.z r2 = r1.f59828f
            java.util.concurrent.ScheduledExecutorService r2 = r2.f59837b
            ie.r r0 = new ie.r
            r0.<init>(r1)
            r2.execute(r0)
            return
    }
}
