package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BaseCollectionItemView extends androidx.databinding.a implements com.apple.android.music.model.CollectionItemView, java.lang.Cloneable {
    private boolean impressionEnabled;
    private java.lang.String nameRaw;
    private java.lang.String recommendationId;
    private int searchWeight;

    public BaseCollectionItemView() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.impressionEnabled = r0
            r0 = 0
            r1.recommendationId = r0
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void addSocialProfile(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            return
    }

    public com.apple.android.music.model.CollectionItemView clone() {
            r0 = this;
            java.lang.Object r0 = super.clone()     // Catch: java.lang.CloneNotSupportedException -> L7
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0     // Catch: java.lang.CloneNotSupportedException -> L7
            return r0
        L7:
            r0 = 0
            return r0
    }

    /* JADX INFO: renamed from: clone */
    public /* bridge */ /* synthetic */ java.lang.Object mo18clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.clone()
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int containerCollaboratorStatus() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> getAllArtworkTokens() {
            r0 = this;
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getArtworkBGColor() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String[] getArtworkJoeColors() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getArtworkToken() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public com.apple.android.music.model.ArtworkVariantsInfo getArtworkVariantsInfo() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getAssetAdamId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getAudioTraits() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int getBackgroundColor() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getCachedAudioTraits() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getCaption() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getCollectionId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getCollectionPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getContentBody1() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getContentBody2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getContentBody3() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getContentTitle1() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getContentTitle2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getContentTitle3() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int getContentType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public com.apple.android.music.model.CoverArtworkRecipe getCoverArtworkRecipe() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getCropCode() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getDescription() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getDownloadedAudioTrait() {
            r0 = this;
            r0 = 0
            return r0
    }

    public long getFileSize() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String[] getFormerIds() {
            r0 = this;
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            return r0
    }

    public boolean getHasExtraBackgroundColor() {
            r0 = this;
            r0 = 0
            return r0
    }

    public android.graphics.drawable.Drawable getIconDrawable() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getId() {
            r0 = this;
            r0 = 0
            return r0
    }

    public float getImageAspectRatio() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getImageUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl(com.apple.android.music.model.ArtworkVariantType r1) {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrlCacheKey() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrlCacheKey(com.apple.android.music.model.ArtworkVariantType r1) {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    public java.lang.String getImageUrlWithEditorialType(java.lang.String... r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String[] getImageUrls() {
            r0 = this;
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean getIsMasteredForItunes() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean getIsMediaKindVideo() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int getKind() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getLabel() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int getLibraryContainerState() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int getLikeState() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getMovementName() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getMovementNumber() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getNameRaw() {
            r0 = this;
            java.lang.String r0 = r0.nameRaw
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getParentPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    public long getPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getPieceId() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int getPinAction() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getPlaylistItemPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public float getPopularity() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int getPosition() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getPositionInPlaylist() {
            r0 = this;
            r0 = 0
            return r0
    }

    public float getProgress() {
            r0 = this;
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getReason() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getRecommendationId() {
            r0 = this;
            java.lang.String r0 = r0.recommendationId
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getReportingAdamId() {
            r2 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getRoomUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getSearchWeight() {
            r0 = this;
            int r0 = r0.searchWeight
            return r0
    }

    public java.lang.String getSecondaryImageUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getSecondarySubTitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getSectionName() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getSectionTitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getShortDescription() {
            r0 = this;
            java.lang.String r0 = r0.getDescription()
            return r0
    }

    public java.lang.String getShortUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getShowWorkAsDisplayName() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public com.apple.android.music.model.SocialProfileStatus getSocialProfileFollowStatus() {
            r0 = this;
            com.apple.android.music.model.SocialProfileStatus r0 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.util.Collection<com.apple.android.music.model.CollectionItemView> getSocialProfiles() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getStationProviderName() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getSubTitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getTitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getWorkArtistName() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public java.lang.String getWorkName() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isArtistUploadedContent() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isAvailable() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isCompact() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isDividerVisible() {
            r0 = this;
            r0 = 1
            return r0
    }

    public boolean isDownloaded() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isEditable() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isExplicit() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isFolder() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isFollowing() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isFromCollaborativeContainer() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isGroupedCollection() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isHiddenOnSocialProfile() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isImpressionEnabled() {
            r0 = this;
            boolean r0 = r0.impressionEnabled
            return r0
    }

    public boolean isInLibrary() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isLinkExternal() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isLoading() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPinned() {
            r0 = this;
            int r0 = r0.getPinAction()
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public boolean isPlayableContent() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPlaying() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPopular() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isPreOrder() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isSharedPlaylist() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isSmart() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isSmartGenius() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long reactionCount() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkBGColor(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkJoeColors(java.lang.String[] r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkToken(com.apple.android.music.model.ArtworkVariantType r1, java.lang.String r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkToken(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkVariantsInfo(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setAssetAdamId(long r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setAudioTraits(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setBackgroundColor(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setCachedAudioTraits(int r1) {
            r0 = this;
            return
    }

    public void setCaption(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setContainerCollaboratorStatus(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setCoverArtworkRecipe(com.apple.android.music.model.CoverArtworkRecipe r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setCropCode(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setDescription(java.lang.String r1) {
            r0 = this;
            return
    }

    public void setDividerVisible(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setDownloaded(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setDownloadedAudioTrait(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setEditable(boolean r1) {
            r0 = this;
            return
    }

    public void setFileSize(long r1) {
            r0 = this;
            return
    }

    public void setFollowing(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setFormerIds(java.lang.String[] r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setHasExtraBackgroundColor(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setHiddenOnSocialProfile(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrl(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrl(java.lang.String r1, com.apple.android.music.model.ArtworkVariantType r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrlCacheKey(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrlCacheKey(java.lang.String r1, com.apple.android.music.model.ArtworkVariantType r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrls(java.lang.String[] r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImpressionEnabled(boolean r1) {
            r0 = this;
            r0.impressionEnabled = r1
            return
    }

    public void setInLibrary(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsFromCollaborativeContainer(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsMasteredForItunes(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsMediaKindVideo(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsSmartGenius(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setMovementName(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setMovementNumber(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPieceId(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPlaying(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPlaylistItemPersistentId(long r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPopularity(float r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPosition(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPositionInPlaylist(int r1) {
            r0 = this;
            return
    }

    public void setProgress(float r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setReactionCount(long r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setReason(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setRecommendationId(java.lang.String r1) {
            r0 = this;
            r0.recommendationId = r1
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setReportingAdamId(long r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSearchWeight(int r1) {
            r0 = this;
            r0.searchWeight = r1
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSectionName(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSectionTitle(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSharedPlaylist(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setShowWorkAsDisplayName(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSocialProfileFollowStatus(com.apple.android.music.model.SocialProfileStatus r1) {
            r0 = this;
            return
    }

    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            return
    }

    public void setTitle(java.lang.String r1) {
            r0 = this;
            return
    }

    public void setUrl(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setWorkArtist(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setWorkName(java.lang.String r1) {
            r0 = this;
            return
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = super.toString()
            return r0
    }
}
