package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface NotificationsDB {
    void addDBChangeListener(com.apple.android.music.model.notifications.DBChangeListener r1);

    void deleteAllNotifications();

    p522zh.m<com.apple.android.music.model.notifications.InappPayload> getNotificationSingle(java.lang.String r1);

    void handleInappNotification(com.apple.android.music.model.notifications.InappPayload r1);

    void removeDBChangeListener(com.apple.android.music.model.notifications.DBChangeListener r1);

    void setBannerSetClicked(java.lang.String r1);

    void updateCurrentUsage(java.lang.String r1, int r2);

    void updateNotifications(java.util.List<com.apple.android.music.model.notifications.InappPayload> r1);
}
