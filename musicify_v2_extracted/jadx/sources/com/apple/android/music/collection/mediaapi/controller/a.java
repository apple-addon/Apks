package com.apple.android.music.collection.mediaapi.controller;

import com.apple.android.music.R;
import com.apple.android.music.model.BaseCollectionItemView;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends BaseCollectionItemView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlbumPageController f38568a;

    public a(AlbumPageController albumPageController) {
        this.f38568a = albumPageController;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        String string = this.f38568a.context.getString(R.string.show_complete_album);
        l.f(string, "getString(...)");
        return string;
    }
}
