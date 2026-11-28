package com.apple.android.music.pushnotifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseDBChangeListener implements com.apple.android.music.model.notifications.DBChangeListener {
    private static final java.lang.String TAG = "BaseDBChangeListener";

    public BaseDBChangeListener() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.notifications.DBChangeListener
    public void onItemInserted(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.notifications.DBChangeListener
    public void onItemUpdatedByBannerSetId(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.notifications.DBChangeListener
    public void onTableDropped() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.notifications.DBChangeListener
    public void onUpgradeNeeded(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L5
            com.apple.android.music.pushnotifications.PushNotificationsHandler.enqueueRestoreInappNotificationsJob()
        L5:
            return
    }
}
