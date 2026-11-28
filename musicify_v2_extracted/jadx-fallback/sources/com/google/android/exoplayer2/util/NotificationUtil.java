package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.SuppressLint({"InlinedApi"})
public final class NotificationUtil {
    public static final int IMPORTANCE_DEFAULT = 3;
    public static final int IMPORTANCE_HIGH = 4;
    public static final int IMPORTANCE_LOW = 2;
    public static final int IMPORTANCE_MIN = 1;
    public static final int IMPORTANCE_NONE = 0;
    public static final int IMPORTANCE_UNSPECIFIED = -1000;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Importance {
    }

    private NotificationUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    @java.lang.Deprecated
    public static void createNotificationChannel(android.content.Context r1, java.lang.String r2, int r3, int r4) {
            r0 = 0
            createNotificationChannel(r1, r2, r3, r0, r4)
            return
    }

    public static void createNotificationChannel(android.content.Context r2, java.lang.String r3, int r4, int r5, int r6) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 26
            if (r0 < r1) goto L23
            java.lang.String r0 = "notification"
            java.lang.Object r0 = r2.getSystemService(r0)
            android.app.NotificationManager r0 = (android.app.NotificationManager) r0
            android.app.NotificationChannel r1 = new android.app.NotificationChannel
            java.lang.String r4 = r2.getString(r4)
            r1.<init>(r3, r4, r6)
            if (r5 == 0) goto L20
            java.lang.String r2 = r2.getString(r5)
            r1.setDescription(r2)
        L20:
            r0.createNotificationChannel(r1)
        L23:
            return
    }

    public static void setNotification(android.content.Context r1, int r2, android.app.Notification r3) {
            java.lang.String r0 = "notification"
            java.lang.Object r1 = r1.getSystemService(r0)
            android.app.NotificationManager r1 = (android.app.NotificationManager) r1
            if (r3 == 0) goto Le
            r1.notify(r2, r3)
            return
        Le:
            r1.cancel(r2)
            return
    }
}
