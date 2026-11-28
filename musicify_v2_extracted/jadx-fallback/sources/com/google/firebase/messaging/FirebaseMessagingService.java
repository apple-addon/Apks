package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FirebaseMessagingService extends com.google.firebase.messaging.EnhancedIntentService {
    public static final java.lang.String ACTION_DIRECT_BOOT_REMOTE_INTENT = "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT";
    static final java.lang.String ACTION_NEW_TOKEN = "com.google.firebase.messaging.NEW_TOKEN";
    static final java.lang.String ACTION_REMOTE_INTENT = "com.google.android.c2dm.intent.RECEIVE";
    static final java.lang.String EXTRA_TOKEN = "token";
    private static final int RECENTLY_RECEIVED_MESSAGE_IDS_MAX_SIZE = 10;
    private static final java.util.Queue<java.lang.String> recentlyReceivedMessageIds = null;
    private p186ie.C5065c rpc;

    static {
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r1 = 10
            r0.<init>(r1)
            com.google.firebase.messaging.FirebaseMessagingService.recentlyReceivedMessageIds = r0
            return
    }

    public FirebaseMessagingService() {
            r0 = this;
            r0.<init>()
            return
    }

    private boolean alreadyReceivedMessage(java.lang.String r4) {
            r3 = this;
            boolean r3 = android.text.TextUtils.isEmpty(r4)
            r0 = 0
            if (r3 == 0) goto L8
            return r0
        L8:
            java.util.Queue<java.lang.String> r3 = com.google.firebase.messaging.FirebaseMessagingService.recentlyReceivedMessageIds
            boolean r1 = r3.contains(r4)
            if (r1 == 0) goto L18
            java.lang.String r3 = "FirebaseMessaging"
            r4 = 3
            android.util.Log.isLoggable(r3, r4)
            r3 = 1
            return r3
        L18:
            int r1 = r3.size()
            r2 = 10
            if (r1 < r2) goto L23
            r3.remove()
        L23:
            r3.add(r4)
            return r0
    }

    private void dispatchMessage(android.content.Intent r5) {
            r4 = this;
            android.os.Bundle r0 = r5.getExtras()
            if (r0 != 0) goto Lb
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
        Lb:
            java.lang.String r1 = "androidx.content.wakelockid"
            r0.remove(r1)
            boolean r1 = com.google.firebase.messaging.NotificationParams.isNotification(r0)
            if (r1 == 0) goto L40
            com.google.firebase.messaging.NotificationParams r1 = new com.google.firebase.messaging.NotificationParams
            r1.<init>(r0)
            java.util.concurrent.ExecutorService r2 = com.google.firebase.messaging.FcmExecutors.newNetworkIOExecutor()
            com.google.firebase.messaging.DisplayNotification r3 = new com.google.firebase.messaging.DisplayNotification
            r3.<init>(r4, r1, r2)
            boolean r1 = r3.handleNotification()     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L2e
            r2.shutdown()
            return
        L2e:
            r2.shutdown()
            boolean r1 = com.google.firebase.messaging.MessagingAnalytics.shouldUploadScionMetrics(r5)
            if (r1 == 0) goto L40
            com.google.firebase.messaging.MessagingAnalytics.logNotificationForeground(r5)
            goto L40
        L3b:
            r4 = move-exception
            r2.shutdown()
            throw r4
        L40:
            com.google.firebase.messaging.RemoteMessage r5 = new com.google.firebase.messaging.RemoteMessage
            r5.<init>(r0)
            r4.onMessageReceived(r5)
            return
    }

    private java.lang.String getMessageId(android.content.Intent r1) {
            r0 = this;
            java.lang.String r0 = "google.message_id"
            java.lang.String r0 = r1.getStringExtra(r0)
            if (r0 != 0) goto Le
            java.lang.String r0 = "message_id"
            java.lang.String r0 = r1.getStringExtra(r0)
        Le:
            return r0
    }

    private p186ie.C5065c getRpc(android.content.Context r2) {
            r1 = this;
            ie.c r0 = r1.rpc
            if (r0 != 0) goto Lf
            ie.c r0 = new ie.c
            android.content.Context r2 = r2.getApplicationContext()
            r0.<init>(r2)
            r1.rpc = r0
        Lf:
            ie.c r1 = r1.rpc
            return r1
    }

    private void handleMessageIntent(android.content.Intent r5) {
            r4 = this;
            java.lang.String r0 = "google.message_id"
            java.lang.String r1 = r5.getStringExtra(r0)
            boolean r1 = r4.alreadyReceivedMessage(r1)
            if (r1 != 0) goto Lf
            r4.passMessageIntentToSdk(r5)
        Lf:
            ie.c r4 = r4.getRpc(r4)
            ie.a r1 = new ie.a
            r1.<init>(r5)
            ie.A r5 = r4.f59795c
            int r5 = r5.a()
            r2 = 233700000(0xdedfaa0, float:1.46665885E-30)
            if (r5 < r2) goto L76
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r2 = "google.message_id"
            android.content.Intent r3 = r1.f59787a
            java.lang.String r2 = r3.getStringExtra(r2)
            if (r2 != 0) goto L38
            java.lang.String r2 = "message_id"
            java.lang.String r2 = r3.getStringExtra(r2)
        L38:
            r5.putString(r0, r2)
            android.content.Intent r0 = r1.f59787a
            java.lang.String r1 = "google.product_id"
            boolean r2 = r0.hasExtra(r1)
            if (r2 == 0) goto L4f
            r2 = 0
            int r0 = r0.getIntExtra(r1, r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L50
        L4f:
            r0 = 0
        L50:
            if (r0 == 0) goto L5b
            java.lang.String r1 = "google.product_id"
            int r0 = r0.intValue()
            r5.putInt(r1, r0)
        L5b:
            android.content.Context r4 = r4.f59794b
            ie.z r4 = p186ie.z.a(r4)
            ie.v r0 = new ie.v
            monitor-enter(r4)
            int r1 = r4.f59839d     // Catch: java.lang.Throwable -> L73
            int r2 = r1 + 1
            r4.f59839d = r2     // Catch: java.lang.Throwable -> L73
            monitor-exit(r4)
            r2 = 3
            r0.<init>(r1, r2, r5)
            r4.b(r0)
            return
        L73:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L73
            throw r5
        L76:
            java.io.IOException r4 = new java.io.IOException
            java.lang.String r5 = "SERVICE_NOT_AVAILABLE"
            r4.<init>(r5)
            Ve.n.d(r4)
            return
    }

    private void passMessageIntentToSdk(android.content.Intent r5) {
            r4 = this;
            java.lang.String r0 = "gcm"
            java.lang.String r1 = "message_type"
            java.lang.String r1 = r5.getStringExtra(r1)
            if (r1 != 0) goto Lb
            r1 = r0
        Lb:
            r2 = -1
            int r3 = r1.hashCode()
            switch(r3) {
                case -2062414158: goto L33;
                case 102161: goto L2a;
                case 814694033: goto L1f;
                case 814800675: goto L14;
                default: goto L13;
            }
        L13:
            goto L3d
        L14:
            java.lang.String r0 = "send_event"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1d
            goto L3d
        L1d:
            r2 = 3
            goto L3d
        L1f:
            java.lang.String r0 = "send_error"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L28
            goto L3d
        L28:
            r2 = 2
            goto L3d
        L2a:
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L31
            goto L3d
        L31:
            r2 = 1
            goto L3d
        L33:
            java.lang.String r0 = "deleted_messages"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L3c
            goto L3d
        L3c:
            r2 = 0
        L3d:
            switch(r2) {
                case 0: goto L65;
                case 1: goto L5e;
                case 2: goto L4b;
                case 3: goto L41;
                default: goto L40;
            }
        L40:
            return
        L41:
            java.lang.String r0 = "google.message_id"
            java.lang.String r5 = r5.getStringExtra(r0)
            r4.onMessageSent(r5)
            return
        L4b:
            java.lang.String r0 = r4.getMessageId(r5)
            com.google.firebase.messaging.SendException r1 = new com.google.firebase.messaging.SendException
            java.lang.String r2 = "error"
            java.lang.String r5 = r5.getStringExtra(r2)
            r1.<init>(r5)
            r4.onSendError(r0, r1)
            return
        L5e:
            com.google.firebase.messaging.MessagingAnalytics.logNotificationReceived(r5)
            r4.dispatchMessage(r5)
            return
        L65:
            r4.onDeletedMessages()
            return
    }

    public static void resetForTesting() {
            java.util.Queue<java.lang.String> r0 = com.google.firebase.messaging.FirebaseMessagingService.recentlyReceivedMessageIds
            r0.clear()
            return
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService
    public android.content.Intent getStartCommandIntent(android.content.Intent r1) {
            r0 = this;
            com.google.firebase.messaging.ServiceStarter r0 = com.google.firebase.messaging.ServiceStarter.getInstance()
            android.content.Intent r0 = r0.getMessagingEvent()
            return r0
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService
    public void handleIntent(android.content.Intent r3) {
            r2 = this;
            java.lang.String r0 = r3.getAction()
            java.lang.String r1 = "com.google.android.c2dm.intent.RECEIVE"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L2b
            java.lang.String r1 = "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L15
            goto L2b
        L15:
            java.lang.String r1 = "com.google.firebase.messaging.NEW_TOKEN"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L27
            java.lang.String r0 = "token"
            java.lang.String r3 = r3.getStringExtra(r0)
            r2.onNewToken(r3)
            return
        L27:
            r3.getAction()
            return
        L2b:
            r2.handleMessageIntent(r3)
            return
    }

    public void onDeletedMessages() {
            r0 = this;
            return
    }

    public void onMessageReceived(com.google.firebase.messaging.RemoteMessage r1) {
            r0 = this;
            return
    }

    @java.lang.Deprecated
    public void onMessageSent(java.lang.String r1) {
            r0 = this;
            return
    }

    public void onNewToken(java.lang.String r1) {
            r0 = this;
            return
    }

    @java.lang.Deprecated
    public void onSendError(java.lang.String r1, java.lang.Exception r2) {
            r0 = this;
            return
    }

    public void setRpcForTesting(p186ie.C5065c r1) {
            r0 = this;
            r0.rpc = r1
            return
    }
}
