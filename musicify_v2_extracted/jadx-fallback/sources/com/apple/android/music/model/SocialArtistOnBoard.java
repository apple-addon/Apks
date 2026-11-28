package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialArtistOnBoard extends com.apple.android.music.model.BaseContentItem implements com.apple.android.music.model.CollectionItemView {
    public java.util.List<com.apple.android.music.model.Artwork> images;

    @com.google.gson.annotations.SerializedName("title")
    private java.lang.String title;

    @com.google.gson.annotations.SerializedName("entityType")
    private java.lang.String type;

    public SocialArtistOnBoard() {
            r1 = this;
            r0 = 6
            r1.<init>(r0)
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.images = r0
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45523id
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl() {
            r1 = this;
            java.util.List<com.apple.android.music.model.Artwork> r0 = r1.images
            int r0 = r0.size()
            if (r0 <= 0) goto L14
            java.util.List<com.apple.android.music.model.Artwork> r1 = r1.images
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            com.apple.android.music.model.Artwork r1 = (com.apple.android.music.model.Artwork) r1
            java.lang.String r1 = r1.url
            return r1
        L14:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public java.lang.String getType() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }
}
