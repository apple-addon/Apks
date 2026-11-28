package com.apple.android.music.common.activity;

import com.apple.android.music.R;
import com.apple.android.music.model.BaseCollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class z extends BaseCollectionItemView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f41342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f41343b;

    public z(y yVar, boolean z10) {
        this.f41343b = yVar;
        this.f41342a = z10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getDescription() {
        y yVar = this.f41343b;
        return this.f41342a ? yVar.getString(R.string.rooted_message) : yVar.getString(R.string.app_start_error_message);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getLabel() {
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        y yVar = this.f41343b;
        return this.f41342a ? yVar.getString(R.string.rooted_title) : yVar.getString(R.string.app_start_error_title);
    }
}
