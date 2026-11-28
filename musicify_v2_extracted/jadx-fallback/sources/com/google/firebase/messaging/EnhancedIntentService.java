package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.SuppressLint({"UnwrappedWakefulBroadcastReceiver"})
public abstract class EnhancedIntentService extends android.app.Service {
    static final long MESSAGE_TIMEOUT_S = 20;
    private static final java.lang.String TAG = "EnhancedIntentService";
    private android.os.Binder binder;
    final java.util.concurrent.ExecutorService executor;
    private int lastStartId;
    private final java.lang.Object lock;
    private int runningTasks;


    public EnhancedIntentService() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ExecutorService r0 = com.google.firebase.messaging.FcmExecutors.newIntentHandleExecutor()
            r1.executor = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.lock = r0
            r0 = 0
            r1.runningTasks = r0
            return
    }

    public static /* synthetic */ void a(com.google.firebase.messaging.EnhancedIntentService r0, android.content.Intent r1, Ve.l r2) {
            r0.lambda$processIntent$0(r1, r2)
            return
    }

    public static /* synthetic */ Ve.k access$000(com.google.firebase.messaging.EnhancedIntentService r0, android.content.Intent r1) {
            Ve.k r0 = r0.processIntent(r1)
            return r0
    }

    public static /* synthetic */ void b(com.google.firebase.messaging.EnhancedIntentService r0, android.content.Intent r1, Ve.k r2) {
            r0.lambda$onStartCommand$1(r1, r2)
            return
    }

    private void finishTask(android.content.Intent r2) {
            r1 = this;
            if (r2 == 0) goto L5
            com.google.firebase.messaging.WakeLockHolder.completeWakefulIntent(r2)
        L5:
            java.lang.Object r2 = r1.lock
            monitor-enter(r2)
            int r0 = r1.runningTasks     // Catch: java.lang.Throwable -> L16
            int r0 = r0 + (-1)
            r1.runningTasks = r0     // Catch: java.lang.Throwable -> L16
            if (r0 != 0) goto L18
            int r0 = r1.lastStartId     // Catch: java.lang.Throwable -> L16
            r1.stopSelfResultHook(r0)     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r1 = move-exception
            goto L1a
        L18:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            return
        L1a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            throw r1
    }

    private /* synthetic */ void lambda$onStartCommand$1(android.content.Intent r1, Ve.k r2) {
            r0 = this;
            r0.finishTask(r1)
            return
    }

    private /* synthetic */ void lambda$processIntent$0(android.content.Intent r2, Ve.l r3) {
            r1 = this;
            r0 = 0
            r1.handleIntent(r2)     // Catch: java.lang.Throwable -> L8
            r3.b(r0)
            return
        L8:
            r1 = move-exception
            r3.b(r0)
            throw r1
    }

    private Ve.k<java.lang.Void> processIntent(android.content.Intent r4) {
            r3 = this;
            boolean r0 = r3.handleIntentOnMainThread(r4)
            if (r0 == 0) goto Lc
            r3 = 0
            Ve.F r3 = Ve.n.e(r3)
            return r3
        Lc:
            Ve.l r0 = new Ve.l
            r0.<init>()
            java.util.concurrent.ExecutorService r1 = r3.executor
            com.google.firebase.messaging.a r2 = new com.google.firebase.messaging.a
            r2.<init>(r3, r4, r0)
            r1.execute(r2)
            Ve.F r3 = r0.f24187a
            return r3
    }

    public android.content.Intent getStartCommandIntent(android.content.Intent r1) {
            r0 = this;
            return r1
    }

    public abstract void handleIntent(android.content.Intent r1);

    public boolean handleIntentOnMainThread(android.content.Intent r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.app.Service
    public final synchronized android.os.IBinder onBind(android.content.Intent r2) {
            r1 = this;
            monitor-enter(r1)
            java.lang.String r2 = "EnhancedIntentService"
            r0 = 3
            android.util.Log.isLoggable(r2, r0)     // Catch: java.lang.Throwable -> L18
            android.os.Binder r2 = r1.binder     // Catch: java.lang.Throwable -> L18
            if (r2 != 0) goto L1a
            com.google.firebase.messaging.WithinAppServiceBinder r2 = new com.google.firebase.messaging.WithinAppServiceBinder     // Catch: java.lang.Throwable -> L18
            com.google.firebase.messaging.EnhancedIntentService$1 r0 = new com.google.firebase.messaging.EnhancedIntentService$1     // Catch: java.lang.Throwable -> L18
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L18
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L18
            r1.binder = r2     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r2 = move-exception
            goto L1e
        L1a:
            android.os.Binder r2 = r1.binder     // Catch: java.lang.Throwable -> L18
            monitor-exit(r1)
            return r2
        L1e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L18
            throw r2
    }

    @Override // android.app.Service
    public void onDestroy() {
            r1 = this;
            java.util.concurrent.ExecutorService r0 = r1.executor
            r0.shutdown()
            super.onDestroy()
            return
    }

    @Override // android.app.Service
    public final int onStartCommand(android.content.Intent r2, int r3, int r4) {
            r1 = this;
            java.lang.Object r3 = r1.lock
            monitor-enter(r3)
            r1.lastStartId = r4     // Catch: java.lang.Throwable -> L34
            int r4 = r1.runningTasks     // Catch: java.lang.Throwable -> L34
            int r4 = r4 + 1
            r1.runningTasks = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L34
            android.content.Intent r3 = r1.getStartCommandIntent(r2)
            r4 = 2
            if (r3 != 0) goto L17
            r1.finishTask(r2)
            return r4
        L17:
            Ve.k r3 = r1.processIntent(r3)
            boolean r0 = r3.n()
            if (r0 == 0) goto L25
            r1.finishTask(r2)
            return r4
        L25:
            a5.i r4 = new a5.i
            r4.<init>()
            com.apple.android.music.commerce.activities.m r0 = new com.apple.android.music.commerce.activities.m
            r0.<init>(r1, r2)
            r3.c(r4, r0)
            r1 = 3
            return r1
        L34:
            r1 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L34
            throw r1
    }

    public boolean stopSelfResultHook(int r1) {
            r0 = this;
            boolean r0 = r0.stopSelfResult(r1)
            return r0
    }
}
