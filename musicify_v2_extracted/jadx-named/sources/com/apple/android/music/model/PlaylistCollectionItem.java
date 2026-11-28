package com.apple.android.music.model;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.typeadapter.ArtworkTracksTypeAdapter;
import com.apple.android.music.typeadapter.ReleaseDateTypeAdapter;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlaylistCollectionItem extends BaseContentItem {
    public static String EDITORIAL = "editorial";
    public static String EXTERNAL = "external";

    @SerializedName("artworkTrackIds")
    private String[] artworkTrackIds;

    @SerializedName("artworkTracks")
    @JsonAdapter(ArtworkTracksTypeAdapter.class)
    private transient Map<String, String> artworkTracksUrls;
    private int[] availableSortDescriptors;

    @SerializedName("children")
    protected Map<String, CollectionItemView> children;

    @SerializedName("childrenIds")
    List<String> childrenIds;
    private long collaborationInviteExpiry;
    private int collaborationInviteType;
    private String collaborationInviteUrl;
    private CoverArtworkRecipe coverArtworkRecipe;

    @SerializedName("curatorId")
    private String curatorId;

    @SerializedName("curatorName")
    private String curatorName;

    @SerializedName("curatorUrl")
    private String curatorUrl;

    @SerializedName("dateCreated")
    private Date dateCreated;
    private boolean hasCloudArtwork;

    @SerializedName("decorations")
    @JsonAdapter(HasTrackBadgesTypeAdapter.class)
    private transient boolean hasTrackBadges;
    private String[] imageUrls;

    @SerializedName("isChart")
    private boolean isChart;
    private boolean isCollaborative;
    private boolean isCollaborativeInCatalog;
    private boolean isFavoritesPlaylist;
    private boolean isFolder;
    private boolean isOwner;
    private boolean isPartial;

    @SerializedName("isPersonalMix")
    private boolean isPersonalMix;

    @Expose
    private boolean isPublic;
    private boolean isShared;
    private boolean isSmart;
    private boolean isSmartGenius;

    @SerializedName("lastDatePlayed")
    private Date lastDatePlayed;

    @SerializedName("lastModifiedDate")
    @JsonAdapter(ReleaseDateTypeAdapter.class)
    private Date lastModifiedDate;
    private String libraryPlaylistId;
    private int likeState;
    private long nonCollaborativeTracksCount;
    private long parentPersistentId;

    @SerializedName("personalMixSortKey")
    private String personalMixSortKey;
    private int pinAction;

    @SerializedName("playlistType")
    private String playlistCuratorType;
    private boolean shareable;

    @SerializedName("socialProfileId")
    private String socialProfileId;
    private int sortDescriptor;
    private int sortOrder;
    private String subTitle;
    private boolean subscribed;

    @SerializedName("versionHash")
    private String versionHash;

    public PlaylistCollectionItem() {
        super(4);
        this.children = Collections.EMPTY_MAP;
        this.childrenIds = Collections.EMPTY_LIST;
        this.shareable = true;
    }

    public int[] getAvailableSortDescriptors() {
        return this.availableSortDescriptors;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getCaption() {
        return null;
    }

    public Map<String, CollectionItemView> getChildren() {
        return this.children;
    }

    public List<String> getChildrenIds() {
        return this.childrenIds;
    }

    public long getCollaborationInviteExpiry() {
        return this.collaborationInviteExpiry;
    }

    public int getCollaborationInviteType() {
        return this.collaborationInviteType;
    }

    public String getCollaborationInviteUrl() {
        return this.collaborationInviteUrl;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public CoverArtworkRecipe getCoverArtworkRecipe() {
        return this.coverArtworkRecipe;
    }

    public String getCuratorId() {
        return this.curatorId;
    }

    public String getCuratorName() {
        return this.curatorName;
    }

    public String getCuratorUrl() {
        return this.curatorUrl;
    }

    public Date getDateCreated() {
        return this.dateCreated;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String[] getImageUrls() {
        String[] strArr;
        if (this.imageUrls == null && (strArr = this.artworkTrackIds) != null && this.artworkTracksUrls != null) {
            this.imageUrls = new String[strArr.length];
            int length = strArr.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                this.imageUrls[i11] = this.artworkTracksUrls.get(strArr[i10]);
                i10++;
                i11++;
            }
        }
        return this.imageUrls;
    }

    public boolean getIsCollaborativeInCatalog() {
        return this.isCollaborativeInCatalog;
    }

    public boolean getIsPartial() {
        return this.isPartial;
    }

    public Date getLastDatePlayed() {
        return this.lastDatePlayed;
    }

    public Date getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public String getLibraryPlaylistId() {
        return this.libraryPlaylistId;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getLikeState() {
        return this.likeState;
    }

    public long getNonCollaborativeTracksCount() {
        return this.nonCollaborativeTracksCount;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getParentPersistentId() {
        return this.parentPersistentId;
    }

    public String getPersonalMixSortKey() {
        return this.personalMixSortKey;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPinAction() {
        return this.pinAction;
    }

    public String getPlaylistCuratorType() {
        return this.playlistCuratorType;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getShortUrl() {
        return this.url;
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public String getSocialProfileId() {
        return this.socialProfileId;
    }

    public int getSortDescriptor() {
        return this.sortDescriptor;
    }

    public int getSortOrder() {
        return this.sortOrder;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSubTitle() {
        String str = this.subTitle;
        return str == null ? this.curatorName : str;
    }

    public String getVersionHash() {
        return this.versionHash;
    }

    public boolean hasTrackBadges() {
        return this.hasTrackBadges;
    }

    public boolean isChart() {
        return this.isChart;
    }

    public boolean isCollaborative() {
        return this.isCollaborative;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
        return false;
    }

    public boolean isFavoritesPlaylist() {
        return this.isFavoritesPlaylist;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isFolder() {
        return this.isFolder;
    }

    public boolean isHasCloudArtwork() {
        return this.hasCloudArtwork;
    }

    public boolean isOwner() {
        return this.isOwner;
    }

    public boolean isPersonalMix() {
        return this.isPersonalMix;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlayableContent() {
        return true;
    }

    public boolean isPublic() {
        return this.isPublic;
    }

    public boolean isShareable() {
        return this.shareable;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isSharedPlaylist() {
        return this.isShared;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isSmart() {
        return this.isSmart;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isSmartGenius() {
        return this.isSmartGenius;
    }

    public boolean isSubscribed() {
        return this.subscribed;
    }

    public boolean isUserCreatedPlaylist() {
        if (this.isSmart || this.isFolder || this.isSmartGenius) {
            return false;
        }
        return (this.isOwner || this.isCollaborative) && isEditable();
    }

    public void setAvailableSortDescriptors(int[] iArr) {
        this.availableSortDescriptors = iArr;
    }

    public void setChart(boolean z10) {
        this.isChart = z10;
    }

    public void setChildrenIds(List<String> list) {
        this.childrenIds = list;
    }

    public void setCollaborationInviteExpiry(long j10) {
        this.collaborationInviteExpiry = j10;
    }

    public void setCollaborationInviteType(int i10) {
        this.collaborationInviteType = i10;
    }

    public void setCollaborationInviteUrl(String str) {
        this.collaborationInviteUrl = str;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setCoverArtworkRecipe(CoverArtworkRecipe coverArtworkRecipe) {
        this.coverArtworkRecipe = coverArtworkRecipe;
    }

    public void setCuratorId(String str) {
        this.curatorId = str;
    }

    public void setCuratorName(String str) {
        this.curatorName = str;
    }

    public void setCuratorUrl(String str) {
        this.curatorUrl = str;
    }

    public void setDateCreated(Date date) {
        this.dateCreated = date;
    }

    public void setFavoritesPlaylist(boolean z10) {
        this.isFavoritesPlaylist = z10;
    }

    public void setHasCloudArtwork(boolean z10) {
        this.hasCloudArtwork = z10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrls(String[] strArr) {
        this.imageUrls = strArr;
        notifyPropertyChanged(C13449BR.imageUrls);
    }

    public void setIsCollaborative(boolean z10) {
        this.isCollaborative = z10;
    }

    public void setIsCollaborativeInCatalog(boolean z10) {
        this.isCollaborativeInCatalog = z10;
    }

    public void setIsFolder(boolean z10) {
        this.isFolder = z10;
    }

    public void setIsPartial(boolean z10) {
        this.isPartial = z10;
    }

    public void setIsPublic(boolean z10) {
        this.isPublic = z10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setIsSmartGenius(boolean z10) {
        this.isSmartGenius = z10;
    }

    public void setLastDatePlayed(Date date) {
        this.lastDatePlayed = date;
    }

    public void setLastModifiedDate(Date date) {
        this.lastModifiedDate = date;
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setLikeState(int i10) {
        this.likeState = i10;
        notifyPropertyChanged(0);
    }

    public void setNonCollaborativeTracksCount(long j10) {
        this.nonCollaborativeTracksCount = j10;
    }

    public void setOwner(boolean z10) {
        this.isOwner = z10;
    }

    public void setParentPersistentId(long j10) {
        this.parentPersistentId = j10;
    }

    public void setPersonalMix(boolean z10) {
        this.isPersonalMix = z10;
    }

    public void setPersonalMixSortKey(String str) {
        this.personalMixSortKey = str;
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setPinAction(int i10) {
        this.pinAction = i10;
    }

    public void setPlaylistCuratorType(String str) {
        this.playlistCuratorType = str;
    }

    public void setShareable(boolean z10) {
        this.shareable = z10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSharedPlaylist(boolean z10) {
        this.isShared = z10;
        notifyPropertyChanged(C13449BR.sharedPlaylist);
    }

    public void setSmart(boolean z10) {
        this.isSmart = z10;
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setSocialProfileId(String str) {
        this.socialProfileId = str;
    }

    public void setSortDescriptor(int i10) {
        this.sortDescriptor = i10;
    }

    public void setSortOrder(int i10) {
        this.sortOrder = i10;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public void setSubscribed(boolean z10) {
        this.subscribed = z10;
    }

    public void setVersionHash(String str) {
        this.versionHash = str;
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void uniteDataFrom(BaseContentItem baseContentItem) {
        super.uniteDataFrom(baseContentItem);
        if (baseContentItem instanceof PlaylistCollectionItem) {
            PlaylistCollectionItem playlistCollectionItem = (PlaylistCollectionItem) baseContentItem;
            if (playlistCollectionItem.getLikeState() != 0) {
                setLikeState(playlistCollectionItem.getLikeState());
            }
            if (playlistCollectionItem.isOwner()) {
                setOwner(playlistCollectionItem.isOwner());
            }
            String[] strArr = playlistCollectionItem.artworkTrackIds;
            if (strArr != null) {
                this.artworkTrackIds = strArr;
            }
            Date date = playlistCollectionItem.lastModifiedDate;
            if (date != null) {
                this.lastModifiedDate = date;
            }
            String str = playlistCollectionItem.playlistCuratorType;
            if (str != null) {
                this.playlistCuratorType = str;
            }
            if (playlistCollectionItem.getCuratorUrl() != null) {
                this.curatorUrl = playlistCollectionItem.getCuratorUrl();
            }
            if (playlistCollectionItem.getPlaylistCuratorType() != null) {
                this.playlistCuratorType = playlistCollectionItem.getPlaylistCuratorType();
            }
            setSubscribed(playlistCollectionItem.isSubscribed());
            setShareable(playlistCollectionItem.isShareable());
            setSharedPlaylist(playlistCollectionItem.isSharedPlaylist());
            setIsPublic(playlistCollectionItem.isPublic());
        }
    }
}
