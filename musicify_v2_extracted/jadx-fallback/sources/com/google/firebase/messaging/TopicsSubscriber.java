package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class TopicsSubscriber {
    static final java.lang.String ERROR_INTERNAL_SERVER_ERROR = "INTERNAL_SERVER_ERROR";
    static final java.lang.String ERROR_SERVICE_NOT_AVAILABLE = "SERVICE_NOT_AVAILABLE";
    private static final long MAX_DELAY_SEC = 0;
    private static final long MIN_DELAY_SEC = 30;
    private static final long RPC_TIMEOUT_SEC = 30;
    private final android.content.Context context;
    private final com.google.firebase.messaging.FirebaseMessaging firebaseMessaging;
    private final com.google.firebase.messaging.Metadata metadata;
    private final java.util.Map<java.lang.String, java.util.ArrayDeque<Ve.l<java.lang.Void>>> pendingOperations;
    private final com.google.firebase.messaging.GmsRpc rpc;
    private final com.google.firebase.messaging.TopicsStore store;
    private final java.util.concurrent.ScheduledExecutorService syncExecutor;
    private boolean syncScheduledOrRunning;

    static {
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.HOURS
            r1 = 8
            long r0 = r0.toSeconds(r1)
            com.google.firebase.messaging.TopicsSubscriber.MAX_DELAY_SEC = r0
            return
    }

    private TopicsSubscriber(com.google.firebase.messaging.FirebaseMessaging r2, com.google.firebase.messaging.Metadata r3, com.google.firebase.messaging.TopicsStore r4, com.google.firebase.messaging.GmsRpc r5, android.content.Context r6, java.util.concurrent.ScheduledExecutorService r7) {
            r1 = this;
            r1.<init>()
            F.a r0 = new F.a
            r0.<init>()
            r1.pendingOperations = r0
            r0 = 0
            r1.syncScheduledOrRunning = r0
            r1.firebaseMessaging = r2
            r1.metadata = r3
            r1.store = r4
            r1.rpc = r5
            r1.context = r6
            r1.syncExecutor = r7
            return
    }

    public static /* synthetic */ com.google.firebase.messaging.TopicsSubscriber a(android.content.Context r0, java.util.concurrent.ScheduledExecutorService r1, com.google.firebase.messaging.FirebaseMessaging r2, com.google.firebase.messaging.Metadata r3, com.google.firebase.messaging.GmsRpc r4) {
            com.google.firebase.messaging.TopicsSubscriber r0 = lambda$createInstance$0(r0, r1, r2, r3, r4)
            return r0
    }

    private void addToPendingOperations(com.google.firebase.messaging.TopicOperation r3, Ve.l<java.lang.Void> r4) {
            r2 = this;
            java.util.Map<java.lang.String, java.util.ArrayDeque<Ve.l<java.lang.Void>>> r0 = r2.pendingOperations
            monitor-enter(r0)
            java.lang.String r3 = r3.serialize()     // Catch: java.lang.Throwable -> L18
            java.util.Map<java.lang.String, java.util.ArrayDeque<Ve.l<java.lang.Void>>> r1 = r2.pendingOperations     // Catch: java.lang.Throwable -> L18
            boolean r1 = r1.containsKey(r3)     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L1a
            java.util.Map<java.lang.String, java.util.ArrayDeque<Ve.l<java.lang.Void>>> r2 = r2.pendingOperations     // Catch: java.lang.Throwable -> L18
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L18
            java.util.ArrayDeque r2 = (java.util.ArrayDeque) r2     // Catch: java.lang.Throwable -> L18
            goto L25
        L18:
            r2 = move-exception
            goto L2a
        L1a:
            java.util.ArrayDeque r1 = new java.util.ArrayDeque     // Catch: java.lang.Throwable -> L18
            r1.<init>()     // Catch: java.lang.Throwable -> L18
            java.util.Map<java.lang.String, java.util.ArrayDeque<Ve.l<java.lang.Void>>> r2 = r2.pendingOperations     // Catch: java.lang.Throwable -> L18
            r2.put(r3, r1)     // Catch: java.lang.Throwable -> L18
            r2 = r1
        L25:
            r2.add(r4)     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            return
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r2
    }

    private static <T> void awaitTask(Ve.k<T> r3) throws java.io.IOException {
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L8 java.util.concurrent.ExecutionException -> L11
            r1 = 30
            Ve.n.b(r3, r1, r0)     // Catch: java.lang.Throwable -> L8 java.util.concurrent.ExecutionException -> L11
            return
        L8:
            r3 = move-exception
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "SERVICE_NOT_AVAILABLE"
            r0.<init>(r1, r3)
            throw r0
        L11:
            r3 = move-exception
            java.lang.Throwable r0 = r3.getCause()
            boolean r1 = r0 instanceof java.io.IOException
            if (r1 != 0) goto L27
            boolean r1 = r0 instanceof java.lang.RuntimeException
            if (r1 == 0) goto L21
            java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0
            throw r0
        L21:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r3)
            throw r0
        L27:
            java.io.IOException r0 = (java.io.IOException) r0
            throw r0
    }

    private void blockingSubscribeToTopic(java.lang.String r2) throws java.io.IOException {
            r1 = this;
            com.google.firebase.messaging.GmsRpc r0 = r1.rpc
            com.google.firebase.messaging.FirebaseMessaging r1 = r1.firebaseMessaging
            java.lang.String r1 = r1.blockingGetToken()
            Ve.k r1 = r0.subscribeToTopic(r1, r2)
            awaitTask(r1)
            return
    }

    private void blockingUnsubscribeFromTopic(java.lang.String r2) throws java.io.IOException {
            r1 = this;
            com.google.firebase.messaging.GmsRpc r0 = r1.rpc
            com.google.firebase.messaging.FirebaseMessaging r1 = r1.firebaseMessaging
            java.lang.String r1 = r1.blockingGetToken()
            Ve.k r1 = r0.unsubscribeFromTopic(r1, r2)
            awaitTask(r1)
            return
    }

    public static Ve.k<com.google.firebase.messaging.TopicsSubscriber> createInstance(com.google.firebase.messaging.FirebaseMessaging r6, com.google.firebase.messaging.Metadata r7, com.google.firebase.messaging.GmsRpc r8, android.content.Context r9, java.util.concurrent.ScheduledExecutorService r10) {
            com.google.firebase.messaging.q r0 = new com.google.firebase.messaging.q
            r3 = r6
            r4 = r7
            r5 = r8
            r1 = r9
            r2 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            Ve.F r6 = Ve.n.c(r2, r0)
            return r6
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

    private static /* synthetic */ com.google.firebase.messaging.TopicsSubscriber lambda$createInstance$0(android.content.Context r7, java.util.concurrent.ScheduledExecutorService r8, com.google.firebase.messaging.FirebaseMessaging r9, com.google.firebase.messaging.Metadata r10, com.google.firebase.messaging.GmsRpc r11) throws java.lang.Exception {
            com.google.firebase.messaging.TopicsStore r3 = com.google.firebase.messaging.TopicsStore.getInstance(r7, r8)
            com.google.firebase.messaging.TopicsSubscriber r0 = new com.google.firebase.messaging.TopicsSubscriber
            r5 = r7
            r6 = r8
            r1 = r9
            r2 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    private void markCompletePendingOperation(com.google.firebase.messaging.TopicOperation r5) {
            r4 = this;
            java.util.Map<java.lang.String, java.util.ArrayDeque<Ve.l<java.lang.Void>>> r0 = r4.pendingOperations
            monitor-enter(r0)
            java.lang.String r5 = r5.serialize()     // Catch: java.lang.Throwable -> L11
            java.util.Map<java.lang.String, java.util.ArrayDeque<Ve.l<java.lang.Void>>> r1 = r4.pendingOperations     // Catch: java.lang.Throwable -> L11
            boolean r1 = r1.containsKey(r5)     // Catch: java.lang.Throwable -> L11
            if (r1 != 0) goto L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return
        L11:
            r4 = move-exception
            goto L34
        L13:
            java.util.Map<java.lang.String, java.util.ArrayDeque<Ve.l<java.lang.Void>>> r1 = r4.pendingOperations     // Catch: java.lang.Throwable -> L11
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L11
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1     // Catch: java.lang.Throwable -> L11
            java.lang.Object r2 = r1.poll()     // Catch: java.lang.Throwable -> L11
            Ve.l r2 = (Ve.l) r2     // Catch: java.lang.Throwable -> L11
            if (r2 == 0) goto L27
            r3 = 0
            r2.b(r3)     // Catch: java.lang.Throwable -> L11
        L27:
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L32
            java.util.Map<java.lang.String, java.util.ArrayDeque<Ve.l<java.lang.Void>>> r4 = r4.pendingOperations     // Catch: java.lang.Throwable -> L11
            r4.remove(r5)     // Catch: java.lang.Throwable -> L11
        L32:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return
        L34:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r4
    }

    private void startSync() {
            r2 = this;
            boolean r0 = r2.isSyncScheduledOrRunning()
            if (r0 != 0) goto Lb
            r0 = 0
            r2.syncWithDelaySecondsInternal(r0)
        Lb:
            return
    }

    public com.google.firebase.messaging.TopicsStore getStore() {
            r0 = this;
            com.google.firebase.messaging.TopicsStore r0 = r0.store
            return r0
    }

    public boolean hasPendingOperation() {
            r0 = this;
            com.google.firebase.messaging.TopicsStore r0 = r0.store
            com.google.firebase.messaging.TopicOperation r0 = r0.getNextTopicOperation()
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public synchronized boolean isSyncScheduledOrRunning() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.syncScheduledOrRunning     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    public boolean performTopicOperation(com.google.firebase.messaging.TopicOperation r6) throws java.io.IOException {
            r5 = this;
            r0 = 0
            java.lang.String r1 = r6.getOperation()     // Catch: java.io.IOException -> L1d
            int r2 = r1.hashCode()     // Catch: java.io.IOException -> L1d
            r3 = 83
            r4 = 1
            if (r2 == r3) goto L1f
            r3 = 85
            if (r2 == r3) goto L13
            goto L29
        L13:
            java.lang.String r2 = "U"
            boolean r1 = r1.equals(r2)     // Catch: java.io.IOException -> L1d
            if (r1 == 0) goto L29
            r1 = r4
            goto L2a
        L1d:
            r5 = move-exception
            goto L54
        L1f:
            java.lang.String r2 = "S"
            boolean r1 = r1.equals(r2)     // Catch: java.io.IOException -> L1d
            if (r1 == 0) goto L29
            r1 = r0
            goto L2a
        L29:
            r1 = -1
        L2a:
            if (r1 == 0) goto L43
            if (r1 == r4) goto L32
            isDebugLogEnabled()     // Catch: java.io.IOException -> L1d
            goto L53
        L32:
            java.lang.String r1 = r6.getTopic()     // Catch: java.io.IOException -> L1d
            r5.blockingUnsubscribeFromTopic(r1)     // Catch: java.io.IOException -> L1d
            boolean r5 = isDebugLogEnabled()     // Catch: java.io.IOException -> L1d
            if (r5 == 0) goto L53
            r6.getTopic()     // Catch: java.io.IOException -> L1d
            goto L53
        L43:
            java.lang.String r1 = r6.getTopic()     // Catch: java.io.IOException -> L1d
            r5.blockingSubscribeToTopic(r1)     // Catch: java.io.IOException -> L1d
            boolean r5 = isDebugLogEnabled()     // Catch: java.io.IOException -> L1d
            if (r5 == 0) goto L53
            r6.getTopic()     // Catch: java.io.IOException -> L1d
        L53:
            return r4
        L54:
            java.lang.String r6 = "SERVICE_NOT_AVAILABLE"
            java.lang.String r1 = r5.getMessage()
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L81
            java.lang.String r6 = "INTERNAL_SERVER_ERROR"
            java.lang.String r1 = r5.getMessage()
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L81
            java.lang.String r6 = "TOO_MANY_SUBSCRIBERS"
            java.lang.String r1 = r5.getMessage()
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L79
            goto L81
        L79:
            java.lang.String r6 = r5.getMessage()
            if (r6 != 0) goto L80
            return r0
        L80:
            throw r5
        L81:
            r5.getMessage()
            return r0
    }

    public void scheduleSyncTaskWithDelaySeconds(java.lang.Runnable r2, long r3) {
            r1 = this;
            java.util.concurrent.ScheduledExecutorService r1 = r1.syncExecutor
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r1.schedule(r2, r3, r0)
            return
    }

    public Ve.k<java.lang.Void> scheduleTopicOperation(com.google.firebase.messaging.TopicOperation r2) {
            r1 = this;
            com.google.firebase.messaging.TopicsStore r0 = r1.store
            r0.addTopicOperation(r2)
            Ve.l r0 = new Ve.l
            r0.<init>()
            r1.addToPendingOperations(r2, r0)
            Ve.F r1 = r0.f24187a
            return r1
    }

    public synchronized void setSyncScheduledOrRunning(boolean r1) {
            r0 = this;
            monitor-enter(r0)
            r0.syncScheduledOrRunning = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    public void startTopicsSyncIfNecessary() {
            r1 = this;
            boolean r0 = r1.hasPendingOperation()
            if (r0 == 0) goto L9
            r1.startSync()
        L9:
            return
    }

    public Ve.k<java.lang.Void> subscribeToTopic(java.lang.String r1) {
            r0 = this;
            com.google.firebase.messaging.TopicOperation r1 = com.google.firebase.messaging.TopicOperation.subscribe(r1)
            Ve.k r1 = r0.scheduleTopicOperation(r1)
            r0.startTopicsSyncIfNecessary()
            return r1
    }

    public boolean syncTopics() throws java.io.IOException {
            r2 = this;
        L0:
            monitor-enter(r2)
            com.google.firebase.messaging.TopicsStore r0 = r2.store     // Catch: java.lang.Throwable -> Lf
            com.google.firebase.messaging.TopicOperation r0 = r0.getNextTopicOperation()     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L11
            isDebugLogEnabled()     // Catch: java.lang.Throwable -> Lf
            r0 = 1
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            return r0
        Lf:
            r0 = move-exception
            goto L23
        L11:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            boolean r1 = r2.performTopicOperation(r0)
            if (r1 != 0) goto L1a
            r2 = 0
            return r2
        L1a:
            com.google.firebase.messaging.TopicsStore r1 = r2.store
            r1.removeTopicOperation(r0)
            r2.markCompletePendingOperation(r0)
            goto L0
        L23:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }

    public void syncWithDelaySecondsInternal(long r11) {
            r10 = this;
            r0 = 2
            long r0 = r0 * r11
            r2 = 30
            long r0 = java.lang.Math.max(r2, r0)
            long r2 = com.google.firebase.messaging.TopicsSubscriber.MAX_DELAY_SEC
            long r8 = java.lang.Math.min(r0, r2)
            com.google.firebase.messaging.TopicsSyncTask r4 = new com.google.firebase.messaging.TopicsSyncTask
            android.content.Context r6 = r10.context
            com.google.firebase.messaging.Metadata r7 = r10.metadata
            r5 = r10
            r4.<init>(r5, r6, r7, r8)
            r5.scheduleSyncTaskWithDelaySeconds(r4, r11)
            r10 = 1
            r5.setSyncScheduledOrRunning(r10)
            return
    }

    public Ve.k<java.lang.Void> unsubscribeFromTopic(java.lang.String r1) {
            r0 = this;
            com.google.firebase.messaging.TopicOperation r1 = com.google.firebase.messaging.TopicOperation.unsubscribe(r1)
            Ve.k r1 = r0.scheduleTopicOperation(r1)
            r0.startTopicsSyncIfNecessary()
            return r1
    }
}
