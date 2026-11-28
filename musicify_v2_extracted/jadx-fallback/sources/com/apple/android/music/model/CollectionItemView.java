package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface CollectionItemView extends androidx.databinding.h, java.io.Serializable, com.apple.android.music.model.ContentTypeAware {
    @Override // androidx.databinding.h
    /* synthetic */ void addOnPropertyChangedCallback(androidx.databinding.h.a r1);

    void addSocialProfile(com.apple.android.music.model.CollectionItemView r1);

    int containerCollaboratorStatus();

    java.util.Map<com.apple.android.music.model.ArtworkVariantType, java.lang.String> getAllArtworkTokens();

    java.lang.String getArtworkBGColor();

    java.lang.String[] getArtworkJoeColors();

    java.lang.String getArtworkToken();

    com.apple.android.music.model.ArtworkVariantsInfo getArtworkVariantsInfo();

    long getAssetAdamId();

    int getAudioTraits();

    int getBackgroundColor();

    int getCachedAudioTraits();

    java.lang.String getCaption();

    java.lang.String getCollectionId();

    long getCollectionPersistentId();

    java.lang.String getContentBody1();

    java.lang.String getContentBody2();

    java.lang.String getContentBody3();

    java.lang.String getContentTitle1();

    java.lang.String getContentTitle2();

    java.lang.String getContentTitle3();

    int getContentType();

    com.apple.android.music.model.CoverArtworkRecipe getCoverArtworkRecipe();

    java.lang.String getCropCode();

    java.lang.String getDescription();

    int getDownloadedAudioTrait();

    long getFileSize();

    java.lang.String[] getFormerIds();

    boolean getHasExtraBackgroundColor();

    android.graphics.drawable.Drawable getIconDrawable();

    java.lang.String getId();

    float getImageAspectRatio();

    java.lang.String getImageUrl();

    java.lang.String getImageUrl(com.apple.android.music.model.ArtworkVariantType r1);

    java.lang.String getImageUrlCacheKey();

    java.lang.String getImageUrlCacheKey(com.apple.android.music.model.ArtworkVariantType r1);

    java.lang.String getImageUrlWithEditorialType(java.lang.String... r1);

    java.lang.String[] getImageUrls();

    boolean getIsMasteredForItunes();

    boolean getIsMediaKindVideo();

    int getKind();

    java.lang.String getLabel();

    int getLibraryContainerState();

    int getLikeState();

    java.lang.String getMovementName();

    int getMovementNumber();

    java.lang.String getNameRaw();

    long getParentPersistentId();

    long getPersistentId();

    java.lang.String getPieceId();

    int getPinAction();

    long getPlaylistItemPersistentId();

    float getPopularity();

    int getPosition();

    int getPositionInPlaylist();

    float getProgress();

    java.lang.String getReason();

    java.lang.String getRecommendationId();

    long getReportingAdamId();

    java.lang.String getRoomUrl();

    int getSearchWeight();

    java.lang.String getSecondaryImageUrl();

    java.lang.String getSecondarySubTitle();

    java.lang.String getSectionName();

    java.lang.String getSectionTitle();

    java.lang.String getShortDescription();

    java.lang.String getShortUrl();

    int getShowWorkAsDisplayName();

    com.apple.android.music.model.SocialProfileStatus getSocialProfileFollowStatus();

    java.util.Collection<com.apple.android.music.model.CollectionItemView> getSocialProfiles();

    java.lang.String getStationProviderName();

    java.lang.String getSubTitle();

    java.lang.String getTitle();

    java.lang.String getUrl();

    java.lang.String getWorkArtistName();

    java.lang.String getWorkName();

    boolean isArtistUploadedContent();

    boolean isAvailable();

    boolean isCompact();

    boolean isDividerVisible();

    boolean isDownloaded();

    boolean isEditable();

    boolean isExplicit();

    boolean isFolder();

    boolean isFollowing();

    boolean isFromCollaborativeContainer();

    boolean isGroupedCollection();

    boolean isHiddenOnSocialProfile();

    boolean isImpressionEnabled();

    boolean isInLibrary();

    boolean isLinkExternal();

    boolean isLoading();

    boolean isPinned();

    boolean isPlayableContent();

    boolean isPlaying();

    boolean isPopular();

    boolean isPreOrder();

    boolean isSharedPlaylist();

    boolean isSmart();

    boolean isSmartGenius();

    long reactionCount();

    @Override // androidx.databinding.h
    /* synthetic */ void removeOnPropertyChangedCallback(androidx.databinding.h.a r1);

    void setArtworkBGColor(java.lang.String r1);

    void setArtworkJoeColors(java.lang.String[] r1);

    void setArtworkToken(com.apple.android.music.model.ArtworkVariantType r1, java.lang.String r2);

    void setArtworkToken(java.lang.String r1);

    void setArtworkVariantsInfo(java.lang.String r1);

    void setAssetAdamId(long r1);

    void setAudioTraits(int r1);

    void setBackgroundColor(int r1);

    void setCachedAudioTraits(int r1);

    void setContainerCollaboratorStatus(int r1);

    void setCoverArtworkRecipe(com.apple.android.music.model.CoverArtworkRecipe r1);

    void setCropCode(java.lang.String r1);

    void setDescription(java.lang.String r1);

    void setDividerVisible(boolean r1);

    void setDownloaded(boolean r1);

    void setDownloadedAudioTrait(int r1);

    void setEditable(boolean r1);

    void setFileSize(long r1);

    void setFollowing(boolean r1);

    void setFormerIds(java.lang.String[] r1);

    void setHasExtraBackgroundColor(boolean r1);

    void setHiddenOnSocialProfile(boolean r1);

    void setImageUrl(java.lang.String r1);

    void setImageUrl(java.lang.String r1, com.apple.android.music.model.ArtworkVariantType r2);

    void setImageUrlCacheKey(java.lang.String r1);

    void setImageUrlCacheKey(java.lang.String r1, com.apple.android.music.model.ArtworkVariantType r2);

    void setImageUrls(java.lang.String[] r1);

    void setImpressionEnabled(boolean r1);

    void setInLibrary(boolean r1);

    void setIsFromCollaborativeContainer(boolean r1);

    void setIsMasteredForItunes(boolean r1);

    void setIsMediaKindVideo(boolean r1);

    void setIsSmartGenius(boolean r1);

    void setMovementName(java.lang.String r1);

    void setMovementNumber(int r1);

    void setPieceId(java.lang.String r1);

    void setPlaying(boolean r1);

    void setPlaylistItemPersistentId(long r1);

    void setPopularity(float r1);

    void setPosition(int r1);

    void setPositionInPlaylist(int r1);

    void setProgress(float r1);

    void setReactionCount(long r1);

    void setReason(java.lang.String r1);

    void setRecommendationId(java.lang.String r1);

    void setReportingAdamId(long r1);

    void setSearchWeight(int r1);

    void setSectionName(java.lang.String r1);

    void setSectionTitle(java.lang.String r1);

    void setSharedPlaylist(boolean r1);

    void setShowWorkAsDisplayName(int r1);

    void setSocialProfileFollowStatus(com.apple.android.music.model.SocialProfileStatus r1);

    void setSubTitle(java.lang.String r1);

    void setTitle(java.lang.String r1);

    void setUrl(java.lang.String r1);

    void setWorkArtist(java.lang.String r1);

    void setWorkName(java.lang.String r1);
}
