package com.apple.android.music.pushnotifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class NotificationBroadcastReceiver extends android.content.BroadcastReceiver {
    public static final int CANCEL_ALL_DOWNLOADS_ID = 100;
    public static java.lang.String NOTIFICATIONS_BUTTON = "NOTIFICATIONS_BUTTON";
    public static java.lang.String NOTIFICATION_ID = "NOTIFICATION_ID";
    private static final java.lang.String TAG = "NotificationBroadcastReceiver";
    android.os.Handler handler;

    /* JADX INFO: renamed from: com.apple.android.music.pushnotifications.NotificationBroadcastReceiver$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes = null;
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$model$notifications$ServerAction$ServerActionMethod = null;

        static {
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes[] r0 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.pushnotifications.NotificationBroadcastReceiver.AnonymousClass1.$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes = r0
                r1 = 1
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes r2 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.TAP     // Catch: java.lang.NoSuchFieldError -> L12
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                r0 = 2
                int[] r2 = com.apple.android.music.pushnotifications.NotificationBroadcastReceiver.AnonymousClass1.$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes r3 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.BUTTON     // Catch: java.lang.NoSuchFieldError -> L1d
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r2 = com.apple.android.music.pushnotifications.NotificationBroadcastReceiver.AnonymousClass1.$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.model.notifications.Button$NotificationClicksTypes r3 = com.apple.android.music.model.notifications.Button.NotificationClicksTypes.OTHER     // Catch: java.lang.NoSuchFieldError -> L28
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r4 = 3
                r2[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                com.apple.android.music.model.notifications.ServerAction$ServerActionMethod[] r2 = com.apple.android.music.model.notifications.ServerAction.ServerActionMethod.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                com.apple.android.music.pushnotifications.NotificationBroadcastReceiver.AnonymousClass1.$SwitchMap$com$apple$android$music$model$notifications$ServerAction$ServerActionMethod = r2
                com.apple.android.music.model.notifications.ServerAction$ServerActionMethod r3 = com.apple.android.music.model.notifications.ServerAction.ServerActionMethod.GET     // Catch: java.lang.NoSuchFieldError -> L39
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L39
                r2[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L39
            L39:
                int[] r1 = com.apple.android.music.pushnotifications.NotificationBroadcastReceiver.AnonymousClass1.$SwitchMap$com$apple$android$music$model$notifications$ServerAction$ServerActionMethod     // Catch: java.lang.NoSuchFieldError -> L43
                com.apple.android.music.model.notifications.ServerAction$ServerActionMethod r2 = com.apple.android.music.model.notifications.ServerAction.ServerActionMethod.POST     // Catch: java.lang.NoSuchFieldError -> L43
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r1[r2] = r0     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                return
        }
    }

    public NotificationBroadcastReceiver() {
            r1 = this;
            r1.<init>()
            android.os.Handler r0 = new android.os.Handler
            r0.<init>()
            r1.handler = r0
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.model.BaseResponse r0) {
            lambda$onReceive$0(r0)
            return
    }

    private android.net.Uri adjustDeepLink(java.lang.String r2) {
            r1 = this;
            android.net.Uri r1 = android.net.Uri.parse(r2)
            java.lang.String r2 = "ls"
            java.lang.String r0 = r1.getQueryParameter(r2)
            if (r0 == 0) goto Ld
            return r1
        Ld:
            android.net.Uri$Builder r1 = r1.buildUpon()
            java.lang.String r0 = "true"
            android.net.Uri$Builder r1 = r1.appendQueryParameter(r2, r0)
            android.net.Uri r1 = r1.build()
            return r1
    }

    public static /* synthetic */ void b() {
            lambda$cancelAllDownloads$1()
            return
    }

    private void cancelAllDownloads() {
            r1 = this;
            android.os.Handler r1 = r1.handler
            com.apple.android.music.pushnotifications.a r0 = new com.apple.android.music.pushnotifications.a
            r0.<init>()
            r1.post(r0)
            return
    }

    private void checkActiveNotifications(android.content.Context r8) {
            r7 = this;
            java.lang.String r7 = "notification"
            java.lang.Object r7 = r8.getSystemService(r7)
            android.app.NotificationManager r7 = (android.app.NotificationManager) r7
            r0 = 0
            r1 = 0
            if (r7 == 0) goto L3e
            android.service.notification.StatusBarNotification[] r7 = r7.getActiveNotifications()
            if (r7 == 0) goto L3d
            int r2 = r7.length
            r3 = r1
            r4 = r3
        L15:
            if (r3 >= r2) goto L30
            r5 = r7[r3]
            android.app.Notification r5 = r5.getNotification()
            if (r5 == 0) goto L2d
            java.lang.String r6 = "NOTIFICATIONS_GROUP"
            java.lang.String r5 = r5.getGroup()
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L2d
            int r4 = r4 + 1
        L2d:
            int r3 = r3 + 1
            goto L15
        L30:
            r7 = 1
            if (r4 > r7) goto L3d
            k2.q r7 = new k2.q
            r7.<init>(r8)
            android.app.NotificationManager r7 = r7.f61816a
            r7.cancel(r0, r1)
        L3d:
            return
        L3e:
            k2.q r7 = new k2.q
            r7.<init>(r8)
            android.app.NotificationManager r7 = r7.f61816a
            r7.cancel(r0, r1)
            return
    }

    private static /* synthetic */ void lambda$cancelAllDownloads$1() {
            com.apple.android.music.download.controller.a.a()
            return
    }

    private static /* synthetic */ void lambda$onReceive$0(com.apple.android.music.model.BaseResponse r0) throws java.lang.Throwable {
            return
    }

    private void openDeeplink(android.content.Context r2, java.lang.String r3) {
            r1 = this;
            r0 = 0
            r1.openDeeplink(r2, r3, r0)
            return
    }

    private void openDeeplink(android.content.Context r3, java.lang.String r4, android.os.Bundle r5) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L7
            goto L3a
        L7:
            if (r4 != 0) goto La
            goto L3a
        La:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.VIEW"
            r0.<init>(r1)
            r1 = 268435456(0x10000000, float:2.524355E-29)
            r0.addFlags(r1)
            r1 = 131072(0x20000, float:1.83671E-40)
            r0.addFlags(r1)
            if (r5 == 0) goto L20
            r0.putExtras(r5)
        L20:
            java.lang.String r5 = "musics://"
            boolean r1 = r4.startsWith(r5)
            if (r1 == 0) goto L2e
            java.lang.String r1 = "https://"
            java.lang.String r4 = r4.replace(r5, r1)
        L2e:
            if (r4 == 0) goto L3a
            android.net.Uri r2 = r2.adjustDeepLink(r4)
            r0.setData(r2)
            r3.startActivity(r0)
        L3a:
            return
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context r13, android.content.Intent r14) {
            r12 = this;
            r0 = 0
            r1 = 0
            if (r14 == 0) goto Ld7
            java.lang.String r2 = com.apple.android.music.pushnotifications.NotificationBroadcastReceiver.NOTIFICATIONS_BUTTON
            android.os.Parcelable r2 = r14.getParcelableExtra(r2)
            com.apple.android.music.model.notifications.Button r2 = (com.apple.android.music.model.notifications.Button) r2
            java.lang.String r3 = com.apple.android.music.pushnotifications.NotificationBroadcastReceiver.NOTIFICATION_ID
            int r1 = r14.getIntExtra(r3, r1)
            if (r2 == 0) goto Ld7
            gk.l r3 = r2.getMetrics()
            java.lang.String r3 = r3.toString()
            com.apple.android.music.model.notifications.ServerAction r4 = r2.getServerAction()
            java.util.Objects.toString(r4)
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L84
            com.apple.android.music.model.notifications.ServerAction$ServerActionMethod r7 = r4.getMethod()
            java.lang.String r8 = r4.getBody()
            java.lang.String r9 = r4.getUrl()
            java.util.Map r10 = r4.getHeaders()
            if (r7 == 0) goto L68
            int[] r11 = com.apple.android.music.pushnotifications.NotificationBroadcastReceiver.AnonymousClass1.$SwitchMap$com$apple$android$music$model$notifications$ServerAction$ServerActionMethod
            int r7 = r7.ordinal()
            r7 = r11[r7]
            if (r7 == r6) goto L61
            if (r7 == r5) goto L46
            goto L68
        L46:
            com.google.gson.Gson r7 = p224kb.C5252f.f62724a
            java.lang.String r7 = "url"
            kotlin.jvm.internal.l.g(r9, r7)
            kb.e r7 = new kb.e
            r7.<init>(r9, r8, r10)
            Mh.a r8 = new Mh.a
            r8.<init>(r7)
            zh.l r7 = p502yh.a.a()
            Mh.m r7 = r8.i(r7)
            r9 = r0
            goto L6a
        L61:
            java.lang.Class<com.apple.android.music.model.BaseResponse> r7 = com.apple.android.music.model.BaseResponse.class
            Mh.m r7 = p224kb.C5252f.a(r9, r0, r10, r7)
            goto L6a
        L68:
            r7 = r0
            r9 = r7
        L6a:
            if (r7 == 0) goto L85
            Oh.f r8 = Wh.a.f25062c
            Mh.o r7 = r7.l(r8)
            J3.e r8 = new J3.e
            r8.<init>()
            com.apple.android.music.common.D0 r10 = new com.apple.android.music.common.D0
            r10.<init>()
            com.apple.android.music.common.D0$a r10 = r10.a()
            r7.j(r8, r10)
            goto L85
        L84:
            r9 = r0
        L85:
            com.apple.android.music.model.notifications.Button$NotificationClicksTypes r7 = r2.getType()
            if (r7 == 0) goto Ld7
            int[] r8 = com.apple.android.music.pushnotifications.NotificationBroadcastReceiver.AnonymousClass1.$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes
            int r7 = r7.ordinal()
            r7 = r8[r7]
            if (r7 == r6) goto Lb8
            if (r7 == r5) goto L98
            goto Ld7
        L98:
            if (r4 != 0) goto L9e
            java.lang.String r9 = r2.getClientActionDeepLink()
        L9e:
            if (r9 == 0) goto La3
            r12.openDeeplink(r13, r9)
        La3:
            if (r3 == 0) goto Ld7
            com.apple.android.music.metrics.b r14 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.NotificationsEvent r14 = new com.apple.android.music.figarometrics.events.NotificationsEvent
            com.apple.android.music.figarometrics.events.Event$EventType r2 = com.apple.android.music.figarometrics.events.Event.EventType.notificationAction
            com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType r4 = com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType.button
            r14.<init>(r2, r4, r3)
            N8.j r2 = N8.j.c()
            r2.d(r14)
            goto Ld7
        Lb8:
            if (r3 == 0) goto Lcc
            com.apple.android.music.metrics.b r4 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.NotificationsEvent r4 = new com.apple.android.music.figarometrics.events.NotificationsEvent
            com.apple.android.music.figarometrics.events.Event$EventType r5 = com.apple.android.music.figarometrics.events.Event.EventType.notificationAction
            com.apple.android.music.figarometrics.events.NotificationsEvent$TargetType r6 = com.apple.android.music.figarometrics.events.NotificationsEvent.TargetType.notification
            r4.<init>(r5, r6, r3)
            N8.j r3 = N8.j.c()
            r3.d(r4)
        Lcc:
            java.lang.String r2 = r2.getClientActionDeepLink()
            android.os.Bundle r14 = r14.getExtras()
            r12.openDeeplink(r13, r2, r14)
        Ld7:
            r14 = 100
            if (r1 == r14) goto Ldc
            goto Ldf
        Ldc:
            r12.cancelAllDownloads()
        Ldf:
            k2.q r14 = new k2.q
            r14.<init>(r13)
            android.app.NotificationManager r14 = r14.f61816a
            r14.cancel(r0, r1)
            r12.checkActiveNotifications(r13)
            int r12 = android.os.Build.VERSION.SDK_INT
            r14 = 30
            if (r12 > r14) goto Lfc
            android.content.Intent r12 = new android.content.Intent
            java.lang.String r14 = "android.intent.action.CLOSE_SYSTEM_DIALOGS"
            r12.<init>(r14)
            r13.sendBroadcast(r12)
        Lfc:
            return
    }
}
