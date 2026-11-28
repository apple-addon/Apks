package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class FcmExecutors {
    private static final java.lang.String THREAD_FILE = "Firebase-Messaging-File";
    static final java.lang.String THREAD_FILE_IO = "Firebase-Messaging-File-Io";
    private static final java.lang.String THREAD_INIT = "Firebase-Messaging-Init";
    private static final java.lang.String THREAD_INTENT_HANDLE = "Firebase-Messaging-Intent-Handle";
    private static final java.lang.String THREAD_NETWORK_IO = "Firebase-Messaging-Network-Io";
    static final java.lang.String THREAD_RPC_TASK = "Firebase-Messaging-Rpc-Task";
    private static final java.lang.String THREAD_TASK = "Firebase-Messaging-Task";
    private static final java.lang.String THREAD_TOPICS_IO = "Firebase-Messaging-Topics-Io";

    private FcmExecutors() {
            r0 = this;
            r0.<init>()
            return
    }

    @android.annotation.SuppressLint({"ThreadPoolCreation"})
    private static java.util.concurrent.Executor newCachedSingleThreadExecutor(java.lang.String r8) {
            java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS
            java.util.concurrent.LinkedBlockingQueue r6 = new java.util.concurrent.LinkedBlockingQueue
            r6.<init>()
            te.b r7 = new te.b
            r7.<init>(r8)
            r1 = 0
            r2 = 1
            r3 = 30
            r0.<init>(r1, r2, r3, r5, r6, r7)
            return r0
    }

    @android.annotation.SuppressLint({"ThreadPoolCreation"})
    public static java.util.concurrent.ExecutorService newFileExecutor() {
            te.b r0 = new te.b
            java.lang.String r1 = "Firebase-Messaging-File"
            r0.<init>(r1)
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor(r0)
            return r0
    }

    public static java.util.concurrent.Executor newFileIOExecutor() {
            java.lang.String r0 = "Firebase-Messaging-File-Io"
            java.util.concurrent.Executor r0 = newCachedSingleThreadExecutor(r0)
            return r0
    }

    @android.annotation.SuppressLint({"ThreadPoolCreation"})
    public static java.util.concurrent.ScheduledExecutorService newInitExecutor() {
            java.util.concurrent.ScheduledThreadPoolExecutor r0 = new java.util.concurrent.ScheduledThreadPoolExecutor
            te.b r1 = new te.b
            java.lang.String r2 = "Firebase-Messaging-Init"
            r1.<init>(r2)
            r2 = 1
            r0.<init>(r2, r1)
            return r0
    }

    @android.annotation.SuppressLint({"ThreadPoolCreation"})
    public static java.util.concurrent.ExecutorService newIntentHandleExecutor() {
            com.google.firebase.messaging.threads.ExecutorFactory r0 = com.google.firebase.messaging.threads.PoolableExecutors.factory()
            te.b r1 = new te.b
            java.lang.String r2 = "Firebase-Messaging-Intent-Handle"
            r1.<init>(r2)
            com.google.firebase.messaging.threads.ThreadPriority r2 = com.google.firebase.messaging.threads.ThreadPriority.HIGH_SPEED
            java.util.concurrent.ExecutorService r0 = r0.newSingleThreadExecutor(r1, r2)
            return r0
    }

    @android.annotation.SuppressLint({"ThreadPoolCreation"})
    public static java.util.concurrent.ExecutorService newNetworkIOExecutor() {
            te.b r0 = new te.b
            java.lang.String r1 = "Firebase-Messaging-Network-Io"
            r0.<init>(r1)
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor(r0)
            return r0
    }

    public static java.util.concurrent.Executor newRpcTasksExecutor() {
            java.lang.String r0 = "Firebase-Messaging-Rpc-Task"
            java.util.concurrent.Executor r0 = newCachedSingleThreadExecutor(r0)
            return r0
    }

    @android.annotation.SuppressLint({"ThreadPoolCreation"})
    public static java.util.concurrent.ExecutorService newTaskExecutor() {
            te.b r0 = new te.b
            java.lang.String r1 = "Firebase-Messaging-Task"
            r0.<init>(r1)
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor(r0)
            return r0
    }

    @android.annotation.SuppressLint({"ThreadPoolCreation"})
    public static java.util.concurrent.ScheduledExecutorService newTopicsSyncExecutor() {
            java.util.concurrent.ScheduledThreadPoolExecutor r0 = new java.util.concurrent.ScheduledThreadPoolExecutor
            te.b r1 = new te.b
            java.lang.String r2 = "Firebase-Messaging-Topics-Io"
            r1.<init>(r2)
            r2 = 1
            r0.<init>(r2, r1)
            return r0
    }
}
