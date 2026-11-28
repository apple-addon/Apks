package com.apple.android.music.profiles;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;

/* JADX INFO: renamed from: com.apple.android.music.profiles.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC14075X {
    void onAddToCurrentlyVisibleIds(String str);

    void onConfigureHeaderImpressions(String str, Relationship relationship, int i10, String str2);

    void onConfigureImpressions(String str, MediaEntity mediaEntity);

    void onLogItemDurationOnScreen(MediaEntity mediaEntity);

    void onLogItemDurationOnScreenById(String str);

    void onRemoveFromCurrentlyVisibleIds(String str);
}
