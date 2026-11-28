.class public interface abstract Lcom/apple/android/music/model/CollectionItemView;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/databinding/h;
.implements Ljava/io/Serializable;
.implements Lcom/apple/android/music/model/ContentTypeAware;


# virtual methods
.method public abstract synthetic addOnPropertyChangedCallback(Landroidx/databinding/h$a;)V
.end method

.method public abstract addSocialProfile(Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract containerCollaboratorStatus()I
.end method

.method public abstract getAllArtworkTokens()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/apple/android/music/model/ArtworkVariantType;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getArtworkBGColor()Ljava/lang/String;
.end method

.method public abstract getArtworkJoeColors()[Ljava/lang/String;
.end method

.method public abstract getArtworkToken()Ljava/lang/String;
.end method

.method public abstract getArtworkVariantsInfo()Lcom/apple/android/music/model/ArtworkVariantsInfo;
.end method

.method public abstract getAssetAdamId()J
.end method

.method public abstract getAudioTraits()I
.end method

.method public abstract getBackgroundColor()I
.end method

.method public abstract getCachedAudioTraits()I
.end method

.method public abstract getCaption()Ljava/lang/String;
.end method

.method public abstract getCollectionId()Ljava/lang/String;
.end method

.method public abstract getCollectionPersistentId()J
.end method

.method public abstract getContentBody1()Ljava/lang/String;
.end method

.method public abstract getContentBody2()Ljava/lang/String;
.end method

.method public abstract getContentBody3()Ljava/lang/String;
.end method

.method public abstract getContentTitle1()Ljava/lang/String;
.end method

.method public abstract getContentTitle2()Ljava/lang/String;
.end method

.method public abstract getContentTitle3()Ljava/lang/String;
.end method

.method public abstract getContentType()I
.end method

.method public abstract getCoverArtworkRecipe()Lcom/apple/android/music/model/CoverArtworkRecipe;
.end method

.method public abstract getCropCode()Ljava/lang/String;
.end method

.method public abstract getDescription()Ljava/lang/String;
.end method

.method public abstract getDownloadedAudioTrait()I
.end method

.method public abstract getFileSize()J
.end method

.method public abstract getFormerIds()[Ljava/lang/String;
.end method

.method public abstract getHasExtraBackgroundColor()Z
.end method

.method public abstract getIconDrawable()Landroid/graphics/drawable/Drawable;
.end method

.method public abstract getId()Ljava/lang/String;
.end method

.method public abstract getImageAspectRatio()F
.end method

.method public abstract getImageUrl()Ljava/lang/String;
.end method

.method public abstract getImageUrl(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;
.end method

.method public abstract getImageUrlCacheKey()Ljava/lang/String;
.end method

.method public abstract getImageUrlCacheKey(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;
.end method

.method public varargs abstract getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;
.end method

.method public abstract getImageUrls()[Ljava/lang/String;
.end method

.method public abstract getIsMasteredForItunes()Z
.end method

.method public abstract getIsMediaKindVideo()Z
.end method

.method public abstract getKind()I
.end method

.method public abstract getLabel()Ljava/lang/String;
.end method

.method public abstract getLibraryContainerState()I
.end method

.method public abstract getLikeState()I
.end method

.method public abstract getMovementName()Ljava/lang/String;
.end method

.method public abstract getMovementNumber()I
.end method

.method public abstract getNameRaw()Ljava/lang/String;
.end method

.method public abstract getParentPersistentId()J
.end method

.method public abstract getPersistentId()J
.end method

.method public abstract getPieceId()Ljava/lang/String;
.end method

.method public abstract getPinAction()I
.end method

.method public abstract getPlaylistItemPersistentId()J
.end method

.method public abstract getPopularity()F
.end method

.method public abstract getPosition()I
.end method

.method public abstract getPositionInPlaylist()I
.end method

.method public abstract getProgress()F
.end method

.method public abstract getReason()Ljava/lang/String;
.end method

.method public abstract getRecommendationId()Ljava/lang/String;
.end method

.method public abstract getReportingAdamId()J
.end method

.method public abstract getRoomUrl()Ljava/lang/String;
.end method

.method public abstract getSearchWeight()I
.end method

.method public abstract getSecondaryImageUrl()Ljava/lang/String;
.end method

.method public abstract getSecondarySubTitle()Ljava/lang/String;
.end method

.method public abstract getSectionName()Ljava/lang/String;
.end method

.method public abstract getSectionTitle()Ljava/lang/String;
.end method

.method public abstract getShortDescription()Ljava/lang/String;
.end method

.method public abstract getShortUrl()Ljava/lang/String;
.end method

.method public abstract getShowWorkAsDisplayName()I
.end method

.method public abstract getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;
.end method

.method public abstract getSocialProfiles()Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getStationProviderName()Ljava/lang/String;
.end method

.method public abstract getSubTitle()Ljava/lang/String;
.end method

.method public abstract getTitle()Ljava/lang/String;
.end method

.method public abstract getUrl()Ljava/lang/String;
.end method

.method public abstract getWorkArtistName()Ljava/lang/String;
.end method

.method public abstract getWorkName()Ljava/lang/String;
.end method

.method public abstract isArtistUploadedContent()Z
.end method

.method public abstract isAvailable()Z
.end method

.method public abstract isCompact()Z
.end method

.method public abstract isDividerVisible()Z
.end method

.method public abstract isDownloaded()Z
.end method

.method public abstract isEditable()Z
.end method

.method public abstract isExplicit()Z
.end method

.method public abstract isFolder()Z
.end method

.method public abstract isFollowing()Z
.end method

.method public abstract isFromCollaborativeContainer()Z
.end method

.method public abstract isGroupedCollection()Z
.end method

.method public abstract isHiddenOnSocialProfile()Z
.end method

.method public abstract isImpressionEnabled()Z
.end method

.method public abstract isInLibrary()Z
.end method

.method public abstract isLinkExternal()Z
.end method

.method public abstract isLoading()Z
.end method

.method public abstract isPinned()Z
.end method

.method public abstract isPlayableContent()Z
.end method

.method public abstract isPlaying()Z
.end method

.method public abstract isPopular()Z
.end method

.method public abstract isPreOrder()Z
.end method

.method public abstract isSharedPlaylist()Z
.end method

.method public abstract isSmart()Z
.end method

.method public abstract isSmartGenius()Z
.end method

.method public abstract reactionCount()J
.end method

.method public abstract synthetic removeOnPropertyChangedCallback(Landroidx/databinding/h$a;)V
.end method

.method public abstract setArtworkBGColor(Ljava/lang/String;)V
.end method

.method public abstract setArtworkJoeColors([Ljava/lang/String;)V
.end method

.method public abstract setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V
.end method

.method public abstract setArtworkToken(Ljava/lang/String;)V
.end method

.method public abstract setArtworkVariantsInfo(Ljava/lang/String;)V
.end method

.method public abstract setAssetAdamId(J)V
.end method

.method public abstract setAudioTraits(I)V
.end method

.method public abstract setBackgroundColor(I)V
.end method

.method public abstract setCachedAudioTraits(I)V
.end method

.method public abstract setContainerCollaboratorStatus(I)V
.end method

.method public abstract setCoverArtworkRecipe(Lcom/apple/android/music/model/CoverArtworkRecipe;)V
.end method

.method public abstract setCropCode(Ljava/lang/String;)V
.end method

.method public abstract setDescription(Ljava/lang/String;)V
.end method

.method public abstract setDividerVisible(Z)V
.end method

.method public abstract setDownloaded(Z)V
.end method

.method public abstract setDownloadedAudioTrait(I)V
.end method

.method public abstract setEditable(Z)V
.end method

.method public abstract setFileSize(J)V
.end method

.method public abstract setFollowing(Z)V
.end method

.method public abstract setFormerIds([Ljava/lang/String;)V
.end method

.method public abstract setHasExtraBackgroundColor(Z)V
.end method

.method public abstract setHiddenOnSocialProfile(Z)V
.end method

.method public abstract setImageUrl(Ljava/lang/String;)V
.end method

.method public abstract setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V
.end method

.method public abstract setImageUrlCacheKey(Ljava/lang/String;)V
.end method

.method public abstract setImageUrlCacheKey(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V
.end method

.method public abstract setImageUrls([Ljava/lang/String;)V
.end method

.method public abstract setImpressionEnabled(Z)V
.end method

.method public abstract setInLibrary(Z)V
.end method

.method public abstract setIsFromCollaborativeContainer(Z)V
.end method

.method public abstract setIsMasteredForItunes(Z)V
.end method

.method public abstract setIsMediaKindVideo(Z)V
.end method

.method public abstract setIsSmartGenius(Z)V
.end method

.method public abstract setMovementName(Ljava/lang/String;)V
.end method

.method public abstract setMovementNumber(I)V
.end method

.method public abstract setPieceId(Ljava/lang/String;)V
.end method

.method public abstract setPlaying(Z)V
.end method

.method public abstract setPlaylistItemPersistentId(J)V
.end method

.method public abstract setPopularity(F)V
.end method

.method public abstract setPosition(I)V
.end method

.method public abstract setPositionInPlaylist(I)V
.end method

.method public abstract setProgress(F)V
.end method

.method public abstract setReactionCount(J)V
.end method

.method public abstract setReason(Ljava/lang/String;)V
.end method

.method public abstract setRecommendationId(Ljava/lang/String;)V
.end method

.method public abstract setReportingAdamId(J)V
.end method

.method public abstract setSearchWeight(I)V
.end method

.method public abstract setSectionName(Ljava/lang/String;)V
.end method

.method public abstract setSectionTitle(Ljava/lang/String;)V
.end method

.method public abstract setSharedPlaylist(Z)V
.end method

.method public abstract setShowWorkAsDisplayName(I)V
.end method

.method public abstract setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V
.end method

.method public abstract setSubTitle(Ljava/lang/String;)V
.end method

.method public abstract setTitle(Ljava/lang/String;)V
.end method

.method public abstract setUrl(Ljava/lang/String;)V
.end method

.method public abstract setWorkArtist(Ljava/lang/String;)V
.end method

.method public abstract setWorkName(Ljava/lang/String;)V
.end method
