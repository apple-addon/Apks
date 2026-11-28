package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class TopicsStore {
    private static final java.lang.String DIVIDER_QUEUE_OPERATIONS = ",";
    static final java.lang.String KEY_TOPIC_OPERATIONS_QUEUE = "topic_operation_queue";
    static final java.lang.String PREFERENCES = "com.google.android.gms.appid";
    private static java.lang.ref.WeakReference<com.google.firebase.messaging.TopicsStore> topicsStoreWeakReference;
    private final android.content.SharedPreferences sharedPreferences;
    private final java.util.concurrent.Executor syncExecutor;
    private com.google.firebase.messaging.SharedPreferencesQueue topicOperationsQueue;

    private TopicsStore(android.content.SharedPreferences r1, java.util.concurrent.Executor r2) {
            r0 = this;
            r0.<init>()
            r0.syncExecutor = r2
            r0.sharedPreferences = r1
            return
    }

    public static synchronized void clearCaches() {
            java.lang.Class<com.google.firebase.messaging.TopicsStore> r0 = com.google.firebase.messaging.TopicsStore.class
            monitor-enter(r0)
            java.lang.ref.WeakReference<com.google.firebase.messaging.TopicsStore> r1 = com.google.firebase.messaging.TopicsStore.topicsStoreWeakReference     // Catch: java.lang.Throwable -> Lb
            if (r1 == 0) goto Ld
            r1.clear()     // Catch: java.lang.Throwable -> Lb
            goto Ld
        Lb:
            r1 = move-exception
            goto Lf
        Ld:
            monitor-exit(r0)
            return
        Lf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r1
    }

    public static synchronized com.google.firebase.messaging.TopicsStore getInstance(android.content.Context r3, java.util.concurrent.Executor r4) {
            java.lang.Class<com.google.firebase.messaging.TopicsStore> r0 = com.google.firebase.messaging.TopicsStore.class
            monitor-enter(r0)
            java.lang.ref.WeakReference<com.google.firebase.messaging.TopicsStore> r1 = com.google.firebase.messaging.TopicsStore.topicsStoreWeakReference     // Catch: java.lang.Throwable -> Le
            if (r1 == 0) goto L10
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> Le
            com.google.firebase.messaging.TopicsStore r1 = (com.google.firebase.messaging.TopicsStore) r1     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r3 = move-exception
            goto L2b
        L10:
            r1 = 0
        L11:
            if (r1 != 0) goto L29
            java.lang.String r1 = "com.google.android.gms.appid"
            r2 = 0
            android.content.SharedPreferences r3 = r3.getSharedPreferences(r1, r2)     // Catch: java.lang.Throwable -> Le
            com.google.firebase.messaging.TopicsStore r1 = new com.google.firebase.messaging.TopicsStore     // Catch: java.lang.Throwable -> Le
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Le
            r1.initStore()     // Catch: java.lang.Throwable -> Le
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> Le
            r3.<init>(r1)     // Catch: java.lang.Throwable -> Le
            com.google.firebase.messaging.TopicsStore.topicsStoreWeakReference = r3     // Catch: java.lang.Throwable -> Le
        L29:
            monitor-exit(r0)
            return r1
        L2b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r3
    }

    private synchronized void initStore() {
            r4 = this;
            monitor-enter(r4)
            android.content.SharedPreferences r0 = r4.sharedPreferences     // Catch: java.lang.Throwable -> L11
            java.lang.String r1 = "topic_operation_queue"
            java.lang.String r2 = ","
            java.util.concurrent.Executor r3 = r4.syncExecutor     // Catch: java.lang.Throwable -> L11
            com.google.firebase.messaging.SharedPreferencesQueue r0 = com.google.firebase.messaging.SharedPreferencesQueue.createInstance(r0, r1, r2, r3)     // Catch: java.lang.Throwable -> L11
            r4.topicOperationsQueue = r0     // Catch: java.lang.Throwable -> L11
            monitor-exit(r4)
            return
        L11:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            throw r0
    }

    public synchronized boolean addTopicOperation(com.google.firebase.messaging.TopicOperation r2) {
            r1 = this;
            monitor-enter(r1)
            com.google.firebase.messaging.SharedPreferencesQueue r0 = r1.topicOperationsQueue     // Catch: java.lang.Throwable -> Ld
            java.lang.String r2 = r2.serialize()     // Catch: java.lang.Throwable -> Ld
            boolean r2 = r0.add(r2)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return r2
        Ld:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r2
    }

    public synchronized void clearTopicOperations() {
            r1 = this;
            monitor-enter(r1)
            com.google.firebase.messaging.SharedPreferencesQueue r0 = r1.topicOperationsQueue     // Catch: java.lang.Throwable -> L8
            r0.clear()     // Catch: java.lang.Throwable -> L8
            monitor-exit(r1)
            return
        L8:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r0
    }

    public synchronized com.google.firebase.messaging.TopicOperation getNextTopicOperation() {
            r1 = this;
            monitor-enter(r1)
            com.google.firebase.messaging.SharedPreferencesQueue r0 = r1.topicOperationsQueue     // Catch: java.lang.Throwable -> Ld
            java.lang.String r0 = r0.peek()     // Catch: java.lang.Throwable -> Ld
            com.google.firebase.messaging.TopicOperation r0 = com.google.firebase.messaging.TopicOperation.from(r0)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return r0
        Ld:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r0
    }

    public synchronized java.util.List<com.google.firebase.messaging.TopicOperation> getOperations() {
            r3 = this;
            monitor-enter(r3)
            com.google.firebase.messaging.SharedPreferencesQueue r0 = r3.topicOperationsQueue     // Catch: java.lang.Throwable -> L28
            java.util.List r0 = r0.toList()     // Catch: java.lang.Throwable -> L28
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L28
            int r2 = r0.size()     // Catch: java.lang.Throwable -> L28
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L28
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L28
        L14:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L28
            if (r2 == 0) goto L2a
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L28
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L28
            com.google.firebase.messaging.TopicOperation r2 = com.google.firebase.messaging.TopicOperation.from(r2)     // Catch: java.lang.Throwable -> L28
            r1.add(r2)     // Catch: java.lang.Throwable -> L28
            goto L14
        L28:
            r0 = move-exception
            goto L2c
        L2a:
            monitor-exit(r3)
            return r1
        L2c:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            throw r0
    }

    public synchronized com.google.firebase.messaging.TopicOperation pollTopicOperation() {
            r1 = this;
            monitor-enter(r1)
            com.google.firebase.messaging.SharedPreferencesQueue r0 = r1.topicOperationsQueue     // Catch: java.lang.Throwable -> Ld java.util.NoSuchElementException -> L10
            java.lang.String r0 = r0.remove()     // Catch: java.lang.Throwable -> Ld java.util.NoSuchElementException -> L10
            com.google.firebase.messaging.TopicOperation r0 = com.google.firebase.messaging.TopicOperation.from(r0)     // Catch: java.lang.Throwable -> Ld java.util.NoSuchElementException -> L10
            monitor-exit(r1)
            return r0
        Ld:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r0
        L10:
            monitor-exit(r1)
            r1 = 0
            return r1
    }

    public synchronized boolean removeTopicOperation(com.google.firebase.messaging.TopicOperation r2) {
            r1 = this;
            monitor-enter(r1)
            com.google.firebase.messaging.SharedPreferencesQueue r0 = r1.topicOperationsQueue     // Catch: java.lang.Throwable -> Ld
            java.lang.String r2 = r2.serialize()     // Catch: java.lang.Throwable -> Ld
            boolean r2 = r0.remove(r2)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return r2
        Ld:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r2
    }
}
