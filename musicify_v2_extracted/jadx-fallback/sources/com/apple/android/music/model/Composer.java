package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Composer extends com.apple.android.music.model.BaseContentItem {

    @com.google.gson.annotations.SerializedName("artistName")
    private java.lang.String artistName;

    @com.google.gson.annotations.SerializedName("contentRatingsBySystem")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ExplicitTypeAdapter.class)
    private boolean explicit;

    @com.google.gson.annotations.SerializedName("genreNames")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.GenreNamesTypeAdapter.class)
    private java.lang.String genreName;
    private int likeState;

    @com.google.gson.annotations.SerializedName("shortUrl")
    private java.lang.String shortUrl;

    public Composer() {
            r1 = this;
            r0 = 7
            r1.<init>(r0)
            r0 = 0
            r1.likeState = r0
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortUrl() {
            r0 = this;
            java.lang.String r0 = r0.shortUrl
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setArtistName(java.lang.String r1) {
            r0 = this;
            r0.artistName = r1
            return
    }

    public void setAvailable(boolean r1) {
            r0 = this;
            com.apple.android.music.model.Offer r0 = r0.offer
            r0.available = r1
            return
    }

    public void setExplicit(boolean r1) {
            r0 = this;
            r0.explicit = r1
            return
    }

    public void setGenreName(java.lang.String r1) {
            r0 = this;
            r0.genreName = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setLikeState(int r1) {
            r0 = this;
            r0.likeState = r1
            return
    }

    public void setReleaseDate(java.util.Date r1) {
            r0 = this;
            r0.releaseDate = r1
            return
    }

    public void setShortUrl(java.lang.String r1) {
            r0 = this;
            r0.shortUrl = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            r0.artistName = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }
}
