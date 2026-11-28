package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F extends com.apple.android.music.model.CommonHeaderCollectionItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.model.LibrarySections f43753a;

    public F(java.lang.String r1, android.graphics.drawable.Drawable r2, com.apple.android.music.library.model.LibrarySections r3) {
            r0 = this;
            r0.f43753a = r3
            r0.<init>(r1, r2)
            boolean r1 = r3.isEnabled()
            r0.setInLibrary(r1)
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final int getPosition() {
            r0 = this;
            com.apple.android.music.library.model.LibrarySections r0 = r0.f43753a
            int r0 = r0.getPosition()
            return r0
    }
}
