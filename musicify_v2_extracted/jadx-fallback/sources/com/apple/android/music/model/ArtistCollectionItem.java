package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ArtistCollectionItem extends com.apple.android.music.model.BaseContentItem {
    private java.lang.String classicalUrl;
    private java.lang.String cloudId;
    private java.lang.String creditSongId;
    private java.util.Date dateFavorited;
    private int favoriteState;
    private long fileSize;
    private boolean following;

    @com.google.gson.annotations.SerializedName("genres")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ArtistsGenresTypeAdapter.class)
    private java.util.List<com.apple.android.music.model.Link> genresList;

    @com.google.gson.annotations.SerializedName("hasSocialPosts")
    private boolean hasSocialPosts;
    private boolean inLibrary;
    private long itemPlayCount;
    private int likeState;
    private int pinAction;

    @com.google.gson.annotations.SerializedName("shortUrl")
    private java.lang.String shortUrl;
    private java.lang.String subTitle;

    @com.google.gson.annotations.SerializedName("umcArtistImageUrl")
    private java.lang.String umcArtistImageUrl;

    public ArtistCollectionItem() {
            r1 = this;
            r0 = 6
            r1.<init>(r0)
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.genresList = r0
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getClassicalUrl() {
            r0 = this;
            java.lang.String r0 = r0.classicalUrl
            return r0
    }

    public java.lang.String getCloudId() {
            r0 = this;
            java.lang.String r0 = r0.cloudId
            return r0
    }

    public java.lang.String getCreditSongId() {
            r0 = this;
            java.lang.String r0 = r0.creditSongId
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getFileSize() {
            r2 = this;
            long r0 = r2.fileSize
            return r0
    }

    public java.util.List<com.apple.android.music.model.Link> getGenresList() {
            r0 = this;
            java.util.List<com.apple.android.music.model.Link> r0 = r0.genresList
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl() {
            r1 = this;
            com.apple.android.music.model.Artwork r0 = r1.artwork
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.url
            if (r0 == 0) goto L9
            return r0
        L9:
            java.lang.String r1 = r1.umcArtistImageUrl
            return r1
    }

    public long getItemPlayCount() {
            r2 = this;
            long r0 = r2.itemPlayCount
            return r0
    }

    public java.util.Date getLatestItemDateAdded() {
            r0 = this;
            java.util.Date r0 = r0.getDateAdded()
            return r0
    }

    public java.util.Date getLatestItemDateDownloaded() {
            r0 = this;
            java.util.Date r0 = r0.getDateDownloaded()
            return r0
    }

    public java.util.Date getLatestItemDatePlayed() {
            r0 = this;
            java.util.Date r0 = r0.getDatePlayed()
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getLikeState() {
            r0 = this;
            int r0 = r0.likeState
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPinAction() {
            r0 = this;
            int r0 = r0.pinAction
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
            java.lang.String r0 = r0.subTitle
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = ""
            return r0
    }

    public boolean hasSocialPosts() {
            r0 = this;
            boolean r0 = r0.hasSocialPosts
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isDownloaded() {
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

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isFollowing() {
            r0 = this;
            boolean r0 = r0.following
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isInLibrary() {
            r0 = this;
            boolean r0 = r0.inLibrary
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setArtistName(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }

    public void setClassicalUrl(java.lang.String r1) {
            r0 = this;
            r0.classicalUrl = r1
            return
    }

    public void setCloudId(java.lang.String r1) {
            r0 = this;
            r0.cloudId = r1
            return
    }

    public void setCreditSongId(java.lang.String r1) {
            r0 = this;
            r0.creditSongId = r1
            return
    }

    public void setDateFavorited(java.util.Date r1) {
            r0 = this;
            r0.dateFavorited = r1
            return
    }

    public void setFavoriteState(int r1) {
            r0 = this;
            r0.favoriteState = r1
            r0.likeState = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setFileSize(long r1) {
            r0 = this;
            r0.fileSize = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setFollowing(boolean r1) {
            r0 = this;
            r0.following = r1
            r1 = 144(0x90, float:2.02E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setInLibrary(boolean r1) {
            r0 = this;
            r0.inLibrary = r1
            return
    }

    public void setItemPlayCount(long r1) {
            r0 = this;
            r0.itemPlayCount = r1
            return
    }

    public void setLatestItemDateAdded(java.util.Date r1) {
            r0 = this;
            r0.setDateAdded(r1)
            return
    }

    public void setLatestItemDateDownloaded(java.util.Date r1) {
            r0 = this;
            r0.setDateDownloaded(r1)
            return
    }

    public void setLatestItemDatePlayed(java.util.Date r1) {
            r0 = this;
            r0.setDatePlayed(r1)
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setLikeState(int r2) {
            r1 = this;
            int r0 = r1.favoriteState
            r1.setFavoriteState(r0)
            r1.likeState = r2
            r2 = 0
            r1.notifyPropertyChanged(r2)
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setPinAction(int r1) {
            r0 = this;
            r0.pinAction = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            r0.subTitle = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }
}
