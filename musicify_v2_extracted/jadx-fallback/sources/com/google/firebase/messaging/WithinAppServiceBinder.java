package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class WithinAppServiceBinder extends android.os.Binder {
    private final com.google.firebase.messaging.WithinAppServiceBinder.IntentHandler intentHandler;

    /* JADX INFO: compiled from: MusicApp */
    public interface IntentHandler {
        Ve.k<java.lang.Void> handle(android.content.Intent r1);
    }

    public WithinAppServiceBinder(com.google.firebase.messaging.WithinAppServiceBinder.IntentHandler r1) {
            r0 = this;
            r0.<init>()
            r0.intentHandler = r1
            return
    }

    public static /* synthetic */ void a(com.google.firebase.messaging.WithinAppServiceConnection.BindRequest r0, Ve.k r1) {
            lambda$send$0(r0, r1)
            return
    }

    private static /* synthetic */ void lambda$send$0(com.google.firebase.messaging.WithinAppServiceConnection.BindRequest r0, Ve.k r1) {
            r0.finish()
            return
    }

    public void send(com.google.firebase.messaging.WithinAppServiceConnection.BindRequest r3) {
            r2 = this;
            int r0 = android.os.Binder.getCallingUid()
            int r1 = android.os.Process.myUid()
            if (r0 != r1) goto L26
            java.lang.String r0 = "FirebaseMessaging"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            com.google.firebase.messaging.WithinAppServiceBinder$IntentHandler r2 = r2.intentHandler
            android.content.Intent r0 = r3.intent
            Ve.k r2 = r2.handle(r0)
            a5.i r0 = new a5.i
            r0.<init>()
            com.google.firebase.messaging.s r1 = new com.google.firebase.messaging.s
            r1.<init>(r3)
            r2.c(r0, r1)
            return
        L26:
            java.lang.SecurityException r2 = new java.lang.SecurityException
            java.lang.String r3 = "Binding only allowed within app"
            r2.<init>(r3)
            throw r2
    }
}
