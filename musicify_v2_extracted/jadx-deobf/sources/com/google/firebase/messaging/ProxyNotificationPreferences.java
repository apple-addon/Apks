package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import p452Ve.InterfaceC7197g;
import p544a5.ExecutorC8417i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class ProxyNotificationPreferences {
    private static final String FCM_PREFERENCES = "com.google.firebase.messaging";

    private ProxyNotificationPreferences() {
    }

    private static SharedPreferences getPreference(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    public static boolean isProxyNotificationInitialized(Context context) {
        return getPreference(context).getBoolean("proxy_notification_initialized", false);
    }

    public static boolean isProxyNotificationRetentionSet(SharedPreferences sharedPreferences, boolean z10) {
        return sharedPreferences.contains("proxy_retention") && sharedPreferences.getBoolean("proxy_retention", false) == z10;
    }

    public static void setProxyNotificationsInitialized(Context context, boolean z10) {
        SharedPreferences.Editor editorEdit = getPreference(context).edit();
        editorEdit.putBoolean("proxy_notification_initialized", z10);
        editorEdit.apply();
    }

    public static void setProxyRetention(final Context context, GmsRpc gmsRpc, final boolean z10) {
        if (isProxyNotificationRetentionSet(getPreference(context), z10)) {
            return;
        }
        gmsRpc.setRetainProxiedNotifications(z10).mo9667g(new ExecutorC8417i(), new InterfaceC7197g() { // from class: com.google.firebase.messaging.n
            @Override // p452Ve.InterfaceC7197g
            public final void onSuccess(Object obj) {
                ProxyNotificationPreferences.setProxyRetentionPreferences(context, z10);
            }
        });
    }

    public static void setProxyRetentionPreferences(Context context, boolean z10) {
        SharedPreferences.Editor editorEdit = getPreference(context).edit();
        editorEdit.putBoolean("proxy_retention", z10);
        editorEdit.apply();
    }
}
