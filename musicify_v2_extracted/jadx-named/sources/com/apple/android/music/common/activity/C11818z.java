package com.apple.android.music.common.activity;

import com.apple.android.music.R;
import com.apple.android.music.model.BaseCollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11818z extends BaseCollectionItemView {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f42534a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ActivityC11817y f42535b;

    public C11818z(ActivityC11817y activityC11817y, boolean z10) {
        this.f42535b = activityC11817y;
        this.f42534a = z10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getDescription() {
        ActivityC11817y activityC11817y = this.f42535b;
        return this.f42534a ? activityC11817y.getString(R.string.rooted_message) : activityC11817y.getString(R.string.app_start_error_message);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getLabel() {
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        ActivityC11817y activityC11817y = this.f42535b;
        return this.f42534a ? activityC11817y.getString(R.string.rooted_title) : activityC11817y.getString(R.string.app_start_error_title);
    }
}
