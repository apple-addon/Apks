package com.apple.android.music.library.fragments;

import android.graphics.drawable.Drawable;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.model.CommonHeaderCollectionItem;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12621F extends CommonHeaderCollectionItem {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibrarySections f44979a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12621F(String str, Drawable drawable, LibrarySections librarySections) {
        super(str, drawable);
        this.f44979a = librarySections;
        setInLibrary(librarySections.isEnabled());
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final int getPosition() {
        return this.f44979a.getPosition();
    }
}
