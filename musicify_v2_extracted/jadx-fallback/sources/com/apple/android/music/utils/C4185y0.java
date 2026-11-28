package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4185y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f51488a = 0;

    /* JADX INFO: renamed from: com.apple.android.music.utils.y0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static boolean a(android.content.Context r1) {
                java.lang.String r0 = "notification"
                java.lang.Object r1 = r1.getSystemService(r0)
                java.lang.String r0 = "null cannot be cast to non-null type android.app.NotificationManager"
                kotlin.jvm.internal.l.e(r1, r0)
                android.app.NotificationManager r1 = (android.app.NotificationManager) r1
                boolean r1 = r1.areNotificationsEnabled()
                return r1
        }

        public static boolean b(android.content.Context r1, java.lang.String r2) {
                boolean r0 = android.text.TextUtils.isEmpty(r2)
                if (r0 != 0) goto L21
                java.lang.String r0 = "notification"
                java.lang.Object r1 = r1.getSystemService(r0)
                java.lang.String r0 = "null cannot be cast to non-null type android.app.NotificationManager"
                kotlin.jvm.internal.l.e(r1, r0)
                android.app.NotificationManager r1 = (android.app.NotificationManager) r1
                android.app.NotificationChannel r1 = r1.getNotificationChannel(r2)
                if (r1 == 0) goto L21
                int r1 = r1.getImportance()
                if (r1 == 0) goto L21
                r1 = 1
                return r1
            L21:
                r1 = 0
                return r1
        }
    }
}
