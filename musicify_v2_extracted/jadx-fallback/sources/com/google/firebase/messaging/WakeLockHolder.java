package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class WakeLockHolder {
    private static final java.lang.String EXTRA_WAKEFUL_INTENT = "com.google.firebase.iid.WakeLockHolder.wakefulintent";
    static final long WAKE_LOCK_ACQUIRE_TIMEOUT_MILLIS = 0;
    private static final java.lang.Object syncObject = null;
    private static Ue.a wakeLock;

    static {
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MINUTES
            r1 = 1
            long r0 = r0.toMillis(r1)
            com.google.firebase.messaging.WakeLockHolder.WAKE_LOCK_ACQUIRE_TIMEOUT_MILLIS = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.firebase.messaging.WakeLockHolder.syncObject = r0
            return
    }

    public WakeLockHolder() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void a(android.content.Intent r0, Ve.k r1) {
            lambda$sendWakefulServiceIntent$0(r0, r1)
            return
    }

    public static void acquireWakeLock(android.content.Intent r2, long r3) {
            java.lang.Object r0 = com.google.firebase.messaging.WakeLockHolder.syncObject
            monitor-enter(r0)
            Ue.a r1 = com.google.firebase.messaging.WakeLockHolder.wakeLock     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L13
            r1 = 1
            setAsWakefulIntent(r2, r1)     // Catch: java.lang.Throwable -> L11
            Ue.a r2 = com.google.firebase.messaging.WakeLockHolder.wakeLock     // Catch: java.lang.Throwable -> L11
            r2.a(r3)     // Catch: java.lang.Throwable -> L11
            goto L13
        L11:
            r2 = move-exception
            goto L15
        L13:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r2
    }

    private static void checkAndInitWakeLock(android.content.Context r2) {
            Ue.a r0 = com.google.firebase.messaging.WakeLockHolder.wakeLock
            if (r0 != 0) goto L16
            Ue.a r0 = new Ue.a
            r0.<init>(r2)
            com.google.firebase.messaging.WakeLockHolder.wakeLock = r0
            java.lang.Object r2 = r0.f22649a
            monitor-enter(r2)
            r1 = 1
            r0.f22655g = r1     // Catch: java.lang.Throwable -> L13
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            return
        L13:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r0
        L16:
            return
    }

    public static void completeWakefulIntent(android.content.Intent r2) {
            java.lang.Object r0 = com.google.firebase.messaging.WakeLockHolder.syncObject
            monitor-enter(r0)
            Ue.a r1 = com.google.firebase.messaging.WakeLockHolder.wakeLock     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L19
            boolean r1 = isWakefulIntent(r2)     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L19
            r1 = 0
            setAsWakefulIntent(r2, r1)     // Catch: java.lang.Throwable -> L17
            Ue.a r2 = com.google.firebase.messaging.WakeLockHolder.wakeLock     // Catch: java.lang.Throwable -> L17
            r2.c()     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r2 = move-exception
            goto L1b
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            return
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r2
    }

    public static void initWakeLock(android.content.Context r1) {
            java.lang.Object r0 = com.google.firebase.messaging.WakeLockHolder.syncObject
            monitor-enter(r0)
            checkAndInitWakeLock(r1)     // Catch: java.lang.Throwable -> L8
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            return
        L8:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            throw r1
    }

    public static boolean isWakefulIntent(android.content.Intent r2) {
            java.lang.String r0 = "com.google.firebase.iid.WakeLockHolder.wakefulintent"
            r1 = 0
            boolean r2 = r2.getBooleanExtra(r0, r1)
            return r2
    }

    private static /* synthetic */ void lambda$sendWakefulServiceIntent$0(android.content.Intent r0, Ve.k r1) {
            completeWakefulIntent(r0)
            return
    }

    public static void reset() {
            java.lang.Object r0 = com.google.firebase.messaging.WakeLockHolder.syncObject
            monitor-enter(r0)
            r1 = 0
            com.google.firebase.messaging.WakeLockHolder.wakeLock = r1     // Catch: java.lang.Throwable -> L8
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            return
        L8:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            throw r1
    }

    @android.annotation.SuppressLint({"TaskMainThread"})
    public static void sendWakefulServiceIntent(android.content.Context r3, com.google.firebase.messaging.WithinAppServiceConnection r4, android.content.Intent r5) {
            java.lang.Object r0 = com.google.firebase.messaging.WakeLockHolder.syncObject
            monitor-enter(r0)
            checkAndInitWakeLock(r3)     // Catch: java.lang.Throwable -> L18
            boolean r3 = isWakefulIntent(r5)     // Catch: java.lang.Throwable -> L18
            r1 = 1
            setAsWakefulIntent(r5, r1)     // Catch: java.lang.Throwable -> L18
            if (r3 != 0) goto L1a
            Ue.a r3 = com.google.firebase.messaging.WakeLockHolder.wakeLock     // Catch: java.lang.Throwable -> L18
            long r1 = com.google.firebase.messaging.WakeLockHolder.WAKE_LOCK_ACQUIRE_TIMEOUT_MILLIS     // Catch: java.lang.Throwable -> L18
            r3.a(r1)     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r3 = move-exception
            goto L28
        L1a:
            Ve.k r3 = r4.sendIntent(r5)     // Catch: java.lang.Throwable -> L18
            com.google.firebase.messaging.r r4 = new com.google.firebase.messaging.r     // Catch: java.lang.Throwable -> L18
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L18
            r3.b(r4)     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            return
        L28:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r3
    }

    private static void setAsWakefulIntent(android.content.Intent r1, boolean r2) {
            java.lang.String r0 = "com.google.firebase.iid.WakeLockHolder.wakefulintent"
            r1.putExtra(r0, r2)
            return
    }

    public static android.content.ComponentName startWakefulService(android.content.Context r3, android.content.Intent r4) {
            java.lang.Object r0 = com.google.firebase.messaging.WakeLockHolder.syncObject
            monitor-enter(r0)
            checkAndInitWakeLock(r3)     // Catch: java.lang.Throwable -> L17
            boolean r1 = isWakefulIntent(r4)     // Catch: java.lang.Throwable -> L17
            r2 = 1
            setAsWakefulIntent(r4, r2)     // Catch: java.lang.Throwable -> L17
            android.content.ComponentName r3 = r3.startService(r4)     // Catch: java.lang.Throwable -> L17
            if (r3 != 0) goto L19
            r3 = 0
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            return r3
        L17:
            r3 = move-exception
            goto L24
        L19:
            if (r1 != 0) goto L22
            Ue.a r4 = com.google.firebase.messaging.WakeLockHolder.wakeLock     // Catch: java.lang.Throwable -> L17
            long r1 = com.google.firebase.messaging.WakeLockHolder.WAKE_LOCK_ACQUIRE_TIMEOUT_MILLIS     // Catch: java.lang.Throwable -> L17
            r4.a(r1)     // Catch: java.lang.Throwable -> L17
        L22:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            return r3
        L24:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r3
    }
}
