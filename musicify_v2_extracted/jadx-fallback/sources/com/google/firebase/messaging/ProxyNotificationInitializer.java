package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class ProxyNotificationInitializer {
    private static final java.lang.String MANIFEST_METADATA_NOTIFICATION_DELEGATION_ENABLED = "firebase_messaging_notification_delegation_enabled";

    private ProxyNotificationInitializer() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void a(android.content.Context r0, boolean r1, Ve.l r2) {
            lambda$setEnableProxyNotification$0(r0, r1, r2)
            return
    }

    private static boolean allowedToUse(android.content.Context r1) {
            int r0 = android.os.Binder.getCallingUid()
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo()
            int r1 = r1.uid
            if (r0 != r1) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public static void initialize(android.content.Context r2) {
            boolean r0 = com.google.firebase.messaging.ProxyNotificationPreferences.isProxyNotificationInitialized(r2)
            if (r0 == 0) goto L7
            return
        L7:
            a5.i r0 = new a5.i
            r0.<init>()
            boolean r1 = shouldEnableProxyNotification(r2)
            setEnableProxyNotification(r0, r2, r1)
            return
    }

    public static boolean isProxyNotificationEnabled(android.content.Context r2) {
            boolean r0 = allowedToUse(r2)
            r1 = 0
            if (r0 != 0) goto Lb
            r2.getPackageName()
            return r1
        Lb:
            java.lang.Class<android.app.NotificationManager> r0 = android.app.NotificationManager.class
            java.lang.Object r2 = r2.getSystemService(r0)
            android.app.NotificationManager r2 = (android.app.NotificationManager) r2
            java.lang.String r2 = r2.getNotificationDelegate()
            java.lang.String r0 = "com.google.android.gms"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L27
            java.lang.String r2 = "FirebaseMessaging"
            r0 = 3
            android.util.Log.isLoggable(r2, r0)
            r2 = 1
            return r2
        L27:
            return r1
    }

    private static /* synthetic */ void lambda$setEnableProxyNotification$0(android.content.Context r2, boolean r3, Ve.l r4) {
            r0 = 0
            boolean r1 = allowedToUse(r2)     // Catch: java.lang.Throwable -> Le
            if (r1 != 0) goto L10
            r2.getPackageName()     // Catch: java.lang.Throwable -> Le
            r4.d(r0)
            return
        Le:
            r2 = move-exception
            goto L35
        L10:
            r1 = 1
            com.google.firebase.messaging.ProxyNotificationPreferences.setProxyNotificationsInitialized(r2, r1)     // Catch: java.lang.Throwable -> Le
            java.lang.Class<android.app.NotificationManager> r1 = android.app.NotificationManager.class
            java.lang.Object r2 = r2.getSystemService(r1)     // Catch: java.lang.Throwable -> Le
            android.app.NotificationManager r2 = (android.app.NotificationManager) r2     // Catch: java.lang.Throwable -> Le
            java.lang.String r1 = "com.google.android.gms"
            if (r3 == 0) goto L24
            r2.setNotificationDelegate(r1)     // Catch: java.lang.Throwable -> Le
            goto L31
        L24:
            java.lang.String r3 = r2.getNotificationDelegate()     // Catch: java.lang.Throwable -> Le
            boolean r3 = r1.equals(r3)     // Catch: java.lang.Throwable -> Le
            if (r3 == 0) goto L31
            r2.setNotificationDelegate(r0)     // Catch: java.lang.Throwable -> Le
        L31:
            r4.d(r0)
            return
        L35:
            r4.d(r0)
            throw r2
    }

    @android.annotation.TargetApi(29)
    public static Ve.k<java.lang.Void> setEnableProxyNotification(java.util.concurrent.Executor r2, android.content.Context r3, boolean r4) {
            Ve.l r0 = new Ve.l
            r0.<init>()
            com.google.firebase.messaging.m r1 = new com.google.firebase.messaging.m
            r1.<init>(r3, r4, r0)
            r2.execute(r1)
            Ve.F r2 = r0.f24187a
            return r2
    }

    private static boolean shouldEnableProxyNotification(android.content.Context r3) {
            java.lang.String r0 = "firebase_messaging_notification_delegation_enabled"
            android.content.Context r3 = r3.getApplicationContext()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
            android.content.pm.PackageManager r1 = r3.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
            if (r1 == 0) goto L29
            java.lang.String r3 = r3.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
            r2 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r3 = r1.getApplicationInfo(r3, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
            if (r3 == 0) goto L29
            android.os.Bundle r1 = r3.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
            if (r1 == 0) goto L29
            boolean r1 = r1.containsKey(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
            if (r1 == 0) goto L29
            android.os.Bundle r3 = r3.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
            boolean r3 = r3.getBoolean(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L29
            return r3
        L29:
            r3 = 1
            return r3
    }
}
