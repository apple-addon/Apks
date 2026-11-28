package com.apple.android.music.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.text.TextUtils;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.utils.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15598y0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f52872a = 0;

    /* JADX INFO: renamed from: com.apple.android.music.utils.y0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m19497a(Context context) {
            Object systemService = context.getSystemService("notification");
            C19981l.m26523e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            return ((NotificationManager) systemService).areNotificationsEnabled();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m19498b(Context context, String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Object systemService = context.getSystemService("notification");
            C19981l.m26523e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationChannel notificationChannel = ((NotificationManager) systemService).getNotificationChannel(str);
            return (notificationChannel == null || notificationChannel.getImportance() == 0) ? false : true;
        }
    }
}
