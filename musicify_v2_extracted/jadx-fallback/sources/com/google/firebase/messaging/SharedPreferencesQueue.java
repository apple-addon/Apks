package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class SharedPreferencesQueue {
    private boolean bulkOperation;
    final java.util.ArrayDeque<java.lang.String> internalQueue;
    private final java.lang.String itemSeparator;
    private final java.lang.String queueName;
    private final android.content.SharedPreferences sharedPreferences;
    private final java.util.concurrent.Executor syncExecutor;

    private SharedPreferencesQueue(android.content.SharedPreferences r2, java.lang.String r3, java.lang.String r4, java.util.concurrent.Executor r5) {
            r1 = this;
            r1.<init>()
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r1.internalQueue = r0
            r0 = 0
            r1.bulkOperation = r0
            r1.sharedPreferences = r2
            r1.queueName = r3
            r1.itemSeparator = r4
            r1.syncExecutor = r5
            return
    }

    public static /* synthetic */ void a(com.google.firebase.messaging.SharedPreferencesQueue r0) {
            r0.syncState()
            return
    }

    private java.lang.String checkAndSyncState(java.lang.String r2) {
            r1 = this;
            if (r2 == 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            r1.checkAndSyncState(r0)
            return r2
    }

    private boolean checkAndSyncState(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L9
            boolean r0 = r1.bulkOperation
            if (r0 != 0) goto L9
            r1.syncStateAsync()
        L9:
            return r2
    }

    public static com.google.firebase.messaging.SharedPreferencesQueue createInstance(android.content.SharedPreferences r1, java.lang.String r2, java.lang.String r3, java.util.concurrent.Executor r4) {
            com.google.firebase.messaging.SharedPreferencesQueue r0 = new com.google.firebase.messaging.SharedPreferencesQueue
            r0.<init>(r1, r2, r3, r4)
            r0.initQueue()
            return r0
    }

    private void initQueue() {
            r6 = this;
            java.util.ArrayDeque<java.lang.String> r0 = r6.internalQueue
            monitor-enter(r0)
            java.util.ArrayDeque<java.lang.String> r1 = r6.internalQueue     // Catch: java.lang.Throwable -> L3b
            r1.clear()     // Catch: java.lang.Throwable -> L3b
            android.content.SharedPreferences r1 = r6.sharedPreferences     // Catch: java.lang.Throwable -> L3b
            java.lang.String r2 = r6.queueName     // Catch: java.lang.Throwable -> L3b
            java.lang.String r3 = ""
            java.lang.String r1 = r1.getString(r2, r3)     // Catch: java.lang.Throwable -> L3b
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L3b
            if (r2 != 0) goto L42
            java.lang.String r2 = r6.itemSeparator     // Catch: java.lang.Throwable -> L3b
            boolean r2 = r1.contains(r2)     // Catch: java.lang.Throwable -> L3b
            if (r2 != 0) goto L21
            goto L42
        L21:
            java.lang.String r2 = r6.itemSeparator     // Catch: java.lang.Throwable -> L3b
            r3 = -1
            java.lang.String[] r1 = r1.split(r2, r3)     // Catch: java.lang.Throwable -> L3b
            int r2 = r1.length     // Catch: java.lang.Throwable -> L3b
            int r2 = r1.length     // Catch: java.lang.Throwable -> L3b
            r3 = 0
        L2b:
            if (r3 >= r2) goto L40
            r4 = r1[r3]     // Catch: java.lang.Throwable -> L3b
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L3b
            if (r5 != 0) goto L3d
            java.util.ArrayDeque<java.lang.String> r5 = r6.internalQueue     // Catch: java.lang.Throwable -> L3b
            r5.add(r4)     // Catch: java.lang.Throwable -> L3b
            goto L3d
        L3b:
            r6 = move-exception
            goto L44
        L3d:
            int r3 = r3 + 1
            goto L2b
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3b
            return
        L42:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3b
            return
        L44:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3b
            throw r6
    }

    private void syncState() {
            r3 = this;
            java.util.ArrayDeque<java.lang.String> r0 = r3.internalQueue
            monitor-enter(r0)
            android.content.SharedPreferences r1 = r3.sharedPreferences     // Catch: java.lang.Throwable -> L18
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch: java.lang.Throwable -> L18
            java.lang.String r2 = r3.queueName     // Catch: java.lang.Throwable -> L18
            java.lang.String r3 = r3.serialize()     // Catch: java.lang.Throwable -> L18
            android.content.SharedPreferences$Editor r3 = r1.putString(r2, r3)     // Catch: java.lang.Throwable -> L18
            r3.commit()     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            return
        L18:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r3
    }

    private void syncStateAsync() {
            r2 = this;
            java.util.concurrent.Executor r0 = r2.syncExecutor
            com.google.firebase.messaging.p r1 = new com.google.firebase.messaging.p
            r1.<init>(r2)
            r0.execute(r1)
            return
    }

    public boolean add(java.lang.String r3) {
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L21
            java.lang.String r0 = r2.itemSeparator
            boolean r0 = r3.contains(r0)
            if (r0 == 0) goto Lf
            goto L21
        Lf:
            java.util.ArrayDeque<java.lang.String> r0 = r2.internalQueue
            monitor-enter(r0)
            java.util.ArrayDeque<java.lang.String> r1 = r2.internalQueue     // Catch: java.lang.Throwable -> L1e
            boolean r3 = r1.add(r3)     // Catch: java.lang.Throwable -> L1e
            boolean r2 = r2.checkAndSyncState(r3)     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
            return r2
        L1e:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
            throw r2
        L21:
            r2 = 0
            return r2
    }

    public void beginTransaction() {
            r1 = this;
            r0 = 1
            r1.bulkOperation = r0
            return
    }

    public void beginTransactionSync() {
            r1 = this;
            java.util.ArrayDeque<java.lang.String> r0 = r1.internalQueue
            monitor-enter(r0)
            r1.beginTransaction()     // Catch: java.lang.Throwable -> L8
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            return
        L8:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            throw r1
    }

    public void clear() {
            r2 = this;
            java.util.ArrayDeque<java.lang.String> r0 = r2.internalQueue
            monitor-enter(r0)
            java.util.ArrayDeque<java.lang.String> r1 = r2.internalQueue     // Catch: java.lang.Throwable -> Le
            r1.clear()     // Catch: java.lang.Throwable -> Le
            r1 = 1
            r2.checkAndSyncState(r1)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return
        Le:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    public void commitTransaction() {
            r1 = this;
            r0 = 0
            r1.bulkOperation = r0
            r1.syncStateAsync()
            return
    }

    public void commitTransactionSync() {
            r1 = this;
            java.util.ArrayDeque<java.lang.String> r0 = r1.internalQueue
            monitor-enter(r0)
            r1.commitTransaction()     // Catch: java.lang.Throwable -> L8
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            return
        L8:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            throw r1
    }

    public java.lang.String peek() {
            r1 = this;
            java.util.ArrayDeque<java.lang.String> r0 = r1.internalQueue
            monitor-enter(r0)
            java.util.ArrayDeque<java.lang.String> r1 = r1.internalQueue     // Catch: java.lang.Throwable -> Ld
            java.lang.Object r1 = r1.peek()     // Catch: java.lang.Throwable -> Ld
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            return r1
        Ld:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r1
    }

    public java.lang.String remove() {
            r2 = this;
            java.util.ArrayDeque<java.lang.String> r0 = r2.internalQueue
            monitor-enter(r0)
            java.util.ArrayDeque<java.lang.String> r1 = r2.internalQueue     // Catch: java.lang.Throwable -> L11
            java.lang.Object r1 = r1.remove()     // Catch: java.lang.Throwable -> L11
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L11
            java.lang.String r2 = r2.checkAndSyncState(r1)     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return r2
        L11:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r2
    }

    public boolean remove(java.lang.Object r3) {
            r2 = this;
            java.util.ArrayDeque<java.lang.String> r0 = r2.internalQueue
            monitor-enter(r0)
            java.util.ArrayDeque<java.lang.String> r1 = r2.internalQueue     // Catch: java.lang.Throwable -> Lf
            boolean r3 = r1.remove(r3)     // Catch: java.lang.Throwable -> Lf
            boolean r2 = r2.checkAndSyncState(r3)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r2
        Lf:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }

    public java.lang.String serialize() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.ArrayDeque<java.lang.String> r1 = r3.internalQueue
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L20
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            r0.append(r2)
            java.lang.String r2 = r3.itemSeparator
            r0.append(r2)
            goto Lb
        L20:
            java.lang.String r3 = r0.toString()
            return r3
    }

    public java.lang.String serializeSync() {
            r1 = this;
            java.util.ArrayDeque<java.lang.String> r0 = r1.internalQueue
            monitor-enter(r0)
            java.lang.String r1 = r1.serialize()     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return r1
        L9:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            throw r1
    }

    public int size() {
            r1 = this;
            java.util.ArrayDeque<java.lang.String> r0 = r1.internalQueue
            monitor-enter(r0)
            java.util.ArrayDeque<java.lang.String> r1 = r1.internalQueue     // Catch: java.lang.Throwable -> Lb
            int r1 = r1.size()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return r1
        Lb:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r1
    }

    public java.util.List<java.lang.String> toList() {
            r2 = this;
            java.util.ArrayDeque<java.lang.String> r0 = r2.internalQueue
            monitor-enter(r0)
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lc
            java.util.ArrayDeque<java.lang.String> r2 = r2.internalQueue     // Catch: java.lang.Throwable -> Lc
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r2
    }
}
