package com.google.firebase.messaging.threads;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class PoolableExecutors {
    private static final com.google.firebase.messaging.threads.ExecutorFactory DEFAULT_INSTANCE = null;
    private static volatile com.google.firebase.messaging.threads.ExecutorFactory instance;

    /* JADX INFO: renamed from: com.google.firebase.messaging.threads.PoolableExecutors$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class DefaultExecutorFactory implements com.google.firebase.messaging.threads.ExecutorFactory {
        private static final long CORE_THREAD_TIMEOUT_SECS = 60;

        private DefaultExecutorFactory() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ DefaultExecutorFactory(com.google.firebase.messaging.threads.PoolableExecutors.AnonymousClass1 r1) {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @android.annotation.SuppressLint({"ThreadPoolCreation"})
        public void executeOneOff(java.lang.String r1, java.lang.String r2, com.google.firebase.messaging.threads.ThreadPriority r3, java.lang.Runnable r4) {
                r0 = this;
                java.lang.Thread r0 = new java.lang.Thread
                r0.<init>(r4, r2)
                r0.start()
                return
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @android.annotation.SuppressLint({"ThreadPoolCreation"})
        public java.util.concurrent.ScheduledExecutorService newScheduledThreadPool(int r1, com.google.firebase.messaging.threads.ThreadPriority r2) {
                r0 = this;
                java.util.concurrent.ScheduledExecutorService r0 = java.util.concurrent.Executors.newScheduledThreadPool(r1)
                java.util.concurrent.ScheduledExecutorService r0 = java.util.concurrent.Executors.unconfigurableScheduledExecutorService(r0)
                return r0
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @android.annotation.SuppressLint({"ThreadPoolCreation"})
        public java.util.concurrent.ScheduledExecutorService newScheduledThreadPool(int r1, java.util.concurrent.ThreadFactory r2, com.google.firebase.messaging.threads.ThreadPriority r3) {
                r0 = this;
                java.util.concurrent.ScheduledExecutorService r0 = java.util.concurrent.Executors.newScheduledThreadPool(r1, r2)
                java.util.concurrent.ScheduledExecutorService r0 = java.util.concurrent.Executors.unconfigurableScheduledExecutorService(r0)
                return r0
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        public java.util.concurrent.ExecutorService newSingleThreadExecutor(com.google.firebase.messaging.threads.ThreadPriority r2) {
                r1 = this;
                r0 = 1
                java.util.concurrent.ExecutorService r1 = r1.newThreadPool(r0, r2)
                return r1
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        public java.util.concurrent.ExecutorService newSingleThreadExecutor(java.util.concurrent.ThreadFactory r2, com.google.firebase.messaging.threads.ThreadPriority r3) {
                r1 = this;
                r0 = 1
                java.util.concurrent.ExecutorService r1 = r1.newThreadPool(r0, r2, r3)
                return r1
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        public java.util.concurrent.ExecutorService newThreadPool(int r2, com.google.firebase.messaging.threads.ThreadPriority r3) {
                r1 = this;
                java.util.concurrent.ThreadFactory r0 = java.util.concurrent.Executors.defaultThreadFactory()
                java.util.concurrent.ExecutorService r1 = r1.newThreadPool(r2, r0, r3)
                return r1
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @android.annotation.SuppressLint({"ThreadPoolCreation"})
        public java.util.concurrent.ExecutorService newThreadPool(int r9, java.util.concurrent.ThreadFactory r10, com.google.firebase.messaging.threads.ThreadPriority r11) {
                r8 = this;
                java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor
                java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS
                java.util.concurrent.LinkedBlockingQueue r6 = new java.util.concurrent.LinkedBlockingQueue
                r6.<init>()
                r3 = 60
                r2 = r9
                r1 = r9
                r7 = r10
                r0.<init>(r1, r2, r3, r5, r6, r7)
                r8 = 1
                r0.allowCoreThreadTimeOut(r8)
                java.util.concurrent.ExecutorService r8 = java.util.concurrent.Executors.unconfigurableExecutorService(r0)
                return r8
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @android.annotation.SuppressLint({"ThreadPoolCreation"})
        public java.util.concurrent.ExecutorService newThreadPool(com.google.firebase.messaging.threads.ThreadPriority r1) {
                r0 = this;
                java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newCachedThreadPool()
                java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.unconfigurableExecutorService(r0)
                return r0
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @android.annotation.SuppressLint({"ThreadPoolCreation"})
        public java.util.concurrent.ExecutorService newThreadPool(java.util.concurrent.ThreadFactory r1, com.google.firebase.messaging.threads.ThreadPriority r2) {
                r0 = this;
                java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newCachedThreadPool(r1)
                java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.unconfigurableExecutorService(r0)
                return r0
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @android.annotation.SuppressLint({"ThreadPoolCreation"})
        public java.util.concurrent.Future<?> submitOneOff(java.lang.String r1, java.lang.String r2, com.google.firebase.messaging.threads.ThreadPriority r3, java.lang.Runnable r4) {
                r0 = this;
                java.util.concurrent.FutureTask r0 = new java.util.concurrent.FutureTask
                r1 = 0
                r0.<init>(r4, r1)
                java.lang.Thread r1 = new java.lang.Thread
                r1.<init>(r0, r2)
                r1.start()
                return r0
        }
    }

    static {
            com.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory r0 = new com.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory
            r1 = 0
            r0.<init>(r1)
            com.google.firebase.messaging.threads.PoolableExecutors.DEFAULT_INSTANCE = r0
            com.google.firebase.messaging.threads.PoolableExecutors.instance = r0
            return
    }

    private PoolableExecutors() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.firebase.messaging.threads.ExecutorFactory factory() {
            com.google.firebase.messaging.threads.ExecutorFactory r0 = com.google.firebase.messaging.threads.PoolableExecutors.instance
            return r0
    }

    public static void installExecutorFactory(com.google.firebase.messaging.threads.ExecutorFactory r2) {
            com.google.firebase.messaging.threads.ExecutorFactory r0 = com.google.firebase.messaging.threads.PoolableExecutors.instance
            com.google.firebase.messaging.threads.ExecutorFactory r1 = com.google.firebase.messaging.threads.PoolableExecutors.DEFAULT_INSTANCE
            if (r0 != r1) goto L9
            com.google.firebase.messaging.threads.PoolableExecutors.instance = r2
            return
        L9:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Trying to install an ExecutorFactory twice!"
            r2.<init>(r0)
            throw r2
    }
}
