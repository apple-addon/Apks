package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FcmBroadcastProcessor {
    private static final java.lang.String EXTRA_BINARY_DATA = "rawData";
    private static final java.lang.String EXTRA_BINARY_DATA_BASE_64 = "gcm.rawData64";
    private static com.google.firebase.messaging.WithinAppServiceConnection fcmServiceConn;
    private static final java.lang.Object lock = null;
    private final android.content.Context context;
    private final java.util.concurrent.Executor executor;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.firebase.messaging.FcmBroadcastProcessor.lock = r0
            return
    }

    public FcmBroadcastProcessor(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.context = r1
            a5.i r1 = new a5.i
            r1.<init>()
            r0.executor = r1
            return
    }

    public FcmBroadcastProcessor(android.content.Context r1, java.util.concurrent.ExecutorService r2) {
            r0 = this;
            r0.<init>()
            r0.context = r1
            r0.executor = r2
            return
    }

    public static /* synthetic */ Ve.k a(android.content.Context r0, android.content.Intent r1, boolean r2, Ve.k r3) {
            Ve.k r0 = lambda$startMessagingService$2(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ java.lang.Integer b(android.content.Context r0, android.content.Intent r1) {
            java.lang.Integer r0 = lambda$startMessagingService$0(r0, r1)
            return r0
    }

    private static Ve.k<java.lang.Integer> bindToMessagingService(android.content.Context r2, android.content.Intent r3, boolean r4) {
            java.lang.String r0 = "FirebaseMessaging"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            java.lang.String r0 = "com.google.firebase.MESSAGING_EVENT"
            com.google.firebase.messaging.WithinAppServiceConnection r0 = getServiceConnection(r2, r0)
            if (r4 == 0) goto L29
            com.google.firebase.messaging.ServiceStarter r4 = com.google.firebase.messaging.ServiceStarter.getInstance()
            boolean r4 = r4.hasWakeLockPermission(r2)
            if (r4 == 0) goto L1c
            com.google.firebase.messaging.WakeLockHolder.sendWakefulServiceIntent(r2, r0, r3)
            goto L1f
        L1c:
            r0.sendIntent(r3)
        L1f:
            r2 = -1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            Ve.F r2 = Ve.n.e(r2)
            return r2
        L29:
            Ve.k r2 = r0.sendIntent(r3)
            a5.i r3 = new a5.i
            r3.<init>()
            Cg.a r4 = new Cg.a
            r0 = 7
            r4.<init>(r0)
            Ve.k r2 = r2.h(r3, r4)
            return r2
    }

    public static /* synthetic */ java.lang.Integer c(Ve.k r0) {
            java.lang.Integer r0 = lambda$bindToMessagingService$3(r0)
            return r0
    }

    public static /* synthetic */ java.lang.Integer d(Ve.k r0) {
            java.lang.Integer r0 = lambda$startMessagingService$1(r0)
            return r0
    }

    private static com.google.firebase.messaging.WithinAppServiceConnection getServiceConnection(android.content.Context r2, java.lang.String r3) {
            java.lang.Object r0 = com.google.firebase.messaging.FcmBroadcastProcessor.lock
            monitor-enter(r0)
            com.google.firebase.messaging.WithinAppServiceConnection r1 = com.google.firebase.messaging.FcmBroadcastProcessor.fcmServiceConn     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            com.google.firebase.messaging.WithinAppServiceConnection r1 = new com.google.firebase.messaging.WithinAppServiceConnection     // Catch: java.lang.Throwable -> Lf
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> Lf
            com.google.firebase.messaging.FcmBroadcastProcessor.fcmServiceConn = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r2 = move-exception
            goto L15
        L11:
            com.google.firebase.messaging.WithinAppServiceConnection r2 = com.google.firebase.messaging.FcmBroadcastProcessor.fcmServiceConn     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r2
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }

    private static /* synthetic */ java.lang.Integer lambda$bindToMessagingService$3(Ve.k r0) throws java.lang.Exception {
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    private static /* synthetic */ java.lang.Integer lambda$startMessagingService$0(android.content.Context r1, android.content.Intent r2) throws java.lang.Exception {
            com.google.firebase.messaging.ServiceStarter r0 = com.google.firebase.messaging.ServiceStarter.getInstance()
            int r1 = r0.startMessagingService(r1, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
    }

    private static /* synthetic */ java.lang.Integer lambda$startMessagingService$1(Ve.k r0) throws java.lang.Exception {
            r0 = 403(0x193, float:5.65E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    private static /* synthetic */ Ve.k lambda$startMessagingService$2(android.content.Context r2, android.content.Intent r3, boolean r4, Ve.k r5) throws java.lang.Exception {
            java.lang.Object r0 = r5.k()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1 = 402(0x192, float:5.63E-43)
            if (r0 == r1) goto Lf
            return r5
        Lf:
            Ve.k r2 = bindToMessagingService(r2, r3, r4)
            a5.i r3 = new a5.i
            r3.<init>()
            G4.c r4 = new G4.c
            r4.<init>()
            Ve.k r2 = r2.h(r3, r4)
            return r2
    }

    public static void reset() {
            java.lang.Object r0 = com.google.firebase.messaging.FcmBroadcastProcessor.lock
            monitor-enter(r0)
            r1 = 0
            com.google.firebase.messaging.FcmBroadcastProcessor.fcmServiceConn = r1     // Catch: java.lang.Throwable -> L8
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            return
        L8:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            throw r1
    }

    public static void setServiceConnection(com.google.firebase.messaging.WithinAppServiceConnection r1) {
            java.lang.Object r0 = com.google.firebase.messaging.FcmBroadcastProcessor.lock
            monitor-enter(r0)
            com.google.firebase.messaging.FcmBroadcastProcessor.fcmServiceConn = r1     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            return
        L7:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            throw r1
    }

    public Ve.k<java.lang.Integer> process(android.content.Intent r4) {
            r3 = this;
            java.lang.String r0 = "gcm.rawData64"
            java.lang.String r1 = r4.getStringExtra(r0)
            if (r1 == 0) goto L15
            r2 = 0
            byte[] r1 = android.util.Base64.decode(r1, r2)
            java.lang.String r2 = "rawData"
            r4.putExtra(r2, r1)
            r4.removeExtra(r0)
        L15:
            android.content.Context r0 = r3.context
            Ve.k r3 = r3.startMessagingService(r0, r4)
            return r3
    }

    @android.annotation.SuppressLint({"InlinedApi"})
    public Ve.k<java.lang.Integer> startMessagingService(android.content.Context r6, android.content.Intent r7) {
            r5 = this;
            android.content.pm.ApplicationInfo r0 = r6.getApplicationInfo()
            int r0 = r0.targetSdkVersion
            r1 = 26
            r2 = 0
            r3 = 1
            if (r0 < r1) goto Le
            r0 = r3
            goto Lf
        Le:
            r0 = r2
        Lf:
            int r1 = r7.getFlags()
            r4 = 268435456(0x10000000, float:2.524355E-29)
            r1 = r1 & r4
            if (r1 == 0) goto L19
            r2 = r3
        L19:
            if (r0 == 0) goto L22
            if (r2 != 0) goto L22
            Ve.k r5 = bindToMessagingService(r6, r7, r2)
            return r5
        L22:
            java.util.concurrent.Executor r0 = r5.executor
            com.google.firebase.messaging.b r1 = new com.google.firebase.messaging.b
            r1.<init>(r6, r7)
            Ve.F r0 = Ve.n.c(r0, r1)
            java.util.concurrent.Executor r5 = r5.executor
            com.google.firebase.messaging.c r1 = new com.google.firebase.messaging.c
            r1.<init>(r6, r7, r2)
            Ve.k r5 = r0.i(r5, r1)
            return r5
    }
}
