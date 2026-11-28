package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class SyncTask implements java.lang.Runnable {
    private final com.google.firebase.messaging.FirebaseMessaging firebaseMessaging;
    private final long nextDelaySeconds;

    @android.annotation.SuppressLint({"ThreadPoolCreation"})
    java.util.concurrent.ExecutorService processorExecutor;
    private final android.os.PowerManager.WakeLock syncWakeLock;

    /* JADX INFO: compiled from: MusicApp */
    public static class ConnectivityChangeReceiver extends android.content.BroadcastReceiver {
        private com.google.firebase.messaging.SyncTask task;

        public ConnectivityChangeReceiver(com.google.firebase.messaging.SyncTask r1) {
                r0 = this;
                r0.<init>()
                r0.task = r1
                return
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(android.content.Context r3, android.content.Intent r4) {
                r2 = this;
                com.google.firebase.messaging.SyncTask r3 = r2.task
                if (r3 != 0) goto L5
                goto Lb
            L5:
                boolean r3 = r3.isDeviceConnected()
                if (r3 != 0) goto Lc
            Lb:
                return
            Lc:
                com.google.firebase.messaging.SyncTask.isDebugLogEnabled()
                com.google.firebase.messaging.SyncTask r3 = r2.task
                com.google.firebase.messaging.FirebaseMessaging r3 = com.google.firebase.messaging.SyncTask.access$000(r3)
                com.google.firebase.messaging.SyncTask r4 = r2.task
                r0 = 0
                r3.enqueueTaskWithDelaySeconds(r4, r0)
                com.google.firebase.messaging.SyncTask r3 = r2.task
                android.content.Context r3 = r3.getContext()
                r3.unregisterReceiver(r2)
                r3 = 0
                r2.task = r3
                return
        }

        public void registerReceiver() {
                r2 = this;
                com.google.firebase.messaging.SyncTask.isDebugLogEnabled()
                android.content.IntentFilter r0 = new android.content.IntentFilter
                java.lang.String r1 = "android.net.conn.CONNECTIVITY_CHANGE"
                r0.<init>(r1)
                com.google.firebase.messaging.SyncTask r1 = r2.task
                android.content.Context r1 = r1.getContext()
                r1.registerReceiver(r2, r0)
                return
        }
    }

    @android.annotation.SuppressLint({"InvalidWakeLockTag"})
    public SyncTask(com.google.firebase.messaging.FirebaseMessaging r9, long r10) {
            r8 = this;
            r8.<init>()
            java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS
            java.util.concurrent.LinkedBlockingQueue r6 = new java.util.concurrent.LinkedBlockingQueue
            r6.<init>()
            te.b r7 = new te.b
            java.lang.String r1 = "firebase-iid-executor"
            r7.<init>(r1)
            r1 = 0
            r2 = 1
            r3 = 30
            r0.<init>(r1, r2, r3, r5, r6, r7)
            r8.processorExecutor = r0
            r8.firebaseMessaging = r9
            r8.nextDelaySeconds = r10
            android.content.Context r9 = r8.getContext()
            java.lang.String r10 = "power"
            java.lang.Object r9 = r9.getSystemService(r10)
            android.os.PowerManager r9 = (android.os.PowerManager) r9
            r10 = 1
            java.lang.String r11 = "fiid-sync"
            android.os.PowerManager$WakeLock r9 = r9.newWakeLock(r10, r11)
            r8.syncWakeLock = r9
            r8 = 0
            r9.setReferenceCounted(r8)
            return
    }

    public static /* synthetic */ com.google.firebase.messaging.FirebaseMessaging access$000(com.google.firebase.messaging.SyncTask r0) {
            com.google.firebase.messaging.FirebaseMessaging r0 = r0.firebaseMessaging
            return r0
    }

    public static boolean isDebugLogEnabled() {
            java.lang.String r0 = "FirebaseMessaging"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            r0 = 1
            return r0
    }

    public android.content.Context getContext() {
            r0 = this;
            com.google.firebase.messaging.FirebaseMessaging r0 = r0.firebaseMessaging
            android.content.Context r0 = r0.getApplicationContext()
            return r0
    }

    public boolean isDeviceConnected() {
            r1 = this;
            android.content.Context r1 = r1.getContext()
            java.lang.String r0 = "connectivity"
            java.lang.Object r1 = r1.getSystemService(r0)
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1
            if (r1 == 0) goto L13
            android.net.NetworkInfo r1 = r1.getActiveNetworkInfo()
            goto L14
        L13:
            r1 = 0
        L14:
            if (r1 == 0) goto L1e
            boolean r1 = r1.isConnected()
            if (r1 == 0) goto L1e
            r1 = 1
            return r1
        L1e:
            r1 = 0
            return r1
    }

    public boolean maybeRefreshToken() throws java.io.IOException {
            r2 = this;
            r0 = 0
            com.google.firebase.messaging.FirebaseMessaging r2 = r2.firebaseMessaging     // Catch: java.io.IOException -> L12 java.lang.SecurityException -> L14
            java.lang.String r2 = r2.blockingGetToken()     // Catch: java.io.IOException -> L12 java.lang.SecurityException -> L14
            if (r2 != 0) goto La
            return r0
        La:
            java.lang.String r2 = "FirebaseMessaging"
            r1 = 3
            android.util.Log.isLoggable(r2, r1)     // Catch: java.io.IOException -> L12 java.lang.SecurityException -> L14
            r2 = 1
            return r2
        L12:
            r2 = move-exception
            goto L15
        L14:
            return r0
        L15:
            java.lang.String r1 = r2.getMessage()
            boolean r1 = com.google.firebase.messaging.GmsRpc.isErrorMessageForRetryableError(r1)
            if (r1 == 0) goto L23
            r2.getMessage()
            return r0
        L23:
            java.lang.String r1 = r2.getMessage()
            if (r1 != 0) goto L2a
            return r0
        L2a:
            throw r2
    }

    @Override // java.lang.Runnable
    @android.annotation.SuppressLint({"WakelockTimeout"})
    public void run() {
            r4 = this;
            com.google.firebase.messaging.ServiceStarter r0 = com.google.firebase.messaging.ServiceStarter.getInstance()
            android.content.Context r1 = r4.getContext()
            boolean r0 = r0.hasWakeLockPermission(r1)
            if (r0 == 0) goto L13
            android.os.PowerManager$WakeLock r0 = r4.syncWakeLock
            r0.acquire()
        L13:
            r0 = 0
            com.google.firebase.messaging.FirebaseMessaging r1 = r4.firebaseMessaging     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            r2 = 1
            r1.setSyncScheduledOrRunning(r2)     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            com.google.firebase.messaging.FirebaseMessaging r1 = r4.firebaseMessaging     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            boolean r1 = r1.isGmsCorePresent()     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            if (r1 != 0) goto L3f
            com.google.firebase.messaging.FirebaseMessaging r1 = r4.firebaseMessaging     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            r1.setSyncScheduledOrRunning(r0)     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            com.google.firebase.messaging.ServiceStarter r0 = com.google.firebase.messaging.ServiceStarter.getInstance()
            android.content.Context r1 = r4.getContext()
            boolean r0 = r0.hasWakeLockPermission(r1)
            if (r0 == 0) goto La7
        L35:
            android.os.PowerManager$WakeLock r4 = r4.syncWakeLock
            r4.release()
            return
        L3b:
            r0 = move-exception
            goto La8
        L3d:
            r1 = move-exception
            goto L8c
        L3f:
            com.google.firebase.messaging.ServiceStarter r1 = com.google.firebase.messaging.ServiceStarter.getInstance()     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            android.content.Context r2 = r4.getContext()     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            boolean r1 = r1.hasAccessNetworkStatePermission(r2)     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            if (r1 == 0) goto L6a
            boolean r1 = r4.isDeviceConnected()     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            if (r1 != 0) goto L6a
            com.google.firebase.messaging.SyncTask$ConnectivityChangeReceiver r1 = new com.google.firebase.messaging.SyncTask$ConnectivityChangeReceiver     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            r1.registerReceiver()     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            com.google.firebase.messaging.ServiceStarter r0 = com.google.firebase.messaging.ServiceStarter.getInstance()
            android.content.Context r1 = r4.getContext()
            boolean r0 = r0.hasWakeLockPermission(r1)
            if (r0 == 0) goto La7
            goto L35
        L6a:
            boolean r1 = r4.maybeRefreshToken()     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            if (r1 == 0) goto L76
            com.google.firebase.messaging.FirebaseMessaging r1 = r4.firebaseMessaging     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            r1.setSyncScheduledOrRunning(r0)     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            goto L7d
        L76:
            com.google.firebase.messaging.FirebaseMessaging r1 = r4.firebaseMessaging     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            long r2 = r4.nextDelaySeconds     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            r1.syncWithDelaySecondsInternal(r2)     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
        L7d:
            com.google.firebase.messaging.ServiceStarter r0 = com.google.firebase.messaging.ServiceStarter.getInstance()
            android.content.Context r1 = r4.getContext()
            boolean r0 = r0.hasWakeLockPermission(r1)
            if (r0 == 0) goto La7
            goto L35
        L8c:
            r1.getMessage()     // Catch: java.lang.Throwable -> L3b
            com.google.firebase.messaging.FirebaseMessaging r1 = r4.firebaseMessaging     // Catch: java.lang.Throwable -> L3b
            r1.setSyncScheduledOrRunning(r0)     // Catch: java.lang.Throwable -> L3b
            com.google.firebase.messaging.ServiceStarter r0 = com.google.firebase.messaging.ServiceStarter.getInstance()
            android.content.Context r1 = r4.getContext()
            boolean r0 = r0.hasWakeLockPermission(r1)
            if (r0 == 0) goto La7
            android.os.PowerManager$WakeLock r4 = r4.syncWakeLock
            r4.release()
        La7:
            return
        La8:
            com.google.firebase.messaging.ServiceStarter r1 = com.google.firebase.messaging.ServiceStarter.getInstance()
            android.content.Context r2 = r4.getContext()
            boolean r1 = r1.hasWakeLockPermission(r2)
            if (r1 == 0) goto Lbb
            android.os.PowerManager$WakeLock r4 = r4.syncWakeLock
            r4.release()
        Lbb:
            throw r0
    }
}
