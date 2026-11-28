package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class DisplayNotification {
    private static final int IMAGE_DOWNLOAD_TIMEOUT_SECONDS = 5;
    private final android.content.Context context;
    private final java.util.concurrent.ExecutorService networkIoExecutor;
    private final com.google.firebase.messaging.NotificationParams params;

    public DisplayNotification(android.content.Context r1, com.google.firebase.messaging.NotificationParams r2, java.util.concurrent.ExecutorService r3) {
            r0 = this;
            r0.<init>()
            r0.networkIoExecutor = r3
            r0.context = r1
            r0.params = r2
            return
    }

    private boolean isAppForeground() {
            r4 = this;
            android.content.Context r0 = r4.context
            java.lang.String r1 = "keyguard"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.app.KeyguardManager r0 = (android.app.KeyguardManager) r0
            boolean r0 = r0.inKeyguardRestrictedInputMode()
            r1 = 0
            if (r0 == 0) goto L12
            return r1
        L12:
            int r0 = android.os.Process.myPid()
            android.content.Context r4 = r4.context
            java.lang.String r2 = "activity"
            java.lang.Object r4 = r4.getSystemService(r2)
            android.app.ActivityManager r4 = (android.app.ActivityManager) r4
            java.util.List r4 = r4.getRunningAppProcesses()
            if (r4 == 0) goto L42
            java.util.Iterator r4 = r4.iterator()
        L2a:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L42
            java.lang.Object r2 = r4.next()
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2
            int r3 = r2.pid
            if (r3 != r0) goto L2a
            int r4 = r2.importance
            r0 = 100
            if (r4 != r0) goto L42
            r4 = 1
            return r4
        L42:
            return r1
    }

    private void showNotification(com.google.firebase.messaging.CommonNotificationBuilder.DisplayNotificationInfo r3) {
            r2 = this;
            java.lang.String r0 = "FirebaseMessaging"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            android.content.Context r2 = r2.context
            java.lang.String r0 = "notification"
            java.lang.Object r2 = r2.getSystemService(r0)
            android.app.NotificationManager r2 = (android.app.NotificationManager) r2
            java.lang.String r0 = r3.tag
            int r1 = r3.f55567id
            k2.m r3 = r3.notificationBuilder
            android.app.Notification r3 = r3.a()
            r2.notify(r0, r1, r3)
            return
    }

    private com.google.firebase.messaging.ImageDownload startImageDownloadInBackground() {
            r2 = this;
            com.google.firebase.messaging.NotificationParams r0 = r2.params
            java.lang.String r1 = "gcm.n.image"
            java.lang.String r0 = r0.getString(r1)
            com.google.firebase.messaging.ImageDownload r0 = com.google.firebase.messaging.ImageDownload.create(r0)
            if (r0 == 0) goto L13
            java.util.concurrent.ExecutorService r2 = r2.networkIoExecutor
            r0.start(r2)
        L13:
            return r0
    }

    private void waitForAndApplyImageDownload(p215k2.m r5, com.google.firebase.messaging.ImageDownload r6) {
            r4 = this;
            if (r6 != 0) goto L3
            goto L47
        L3:
            Ve.k r4 = r6.getTask()     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L34 java.util.concurrent.ExecutionException -> L3f
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L34 java.util.concurrent.ExecutionException -> L3f
            r1 = 5
            java.lang.Object r4 = Ve.n.b(r4, r1, r0)     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L34 java.util.concurrent.ExecutionException -> L3f
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L34 java.util.concurrent.ExecutionException -> L3f
            r5.e(r4)     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L34 java.util.concurrent.ExecutionException -> L3f
            k2.k r0 = new k2.k     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L34 java.util.concurrent.ExecutionException -> L3f
            r0.<init>()     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L34 java.util.concurrent.ExecutionException -> L3f
            r1 = 1
            r2 = 0
            if (r4 != 0) goto L1f
            r3 = r2
            goto L26
        L1f:
            androidx.core.graphics.drawable.IconCompat r3 = new androidx.core.graphics.drawable.IconCompat     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L34 java.util.concurrent.ExecutionException -> L3f
            r3.<init>(r1)     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L34 java.util.concurrent.ExecutionException -> L3f
            r3.f30493b = r4     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L34 java.util.concurrent.ExecutionException -> L3f
        L26:
            r0.f61781b = r3     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L34 java.util.concurrent.ExecutionException -> L3f
            r0.f61782c = r2     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L34 java.util.concurrent.ExecutionException -> L3f
            r0.f61783d = r1     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L34 java.util.concurrent.ExecutionException -> L3f
            r5.f(r0)     // Catch: java.util.concurrent.TimeoutException -> L30 java.lang.InterruptedException -> L34 java.util.concurrent.ExecutionException -> L3f
            return
        L30:
            r6.close()
            goto L47
        L34:
            r6.close()
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            r4.interrupt()
            goto L47
        L3f:
            r4 = move-exception
            java.lang.Throwable r4 = r4.getCause()
            java.util.Objects.toString(r4)
        L47:
            return
    }

    public boolean handleNotification() {
            r4 = this;
            com.google.firebase.messaging.NotificationParams r0 = r4.params
            java.lang.String r1 = "gcm.n.noui"
            boolean r0 = r0.getBoolean(r1)
            r1 = 1
            if (r0 == 0) goto Lc
            return r1
        Lc:
            boolean r0 = r4.isAppForeground()
            if (r0 == 0) goto L14
            r4 = 0
            return r4
        L14:
            com.google.firebase.messaging.ImageDownload r0 = r4.startImageDownloadInBackground()
            android.content.Context r2 = r4.context
            com.google.firebase.messaging.NotificationParams r3 = r4.params
            com.google.firebase.messaging.CommonNotificationBuilder$DisplayNotificationInfo r2 = com.google.firebase.messaging.CommonNotificationBuilder.createNotificationInfo(r2, r3)
            k2.m r3 = r2.notificationBuilder
            r4.waitForAndApplyImageDownload(r3, r0)
            r4.showNotification(r2)
            return r1
    }
}
