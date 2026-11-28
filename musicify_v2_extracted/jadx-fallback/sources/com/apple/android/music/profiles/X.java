package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface X {
    void onAddToCurrentlyVisibleIds(java.lang.String r1);

    void onConfigureHeaderImpressions(java.lang.String r1, com.apple.android.music.mediaapi.models.internals.Relationship r2, int r3, java.lang.String r4);

    void onConfigureImpressions(java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2);

    void onLogItemDurationOnScreen(com.apple.android.music.mediaapi.models.MediaEntity r1);

    void onLogItemDurationOnScreenById(java.lang.String r1);

    void onRemoveFromCurrentlyVisibleIds(java.lang.String r1);
}
