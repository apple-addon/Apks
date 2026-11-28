package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BaseContentItem extends com.apple.android.music.model.BaseCollectionItemView {
    private static final long serialVersionUID = 1;
    private final java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> allArtworkTokens;
    private final java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> alternateImageUrlCacheKeys;
    private final java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> alternateImageUrls;

    @com.google.gson.annotations.SerializedName("artistId")
    private java.lang.String artistId;

    @com.google.gson.annotations.SerializedName("artistName")
    protected java.lang.String artistName;
    private long artistPersistentId;

    @com.google.gson.annotations.SerializedName(alternate = {"avatarArtwork"}, value = "artwork")
    public com.apple.android.music.model.Artwork artwork;
    private com.apple.android.music.model.ArtworkVariantsInfo artworkVariantsInfo;
    private long assetAdamId;
    protected java.lang.String assetRootDir;
    private java.util.Collection<com.apple.android.music.model.CollectionItemView> associatedSocialProfiles;

    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.AudioTraitsAdapterFactory.class)
    private int audioTraits;
    private int cachedAudioTraits;
    private long collectionPersistentId;
    private int containerCollaboratorStatus;

    @com.google.gson.annotations.SerializedName("kind")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ContentTypeAdapter.class)
    @com.google.gson.annotations.Expose(deserialize = false)
    protected int contentType;

    @com.google.gson.annotations.SerializedName("copyright")
    private java.lang.String copyright;
    private java.lang.String cropCode;
    private java.util.Date dateAdded;
    private java.util.Date dateDownloaded;
    private java.util.Date datePlayed;
    private int downloadedAudioTrait;
    private int downloadedItemCount;

    @com.google.gson.annotations.SerializedName("editorialArtwork")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.EditorialArtworkTypeAdapter.class)
    protected transient p448w2.b<java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.Integer>> editorialImageUrls;
    private int fcKind;

    @com.google.gson.annotations.SerializedName("formerIds")
    private java.lang.String[] formerIds;
    private boolean hasSparkle;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("id")
    protected java.lang.String f45523id;

    @com.google.gson.annotations.SerializedName("imageUrlCacheKey")
    protected java.lang.String imageUrlCacheKey;
    private boolean isDownloaded;
    private boolean isDownloading;
    private boolean isEditable;
    private boolean isFromCollaborativeContainer;
    private boolean isHiddenFromProfile;
    private boolean isInLibrary;
    private boolean isLinkExternal;
    private boolean isLoading;
    private boolean isMasteredForItunes;
    private boolean isStrictLibraryInstance;
    private int itemCount;
    private java.lang.String itemUUID;
    private int libraryItemCount;

    @com.google.gson.annotations.SerializedName("name")
    protected java.lang.String name;
    private boolean needsRepair;

    @com.google.gson.annotations.SerializedName("itunesNotes")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.NotesTypeAdapter.class)
    protected com.apple.android.music.model.Notes notes;

    @com.google.gson.annotations.SerializedName("offers")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.OffersTypeAdapter.class)
    public com.apple.android.music.model.Offer offer;
    private long persistentId;
    private long playCount;
    private long playlistItemPersistentId;
    private int position;
    private int positionInPlaylist;
    private java.lang.String positionUUID;
    private float progress;
    protected java.lang.String radioStationId;
    private long reactionCount;

    @com.google.gson.annotations.SerializedName("releaseDate")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ReleaseDateTypeAdapter.class)
    protected java.util.Date releaseDate;
    private long reportingAdamId;
    private java.lang.String secondarySubTitle;
    private java.lang.String sectionName;
    private java.lang.String sectionTitle;
    private boolean updatedWithLibrary;

    @com.google.gson.annotations.SerializedName("url")
    protected java.lang.String url;

    public BaseContentItem(int r4) {
            r3 = this;
            r3.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.allArtworkTokens = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.alternateImageUrls = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.alternateImageUrlCacheKeys = r0
            com.apple.android.music.model.Offer r0 = new com.apple.android.music.model.Offer
            r0.<init>()
            r3.offer = r0
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.progress = r0
            w2.b r0 = new w2.b
            F.a r1 = new F.a
            r1.<init>()
            F.a r2 = new F.a
            r2.<init>()
            r0.<init>(r1, r2)
            r3.editorialImageUrls = r0
            r0 = 0
            r3.isHiddenFromProfile = r0
            r3.audioTraits = r0
            r0 = 0
            r3.artworkVariantsInfo = r0
            r3.contentType = r4
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void addSocialProfile(com.apple.android.music.model.CollectionItemView r3) {
            r2 = this;
            java.util.Collection<com.apple.android.music.model.CollectionItemView> r0 = r2.associatedSocialProfiles
            if (r0 != 0) goto Lb
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r2.associatedSocialProfiles = r0
        Lb:
            java.util.Collection<com.apple.android.music.model.CollectionItemView> r0 = r2.associatedSocialProfiles
            int r0 = r0.size()
            r1 = 3
            if (r0 > r1) goto L21
            java.util.Collection<com.apple.android.music.model.CollectionItemView> r0 = r2.associatedSocialProfiles
            boolean r0 = r0.contains(r3)
            if (r0 != 0) goto L21
            java.util.Collection<com.apple.android.music.model.CollectionItemView> r2 = r2.associatedSocialProfiles
            r2.add(r3)
        L21:
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int containerCollaboratorStatus() {
            r0 = this;
            int r0 = r0.containerCollaboratorStatus
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> getAllArtworkTokens() {
            r0 = this;
            java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> r0 = r0.allArtworkTokens
            return r0
    }

    public java.lang.String getArtistId() {
            r0 = this;
            java.lang.String r0 = r0.artistId
            return r0
    }

    public java.lang.String getArtistName() {
            r0 = this;
            java.lang.String r0 = r0.artistName
            return r0
    }

    public long getArtistPersistentId() {
            r2 = this;
            long r0 = r2.artistPersistentId
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getArtworkBGColor() {
            r0 = this;
            com.apple.android.music.model.Artwork r0 = r0.artwork
            if (r0 == 0) goto L7
            java.lang.String r0 = r0.bgColor
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String[] getArtworkJoeColors() {
            r0 = this;
            com.apple.android.music.model.Artwork r0 = r0.artwork
            if (r0 == 0) goto L9
            java.lang.String[] r0 = r0.getJoeColors()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getArtworkToken() {
            r1 = this;
            java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> r1 = r1.allArtworkTokens
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public com.apple.android.music.model.ArtworkVariantsInfo getArtworkVariantsInfo() {
            r0 = this;
            com.apple.android.music.model.ArtworkVariantsInfo r0 = r0.artworkVariantsInfo
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getAssetAdamId() {
            r2 = this;
            long r0 = r2.assetAdamId
            return r0
    }

    public java.lang.String getAssetRootDir() {
            r0 = this;
            java.lang.String r0 = r0.assetRootDir
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getAudioTraits() {
            r0 = this;
            int r0 = r0.audioTraits
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getBackgroundColor() {
            r0 = this;
            com.apple.android.music.model.Artwork r0 = r0.artwork
            if (r0 == 0) goto L9
            int r0 = r0.getBgColor()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getCachedAudioTraits() {
            r0 = this;
            int r0 = r0.cachedAudioTraits
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCollectionId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getCollectionPersistentId() {
            r2 = this;
            long r0 = r2.collectionPersistentId
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            int r0 = r0.contentType
            return r0
    }

    public java.lang.String getCopyright() {
            r0 = this;
            java.lang.String r0 = r0.copyright
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCropCode() {
            r0 = this;
            java.lang.String r0 = r0.cropCode
            return r0
    }

    public java.util.Date getDateAdded() {
            r0 = this;
            java.util.Date r0 = r0.dateAdded
            return r0
    }

    public java.util.Date getDateDownloaded() {
            r0 = this;
            java.util.Date r0 = r0.dateDownloaded
            return r0
    }

    public java.util.Date getDatePlayed() {
            r0 = this;
            java.util.Date r0 = r0.datePlayed
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r0 = this;
            com.apple.android.music.model.Notes r0 = r0.notes
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getStandardNotes()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getDownloadedAudioTrait() {
            r0 = this;
            int r0 = r0.downloadedAudioTrait
            return r0
    }

    public int getDownloadedItemCount() {
            r0 = this;
            int r0 = r0.downloadedItemCount
            return r0
    }

    public java.util.Date getExpectedReleaseDate() {
            r0 = this;
            com.apple.android.music.model.Offer r0 = r0.offer
            if (r0 == 0) goto L7
            java.util.Date r0 = r0.expectedReleaseDate
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String[] getFormerIds() {
            r0 = this;
            java.lang.String[] r0 = r0.formerIds
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public android.graphics.drawable.Drawable getIconDrawable() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45523id
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
            r0 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            return r0
    }

    public int getImageBgColorWithEditorialType(java.lang.String... r6) {
            r5 = this;
            int r0 = r6.length
            r1 = 0
            r2 = r1
        L3:
            if (r2 >= r0) goto L29
            r3 = r6[r2]
            w2.b<java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.Integer>> r4 = r5.editorialImageUrls
            if (r4 == 0) goto L26
            F r4 = r4.f80194a
            java.util.Map r4 = (java.util.Map) r4
            boolean r4 = r4.containsKey(r3)
            if (r4 == 0) goto L26
            w2.b<java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.Integer>> r5 = r5.editorialImageUrls
            S r5 = r5.f80195b
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r5 = r5.get(r3)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            return r5
        L26:
            int r2 = r2 + 1
            goto L3
        L29:
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl() {
            r0 = this;
            com.apple.android.music.model.Artwork r0 = r0.artwork
            if (r0 == 0) goto L7
            java.lang.String r0 = r0.url
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl(com.apple.android.music.model.ArtworkVariantType r2) {
            r1 = this;
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            if (r2 != r0) goto L9
            java.lang.String r1 = r1.getImageUrl()
            return r1
        L9:
            java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> r1 = r1.alternateImageUrls
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrlCacheKey() {
            r0 = this;
            java.lang.String r0 = r0.imageUrlCacheKey
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrlCacheKey(com.apple.android.music.model.ArtworkVariantType r2) {
            r1 = this;
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            if (r2 != r0) goto L9
            java.lang.String r1 = r1.getImageUrlCacheKey()
            return r1
        L9:
            java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> r1 = r1.alternateImageUrlCacheKeys
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrlWithEditorialType(java.lang.String... r5) {
            r4 = this;
            int r0 = r5.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L24
            r2 = r5[r1]
            w2.b<java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.Integer>> r3 = r4.editorialImageUrls
            if (r3 == 0) goto L21
            F r3 = r3.f80194a
            java.util.Map r3 = (java.util.Map) r3
            boolean r3 = r3.containsKey(r2)
            if (r3 == 0) goto L21
            w2.b<java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.Integer>> r4 = r4.editorialImageUrls
            F r4 = r4.f80194a
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r4 = r4.get(r2)
            java.lang.String r4 = (java.lang.String) r4
            return r4
        L21:
            int r1 = r1 + 1
            goto L2
        L24:
            java.lang.String r4 = r4.getImageUrl()
            return r4
    }

    public java.lang.String getImageUrlWithExactEditorialType(java.lang.String r2) {
            r1 = this;
            w2.b<java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.Integer>> r0 = r1.editorialImageUrls
            if (r0 == 0) goto L1b
            F r0 = r0.f80194a
            java.util.Map r0 = (java.util.Map) r0
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L1b
            w2.b<java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.Integer>> r1 = r1.editorialImageUrls
            F r1 = r1.f80194a
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            return r1
        L1b:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String[] getImageUrls() {
            r0 = this;
            com.apple.android.music.model.Artwork r0 = r0.artwork
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.url
            if (r0 == 0) goto Ld
            java.lang.String[] r0 = new java.lang.String[]{r0}
            return r0
        Ld:
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean getIsMasteredForItunes() {
            r0 = this;
            boolean r0 = r0.isMasteredForItunes
            return r0
    }

    public int getItemCount() {
            r0 = this;
            int r0 = r0.itemCount
            return r0
    }

    public java.lang.String getItemUUID() {
            r0 = this;
            java.lang.String r0 = r0.itemUUID
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getLabel() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getLibraryContainerState() {
            r0 = this;
            boolean r0 = r0.isInLibrary
            if (r0 == 0) goto L6
            r0 = 3
            return r0
        L6:
            r0 = 1
            return r0
    }

    public int getLibraryItemCount() {
            r0 = this;
            int r0 = r0.libraryItemCount
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getLikeState() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean getNeedsRepair() {
            r0 = this;
            boolean r0 = r0.needsRepair
            return r0
    }

    public com.apple.android.music.model.Notes getNotes() {
            r0 = this;
            com.apple.android.music.model.Notes r0 = r0.notes
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getParentPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem
    public long getPersistentId() {
            r2 = this;
            long r0 = r2.persistentId
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPinAction() {
            r0 = this;
            int r0 = super.getPinAction()
            return r0
    }

    public long getPlayCount() {
            r2 = this;
            long r0 = r2.playCount
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getPlaylistItemPersistentId() {
            r2 = this;
            long r0 = r2.playlistItemPersistentId
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPosition() {
            r0 = this;
            int r0 = r0.position
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPositionInPlaylist() {
            r0 = this;
            int r0 = r0.positionInPlaylist
            return r0
    }

    public java.lang.String getPositionUUID() {
            r0 = this;
            java.lang.String r0 = r0.positionUUID
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getProgress() {
            r0 = this;
            float r0 = r0.progress
            return r0
    }

    public java.lang.String getRadioStationId() {
            r0 = this;
            java.lang.String r0 = r0.radioStationId
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getReportingAdamId() {
            r2 = this;
            long r0 = r2.reportingAdamId
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getRoomUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondarySubTitle() {
            r0 = this;
            java.lang.String r0 = r0.secondarySubTitle
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSectionName() {
            r0 = this;
            java.lang.String r0 = r0.sectionName
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSectionTitle() {
            r0 = this;
            java.lang.String r0 = r0.sectionTitle
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortDescription() {
            r1 = this;
            com.apple.android.music.model.Notes r0 = r1.notes
            if (r0 == 0) goto L9
            java.lang.String r1 = r0.getShortNotes()
            return r1
        L9:
            java.lang.String r1 = r1.getDescription()
            return r1
    }

    public java.lang.String getSocialProfileId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.util.Collection<com.apple.android.music.model.CollectionItemView> getSocialProfiles() {
            r0 = this;
            java.util.Collection<com.apple.android.music.model.CollectionItemView> r0 = r0.associatedSocialProfiles
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public int getTrackCount() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public boolean hasSparkle() {
            r0 = this;
            boolean r0 = r0.hasSparkle
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isAvailable() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isDownloaded() {
            r0 = this;
            boolean r0 = r0.isDownloaded
            return r0
    }

    public boolean isDownloading() {
            r0 = this;
            boolean r0 = r0.isDownloading
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isEditable() {
            r0 = this;
            boolean r0 = r0.isEditable
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isFolder() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isFollowing() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isFromCollaborativeContainer() {
            r0 = this;
            boolean r0 = r0.isFromCollaborativeContainer
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isHiddenOnSocialProfile() {
            r0 = this;
            boolean r0 = r0.isHiddenFromProfile
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isInLibrary() {
            r0 = this;
            boolean r0 = r0.isInLibrary
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isLinkExternal() {
            r0 = this;
            boolean r0 = r0.isLinkExternal
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isLoading() {
            r0 = this;
            boolean r0 = r0.isLoading
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlayableContent() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isSmart() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isStrictLibraryInstance() {
            r0 = this;
            boolean r0 = r0.isStrictLibraryInstance
            return r0
    }

    public boolean isUpdatedWithLibrary() {
            r0 = this;
            boolean r0 = r0.updatedWithLibrary
            return r0
    }

    public void overwriteLibraryDataFrom(com.apple.android.music.model.BaseContentItem r3) {
            r2 = this;
            long r0 = r3.getPersistentId()
            r2.setPersistentId(r0)
            long r0 = r3.getCollectionPersistentId()
            r2.setCollectionPersistentId(r0)
            long r0 = r3.getArtistPersistentId()
            r2.setArtistPersistentId(r0)
            boolean r0 = r3.isInLibrary()
            r2.setInLibrary(r0)
            boolean r0 = r3.isDownloaded()
            r2.setDownloaded(r0)
            boolean r0 = r3.isDownloading()
            r2.setDownloading(r0)
            boolean r0 = r3.isEditable()
            r2.setEditable(r0)
            java.lang.String r3 = r3.f45523id
            r2.setId(r3)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long reactionCount() {
            r2 = this;
            long r0 = r2.reactionCount
            return r0
    }

    public void setArtistId(java.lang.String r1) {
            r0 = this;
            r0.artistId = r1
            return
    }

    public void setArtistName(java.lang.String r1) {
            r0 = this;
            r0.artistName = r1
            return
    }

    public void setArtistPersistentId(long r1) {
            r0 = this;
            r0.artistPersistentId = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setArtworkBGColor(java.lang.String r2) {
            r1 = this;
            com.apple.android.music.model.Artwork r0 = r1.artwork
            if (r0 != 0) goto Lb
            com.apple.android.music.model.Artwork r0 = new com.apple.android.music.model.Artwork
            r0.<init>()
            r1.artwork = r0
        Lb:
            com.apple.android.music.model.Artwork r1 = r1.artwork
            r1.bgColor = r2
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setArtworkJoeColors(java.lang.String[] r1) {
            r0 = this;
            com.apple.android.music.model.Artwork r0 = r0.artwork
            if (r0 == 0) goto L7
            r0.setJoeColors(r1)
        L7:
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setArtworkToken(com.apple.android.music.model.ArtworkVariantType r1, java.lang.String r2) {
            r0 = this;
            java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> r0 = r0.allArtworkTokens
            r0.put(r1, r2)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setArtworkToken(java.lang.String r2) {
            r1 = this;
            if (r2 == 0) goto L9
            java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> r1 = r1.allArtworkTokens
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            r1.put(r0, r2)
        L9:
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setArtworkVariantsInfo(java.lang.String r2) {
            r1 = this;
            if (r2 == 0) goto L10
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L10
            com.apple.android.music.model.ArtworkVariantsInfo$Companion r0 = com.apple.android.music.model.ArtworkVariantsInfo.Companion
            com.apple.android.music.model.ArtworkVariantsInfo r2 = r0.fromJsonString(r2)
            r1.artworkVariantsInfo = r2
        L10:
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setAssetAdamId(long r1) {
            r0 = this;
            r0.assetAdamId = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setAudioTraits(int r1) {
            r0 = this;
            r0.audioTraits = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setCachedAudioTraits(int r1) {
            r0 = this;
            r0.cachedAudioTraits = r1
            return
    }

    public void setCollectionPersistentId(long r1) {
            r0 = this;
            r0.collectionPersistentId = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setContainerCollaboratorStatus(int r1) {
            r0 = this;
            r0.containerCollaboratorStatus = r1
            return
    }

    public void setCopyright(java.lang.String r1) {
            r0 = this;
            r0.copyright = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setCropCode(java.lang.String r1) {
            r0 = this;
            r0.cropCode = r1
            return
    }

    public void setDateAdded(java.util.Date r1) {
            r0 = this;
            r0.dateAdded = r1
            return
    }

    public void setDateDownloaded(java.util.Date r1) {
            r0 = this;
            r0.dateDownloaded = r1
            return
    }

    public void setDatePlayed(java.util.Date r1) {
            r0 = this;
            r0.datePlayed = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDescription(java.lang.String r2) {
            r1 = this;
            com.apple.android.music.model.Notes r0 = r1.notes
            if (r0 != 0) goto Lb
            com.apple.android.music.model.Notes r0 = new com.apple.android.music.model.Notes
            r0.<init>()
            r1.notes = r0
        Lb:
            com.apple.android.music.model.Notes r1 = r1.notes
            r1.setStandardNotes(r2)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDownloaded(boolean r1) {
            r0 = this;
            r0.isDownloaded = r1
            r1 = 117(0x75, float:1.64E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDownloadedAudioTrait(int r1) {
            r0 = this;
            r0.downloadedAudioTrait = r1
            return
    }

    public void setDownloadedItemCount(int r1) {
            r0 = this;
            r0.downloadedItemCount = r1
            return
    }

    public void setDownloading(boolean r1) {
            r0 = this;
            r0.isDownloading = r1
            r1 = 218(0xda, float:3.05E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setEditable(boolean r1) {
            r0 = this;
            r0.isEditable = r1
            r1 = 121(0x79, float:1.7E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setFollowing(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setFormerIds(java.lang.String[] r1) {
            r0 = this;
            r0.formerIds = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setHiddenOnSocialProfile(boolean r1) {
            r0 = this;
            r0.isHiddenFromProfile = r1
            r0.notifyChange()
            return
    }

    public void setId(java.lang.String r1) {
            r0 = this;
            r0.f45523id = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrl(java.lang.String r2) {
            r1 = this;
            com.apple.android.music.model.Artwork r0 = r1.artwork
            if (r0 != 0) goto Lb
            com.apple.android.music.model.Artwork r0 = new com.apple.android.music.model.Artwork
            r0.<init>()
            r1.artwork = r0
        Lb:
            com.apple.android.music.model.Artwork r0 = r1.artwork
            java.lang.String r0 = r0.url
            if (r0 == 0) goto L19
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L18
            goto L19
        L18:
            return
        L19:
            com.apple.android.music.model.Artwork r0 = r1.artwork
            r0.url = r2
            r2 = 190(0xbe, float:2.66E-43)
            r1.notifyPropertyChanged(r2)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrl(java.lang.String r2, com.apple.android.music.model.ArtworkVariantType r3) {
            r1 = this;
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            if (r3 != r0) goto L8
            r1.setImageUrl(r2)
            return
        L8:
            java.lang.String r0 = r1.getImageUrl()
            if (r0 != 0) goto L15
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            if (r3 != r0) goto L15
            r1.setImageUrl(r2)
        L15:
            java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> r1 = r1.alternateImageUrls
            r1.put(r3, r2)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrlCacheKey(java.lang.String r1) {
            r0 = this;
            r0.imageUrlCacheKey = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrlCacheKey(java.lang.String r2, com.apple.android.music.model.ArtworkVariantType r3) {
            r1 = this;
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            if (r3 != r0) goto L8
            r1.setImageUrlCacheKey(r2)
            return
        L8:
            java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> r1 = r1.alternateImageUrlCacheKeys
            r1.put(r3, r2)
            return
    }

    public void setImageUrlWithEditorialType(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            if (r2 == 0) goto Lb
            w2.b<java.util.Map<java.lang.String, java.lang.String>, java.util.Map<java.lang.String, java.lang.Integer>> r0 = r0.editorialImageUrls
            F r0 = r0.f80194a
            java.util.Map r0 = (java.util.Map) r0
            r0.put(r1, r2)
        Lb:
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setInLibrary(boolean r1) {
            r0 = this;
            r0.isInLibrary = r1
            r1 = 195(0xc3, float:2.73E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setIsFromCollaborativeContainer(boolean r1) {
            r0 = this;
            r0.isFromCollaborativeContainer = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setIsMasteredForItunes(boolean r1) {
            r0 = this;
            r0.isMasteredForItunes = r1
            return
    }

    public void setItemCount(int r1) {
            r0 = this;
            r0.itemCount = r1
            return
    }

    public void setItemUUID(java.lang.String r1) {
            r0 = this;
            r0.itemUUID = r1
            return
    }

    public void setLibraryItemCount(int r1) {
            r0 = this;
            r0.libraryItemCount = r1
            return
    }

    public void setLikeState(int r1) {
            r0 = this;
            return
    }

    public void setLinkExternal(boolean r1) {
            r0 = this;
            r0.isLinkExternal = r1
            return
    }

    public void setLoading(boolean r1) {
            r0 = this;
            r0.isLoading = r1
            r1 = 277(0x115, float:3.88E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setNeedsRepair(boolean r1) {
            r0 = this;
            r0.needsRepair = r1
            return
    }

    public void setNotes(com.apple.android.music.model.Notes r1) {
            r0 = this;
            r0.notes = r1
            return
    }

    public void setPersistentId(long r1) {
            r0 = this;
            r0.persistentId = r1
            return
    }

    public void setPinAction(int r1) {
            r0 = this;
            return
    }

    public void setPlayCount(long r1) {
            r0 = this;
            r0.playCount = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setPlaylistItemPersistentId(long r1) {
            r0 = this;
            r0.playlistItemPersistentId = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setPosition(int r1) {
            r0 = this;
            r0.position = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setPositionInPlaylist(int r1) {
            r0 = this;
            r0.positionInPlaylist = r1
            return
    }

    public void setPositionUUID(java.lang.String r1) {
            r0 = this;
            r0.positionUUID = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setProgress(float r1) {
            r0 = this;
            r0.progress = r1
            r1 = 343(0x157, float:4.8E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setRadioStationId(java.lang.String r1) {
            r0 = this;
            r0.radioStationId = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setReactionCount(long r1) {
            r0 = this;
            r0.reactionCount = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setReportingAdamId(long r1) {
            r0 = this;
            r0.reportingAdamId = r1
            return
    }

    public void setSecondarySubTitle(java.lang.String r1) {
            r0 = this;
            r0.secondarySubTitle = r1
            r1 = 370(0x172, float:5.18E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSectionName(java.lang.String r1) {
            r0 = this;
            r0.sectionName = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSectionTitle(java.lang.String r1) {
            r0 = this;
            r0.sectionTitle = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSocialProfileFollowStatus(com.apple.android.music.model.SocialProfileStatus r1) {
            r0 = this;
            return
    }

    public void setSocialProfileId(java.lang.String r1) {
            r0 = this;
            return
    }

    public void setSparkle(boolean r1) {
            r0 = this;
            r0.hasSparkle = r1
            return
    }

    public void setStrictLibraryInstance(boolean r1) {
            r0 = this;
            r0.isStrictLibraryInstance = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }

    public void setUpdatedWithLibrary(boolean r1) {
            r0 = this;
            r0.updatedWithLibrary = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }

    public void uniteDataFrom(com.apple.android.music.model.BaseContentItem r5) {
            r4 = this;
            long r0 = r5.getPersistentId()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L11
            long r0 = r5.getPersistentId()
            r4.setPersistentId(r0)
        L11:
            long r0 = r5.getCollectionPersistentId()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L20
            long r0 = r5.getCollectionPersistentId()
            r4.setCollectionPersistentId(r0)
        L20:
            long r0 = r5.getArtistPersistentId()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L2f
            long r0 = r5.getArtistPersistentId()
            r4.setArtistPersistentId(r0)
        L2f:
            boolean r0 = r5.isInLibrary()
            if (r0 == 0) goto L3c
            boolean r0 = r5.isInLibrary()
            r4.setInLibrary(r0)
        L3c:
            boolean r0 = r5.isDownloaded()
            if (r0 == 0) goto L49
            boolean r0 = r5.isDownloaded()
            r4.setDownloaded(r0)
        L49:
            boolean r0 = r5.isDownloading()
            if (r0 == 0) goto L56
            boolean r0 = r5.isDownloading()
            r4.setDownloading(r0)
        L56:
            boolean r0 = r5.isEditable()
            if (r0 == 0) goto L63
            boolean r0 = r5.isEditable()
            r4.setEditable(r0)
        L63:
            java.lang.String r0 = r5.f45523id
            if (r0 == 0) goto L6a
            r4.setId(r0)
        L6a:
            java.lang.String r0 = r5.url
            if (r0 == 0) goto L71
            r4.setUrl(r0)
        L71:
            boolean r0 = r5.isImpressionEnabled()
            if (r0 == 0) goto L7e
            boolean r0 = r5.isImpressionEnabled()
            r4.setImpressionEnabled(r0)
        L7e:
            java.lang.String r0 = r5.getSocialProfileId()
            if (r0 == 0) goto L8b
            java.lang.String r0 = r5.getSocialProfileId()
            r4.setSocialProfileId(r0)
        L8b:
            com.apple.android.music.model.Notes r0 = r5.getNotes()
            if (r0 == 0) goto L98
            com.apple.android.music.model.Notes r0 = r5.getNotes()
            r4.setNotes(r0)
        L98:
            boolean r0 = r5.isSharedPlaylist()
            r4.setSharedPlaylist(r0)
            int r5 = r5.getPinAction()
            r4.setPinAction(r5)
            return
    }
}
