package com.apple.android.music.common;

import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.common.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11514M implements EnumC11551N.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CollectionItemView f41687a;

    public C11514M(CollectionItemView collectionItemView) {
        this.f41687a = collectionItemView;
    }

    @Override // com.apple.android.music.common.EnumC11551N.a
    public final String getImageUrl(ArtworkVariantType artworkVariantType) {
        return this.f41687a.getImageUrl(artworkVariantType);
    }

    @Override // com.apple.android.music.common.EnumC11551N.a
    public final void setImageUrl(String str, ArtworkVariantType artworkVariantType) {
        this.f41687a.setImageUrl(str, artworkVariantType);
    }

    @Override // com.apple.android.music.common.EnumC11551N.a
    public final void setImageUrlCacheKey(String str, ArtworkVariantType artworkVariantType) {
        this.f41687a.setImageUrlCacheKey(str, artworkVariantType);
    }
}
