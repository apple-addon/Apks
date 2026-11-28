package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AlbumCollectionItem extends com.apple.android.music.model.BaseContentItem {
    public static final java.text.Format RELEASE_YEAR_FORMAT = null;
    private java.lang.String PRE_RELEASE_STRING;
    private int albumMediaType;

    @com.google.gson.annotations.SerializedName("albumType")
    private int albumType;
    private int availableItemCount;

    @com.google.gson.annotations.SerializedName("channelId")
    private java.lang.String channelId;
    private java.lang.String classicalUrl;
    private java.lang.String cloudId;

    @com.google.gson.annotations.SerializedName("expectedReleaseDate")
    private long expectedReleaseDate;

    @com.google.gson.annotations.SerializedName("contentRatingsBySystem")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ExplicitTypeAdapter.class)
    private boolean explicit;
    private long fileSize;

    @com.google.gson.annotations.SerializedName("genreNames")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.GenreNamesTypeAdapter.class)
    private java.lang.String genreName;
    private boolean hasCleanTracks;

    @com.google.gson.annotations.SerializedName("isReleaseCountdownEnabled")
    private boolean isCountdownEnabled;

    @com.google.gson.annotations.SerializedName("isFollowed")
    private boolean isFollowed;

    @com.google.gson.annotations.SerializedName("isPreorder")
    private boolean isPreOrder;

    @com.google.gson.annotations.SerializedName("isPrerelease")
    private boolean isPrerelease;
    private long itemPlayCount;
    private java.util.Date latestItemDateAdded;
    private java.util.Date latestItemDateDownloaded;
    private java.util.Date latestItemDatePlayed;
    private int libraryContainerState;
    private int likeState;
    private java.lang.String nonRepresentativeAlbumTitle;
    private int pinAction;
    private long representativeItemPersistentID;

    @com.google.gson.annotations.SerializedName("shortUrl")
    private java.lang.String shortUrl;
    private java.lang.String subTitle;

    @com.google.gson.annotations.SerializedName("trackCount")
    private int trackCount;
    private int year;

    static {
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy"
            r0.<init>(r1)
            com.apple.android.music.model.AlbumCollectionItem.RELEASE_YEAR_FORMAT = r0
            return
    }

    public AlbumCollectionItem() {
            r1 = this;
            r0 = 3
            r1.<init>(r0)
            r0 = 1
            r1.hasCleanTracks = r0
            r0 = 0
            r1.likeState = r0
            r1.libraryContainerState = r0
            return
    }

    public int getAlbumMediaType() {
            r0 = this;
            int r0 = r0.albumMediaType
            return r0
    }

    public com.apple.android.music.model.AlbumType getAlbumType() {
            r0 = this;
            int r0 = r0.albumType
            com.apple.android.music.model.AlbumType r0 = com.apple.android.music.model.AlbumType.fromInt(r0)
            return r0
    }

    public int getAvailableItemCount() {
            r0 = this;
            int r0 = r0.availableItemCount
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getChannelId() {
            r0 = this;
            java.lang.String r0 = r0.channelId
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

    @Override // com.apple.android.music.model.BaseContentItem
    public java.util.Date getExpectedReleaseDate() {
            r5 = this;
            long r0 = r5.expectedReleaseDate
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Ld
            java.util.Date r5 = super.getExpectedReleaseDate()
            return r5
        Ld:
            java.util.Date r0 = new java.util.Date
            long r1 = r5.expectedReleaseDate
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r3
            r0.<init>(r1)
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getFileSize() {
            r2 = this;
            long r0 = r2.fileSize
            return r0
    }

    public java.lang.String getGenreName() {
            r0 = this;
            java.lang.String r0 = r0.genreName
            return r0
    }

    public long getItemPlayCount() {
            r2 = this;
            long r0 = r2.itemPlayCount
            return r0
    }

    public java.util.Date getLatestItemDateAdded() {
            r0 = this;
            java.util.Date r0 = r0.latestItemDateAdded
            return r0
    }

    public java.util.Date getLatestItemDateDownloaded() {
            r0 = this;
            java.util.Date r0 = r0.latestItemDateDownloaded
            return r0
    }

    public java.util.Date getLatestItemDatePlayed() {
            r0 = this;
            java.util.Date r0 = r0.latestItemDatePlayed
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getLibraryContainerState() {
            r1 = this;
            int r0 = r1.libraryContainerState
            if (r0 != 0) goto L9
            int r1 = super.getLibraryContainerState()
            return r1
        L9:
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getLikeState() {
            r0 = this;
            int r0 = r0.likeState
            return r0
    }

    public java.lang.String getNonRepresentativeAlbumTitle() {
            r0 = this;
            java.lang.String r0 = r0.nonRepresentativeAlbumTitle
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPinAction() {
            r0 = this;
            int r0 = r0.pinAction
            return r0
    }

    public java.util.Date getReleaseDate() {
            r0 = this;
            java.util.Date r0 = r0.releaseDate
            return r0
    }

    public java.lang.String getReleasedYear() {
            r4 = this;
            java.util.Date r0 = r4.releaseDate
            if (r0 == 0) goto L17
            long r0 = r0.getTime()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L17
            java.text.Format r0 = com.apple.android.music.model.AlbumCollectionItem.RELEASE_YEAR_FORMAT
            java.util.Date r4 = r4.releaseDate
            java.lang.String r4 = r0.format(r4)
            return r4
        L17:
            int r0 = r4.year
            java.lang.String r1 = ""
            if (r0 <= 0) goto L2c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            int r4 = r4.year
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
        L2c:
            return r1
    }

    public long getRepresentativeItemPersistentID() {
            r2 = this;
            long r0 = r2.representativeItemPersistentID
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondarySubTitle() {
            r7 = this;
            java.lang.String r0 = super.getSecondarySubTitle()
            if (r0 == 0) goto Lb
            java.lang.String r7 = super.getSecondarySubTitle()
            return r7
        Lb:
            com.apple.android.music.model.Offer r0 = r7.offer
            if (r0 == 0) goto L16
            boolean r0 = r0.isPrerelease
            if (r0 == 0) goto L16
            java.lang.String r7 = r7.PRE_RELEASE_STRING
            return r7
        L16:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r7.genreName
            if (r1 == 0) goto L2a
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L2a
            java.lang.String r1 = r7.genreName
            r0.append(r1)
        L2a:
            java.util.Date r1 = r7.releaseDate
            java.lang.String r2 = " • "
            if (r1 == 0) goto L4f
            long r3 = r1.getTime()
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L4f
            int r1 = r0.length()
            if (r1 <= 0) goto L43
            r0.append(r2)
        L43:
            java.text.Format r1 = com.apple.android.music.model.AlbumCollectionItem.RELEASE_YEAR_FORMAT
            java.util.Date r7 = r7.releaseDate
            java.lang.String r7 = r1.format(r7)
            r0.append(r7)
            goto L61
        L4f:
            int r1 = r7.year
            if (r1 == 0) goto L61
            int r1 = r0.length()
            if (r1 <= 0) goto L5c
            r0.append(r2)
        L5c:
            int r7 = r7.year
            r0.append(r7)
        L61:
            java.lang.String r7 = r0.toString()
            return r7
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortUrl() {
            r1 = this;
            java.lang.String r0 = r1.shortUrl
            if (r0 == 0) goto Ld
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld
            java.lang.String r1 = r1.shortUrl
            return r1
        Ld:
            java.lang.String r1 = r1.url
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r1 = this;
            java.lang.String r0 = r1.subTitle
            if (r0 != 0) goto L7
            java.lang.String r1 = r1.artistName
            return r1
        L7:
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public int getTrackCount() {
            r0 = this;
            int r0 = r0.trackCount
            return r0
    }

    public boolean isCountdownEnabled() {
            r0 = this;
            boolean r0 = r0.isCountdownEnabled
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
            r0 = this;
            boolean r0 = r0.explicit
            return r0
    }

    public boolean isFollowed() {
            r0 = this;
            boolean r0 = r0.isFollowed
            return r0
    }

    public boolean isHasCleanTracks() {
            r0 = this;
            boolean r0 = r0.hasCleanTracks
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlayableContent() {
            r0 = this;
            com.apple.android.music.model.Offer r0 = r0.offer
            boolean r0 = r0.available
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPreOrder() {
            r0 = this;
            boolean r0 = r0.isPreOrder
            return r0
    }

    public boolean isPrerelease() {
            r0 = this;
            boolean r0 = r0.isPrerelease
            return r0
    }

    public void setAlbumMediaType(int r1) {
            r0 = this;
            r0.albumMediaType = r1
            return
    }

    public void setAlbumType(int r1) {
            r0 = this;
            r0.albumType = r1
            return
    }

    public void setAvailable(boolean r1) {
            r0 = this;
            com.apple.android.music.model.Offer r0 = r0.offer
            r0.available = r1
            return
    }

    public void setAvailableItemCount(int r1) {
            r0 = this;
            r0.availableItemCount = r1
            return
    }

    public void setChannelId(java.lang.String r1) {
            r0 = this;
            r0.channelId = r1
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

    public void setContentType(int r1) {
            r0 = this;
            r0.contentType = r1
            return
    }

    public void setCountdownEnabled(boolean r1) {
            r0 = this;
            r0.isCountdownEnabled = r1
            return
    }

    public void setExpectedReleaseDate(long r1) {
            r0 = this;
            r0.expectedReleaseDate = r1
            return
    }

    public void setExplicit(boolean r1) {
            r0 = this;
            r0.explicit = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setFileSize(long r1) {
            r0 = this;
            r0.fileSize = r1
            return
    }

    public void setGenreName(java.lang.String r1) {
            r0 = this;
            r0.genreName = r1
            return
    }

    public void setHasCleanTracks(boolean r1) {
            r0 = this;
            r0.hasCleanTracks = r1
            return
    }

    public void setIsFollowed(boolean r1) {
            r0 = this;
            r0.isFollowed = r1
            return
    }

    public void setItemPlayCount(long r1) {
            r0 = this;
            r0.itemPlayCount = r1
            return
    }

    public void setLatestItemDateAdded(java.util.Date r1) {
            r0 = this;
            r0.latestItemDateAdded = r1
            return
    }

    public void setLatestItemDateDownloaded(java.util.Date r1) {
            r0 = this;
            r0.latestItemDateDownloaded = r1
            return
    }

    public void setLatestItemDatePlayed(java.util.Date r1) {
            r0 = this;
            r0.latestItemDatePlayed = r1
            return
    }

    public void setLibraryContainerState(int r1) {
            r0 = this;
            r0.libraryContainerState = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setLikeState(int r1) {
            r0 = this;
            r0.likeState = r1
            r1 = 0
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setNonRepresentativeAlbumTitle(java.lang.String r1) {
            r0 = this;
            r0.nonRepresentativeAlbumTitle = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setPinAction(int r1) {
            r0 = this;
            r0.pinAction = r1
            return
    }

    public void setPreReleaseString(java.lang.String r1) {
            r0 = this;
            r0.PRE_RELEASE_STRING = r1
            return
    }

    public void setPrerelease(boolean r1) {
            r0 = this;
            r0.isPrerelease = r1
            return
    }

    public void setReleaseDate(java.util.Date r1) {
            r0 = this;
            r0.releaseDate = r1
            r1 = 370(0x172, float:5.18E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setReleaseYear(int r1) {
            r0 = this;
            r0.year = r1
            r1 = 370(0x172, float:5.18E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setRepresentativeItemPersistentID(long r1) {
            r0 = this;
            r0.representativeItemPersistentID = r1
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
            r0.subTitle = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void uniteDataFrom(com.apple.android.music.model.BaseContentItem r2) {
            r1 = this;
            super.uniteDataFrom(r2)
            boolean r0 = r2 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r0 == 0) goto L47
            com.apple.android.music.model.AlbumCollectionItem r2 = (com.apple.android.music.model.AlbumCollectionItem) r2
            java.lang.String r0 = r2.getCloudId()
            if (r0 == 0) goto L16
            java.lang.String r0 = r2.getCloudId()
            r1.setCloudId(r0)
        L16:
            int r0 = r2.getLikeState()
            if (r0 == 0) goto L23
            int r0 = r2.getLikeState()
            r1.setLikeState(r0)
        L23:
            boolean r0 = r1.isStrictLibraryInstance()
            if (r0 != 0) goto L47
            boolean r0 = r2.isInLibrary()
            if (r0 == 0) goto L43
            int r0 = r1.libraryContainerState
            if (r0 != 0) goto L43
            int r0 = r1.trackCount
            int r2 = r2.getItemCount()
            if (r0 != r2) goto L3f
            r2 = 3
            r1.libraryContainerState = r2
            return
        L3f:
            r2 = 2
            r1.libraryContainerState = r2
            return
        L43:
            int r2 = r2.libraryContainerState
            r1.libraryContainerState = r2
        L47:
            return
    }
}
