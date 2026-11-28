package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface DBChangeListener {
    void onItemInserted(java.lang.String r1);

    void onItemRemoved(java.lang.String r1);

    void onItemUpdatedByBannerSetId(java.lang.String r1);

    void onTableDropped();

    void onUpgradeNeeded(boolean r1);
}
