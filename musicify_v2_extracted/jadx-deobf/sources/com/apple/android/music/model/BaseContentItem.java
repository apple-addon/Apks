package com.apple.android.music.model;

import android.graphics.drawable.Drawable;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.typeadapter.AudioTraitsAdapterFactory;
import com.apple.android.music.typeadapter.ContentTypeAdapter;
import com.apple.android.music.typeadapter.EditorialArtworkTypeAdapter;
import com.apple.android.music.typeadapter.NotesTypeAdapter;
import com.apple.android.music.typeadapter.OffersTypeAdapter;
import com.apple.android.music.typeadapter.ReleaseDateTypeAdapter;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import p108F.C1199a;
import p922w2.C24287b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BaseContentItem extends BaseCollectionItemView {
    private static final long serialVersionUID = 1;

    @SerializedName(ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID)
    private String artistId;

    @SerializedName("artistName")
    protected String artistName;
    private long artistPersistentId;

    @SerializedName(alternate = {"avatarArtwork"}, value = "artwork")
    public Artwork artwork;
    private long assetAdamId;
    protected String assetRootDir;
    private Collection<CollectionItemView> associatedSocialProfiles;
    private int cachedAudioTraits;
    private long collectionPersistentId;
    private int containerCollaboratorStatus;

    @SerializedName("kind")
    @JsonAdapter(ContentTypeAdapter.class)
    @Expose(deserialize = false)
    protected int contentType;

    @SerializedName("copyright")
    private String copyright;
    private String cropCode;
    private Date dateAdded;
    private Date dateDownloaded;
    private Date datePlayed;
    private int downloadedAudioTrait;
    private int downloadedItemCount;
    private int fcKind;

    @SerializedName("formerIds")
    private String[] formerIds;
    private boolean hasSparkle;

    /* JADX INFO: renamed from: id */
    @SerializedName("id")
    protected String f46767id;

    @SerializedName("imageUrlCacheKey")
    protected String imageUrlCacheKey;
    private boolean isDownloaded;
    private boolean isDownloading;
    private boolean isEditable;
    private boolean isFromCollaborativeContainer;
    private boolean isInLibrary;
    private boolean isLinkExternal;
    private boolean isLoading;
    private boolean isMasteredForItunes;
    private boolean isStrictLibraryInstance;
    private int itemCount;
    private String itemUUID;
    private int libraryItemCount;

    @SerializedName("name")
    protected String name;
    private boolean needsRepair;

    @SerializedName("itunesNotes")
    @JsonAdapter(NotesTypeAdapter.class)
    protected Notes notes;
    private long persistentId;
    private long playCount;
    private long playlistItemPersistentId;
    private int position;
    private int positionInPlaylist;
    private String positionUUID;
    protected String radioStationId;
    private long reactionCount;

    @SerializedName("releaseDate")
    @JsonAdapter(ReleaseDateTypeAdapter.class)
    protected Date releaseDate;
    private long reportingAdamId;
    private String secondarySubTitle;
    private String sectionName;
    private String sectionTitle;
    private boolean updatedWithLibrary;

    @SerializedName("url")
    protected String url;
    private final Map<ArtworkVariantType, String> allArtworkTokens = new HashMap();
    private final Map<ArtworkVariantType, String> alternateImageUrls = new HashMap();
    private final Map<ArtworkVariantType, String> alternateImageUrlCacheKeys = new HashMap();

    @SerializedName("offers")
    @JsonAdapter(OffersTypeAdapter.class)
    public Offer offer = new Offer();
    private float progress = -1.0f;

    @SerializedName("editorialArtwork")
    @JsonAdapter(EditorialArtworkTypeAdapter.class)
    protected transient C24287b<Map<String, String>, Map<String, Integer>> editorialImageUrls = new C24287b<>(new C1199a(), new C1199a());
    private boolean isHiddenFromProfile = false;

    @JsonAdapter(AudioTraitsAdapterFactory.class)
    private int audioTraits = 0;
    private ArtworkVariantsInfo artworkVariantsInfo = null;

    public BaseContentItem(int i10) {
        this.contentType = i10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void addSocialProfile(CollectionItemView collectionItemView) {
        if (this.associatedSocialProfiles == null) {
            this.associatedSocialProfiles = new LinkedHashSet();
        }
        if (this.associatedSocialProfiles.size() > 3 || this.associatedSocialProfiles.contains(collectionItemView)) {
            return;
        }
        this.associatedSocialProfiles.add(collectionItemView);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int containerCollaboratorStatus() {
        return this.containerCollaboratorStatus;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public Map<ArtworkVariantType, String> getAllArtworkTokens() {
        return this.allArtworkTokens;
    }

    public String getArtistId() {
        return this.artistId;
    }

    public String getArtistName() {
        return this.artistName;
    }

    public long getArtistPersistentId() {
        return this.artistPersistentId;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getArtworkBGColor() {
        Artwork artwork = this.artwork;
        if (artwork != null) {
            return artwork.bgColor;
        }
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String[] getArtworkJoeColors() {
        Artwork artwork = this.artwork;
        if (artwork != null) {
            return artwork.getJoeColors();
        }
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getArtworkToken() {
        return this.allArtworkTokens.get(ArtworkVariantType.DEFAULT);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public ArtworkVariantsInfo getArtworkVariantsInfo() {
        return this.artworkVariantsInfo;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getAssetAdamId() {
        return this.assetAdamId;
    }

    public String getAssetRootDir() {
        return this.assetRootDir;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getAudioTraits() {
        return this.audioTraits;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getBackgroundColor() {
        Artwork artwork = this.artwork;
        if (artwork != null) {
            return artwork.getBgColor();
        }
        return 0;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getCachedAudioTraits() {
        return this.cachedAudioTraits;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getCollectionId() {
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getCollectionPersistentId() {
        return this.collectionPersistentId;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return this.contentType;
    }

    public String getCopyright() {
        return this.copyright;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getCropCode() {
        return this.cropCode;
    }

    public Date getDateAdded() {
        return this.dateAdded;
    }

    public Date getDateDownloaded() {
        return this.dateDownloaded;
    }

    public Date getDatePlayed() {
        return this.datePlayed;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getDescription() {
        Notes notes = this.notes;
        if (notes != null) {
            return notes.getStandardNotes();
        }
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getDownloadedAudioTrait() {
        return this.downloadedAudioTrait;
    }

    public int getDownloadedItemCount() {
        return this.downloadedItemCount;
    }

    public Date getExpectedReleaseDate() {
        Offer offer = this.offer;
        if (offer != null) {
            return offer.expectedReleaseDate;
        }
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String[] getFormerIds() {
        return this.formerIds;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public Drawable getIconDrawable() {
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getId() {
        return this.f46767id;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
        return 1.0f;
    }

    public int getImageBgColorWithEditorialType(String... strArr) {
        for (String str : strArr) {
            C24287b<Map<String, String>, Map<String, Integer>> c24287b = this.editorialImageUrls;
            if (c24287b != null && c24287b.f82021a.containsKey(str)) {
                return this.editorialImageUrls.f82022b.get(str).intValue();
            }
        }
        return 0;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getImageUrl() {
        Artwork artwork = this.artwork;
        if (artwork != null) {
            return artwork.url;
        }
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getImageUrlCacheKey() {
        return this.imageUrlCacheKey;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getImageUrlWithEditorialType(String... strArr) {
        for (String str : strArr) {
            C24287b<Map<String, String>, Map<String, Integer>> c24287b = this.editorialImageUrls;
            if (c24287b != null && c24287b.f82021a.containsKey(str)) {
                return this.editorialImageUrls.f82021a.get(str);
            }
        }
        return getImageUrl();
    }

    public String getImageUrlWithExactEditorialType(String str) {
        C24287b<Map<String, String>, Map<String, Integer>> c24287b = this.editorialImageUrls;
        if (c24287b == null || !c24287b.f82021a.containsKey(str)) {
            return null;
        }
        return this.editorialImageUrls.f82021a.get(str);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String[] getImageUrls() {
        String str;
        Artwork artwork = this.artwork;
        return (artwork == null || (str = artwork.url) == null) ? new String[0] : new String[]{str};
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean getIsMasteredForItunes() {
        return this.isMasteredForItunes;
    }

    public int getItemCount() {
        return this.itemCount;
    }

    public String getItemUUID() {
        return this.itemUUID;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getLabel() {
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getLibraryContainerState() {
        return this.isInLibrary ? 3 : 1;
    }

    public int getLibraryItemCount() {
        return this.libraryItemCount;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getLikeState() {
        return 0;
    }

    public boolean getNeedsRepair() {
        return this.needsRepair;
    }

    public Notes getNotes() {
        return this.notes;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getParentPersistentId() {
        return 0L;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem
    public long getPersistentId() {
        return this.persistentId;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPinAction() {
        return super.getPinAction();
    }

    public long getPlayCount() {
        return this.playCount;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getPlaylistItemPersistentId() {
        return this.playlistItemPersistentId;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPosition() {
        return this.position;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPositionInPlaylist() {
        return this.positionInPlaylist;
    }

    public String getPositionUUID() {
        return this.positionUUID;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getProgress() {
        return this.progress;
    }

    public String getRadioStationId() {
        return this.radioStationId;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getReportingAdamId() {
        return this.reportingAdamId;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getRoomUrl() {
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSecondarySubTitle() {
        return this.secondarySubTitle;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSectionName() {
        return this.sectionName;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSectionTitle() {
        return this.sectionTitle;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getShortDescription() {
        Notes notes = this.notes;
        return notes != null ? notes.getShortNotes() : getDescription();
    }

    public String getSocialProfileId() {
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public Collection<CollectionItemView> getSocialProfiles() {
        return this.associatedSocialProfiles;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getTitle() {
        return this.name;
    }

    public int getTrackCount() {
        return 0;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getUrl() {
        return this.url;
    }

    public boolean hasSparkle() {
        return this.hasSparkle;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isAvailable() {
        return true;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isDownloaded() {
        return this.isDownloaded;
    }

    public boolean isDownloading() {
        return this.isDownloading;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isEditable() {
        return this.isEditable;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isFolder() {
        return false;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isFollowing() {
        return false;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isFromCollaborativeContainer() {
        return this.isFromCollaborativeContainer;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isHiddenOnSocialProfile() {
        return this.isHiddenFromProfile;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isInLibrary() {
        return this.isInLibrary;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isLinkExternal() {
        return this.isLinkExternal;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isLoading() {
        return this.isLoading;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlayableContent() {
        return false;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isSmart() {
        return false;
    }

    public boolean isStrictLibraryInstance() {
        return this.isStrictLibraryInstance;
    }

    public boolean isUpdatedWithLibrary() {
        return this.updatedWithLibrary;
    }

    public void overwriteLibraryDataFrom(BaseContentItem baseContentItem) {
        setPersistentId(baseContentItem.getPersistentId());
        setCollectionPersistentId(baseContentItem.getCollectionPersistentId());
        setArtistPersistentId(baseContentItem.getArtistPersistentId());
        setInLibrary(baseContentItem.isInLibrary());
        setDownloaded(baseContentItem.isDownloaded());
        setDownloading(baseContentItem.isDownloading());
        setEditable(baseContentItem.isEditable());
        setId(baseContentItem.f46767id);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long reactionCount() {
        return this.reactionCount;
    }

    public void setArtistId(String str) {
        this.artistId = str;
    }

    public void setArtistName(String str) {
        this.artistName = str;
    }

    public void setArtistPersistentId(long j10) {
        this.artistPersistentId = j10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setArtworkBGColor(String str) {
        if (this.artwork == null) {
            this.artwork = new Artwork();
        }
        this.artwork.bgColor = str;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setArtworkJoeColors(String[] strArr) {
        Artwork artwork = this.artwork;
        if (artwork != null) {
            artwork.setJoeColors(strArr);
        }
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setArtworkToken(String str) {
        if (str != null) {
            this.allArtworkTokens.put(ArtworkVariantType.DEFAULT, str);
        }
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setArtworkVariantsInfo(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.artworkVariantsInfo = ArtworkVariantsInfo.INSTANCE.fromJsonString(str);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setAssetAdamId(long j10) {
        this.assetAdamId = j10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setAudioTraits(int i10) {
        this.audioTraits = i10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setCachedAudioTraits(int i10) {
        this.cachedAudioTraits = i10;
    }

    public void setCollectionPersistentId(long j10) {
        this.collectionPersistentId = j10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setContainerCollaboratorStatus(int i10) {
        this.containerCollaboratorStatus = i10;
    }

    public void setCopyright(String str) {
        this.copyright = str;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setCropCode(String str) {
        this.cropCode = str;
    }

    public void setDateAdded(Date date) {
        this.dateAdded = date;
    }

    public void setDateDownloaded(Date date) {
        this.dateDownloaded = date;
    }

    public void setDatePlayed(Date date) {
        this.datePlayed = date;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDescription(String str) {
        if (this.notes == null) {
            this.notes = new Notes();
        }
        this.notes.setStandardNotes(str);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDownloaded(boolean z10) {
        this.isDownloaded = z10;
        notifyPropertyChanged(C13449BR.downloaded);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDownloadedAudioTrait(int i10) {
        this.downloadedAudioTrait = i10;
    }

    public void setDownloadedItemCount(int i10) {
        this.downloadedItemCount = i10;
    }

    public void setDownloading(boolean z10) {
        this.isDownloading = z10;
        notifyPropertyChanged(C13449BR.isDownloading);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setEditable(boolean z10) {
        this.isEditable = z10;
        notifyPropertyChanged(121);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setFormerIds(String[] strArr) {
        this.formerIds = strArr;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setHiddenOnSocialProfile(boolean z10) {
        this.isHiddenFromProfile = z10;
        notifyChange();
    }

    public void setId(String str) {
        this.f46767id = str;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrl(String str) {
        if (this.artwork == null) {
            this.artwork = new Artwork();
        }
        String str2 = this.artwork.url;
        if (str2 == null || !str2.equals(str)) {
            this.artwork.url = str;
            notifyPropertyChanged(C13449BR.imageUrl);
        }
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrlCacheKey(String str) {
        this.imageUrlCacheKey = str;
    }

    public void setImageUrlWithEditorialType(String str, String str2) {
        if (str2 != null) {
            this.editorialImageUrls.f82021a.put(str, str2);
        }
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setInLibrary(boolean z10) {
        this.isInLibrary = z10;
        notifyPropertyChanged(C13449BR.inLibrary);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setIsFromCollaborativeContainer(boolean z10) {
        this.isFromCollaborativeContainer = z10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setIsMasteredForItunes(boolean z10) {
        this.isMasteredForItunes = z10;
    }

    public void setItemCount(int i10) {
        this.itemCount = i10;
    }

    public void setItemUUID(String str) {
        this.itemUUID = str;
    }

    public void setLibraryItemCount(int i10) {
        this.libraryItemCount = i10;
    }

    public void setLinkExternal(boolean z10) {
        this.isLinkExternal = z10;
    }

    public void setLoading(boolean z10) {
        this.isLoading = z10;
        notifyPropertyChanged(C13449BR.loading);
    }

    public void setNeedsRepair(boolean z10) {
        this.needsRepair = z10;
    }

    public void setNotes(Notes notes) {
        this.notes = notes;
    }

    public void setPersistentId(long j10) {
        this.persistentId = j10;
    }

    public void setPlayCount(long j10) {
        this.playCount = j10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setPlaylistItemPersistentId(long j10) {
        this.playlistItemPersistentId = j10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setPosition(int i10) {
        this.position = i10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setPositionInPlaylist(int i10) {
        this.positionInPlaylist = i10;
    }

    public void setPositionUUID(String str) {
        this.positionUUID = str;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setProgress(float f10) {
        this.progress = f10;
        notifyPropertyChanged(C13449BR.progress);
    }

    public void setRadioStationId(String str) {
        this.radioStationId = str;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setReactionCount(long j10) {
        this.reactionCount = j10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setReportingAdamId(long j10) {
        this.reportingAdamId = j10;
    }

    public void setSecondarySubTitle(String str) {
        this.secondarySubTitle = str;
        notifyPropertyChanged(C13449BR.secondarySubTitle);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSectionName(String str) {
        this.sectionName = str;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSectionTitle(String str) {
        this.sectionTitle = str;
    }

    public void setSparkle(boolean z10) {
        this.hasSparkle = z10;
    }

    public void setStrictLibraryInstance(boolean z10) {
        this.isStrictLibraryInstance = z10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(String str) {
        this.name = str;
    }

    public void setUpdatedWithLibrary(boolean z10) {
        this.updatedWithLibrary = z10;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setUrl(String str) {
        this.url = str;
    }

    public void uniteDataFrom(BaseContentItem baseContentItem) {
        if (baseContentItem.getPersistentId() != 0) {
            setPersistentId(baseContentItem.getPersistentId());
        }
        if (baseContentItem.getCollectionPersistentId() != 0) {
            setCollectionPersistentId(baseContentItem.getCollectionPersistentId());
        }
        if (baseContentItem.getArtistPersistentId() != 0) {
            setArtistPersistentId(baseContentItem.getArtistPersistentId());
        }
        if (baseContentItem.isInLibrary()) {
            setInLibrary(baseContentItem.isInLibrary());
        }
        if (baseContentItem.isDownloaded()) {
            setDownloaded(baseContentItem.isDownloaded());
        }
        if (baseContentItem.isDownloading()) {
            setDownloading(baseContentItem.isDownloading());
        }
        if (baseContentItem.isEditable()) {
            setEditable(baseContentItem.isEditable());
        }
        String str = baseContentItem.f46767id;
        if (str != null) {
            setId(str);
        }
        String str2 = baseContentItem.url;
        if (str2 != null) {
            setUrl(str2);
        }
        if (baseContentItem.isImpressionEnabled()) {
            setImpressionEnabled(baseContentItem.isImpressionEnabled());
        }
        if (baseContentItem.getSocialProfileId() != null) {
            setSocialProfileId(baseContentItem.getSocialProfileId());
        }
        if (baseContentItem.getNotes() != null) {
            setNotes(baseContentItem.getNotes());
        }
        setSharedPlaylist(baseContentItem.isSharedPlaylist());
        setPinAction(baseContentItem.getPinAction());
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getImageUrl(ArtworkVariantType artworkVariantType) {
        return artworkVariantType == ArtworkVariantType.DEFAULT ? getImageUrl() : this.alternateImageUrls.get(artworkVariantType);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getImageUrlCacheKey(ArtworkVariantType artworkVariantType) {
        return artworkVariantType == ArtworkVariantType.DEFAULT ? getImageUrlCacheKey() : this.alternateImageUrlCacheKeys.get(artworkVariantType);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setArtworkToken(ArtworkVariantType artworkVariantType, String str) {
        this.allArtworkTokens.put(artworkVariantType, str);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrlCacheKey(String str, ArtworkVariantType artworkVariantType) {
        if (artworkVariantType == ArtworkVariantType.DEFAULT) {
            setImageUrlCacheKey(str);
        } else {
            this.alternateImageUrlCacheKeys.put(artworkVariantType, str);
        }
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrl(String str, ArtworkVariantType artworkVariantType) {
        if (artworkVariantType == ArtworkVariantType.DEFAULT) {
            setImageUrl(str);
            return;
        }
        if (getImageUrl() == null && artworkVariantType == ArtworkVariantType.PORTRAIT) {
            setImageUrl(str);
        }
        this.alternateImageUrls.put(artworkVariantType, str);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setFollowing(boolean z10) {
    }

    public void setLikeState(int i10) {
    }

    public void setPinAction(int i10) {
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSocialProfileFollowStatus(SocialProfileStatus socialProfileStatus) {
    }

    public void setSocialProfileId(String str) {
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(String str) {
    }
}
