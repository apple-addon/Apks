package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface DBChangeListener {
    void onItemInserted(String str);

    void onItemRemoved(String str);

    void onItemUpdatedByBannerSetId(String str);

    void onTableDropped();

    void onUpgradeNeeded(boolean z10);
}
