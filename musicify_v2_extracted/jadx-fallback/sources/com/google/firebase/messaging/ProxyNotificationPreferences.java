package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class ProxyNotificationPreferences {
    private static final java.lang.String FCM_PREFERENCES = "com.google.firebase.messaging";

    private ProxyNotificationPreferences() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void a(android.content.Context r0, boolean r1, java.lang.Void r2) {
            lambda$setProxyRetention$0(r0, r1, r2)
            return
    }

    private static android.content.SharedPreferences getPreference(android.content.Context r2) {
            android.content.Context r0 = r2.getApplicationContext()
            if (r0 != 0) goto L7
            goto L8
        L7:
            r2 = r0
        L8:
            java.lang.String r0 = "com.google.firebase.messaging"
            r1 = 0
            android.content.SharedPreferences r2 = r2.getSharedPreferences(r0, r1)
            return r2
    }

    public static boolean isProxyNotificationInitialized(android.content.Context r2) {
            android.content.SharedPreferences r2 = getPreference(r2)
            java.lang.String r0 = "proxy_notification_initialized"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public static boolean isProxyNotificationRetentionSet(android.content.SharedPreferences r3, boolean r4) {
            java.lang.String r0 = "proxy_retention"
            boolean r1 = r3.contains(r0)
            r2 = 0
            if (r1 == 0) goto L11
            boolean r3 = r3.getBoolean(r0, r2)
            if (r3 != r4) goto L11
            r3 = 1
            return r3
        L11:
            return r2
    }

    private static /* synthetic */ void lambda$setProxyRetention$0(android.content.Context r0, boolean r1, java.lang.Void r2) {
            setProxyRetentionPreferences(r0, r1)
            return
    }

    public static void setProxyNotificationsInitialized(android.content.Context r1, boolean r2) {
            android.content.SharedPreferences r1 = getPreference(r1)
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "proxy_notification_initialized"
            r1.putBoolean(r0, r2)
            r1.apply()
            return
    }

    public static void setProxyRetention(android.content.Context r2, com.google.firebase.messaging.GmsRpc r3, boolean r4) {
            android.content.SharedPreferences r0 = getPreference(r2)
            boolean r0 = isProxyNotificationRetentionSet(r0, r4)
            if (r0 != 0) goto L1b
            Ve.k r3 = r3.setRetainProxiedNotifications(r4)
            a5.i r0 = new a5.i
            r0.<init>()
            com.google.firebase.messaging.n r1 = new com.google.firebase.messaging.n
            r1.<init>(r2, r4)
            r3.g(r0, r1)
        L1b:
            return
    }

    public static void setProxyRetentionPreferences(android.content.Context r1, boolean r2) {
            android.content.SharedPreferences r1 = getPreference(r1)
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "proxy_retention"
            r1.putBoolean(r0, r2)
            r1.apply()
            return
    }
}
