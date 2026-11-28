package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class RequestDeduplicator {
    private final java.util.concurrent.Executor executor;
    private final java.util.Map<java.lang.String, Ve.k<java.lang.String>> getTokenRequests;

    /* JADX INFO: compiled from: MusicApp */
    public interface GetTokenRequest {
        Ve.k<java.lang.String> start();
    }

    public RequestDeduplicator(java.util.concurrent.Executor r2) {
            r1 = this;
            r1.<init>()
            F.a r0 = new F.a
            r0.<init>()
            r1.getTokenRequests = r0
            r1.executor = r2
            return
    }

    public static /* synthetic */ Ve.k a(com.google.firebase.messaging.RequestDeduplicator r0, java.lang.String r1, Ve.k r2) {
            Ve.k r0 = r0.lambda$getOrStartGetTokenRequest$0(r1, r2)
            return r0
    }

    private /* synthetic */ Ve.k lambda$getOrStartGetTokenRequest$0(java.lang.String r2, Ve.k r3) throws java.lang.Exception {
            r1 = this;
            monitor-enter(r1)
            java.util.Map<java.lang.String, Ve.k<java.lang.String>> r0 = r1.getTokenRequests     // Catch: java.lang.Throwable -> L8
            r0.remove(r2)     // Catch: java.lang.Throwable -> L8
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            return r3
        L8:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r2
    }

    public synchronized Ve.k<java.lang.String> getOrStartGetTokenRequest(java.lang.String r3, com.google.firebase.messaging.RequestDeduplicator.GetTokenRequest r4) {
            r2 = this;
            monitor-enter(r2)
            java.util.Map<java.lang.String, Ve.k<java.lang.String>> r0 = r2.getTokenRequests     // Catch: java.lang.Throwable -> L13
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L13
            Ve.k r0 = (Ve.k) r0     // Catch: java.lang.Throwable -> L13
            r1 = 3
            if (r0 == 0) goto L15
            java.lang.String r3 = "FirebaseMessaging"
            android.util.Log.isLoggable(r3, r1)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r2)
            return r0
        L13:
            r3 = move-exception
            goto L30
        L15:
            java.lang.String r0 = "FirebaseMessaging"
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L13
            Ve.k r4 = r4.start()     // Catch: java.lang.Throwable -> L13
            java.util.concurrent.Executor r0 = r2.executor     // Catch: java.lang.Throwable -> L13
            com.google.firebase.messaging.o r1 = new com.google.firebase.messaging.o     // Catch: java.lang.Throwable -> L13
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L13
            Ve.k r4 = r4.i(r0, r1)     // Catch: java.lang.Throwable -> L13
            java.util.Map<java.lang.String, Ve.k<java.lang.String>> r0 = r2.getTokenRequests     // Catch: java.lang.Throwable -> L13
            r0.put(r3, r4)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r2)
            return r4
        L30:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r3
    }
}
