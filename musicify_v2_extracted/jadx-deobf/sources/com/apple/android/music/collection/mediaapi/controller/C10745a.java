package com.apple.android.music.collection.mediaapi.controller;

import com.apple.android.music.R;
import com.apple.android.music.model.BaseCollectionItemView;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10745a extends BaseCollectionItemView {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlbumPageController f39737a;

    public C10745a(AlbumPageController albumPageController) {
        this.f39737a = albumPageController;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        String string = this.f39737a.context.getString(R.string.show_complete_album);
        C19981l.m26524f(string, "getString(...)");
        return string;
    }
}
