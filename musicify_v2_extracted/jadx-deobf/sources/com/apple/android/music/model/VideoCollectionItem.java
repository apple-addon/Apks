package com.apple.android.music.model;

import com.apple.android.music.typeadapter.ExplicitTypeAdapter;
import com.apple.android.music.typeadapter.GenreNamesTypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Date;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class VideoCollectionItem extends BaseContentItem {

    @SerializedName("artistName")
    private String artistName;

    @SerializedName("contentRatingsBySystem")
    @JsonAdapter(ExplicitTypeAdapter.class)
    private boolean explicit;

    @SerializedName("genreNames")
    @JsonAdapter(GenreNamesTypeAdapter.class)
    private String genreName;
    private boolean isDownloaded;
    private boolean isInLibrary;
    private int likeState;
    private long persistentId;

    @SerializedName("shortUrl")
    private String shortUrl;

    public VideoCollectionItem() {
        super(2);
        this.likeState = 0;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getCaption() {
        return null;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getDescription() {
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getShortUrl() {
        String str = this.shortUrl;
        return (str == null || str.isEmpty()) ? this.url : this.shortUrl;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSubTitle() {
        return this.artistName;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isDownloaded() {
        return this.isDownloaded;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
        return this.explicit;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isInLibrary() {
        return this.isInLibrary;
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setArtistName(String str) {
        this.artistName = str;
    }

    public void setAvailable(boolean z10) {
        this.offer.available = z10;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDownloaded(boolean z10) {
        this.isDownloaded = z10;
    }

    public void setExplicit(boolean z10) {
        this.explicit = z10;
    }

    public void setGenreName(String str) {
        this.genreName = str;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrl(String str) {
        if (this.artwork == null) {
            this.artwork = new Artwork();
        }
        this.artwork.url = str;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setInLibrary(boolean z10) {
        this.isInLibrary = z10;
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setLikeState(int i10) {
        this.likeState = i10;
        notifyPropertyChanged(0);
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setPersistentId(long j10) {
        this.persistentId = j10;
    }

    public void setReleaseDate(Date date) {
        this.releaseDate = date;
    }

    public void setShortUrl(String str) {
        this.shortUrl = str;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(String str) {
        this.name = str;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setUrl(String str) {
        this.url = str;
    }
}
