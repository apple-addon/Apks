package com.google.firebase.messaging.threads;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface ExecutorFactory {
    void executeOneOff(java.lang.String r1, java.lang.String r2, com.google.firebase.messaging.threads.ThreadPriority r3, java.lang.Runnable r4);

    java.util.concurrent.ScheduledExecutorService newScheduledThreadPool(int r1, com.google.firebase.messaging.threads.ThreadPriority r2);

    java.util.concurrent.ScheduledExecutorService newScheduledThreadPool(int r1, java.util.concurrent.ThreadFactory r2, com.google.firebase.messaging.threads.ThreadPriority r3);

    java.util.concurrent.ExecutorService newSingleThreadExecutor(com.google.firebase.messaging.threads.ThreadPriority r1);

    java.util.concurrent.ExecutorService newSingleThreadExecutor(java.util.concurrent.ThreadFactory r1, com.google.firebase.messaging.threads.ThreadPriority r2);

    java.util.concurrent.ExecutorService newThreadPool(int r1, com.google.firebase.messaging.threads.ThreadPriority r2);

    java.util.concurrent.ExecutorService newThreadPool(int r1, java.util.concurrent.ThreadFactory r2, com.google.firebase.messaging.threads.ThreadPriority r3);

    java.util.concurrent.ExecutorService newThreadPool(com.google.firebase.messaging.threads.ThreadPriority r1);

    java.util.concurrent.ExecutorService newThreadPool(java.util.concurrent.ThreadFactory r1, com.google.firebase.messaging.threads.ThreadPriority r2);

    java.util.concurrent.Future<?> submitOneOff(java.lang.String r1, java.lang.String r2, com.google.firebase.messaging.threads.ThreadPriority r3, java.lang.Runnable r4);
}
