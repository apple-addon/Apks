package com.apple.android.music.model;

import com.apple.android.music.typeadapter.ArtistsGenresTypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ArtistCollectionItem extends BaseContentItem {
    private String classicalUrl;
    private String cloudId;
    private String creditSongId;
    private Date dateFavorited;
    private int favoriteState;
    private long fileSize;
    private boolean following;

    @SerializedName("genres")
    @JsonAdapter(ArtistsGenresTypeAdapter.class)
    private List<Link> genresList;

    @SerializedName("hasSocialPosts")
    private boolean hasSocialPosts;
    private boolean inLibrary;
    private long itemPlayCount;
    private int likeState;
    private int pinAction;

    @SerializedName("shortUrl")
    private String shortUrl;
    private String subTitle;

    @SerializedName("umcArtistImageUrl")
    private String umcArtistImageUrl;

    public ArtistCollectionItem() {
        super(6);
        this.genresList = Collections.EMPTY_LIST;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getCaption() {
        return null;
    }

    public String getClassicalUrl() {
        return this.classicalUrl;
    }

    public String getCloudId() {
        return this.cloudId;
    }

    public String getCreditSongId() {
        return this.creditSongId;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getDescription() {
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getFileSize() {
        return this.fileSize;
    }

    public List<Link> getGenresList() {
        return this.genresList;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getImageUrl() {
        String str;
        Artwork artwork = this.artwork;
        return (artwork == null || (str = artwork.url) == null) ? this.umcArtistImageUrl : str;
    }

    public long getItemPlayCount() {
        return this.itemPlayCount;
    }

    public Date getLatestItemDateAdded() {
        return getDateAdded();
    }

    public Date getLatestItemDateDownloaded() {
        return getDateDownloaded();
    }

    public Date getLatestItemDatePlayed() {
        return getDatePlayed();
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getLikeState() {
        return this.likeState;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPinAction() {
        return this.pinAction;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getShortUrl() {
        return this.shortUrl;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSubTitle() {
        String str = this.subTitle;
        return str != null ? str : "";
    }

    public boolean hasSocialPosts() {
        return this.hasSocialPosts;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isDownloaded() {
        return false;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
        return false;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isFollowing() {
        return this.following;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isInLibrary() {
        return this.inLibrary;
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setArtistName(String str) {
        this.name = str;
    }

    public void setClassicalUrl(String str) {
        this.classicalUrl = str;
    }

    public void setCloudId(String str) {
        this.cloudId = str;
    }

    public void setCreditSongId(String str) {
        this.creditSongId = str;
    }

    public void setDateFavorited(Date date) {
        this.dateFavorited = date;
    }

    public void setFavoriteState(int i10) {
        this.favoriteState = i10;
        this.likeState = i10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setFileSize(long j10) {
        this.fileSize = j10;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setFollowing(boolean z10) {
        this.following = z10;
        notifyPropertyChanged(144);
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setInLibrary(boolean z10) {
        this.inLibrary = z10;
    }

    public void setItemPlayCount(long j10) {
        this.itemPlayCount = j10;
    }

    public void setLatestItemDateAdded(Date date) {
        setDateAdded(date);
    }

    public void setLatestItemDateDownloaded(Date date) {
        setDateDownloaded(date);
    }

    public void setLatestItemDatePlayed(Date date) {
        setDatePlayed(date);
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setLikeState(int i10) {
        setFavoriteState(this.favoriteState);
        this.likeState = i10;
        notifyPropertyChanged(0);
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setPinAction(int i10) {
        this.pinAction = i10;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(String str) {
        this.name = str;
    }
}
