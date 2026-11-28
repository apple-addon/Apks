package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class TopicsSyncTask implements java.lang.Runnable {
    private static final java.lang.Object TOPIC_SYNC_TASK_LOCK = null;
    private static java.lang.Boolean hasAccessNetworkStatePermission;
    private static java.lang.Boolean hasWakeLockPermission;
    private final android.content.Context context;
    private final com.google.firebase.messaging.Metadata metadata;
    private final long nextDelaySeconds;
    private final android.os.PowerManager.WakeLock syncWakeLock;
    private final com.google.firebase.messaging.TopicsSubscriber topicsSubscriber;

    /* JADX INFO: compiled from: MusicApp */
    public class ConnectivityChangeReceiver extends android.content.BroadcastReceiver {
        private com.google.firebase.messaging.TopicsSyncTask task;
        final /* synthetic */ com.google.firebase.messaging.TopicsSyncTask this$0;

        public ConnectivityChangeReceiver(com.google.firebase.messaging.TopicsSyncTask r1, com.google.firebase.messaging.TopicsSyncTask r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.task = r2
                return
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(android.content.Context r4, android.content.Intent r5) {
                r3 = this;
                monitor-enter(r3)
                com.google.firebase.messaging.TopicsSyncTask r5 = r3.task     // Catch: java.lang.Throwable -> L27
                if (r5 != 0) goto L7
                monitor-exit(r3)
                return
            L7:
                boolean r5 = com.google.firebase.messaging.TopicsSyncTask.access$000(r5)     // Catch: java.lang.Throwable -> L27
                if (r5 != 0) goto Lf
                monitor-exit(r3)
                return
            Lf:
                com.google.firebase.messaging.TopicsSyncTask.access$100()     // Catch: java.lang.Throwable -> L27
                com.google.firebase.messaging.TopicsSyncTask r5 = r3.task     // Catch: java.lang.Throwable -> L27
                com.google.firebase.messaging.TopicsSubscriber r5 = com.google.firebase.messaging.TopicsSyncTask.access$200(r5)     // Catch: java.lang.Throwable -> L27
                com.google.firebase.messaging.TopicsSyncTask r0 = r3.task     // Catch: java.lang.Throwable -> L27
                r1 = 0
                r5.scheduleSyncTaskWithDelaySeconds(r0, r1)     // Catch: java.lang.Throwable -> L27
                r4.unregisterReceiver(r3)     // Catch: java.lang.Throwable -> L27
                r4 = 0
                r3.task = r4     // Catch: java.lang.Throwable -> L27
                monitor-exit(r3)
                return
            L27:
                r4 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
                throw r4
        }

        public void registerReceiver() {
                r3 = this;
                com.google.firebase.messaging.TopicsSyncTask.access$100()
                com.google.firebase.messaging.TopicsSyncTask r0 = r3.this$0
                android.content.Context r0 = com.google.firebase.messaging.TopicsSyncTask.access$300(r0)
                android.content.IntentFilter r1 = new android.content.IntentFilter
                java.lang.String r2 = "android.net.conn.CONNECTIVITY_CHANGE"
                r1.<init>(r2)
                r0.registerReceiver(r3, r1)
                return
        }
    }

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.firebase.messaging.TopicsSyncTask.TOPIC_SYNC_TASK_LOCK = r0
            return
    }

    public TopicsSyncTask(com.google.firebase.messaging.TopicsSubscriber r1, android.content.Context r2, com.google.firebase.messaging.Metadata r3, long r4) {
            r0 = this;
            r0.<init>()
            r0.topicsSubscriber = r1
            r0.context = r2
            r0.nextDelaySeconds = r4
            r0.metadata = r3
            java.lang.String r1 = "power"
            java.lang.Object r1 = r2.getSystemService(r1)
            android.os.PowerManager r1 = (android.os.PowerManager) r1
            r2 = 1
            java.lang.String r3 = "wake:com.google.firebase.messaging"
            android.os.PowerManager$WakeLock r1 = r1.newWakeLock(r2, r3)
            r0.syncWakeLock = r1
            return
    }

    public static /* synthetic */ boolean access$000(com.google.firebase.messaging.TopicsSyncTask r0) {
            boolean r0 = r0.isDeviceConnected()
            return r0
    }

    public static /* synthetic */ boolean access$100() {
            boolean r0 = isLoggable()
            return r0
    }

    public static /* synthetic */ com.google.firebase.messaging.TopicsSubscriber access$200(com.google.firebase.messaging.TopicsSyncTask r0) {
            com.google.firebase.messaging.TopicsSubscriber r0 = r0.topicsSubscriber
            return r0
    }

    public static /* synthetic */ android.content.Context access$300(com.google.firebase.messaging.TopicsSyncTask r0) {
            android.content.Context r0 = r0.context
            return r0
    }

    private static java.lang.String createPermissionMissingLog(java.lang.String r2) {
            java.lang.String r0 = "Missing Permission: "
            java.lang.String r1 = ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }

    private static boolean hasAccessNetworkStatePermission(android.content.Context r3) {
            java.lang.Object r0 = com.google.firebase.messaging.TopicsSyncTask.TOPIC_SYNC_TASK_LOCK
            monitor-enter(r0)
            java.lang.Boolean r1 = com.google.firebase.messaging.TopicsSyncTask.hasAccessNetworkStatePermission     // Catch: java.lang.Throwable -> Le
            if (r1 != 0) goto L10
            java.lang.String r2 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r3 = hasPermission(r3, r2, r1)     // Catch: java.lang.Throwable -> Le
            goto L14
        Le:
            r3 = move-exception
            goto L20
        L10:
            boolean r3 = r1.booleanValue()     // Catch: java.lang.Throwable -> Le
        L14:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> Le
            com.google.firebase.messaging.TopicsSyncTask.hasAccessNetworkStatePermission = r3     // Catch: java.lang.Throwable -> Le
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return r3
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r3
    }

    private static boolean hasPermission(android.content.Context r1, java.lang.String r2, java.lang.Boolean r3) {
            if (r3 == 0) goto L7
            boolean r1 = r3.booleanValue()
            return r1
        L7:
            int r1 = r1.checkCallingOrSelfPermission(r2)
            if (r1 != 0) goto Lf
            r1 = 1
            goto L10
        Lf:
            r1 = 0
        L10:
            if (r1 != 0) goto L1e
            java.lang.String r3 = "FirebaseMessaging"
            r0 = 3
            boolean r3 = android.util.Log.isLoggable(r3, r0)
            if (r3 == 0) goto L1e
            createPermissionMissingLog(r2)
        L1e:
            return r1
    }

    private static boolean hasWakeLockPermission(android.content.Context r3) {
            java.lang.Object r0 = com.google.firebase.messaging.TopicsSyncTask.TOPIC_SYNC_TASK_LOCK
            monitor-enter(r0)
            java.lang.Boolean r1 = com.google.firebase.messaging.TopicsSyncTask.hasWakeLockPermission     // Catch: java.lang.Throwable -> Le
            if (r1 != 0) goto L10
            java.lang.String r2 = "android.permission.WAKE_LOCK"
            boolean r3 = hasPermission(r3, r2, r1)     // Catch: java.lang.Throwable -> Le
            goto L14
        Le:
            r3 = move-exception
            goto L20
        L10:
            boolean r3 = r1.booleanValue()     // Catch: java.lang.Throwable -> Le
        L14:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> Le
            com.google.firebase.messaging.TopicsSyncTask.hasWakeLockPermission = r3     // Catch: java.lang.Throwable -> Le
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return r3
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r3
    }

    private synchronized boolean isDeviceConnected() {
            r2 = this;
            monitor-enter(r2)
            android.content.Context r0 = r2.context     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r1)     // Catch: java.lang.Throwable -> L12
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()     // Catch: java.lang.Throwable -> L12
            goto L15
        L12:
            r0 = move-exception
            goto L22
        L14:
            r0 = 0
        L15:
            if (r0 == 0) goto L1f
            boolean r0 = r0.isConnected()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L1f
            r0 = 1
            goto L20
        L1f:
            r0 = 0
        L20:
            monitor-exit(r2)
            return r0
        L22:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r0
    }

    private static boolean isLoggable() {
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

    @Override // java.lang.Runnable
    @android.annotation.SuppressLint({"Wakelock"})
    public void run() {
            r4 = this;
            android.content.Context r0 = r4.context
            boolean r0 = hasWakeLockPermission(r0)
            if (r0 == 0) goto Lf
            android.os.PowerManager$WakeLock r0 = r4.syncWakeLock
            long r1 = com.google.firebase.messaging.Constants.WAKE_LOCK_ACQUIRE_TIMEOUT_MILLIS
            r0.acquire(r1)
        Lf:
            r0 = 0
            com.google.firebase.messaging.TopicsSubscriber r1 = r4.topicsSubscriber     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            r2 = 1
            r1.setSyncScheduledOrRunning(r2)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            com.google.firebase.messaging.Metadata r1 = r4.metadata     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            boolean r1 = r1.isGmscorePresent()     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            if (r1 != 0) goto L35
            com.google.firebase.messaging.TopicsSubscriber r1 = r4.topicsSubscriber     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            r1.setSyncScheduledOrRunning(r0)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            android.content.Context r0 = r4.context
            boolean r0 = hasWakeLockPermission(r0)
            if (r0 == 0) goto L87
        L2b:
            android.os.PowerManager$WakeLock r4 = r4.syncWakeLock     // Catch: java.lang.RuntimeException -> L87
            r4.release()     // Catch: java.lang.RuntimeException -> L87
            return
        L31:
            r0 = move-exception
            goto L88
        L33:
            r1 = move-exception
            goto L72
        L35:
            android.content.Context r1 = r4.context     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            boolean r1 = hasAccessNetworkStatePermission(r1)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            if (r1 == 0) goto L54
            boolean r1 = r4.isDeviceConnected()     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            if (r1 != 0) goto L54
            com.google.firebase.messaging.TopicsSyncTask$ConnectivityChangeReceiver r1 = new com.google.firebase.messaging.TopicsSyncTask$ConnectivityChangeReceiver     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            r1.<init>(r4, r4)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            r1.registerReceiver()     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            android.content.Context r0 = r4.context
            boolean r0 = hasWakeLockPermission(r0)
            if (r0 == 0) goto L87
            goto L2b
        L54:
            com.google.firebase.messaging.TopicsSubscriber r1 = r4.topicsSubscriber     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            boolean r1 = r1.syncTopics()     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            if (r1 == 0) goto L62
            com.google.firebase.messaging.TopicsSubscriber r1 = r4.topicsSubscriber     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            r1.setSyncScheduledOrRunning(r0)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            goto L69
        L62:
            com.google.firebase.messaging.TopicsSubscriber r1 = r4.topicsSubscriber     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            long r2 = r4.nextDelaySeconds     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            r1.syncWithDelaySecondsInternal(r2)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
        L69:
            android.content.Context r0 = r4.context
            boolean r0 = hasWakeLockPermission(r0)
            if (r0 == 0) goto L87
            goto L2b
        L72:
            r1.getMessage()     // Catch: java.lang.Throwable -> L31
            com.google.firebase.messaging.TopicsSubscriber r1 = r4.topicsSubscriber     // Catch: java.lang.Throwable -> L31
            r1.setSyncScheduledOrRunning(r0)     // Catch: java.lang.Throwable -> L31
            android.content.Context r0 = r4.context
            boolean r0 = hasWakeLockPermission(r0)
            if (r0 == 0) goto L87
            android.os.PowerManager$WakeLock r4 = r4.syncWakeLock     // Catch: java.lang.RuntimeException -> L87
            r4.release()     // Catch: java.lang.RuntimeException -> L87
        L87:
            return
        L88:
            android.content.Context r1 = r4.context
            boolean r1 = hasWakeLockPermission(r1)
            if (r1 == 0) goto L95
            android.os.PowerManager$WakeLock r4 = r4.syncWakeLock     // Catch: java.lang.RuntimeException -> L95
            r4.release()     // Catch: java.lang.RuntimeException -> L95
        L95:
            throw r0
    }
}
