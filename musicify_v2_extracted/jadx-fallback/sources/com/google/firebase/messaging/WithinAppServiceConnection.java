package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class WithinAppServiceConnection implements android.content.ServiceConnection {
    private com.google.firebase.messaging.WithinAppServiceBinder binder;
    private boolean connectionInProgress;
    private final android.content.Intent connectionIntent;
    private final android.content.Context context;
    private final java.util.Queue<com.google.firebase.messaging.WithinAppServiceConnection.BindRequest> intentQueue;
    private final java.util.concurrent.ScheduledExecutorService scheduledExecutorService;

    /* JADX INFO: compiled from: MusicApp */
    public static class BindRequest {
        final android.content.Intent intent;
        private final Ve.l<java.lang.Void> taskCompletionSource;

        public BindRequest(android.content.Intent r2) {
                r1 = this;
                r1.<init>()
                Ve.l r0 = new Ve.l
                r0.<init>()
                r1.taskCompletionSource = r0
                r1.intent = r2
                return
        }

        public static /* synthetic */ void a(java.util.concurrent.ScheduledFuture r0, Ve.k r1) {
                lambda$arrangeTimeout$1(r0, r1)
                return
        }

        public static /* synthetic */ void b(com.google.firebase.messaging.WithinAppServiceConnection.BindRequest r0) {
                r0.lambda$arrangeTimeout$0()
                return
        }

        private /* synthetic */ void lambda$arrangeTimeout$0() {
                r1 = this;
                android.content.Intent r0 = r1.intent
                r0.getAction()
                r1.finish()
                return
        }

        private static /* synthetic */ void lambda$arrangeTimeout$1(java.util.concurrent.ScheduledFuture r0, Ve.k r1) {
                r1 = 0
                r0.cancel(r1)
                return
        }

        public void arrangeTimeout(java.util.concurrent.ScheduledExecutorService r5) {
                r4 = this;
                com.google.firebase.messaging.t r0 = new com.google.firebase.messaging.t
                r0.<init>(r4)
                r1 = 20
                java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS
                java.util.concurrent.ScheduledFuture r0 = r5.schedule(r0, r1, r3)
                Ve.k r4 = r4.getTask()
                com.google.firebase.messaging.u r1 = new com.google.firebase.messaging.u
                r1.<init>(r0)
                r4.c(r5, r1)
                return
        }

        public void finish() {
                r1 = this;
                Ve.l<java.lang.Void> r1 = r1.taskCompletionSource
                r0 = 0
                r1.d(r0)
                return
        }

        public Ve.k<java.lang.Void> getTask() {
                r0 = this;
                Ve.l<java.lang.Void> r0 = r0.taskCompletionSource
                Ve.F r0 = r0.f24187a
                return r0
        }
    }

    public WithinAppServiceConnection(android.content.Context r2, java.lang.String r3) {
            r1 = this;
            java.util.concurrent.ScheduledThreadPoolExecutor r0 = createScheduledThreadPoolExecutor()
            r1.<init>(r2, r3, r0)
            return
    }

    public WithinAppServiceConnection(android.content.Context r2, java.lang.String r3, java.util.concurrent.ScheduledExecutorService r4) {
            r1 = this;
            r1.<init>()
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r1.intentQueue = r0
            r0 = 0
            r1.connectionInProgress = r0
            android.content.Context r2 = r2.getApplicationContext()
            r1.context = r2
            android.content.Intent r0 = new android.content.Intent
            r0.<init>(r3)
            java.lang.String r2 = r2.getPackageName()
            android.content.Intent r2 = r0.setPackage(r2)
            r1.connectionIntent = r2
            r1.scheduledExecutorService = r4
            return
    }

    @android.annotation.SuppressLint({"ThreadPoolCreation"})
    private static java.util.concurrent.ScheduledThreadPoolExecutor createScheduledThreadPoolExecutor() {
            java.util.concurrent.ScheduledThreadPoolExecutor r0 = new java.util.concurrent.ScheduledThreadPoolExecutor
            r1 = 1
            r0.<init>(r1)
            r2 = 40
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.SECONDS
            r0.setKeepAliveTime(r2, r4)
            r0.allowCoreThreadTimeOut(r1)
            return r0
    }

    private void finishAllInQueue() {
            r1 = this;
        L0:
            java.util.Queue<com.google.firebase.messaging.WithinAppServiceConnection$BindRequest> r0 = r1.intentQueue
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L14
            java.util.Queue<com.google.firebase.messaging.WithinAppServiceConnection$BindRequest> r0 = r1.intentQueue
            java.lang.Object r0 = r0.poll()
            com.google.firebase.messaging.WithinAppServiceConnection$BindRequest r0 = (com.google.firebase.messaging.WithinAppServiceConnection.BindRequest) r0
            r0.finish()
            goto L0
        L14:
            return
    }

    private synchronized void flushQueue() {
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "FirebaseMessaging"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L31
        L7:
            java.util.Queue<com.google.firebase.messaging.WithinAppServiceConnection$BindRequest> r0 = r3.intentQueue     // Catch: java.lang.Throwable -> L31
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L31
            if (r0 != 0) goto L38
            java.lang.String r0 = "FirebaseMessaging"
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L31
            com.google.firebase.messaging.WithinAppServiceBinder r0 = r3.binder     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto L33
            boolean r0 = r0.isBinderAlive()     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto L33
            java.lang.String r0 = "FirebaseMessaging"
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L31
            java.util.Queue<com.google.firebase.messaging.WithinAppServiceConnection$BindRequest> r0 = r3.intentQueue     // Catch: java.lang.Throwable -> L31
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L31
            com.google.firebase.messaging.WithinAppServiceConnection$BindRequest r0 = (com.google.firebase.messaging.WithinAppServiceConnection.BindRequest) r0     // Catch: java.lang.Throwable -> L31
            com.google.firebase.messaging.WithinAppServiceBinder r2 = r3.binder     // Catch: java.lang.Throwable -> L31
            r2.send(r0)     // Catch: java.lang.Throwable -> L31
            goto L7
        L31:
            r0 = move-exception
            goto L3a
        L33:
            r3.startConnectionIfNeeded()     // Catch: java.lang.Throwable -> L31
            monitor-exit(r3)
            return
        L38:
            monitor-exit(r3)
            return
        L3a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
            throw r0
    }

    private void startConnectionIfNeeded() {
            r4 = this;
            java.lang.String r0 = "FirebaseMessaging"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            boolean r0 = r4.connectionInProgress
            if (r0 == 0) goto Lb
            goto L1e
        Lb:
            r0 = 1
            r4.connectionInProgress = r0
            re.a r0 = p364re.a.b()     // Catch: java.lang.SecurityException -> L1f
            android.content.Context r1 = r4.context     // Catch: java.lang.SecurityException -> L1f
            android.content.Intent r2 = r4.connectionIntent     // Catch: java.lang.SecurityException -> L1f
            r3 = 65
            boolean r0 = r0.a(r1, r2, r4, r3)     // Catch: java.lang.SecurityException -> L1f
            if (r0 == 0) goto L1f
        L1e:
            return
        L1f:
            r0 = 0
            r4.connectionInProgress = r0
            r4.finishAllInQueue()
            return
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(android.content.ComponentName r3, android.os.IBinder r4) {
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "FirebaseMessaging"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            java.util.Objects.toString(r3)     // Catch: java.lang.Throwable -> Le
            goto L10
        Le:
            r3 = move-exception
            goto L28
        L10:
            r3 = 0
            r2.connectionInProgress = r3     // Catch: java.lang.Throwable -> Le
            boolean r3 = r4 instanceof com.google.firebase.messaging.WithinAppServiceBinder     // Catch: java.lang.Throwable -> Le
            if (r3 != 0) goto L1f
            java.util.Objects.toString(r4)     // Catch: java.lang.Throwable -> Le
            r2.finishAllInQueue()     // Catch: java.lang.Throwable -> Le
            monitor-exit(r2)
            return
        L1f:
            com.google.firebase.messaging.WithinAppServiceBinder r4 = (com.google.firebase.messaging.WithinAppServiceBinder) r4     // Catch: java.lang.Throwable -> Le
            r2.binder = r4     // Catch: java.lang.Throwable -> Le
            r2.flushQueue()     // Catch: java.lang.Throwable -> Le
            monitor-exit(r2)
            return
        L28:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r3
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(android.content.ComponentName r3) {
            r2 = this;
            java.lang.String r0 = "FirebaseMessaging"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 == 0) goto Lc
            java.util.Objects.toString(r3)
        Lc:
            r2.flushQueue()
            return
    }

    public synchronized Ve.k<java.lang.Void> sendIntent(android.content.Intent r3) {
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "FirebaseMessaging"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L1f
            com.google.firebase.messaging.WithinAppServiceConnection$BindRequest r0 = new com.google.firebase.messaging.WithinAppServiceConnection$BindRequest     // Catch: java.lang.Throwable -> L1f
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L1f
            java.util.concurrent.ScheduledExecutorService r3 = r2.scheduledExecutorService     // Catch: java.lang.Throwable -> L1f
            r0.arrangeTimeout(r3)     // Catch: java.lang.Throwable -> L1f
            java.util.Queue<com.google.firebase.messaging.WithinAppServiceConnection$BindRequest> r3 = r2.intentQueue     // Catch: java.lang.Throwable -> L1f
            r3.add(r0)     // Catch: java.lang.Throwable -> L1f
            r2.flushQueue()     // Catch: java.lang.Throwable -> L1f
            Ve.k r3 = r0.getTask()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r2)
            return r3
        L1f:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            throw r3
    }
}
