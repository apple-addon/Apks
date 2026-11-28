package com.apple.android.music.common;

import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M implements N.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f40501a;

    public M(CollectionItemView collectionItemView) {
        this.f40501a = collectionItemView;
    }

    @Override // com.apple.android.music.common.N.a
    public final String getImageUrl(ArtworkVariantType artworkVariantType) {
        return this.f40501a.getImageUrl(artworkVariantType);
    }

    @Override // com.apple.android.music.common.N.a
    public final void setImageUrl(String str, ArtworkVariantType artworkVariantType) {
        this.f40501a.setImageUrl(str, artworkVariantType);
    }

    @Override // com.apple.android.music.common.N.a
    public final void setImageUrlCacheKey(String str, ArtworkVariantType artworkVariantType) {
        this.f40501a.setImageUrlCacheKey(str, artworkVariantType);
    }
}
