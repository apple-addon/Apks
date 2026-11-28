package com.apple.android.music.model.notifications;

import java.util.List;
import p1000zh.AbstractC25927m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface NotificationsDB {
    void addDBChangeListener(DBChangeListener dBChangeListener);

    void deleteAllNotifications();

    AbstractC25927m<InappPayload> getNotificationSingle(String str);

    void handleInappNotification(InappPayload inappPayload);

    void removeDBChangeListener(DBChangeListener dBChangeListener);

    void setBannerSetClicked(String str);

    void updateCurrentUsage(String str, int i10);

    void updateNotifications(List<InappPayload> list);
}
