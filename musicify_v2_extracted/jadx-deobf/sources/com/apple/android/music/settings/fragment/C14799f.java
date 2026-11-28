package com.apple.android.music.settings.fragment;

import android.text.format.Formatter;
import com.apple.android.music.R;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: renamed from: com.apple.android.music.settings.fragment.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14799f extends BaseContentItem {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Long f50564a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C14798e f50565b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14799f(C14798e c14798e, Long l) {
        super(0);
        this.f50565b = c14798e;
        this.f50564a = l;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getSecondarySubTitle() {
        return Formatter.formatFileSize(this.f50565b.getContext(), this.f50564a.longValue() * 1024);
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        return this.f50565b.getString(R.string.downloaded_music_all_songs);
    }
}
