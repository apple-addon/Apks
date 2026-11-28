package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlaylistCollectionItem extends com.apple.android.music.model.BaseContentItem {
    public static java.lang.String EDITORIAL = "editorial";
    public static java.lang.String EXTERNAL = "external";

    @com.google.gson.annotations.SerializedName("artworkTrackIds")
    private java.lang.String[] artworkTrackIds;

    @com.google.gson.annotations.SerializedName("artworkTracks")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ArtworkTracksTypeAdapter.class)
    private transient java.util.Map<java.lang.String, java.lang.String> artworkTracksUrls;
    private int[] availableSortDescriptors;

    @com.google.gson.annotations.SerializedName("children")
    protected java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> children;

    @com.google.gson.annotations.SerializedName("childrenIds")
    java.util.List<java.lang.String> childrenIds;
    private long collaborationInviteExpiry;
    private int collaborationInviteType;
    private java.lang.String collaborationInviteUrl;
    private com.apple.android.music.model.CoverArtworkRecipe coverArtworkRecipe;

    @com.google.gson.annotations.SerializedName("curatorId")
    private java.lang.String curatorId;

    @com.google.gson.annotations.SerializedName("curatorName")
    private java.lang.String curatorName;

    @com.google.gson.annotations.SerializedName("curatorUrl")
    private java.lang.String curatorUrl;

    @com.google.gson.annotations.SerializedName("dateCreated")
    private java.util.Date dateCreated;
    private boolean hasCloudArtwork;

    @com.google.gson.annotations.SerializedName("decorations")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.model.HasTrackBadgesTypeAdapter.class)
    private transient boolean hasTrackBadges;
    private java.lang.String[] imageUrls;

    @com.google.gson.annotations.SerializedName("isChart")
    private boolean isChart;
    private boolean isCollaborative;
    private boolean isCollaborativeInCatalog;
    private boolean isFavoritesPlaylist;
    private boolean isFolder;
    private boolean isOwner;
    private boolean isPartial;

    @com.google.gson.annotations.SerializedName("isPersonalMix")
    private boolean isPersonalMix;

    @com.google.gson.annotations.Expose
    private boolean isPublic;
    private boolean isShared;
    private boolean isSmart;
    private boolean isSmartGenius;

    @com.google.gson.annotations.SerializedName("lastDatePlayed")
    private java.util.Date lastDatePlayed;

    @com.google.gson.annotations.SerializedName("lastModifiedDate")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ReleaseDateTypeAdapter.class)
    private java.util.Date lastModifiedDate;
    private java.lang.String libraryPlaylistId;
    private int likeState;
    private long nonCollaborativeTracksCount;
    private long parentPersistentId;

    @com.google.gson.annotations.SerializedName("personalMixSortKey")
    private java.lang.String personalMixSortKey;
    private int pinAction;

    @com.google.gson.annotations.SerializedName("playlistType")
    private java.lang.String playlistCuratorType;
    private boolean shareable;

    @com.google.gson.annotations.SerializedName("socialProfileId")
    private java.lang.String socialProfileId;
    private int sortDescriptor;
    private int sortOrder;
    private java.lang.String subTitle;
    private boolean subscribed;

    @com.google.gson.annotations.SerializedName("versionHash")
    private java.lang.String versionHash;

    public PlaylistCollectionItem() {
            r1 = this;
            r0 = 4
            r1.<init>(r0)
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.children = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.childrenIds = r0
            r0 = 1
            r1.shareable = r0
            return
    }

    public int[] getAvailableSortDescriptors() {
            r0 = this;
            int[] r0 = r0.availableSortDescriptors
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getChildren() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r0 = r0.children
            return r0
    }

    public java.util.List<java.lang.String> getChildrenIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.childrenIds
            return r0
    }

    public long getCollaborationInviteExpiry() {
            r2 = this;
            long r0 = r2.collaborationInviteExpiry
            return r0
    }

    public int getCollaborationInviteType() {
            r0 = this;
            int r0 = r0.collaborationInviteType
            return r0
    }

    public java.lang.String getCollaborationInviteUrl() {
            r0 = this;
            java.lang.String r0 = r0.collaborationInviteUrl
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public com.apple.android.music.model.CoverArtworkRecipe getCoverArtworkRecipe() {
            r0 = this;
            com.apple.android.music.model.CoverArtworkRecipe r0 = r0.coverArtworkRecipe
            return r0
    }

    public java.lang.String getCuratorId() {
            r0 = this;
            java.lang.String r0 = r0.curatorId
            return r0
    }

    public java.lang.String getCuratorName() {
            r0 = this;
            java.lang.String r0 = r0.curatorName
            return r0
    }

    public java.lang.String getCuratorUrl() {
            r0 = this;
            java.lang.String r0 = r0.curatorUrl
            return r0
    }

    public java.util.Date getDateCreated() {
            r0 = this;
            java.util.Date r0 = r0.dateCreated
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String[] getImageUrls() {
            r7 = this;
            java.lang.String[] r0 = r7.imageUrls
            if (r0 != 0) goto L2a
            java.lang.String[] r0 = r7.artworkTrackIds
            if (r0 == 0) goto L2a
            java.util.Map<java.lang.String, java.lang.String> r1 = r7.artworkTracksUrls
            if (r1 == 0) goto L2a
            int r1 = r0.length
            java.lang.String[] r1 = new java.lang.String[r1]
            r7.imageUrls = r1
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L14:
            if (r2 >= r1) goto L2a
            r4 = r0[r2]
            java.util.Map<java.lang.String, java.lang.String> r5 = r7.artworkTracksUrls
            java.lang.Object r4 = r5.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String[] r5 = r7.imageUrls
            int r6 = r3 + 1
            r5[r3] = r4
            int r2 = r2 + 1
            r3 = r6
            goto L14
        L2a:
            java.lang.String[] r7 = r7.imageUrls
            return r7
    }

    public boolean getIsCollaborativeInCatalog() {
            r0 = this;
            boolean r0 = r0.isCollaborativeInCatalog
            return r0
    }

    public boolean getIsPartial() {
            r0 = this;
            boolean r0 = r0.isPartial
            return r0
    }

    public java.util.Date getLastDatePlayed() {
            r0 = this;
            java.util.Date r0 = r0.lastDatePlayed
            return r0
    }

    public java.util.Date getLastModifiedDate() {
            r0 = this;
            java.util.Date r0 = r0.lastModifiedDate
            return r0
    }

    public java.lang.String getLibraryPlaylistId() {
            r0 = this;
            java.lang.String r0 = r0.libraryPlaylistId
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getLikeState() {
            r0 = this;
            int r0 = r0.likeState
            return r0
    }

    public long getNonCollaborativeTracksCount() {
            r2 = this;
            long r0 = r2.nonCollaborativeTracksCount
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getParentPersistentId() {
            r2 = this;
            long r0 = r2.parentPersistentId
            return r0
    }

    public java.lang.String getPersonalMixSortKey() {
            r0 = this;
            java.lang.String r0 = r0.personalMixSortKey
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPinAction() {
            r0 = this;
            int r0 = r0.pinAction
            return r0
    }

    public java.lang.String getPlaylistCuratorType() {
            r0 = this;
            java.lang.String r0 = r0.playlistCuratorType
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public java.lang.String getSocialProfileId() {
            r0 = this;
            java.lang.String r0 = r0.socialProfileId
            return r0
    }

    public int getSortDescriptor() {
            r0 = this;
            int r0 = r0.sortDescriptor
            return r0
    }

    public int getSortOrder() {
            r0 = this;
            int r0 = r0.sortOrder
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r1 = this;
            java.lang.String r0 = r1.subTitle
            if (r0 != 0) goto L7
            java.lang.String r1 = r1.curatorName
            return r1
        L7:
            return r0
    }

    public java.lang.String getVersionHash() {
            r0 = this;
            java.lang.String r0 = r0.versionHash
            return r0
    }

    public boolean hasTrackBadges() {
            r0 = this;
            boolean r0 = r0.hasTrackBadges
            return r0
    }

    public boolean isChart() {
            r0 = this;
            boolean r0 = r0.isChart
            return r0
    }

    public boolean isCollaborative() {
            r0 = this;
            boolean r0 = r0.isCollaborative
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isFavoritesPlaylist() {
            r0 = this;
            boolean r0 = r0.isFavoritesPlaylist
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isFolder() {
            r0 = this;
            boolean r0 = r0.isFolder
            return r0
    }

    public boolean isHasCloudArtwork() {
            r0 = this;
            boolean r0 = r0.hasCloudArtwork
            return r0
    }

    public boolean isOwner() {
            r0 = this;
            boolean r0 = r0.isOwner
            return r0
    }

    public boolean isPersonalMix() {
            r0 = this;
            boolean r0 = r0.isPersonalMix
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlayableContent() {
            r0 = this;
            r0 = 1
            return r0
    }

    public boolean isPublic() {
            r0 = this;
            boolean r0 = r0.isPublic
            return r0
    }

    public boolean isShareable() {
            r0 = this;
            boolean r0 = r0.shareable
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isSharedPlaylist() {
            r0 = this;
            boolean r0 = r0.isShared
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isSmart() {
            r0 = this;
            boolean r0 = r0.isSmart
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isSmartGenius() {
            r0 = this;
            boolean r0 = r0.isSmartGenius
            return r0
    }

    public boolean isSubscribed() {
            r0 = this;
            boolean r0 = r0.subscribed
            return r0
    }

    public boolean isUserCreatedPlaylist() {
            r1 = this;
            boolean r0 = r1.isSmart
            if (r0 != 0) goto L1c
            boolean r0 = r1.isFolder
            if (r0 != 0) goto L1c
            boolean r0 = r1.isSmartGenius
            if (r0 != 0) goto L1c
            boolean r0 = r1.isOwner
            if (r0 != 0) goto L14
            boolean r0 = r1.isCollaborative
            if (r0 == 0) goto L1c
        L14:
            boolean r1 = r1.isEditable()
            if (r1 == 0) goto L1c
            r1 = 1
            return r1
        L1c:
            r1 = 0
            return r1
    }

    public void setAvailableSortDescriptors(int[] r1) {
            r0 = this;
            r0.availableSortDescriptors = r1
            return
    }

    public void setChart(boolean r1) {
            r0 = this;
            r0.isChart = r1
            return
    }

    public void setChildrenIds(java.util.List<java.lang.String> r1) {
            r0 = this;
            r0.childrenIds = r1
            return
    }

    public void setCollaborationInviteExpiry(long r1) {
            r0 = this;
            r0.collaborationInviteExpiry = r1
            return
    }

    public void setCollaborationInviteType(int r1) {
            r0 = this;
            r0.collaborationInviteType = r1
            return
    }

    public void setCollaborationInviteUrl(java.lang.String r1) {
            r0 = this;
            r0.collaborationInviteUrl = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setCoverArtworkRecipe(com.apple.android.music.model.CoverArtworkRecipe r1) {
            r0 = this;
            r0.coverArtworkRecipe = r1
            return
    }

    public void setCuratorId(java.lang.String r1) {
            r0 = this;
            r0.curatorId = r1
            return
    }

    public void setCuratorName(java.lang.String r1) {
            r0 = this;
            r0.curatorName = r1
            return
    }

    public void setCuratorUrl(java.lang.String r1) {
            r0 = this;
            r0.curatorUrl = r1
            return
    }

    public void setDateCreated(java.util.Date r1) {
            r0 = this;
            r0.dateCreated = r1
            return
    }

    public void setFavoritesPlaylist(boolean r1) {
            r0 = this;
            r0.isFavoritesPlaylist = r1
            return
    }

    public void setHasCloudArtwork(boolean r1) {
            r0 = this;
            r0.hasCloudArtwork = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrls(java.lang.String[] r1) {
            r0 = this;
            r0.imageUrls = r1
            r1 = 191(0xbf, float:2.68E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setIsCollaborative(boolean r1) {
            r0 = this;
            r0.isCollaborative = r1
            return
    }

    public void setIsCollaborativeInCatalog(boolean r1) {
            r0 = this;
            r0.isCollaborativeInCatalog = r1
            return
    }

    public void setIsFolder(boolean r1) {
            r0 = this;
            r0.isFolder = r1
            return
    }

    public void setIsPartial(boolean r1) {
            r0 = this;
            r0.isPartial = r1
            return
    }

    public void setIsPublic(boolean r1) {
            r0 = this;
            r0.isPublic = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setIsSmartGenius(boolean r1) {
            r0 = this;
            r0.isSmartGenius = r1
            return
    }

    public void setLastDatePlayed(java.util.Date r1) {
            r0 = this;
            r0.lastDatePlayed = r1
            return
    }

    public void setLastModifiedDate(java.util.Date r1) {
            r0 = this;
            r0.lastModifiedDate = r1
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

    public void setNonCollaborativeTracksCount(long r1) {
            r0 = this;
            r0.nonCollaborativeTracksCount = r1
            return
    }

    public void setOwner(boolean r1) {
            r0 = this;
            r0.isOwner = r1
            return
    }

    public void setParentPersistentId(long r1) {
            r0 = this;
            r0.parentPersistentId = r1
            return
    }

    public void setPersonalMix(boolean r1) {
            r0 = this;
            r0.isPersonalMix = r1
            return
    }

    public void setPersonalMixSortKey(java.lang.String r1) {
            r0 = this;
            r0.personalMixSortKey = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setPinAction(int r1) {
            r0 = this;
            r0.pinAction = r1
            return
    }

    public void setPlaylistCuratorType(java.lang.String r1) {
            r0 = this;
            r0.playlistCuratorType = r1
            return
    }

    public void setShareable(boolean r1) {
            r0 = this;
            r0.shareable = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSharedPlaylist(boolean r1) {
            r0 = this;
            r0.isShared = r1
            r1 = 378(0x17a, float:5.3E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setSmart(boolean r1) {
            r0 = this;
            r0.isSmart = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setSocialProfileId(java.lang.String r1) {
            r0 = this;
            r0.socialProfileId = r1
            return
    }

    public void setSortDescriptor(int r1) {
            r0 = this;
            r0.sortDescriptor = r1
            return
    }

    public void setSortOrder(int r1) {
            r0 = this;
            r0.sortOrder = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            r0.subTitle = r1
            return
    }

    public void setSubscribed(boolean r1) {
            r0 = this;
            r0.subscribed = r1
            return
    }

    public void setVersionHash(java.lang.String r1) {
            r0 = this;
            r0.versionHash = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void uniteDataFrom(com.apple.android.music.model.BaseContentItem r2) {
            r1 = this;
            super.uniteDataFrom(r2)
            boolean r0 = r2 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r0 == 0) goto L69
            com.apple.android.music.model.PlaylistCollectionItem r2 = (com.apple.android.music.model.PlaylistCollectionItem) r2
            int r0 = r2.getLikeState()
            if (r0 == 0) goto L16
            int r0 = r2.getLikeState()
            r1.setLikeState(r0)
        L16:
            boolean r0 = r2.isOwner()
            if (r0 == 0) goto L23
            boolean r0 = r2.isOwner()
            r1.setOwner(r0)
        L23:
            java.lang.String[] r0 = r2.artworkTrackIds
            if (r0 == 0) goto L29
            r1.artworkTrackIds = r0
        L29:
            java.util.Date r0 = r2.lastModifiedDate
            if (r0 == 0) goto L2f
            r1.lastModifiedDate = r0
        L2f:
            java.lang.String r0 = r2.playlistCuratorType
            if (r0 == 0) goto L35
            r1.playlistCuratorType = r0
        L35:
            java.lang.String r0 = r2.getCuratorUrl()
            if (r0 == 0) goto L41
            java.lang.String r0 = r2.getCuratorUrl()
            r1.curatorUrl = r0
        L41:
            java.lang.String r0 = r2.getPlaylistCuratorType()
            if (r0 == 0) goto L4d
            java.lang.String r0 = r2.getPlaylistCuratorType()
            r1.playlistCuratorType = r0
        L4d:
            boolean r0 = r2.isSubscribed()
            r1.setSubscribed(r0)
            boolean r0 = r2.isShareable()
            r1.setShareable(r0)
            boolean r0 = r2.isSharedPlaylist()
            r1.setSharedPlaylist(r0)
            boolean r2 = r2.isPublic()
            r1.setIsPublic(r2)
        L69:
            return
    }
}
