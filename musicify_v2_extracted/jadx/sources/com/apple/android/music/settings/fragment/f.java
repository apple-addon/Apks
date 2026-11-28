package com.apple.android.music.settings.fragment;

import android.text.format.Formatter;
import com.apple.android.music.R;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends BaseContentItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Long f49196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f49197b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e eVar, Long l) {
        super(0);
        this.f49197b = eVar;
        this.f49196a = l;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getSecondarySubTitle() {
        return Formatter.formatFileSize(this.f49197b.getContext(), this.f49196a.longValue() * 1024);
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        return this.f49197b.getString(R.string.downloaded_music_all_songs);
    }
}
