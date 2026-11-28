package com.apple.android.music.library.fragments;

import android.graphics.drawable.Drawable;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.model.CommonHeaderCollectionItem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F extends CommonHeaderCollectionItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibrarySections f43753a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(String str, Drawable drawable, LibrarySections librarySections) {
        super(str, drawable);
        this.f43753a = librarySections;
        setInLibrary(librarySections.isEnabled());
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final int getPosition() {
        return this.f43753a.getPosition();
    }
}
