package com.apple.android.music.model;

import android.graphics.drawable.Drawable;
import androidx.databinding.C8872a;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BaseCollectionItemView extends C8872a implements CollectionItemView, Cloneable {
    private String nameRaw;
    private int searchWeight;
    private boolean impressionEnabled = true;
    private String recommendationId = null;

    @Override // com.apple.android.music.model.CollectionItemView
    public int containerCollaboratorStatus() {
        return 0;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public Map<ArtworkVariantType, String> getAllArtworkTokens() {
        return Collections.EMPTY_MAP;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getArtworkBGColor() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String[] getArtworkJoeColors() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getArtworkToken() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public ArtworkVariantsInfo getArtworkVariantsInfo() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getAssetAdamId() {
        return 0L;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getAudioTraits() {
        return 0;
    }

    public int getBackgroundColor() {
        return 0;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getCachedAudioTraits() {
        return 0;
    }

    public String getCaption() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getCollectionId() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getCollectionPersistentId() {
        return 0L;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getContentBody1() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getContentBody2() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getContentBody3() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getContentTitle1() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getContentTitle2() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getContentTitle3() {
        return null;
    }

    public int getContentType() {
        return 0;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public CoverArtworkRecipe getCoverArtworkRecipe() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getCropCode() {
        return null;
    }

    public String getDescription() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getDownloadedAudioTrait() {
        return 0;
    }

    public long getFileSize() {
        return 0L;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String[] getFormerIds() {
        return new String[0];
    }

    public boolean getHasExtraBackgroundColor() {
        return false;
    }

    public Drawable getIconDrawable() {
        return null;
    }

    public String getId() {
        return null;
    }

    public float getImageAspectRatio() {
        return 0.0f;
    }

    public String getImageUrl() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getImageUrlCacheKey() {
        return null;
    }

    public String getImageUrlWithEditorialType(String... strArr) {
        return null;
    }

    public String[] getImageUrls() {
        return new String[0];
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean getIsMasteredForItunes() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean getIsMediaKindVideo() {
        return false;
    }

    public int getKind() {
        return 0;
    }

    public String getLabel() {
        return null;
    }

    public int getLibraryContainerState() {
        return 0;
    }

    public int getLikeState() {
        return 0;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getMovementName() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getMovementNumber() {
        return 0;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getNameRaw() {
        return this.nameRaw;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getParentPersistentId() {
        return 0L;
    }

    public long getPersistentId() {
        return 0L;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getPieceId() {
        return null;
    }

    public int getPinAction() {
        return 0;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getPlaylistItemPersistentId() {
        return 0L;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public float getPopularity() {
        return 0.0f;
    }

    public int getPosition() {
        return 0;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getPositionInPlaylist() {
        return 0;
    }

    public float getProgress() {
        return -1.0f;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getReason() {
        return null;
    }

    public String getRecommendationId() {
        return this.recommendationId;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getReportingAdamId() {
        return 0L;
    }

    public String getRoomUrl() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getSearchWeight() {
        return this.searchWeight;
    }

    public String getSecondaryImageUrl() {
        return null;
    }

    public String getSecondarySubTitle() {
        return null;
    }

    public String getSectionName() {
        return null;
    }

    public String getSectionTitle() {
        return null;
    }

    public String getShortDescription() {
        return getDescription();
    }

    public String getShortUrl() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getShowWorkAsDisplayName() {
        return 0;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public SocialProfileStatus getSocialProfileFollowStatus() {
        return SocialProfileStatus.PROFILE_NONE;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public Collection<CollectionItemView> getSocialProfiles() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getStationProviderName() {
        return null;
    }

    public String getSubTitle() {
        return null;
    }

    public String getTitle() {
        return null;
    }

    public String getUrl() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getWorkArtistName() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getWorkName() {
        return null;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isArtistUploadedContent() {
        return false;
    }

    public boolean isAvailable() {
        return true;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isCompact() {
        return false;
    }

    public boolean isDividerVisible() {
        return true;
    }

    public boolean isDownloaded() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isEditable() {
        return false;
    }

    public boolean isExplicit() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isFolder() {
        return false;
    }

    public boolean isFollowing() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isFromCollaborativeContainer() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isGroupedCollection() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isHiddenOnSocialProfile() {
        return false;
    }

    public boolean isImpressionEnabled() {
        return this.impressionEnabled;
    }

    public boolean isInLibrary() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isLinkExternal() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isLoading() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPinned() {
        return getPinAction() != 0;
    }

    public boolean isPlayableContent() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPlaying() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPopular() {
        return false;
    }

    public boolean isPreOrder() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isSharedPlaylist() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isSmart() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isSmartGenius() {
        return false;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long reactionCount() {
        return 0L;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkToken(ArtworkVariantType artworkVariantType, String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrl(String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrlCacheKey(String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImpressionEnabled(boolean z10) {
        this.impressionEnabled = z10;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setRecommendationId(String str) {
        this.recommendationId = str;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSearchWeight(int i10) {
        this.searchWeight = i10;
    }

    public String toString() {
        return super.toString();
    }

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CollectionItemView mo32323clone() {
        try {
            return (CollectionItemView) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getImageUrl(ArtworkVariantType artworkVariantType) {
        return "";
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getImageUrlCacheKey(ArtworkVariantType artworkVariantType) {
        return "";
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkToken(String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrl(String str, ArtworkVariantType artworkVariantType) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrlCacheKey(String str, ArtworkVariantType artworkVariantType) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void addSocialProfile(CollectionItemView collectionItemView) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkBGColor(String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkJoeColors(String[] strArr) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkVariantsInfo(String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setAssetAdamId(long j10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setAudioTraits(int i10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setBackgroundColor(int i10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setCachedAudioTraits(int i10) {
    }

    public void setCaption(String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setContainerCollaboratorStatus(int i10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setCoverArtworkRecipe(CoverArtworkRecipe coverArtworkRecipe) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setCropCode(String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setDescription(String str) {
    }

    public void setDividerVisible(boolean z10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setDownloaded(boolean z10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setDownloadedAudioTrait(int i10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setEditable(boolean z10) {
    }

    public void setFileSize(long j10) {
    }

    public void setFollowing(boolean z10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setFormerIds(String[] strArr) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setHasExtraBackgroundColor(boolean z10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setHiddenOnSocialProfile(boolean z10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrls(String[] strArr) {
    }

    public void setInLibrary(boolean z10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsFromCollaborativeContainer(boolean z10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsMasteredForItunes(boolean z10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsMediaKindVideo(boolean z10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsSmartGenius(boolean z10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setMovementName(String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setMovementNumber(int i10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPieceId(String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPlaying(boolean z10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPlaylistItemPersistentId(long j10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPopularity(float f10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPosition(int i10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPositionInPlaylist(int i10) {
    }

    public void setProgress(float f10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setReactionCount(long j10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setReason(String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setReportingAdamId(long j10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSectionName(String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSectionTitle(String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSharedPlaylist(boolean z10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setShowWorkAsDisplayName(int i10) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSocialProfileFollowStatus(SocialProfileStatus socialProfileStatus) {
    }

    public void setSubTitle(String str) {
    }

    public void setTitle(String str) {
    }

    public void setUrl(String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setWorkArtist(String str) {
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setWorkName(String str) {
    }
}
