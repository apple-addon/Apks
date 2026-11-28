package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M implements com.apple.android.music.common.N.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f40501a;

    public M(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            r0.<init>()
            r0.f40501a = r1
            return
    }

    @Override // com.apple.android.music.common.N.a
    public final java.lang.String getImageUrl(com.apple.android.music.model.ArtworkVariantType r1) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.f40501a
            java.lang.String r0 = r0.getImageUrl(r1)
            return r0
    }

    @Override // com.apple.android.music.common.N.a
    public final void setImageUrl(java.lang.String r1, com.apple.android.music.model.ArtworkVariantType r2) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.f40501a
            r0.setImageUrl(r1, r2)
            return
    }

    @Override // com.apple.android.music.common.N.a
    public final void setImageUrlCacheKey(java.lang.String r1, com.apple.android.music.model.ArtworkVariantType r2) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.f40501a
            r0.setImageUrlCacheKey(r1, r2)
            return
    }
}
