package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.playback.queue.LookupType;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b5\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0004\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001c\u0010 \u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001e\u0010#\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010)\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR\u001e\u0010,\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b-\u0010%\"\u0004\b.\u0010'R\u001e\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00106\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001a\"\u0004\b8\u0010\u001cR\u001a\u00109\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\f\"\u0004\b;\u0010\u000eR\u001e\u0010<\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b=\u0010%\"\u0004\b>\u0010'R\u001a\u0010?\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001a\u0010D\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR\u001a\u0010G\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010\u0005R\u001a\u0010K\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010I\"\u0004\bM\u0010\u0005R\u001a\u0010N\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010I\"\u0004\bP\u0010\u0005R\u001a\u0010Q\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010I\"\u0004\bS\u0010\u0005R\u001a\u0010T\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010I\"\u0004\bV\u0010\u0005R\u001a\u0010W\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\f\"\u0004\bX\u0010\u000eR\u001a\u0010Y\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010A\"\u0004\b[\u0010CR\u001a\u0010\\\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010I\"\u0004\b^\u0010\u0005R\u001c\u0010_\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u001a\"\u0004\ba\u0010\u001cR\u001c\u0010b\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\u001a\"\u0004\bd\u0010\u001c¨\u0006e"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "persistentId", "", "<init>", "(J)V", LookupType.ITEM, "Lcom/apple/android/music/model/BasePlaybackItem;", "(Lcom/apple/android/music/model/BasePlaybackItem;)V", "()V", "isAvailable", "", "()Z", "setAvailable", "(Z)V", "isExplicit", "setExplicit", "hasCustomLyrics", "getHasCustomLyrics", "setHasCustomLyrics", "shouldReportPlaybackActivity", "getShouldReportPlaybackActivity", "setShouldReportPlaybackActivity", "downloadParams", "", "getDownloadParams", "()Ljava/lang/String;", "setDownloadParams", "(Ljava/lang/String;)V", "downloadLocation", "getDownloadLocation", "setDownloadLocation", ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, "getArtistId", "setArtistId", "artistPersistentId", "getArtistPersistentId", "()Ljava/lang/Long;", "setArtistPersistentId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "albumStoreId", "getAlbumStoreId", "setAlbumStoreId", "albumPersistentId", "getAlbumPersistentId", "setAlbumPersistentId", "endPointType", "", "getEndPointType", "()Ljava/lang/Integer;", "setEndPointType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "playbackId", "getPlaybackId", "setPlaybackId", "bookmarkPlaybackPosition", "getBookmarkPlaybackPosition", "setBookmarkPlaybackPosition", "playlistItemPersistentId", "getPlaylistItemPersistentId", "setPlaylistItemPersistentId", "positionInPlaylist", "getPositionInPlaylist", "()I", "setPositionInPlaylist", "(I)V", "audioTraits", "getAudioTraits", "setAudioTraits", "dateAdded", "getDateAdded", "()J", "setDateAdded", "dateDownloaded", "getDateDownloaded", "setDateDownloaded", "datePlayed", "getDatePlayed", "setDatePlayed", CarPlaybackEvent.KEY_PLAY_COUNT, "getPlayCount", "setPlayCount", "artistItemCount", "getArtistItemCount", "setArtistItemCount", "isFromCollaborativeContainer", "setFromCollaborativeContainer", "containerCollaboratorStatus", "getContainerCollaboratorStatus", "setContainerCollaboratorStatus", "assetAdamId", "getAssetAdamId", "setAssetAdamId", "itemUUID", "getItemUUID", "setItemUUID", "positionUUID", "getPositionUUID", "setPositionUUID", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class ItemLibraryAttributes extends LibraryAttributes {
    private Long albumPersistentId;
    private String albumStoreId;
    private String artistId;
    private long artistItemCount;
    private Long artistPersistentId;
    private long assetAdamId;
    private int audioTraits;
    private boolean bookmarkPlaybackPosition;
    private int containerCollaboratorStatus;
    private long dateAdded;
    private long dateDownloaded;
    private long datePlayed;
    private String downloadLocation;
    private String downloadParams;
    private Integer endPointType;
    private boolean hasCustomLyrics;
    private boolean isAvailable;
    private boolean isExplicit;
    private boolean isFromCollaborativeContainer;
    private String itemUUID;
    private long playCount;
    private String playbackId;
    private Long playlistItemPersistentId;
    private int positionInPlaylist;
    private String positionUUID;
    private boolean shouldReportPlaybackActivity;

    public ItemLibraryAttributes(long j10) {
        super(j10);
        this.positionInPlaylist = -1;
    }

    public final Long getAlbumPersistentId() {
        return this.albumPersistentId;
    }

    public final String getAlbumStoreId() {
        return this.albumStoreId;
    }

    public final String getArtistId() {
        return this.artistId;
    }

    public final long getArtistItemCount() {
        return this.artistItemCount;
    }

    public final Long getArtistPersistentId() {
        return this.artistPersistentId;
    }

    public final long getAssetAdamId() {
        return this.assetAdamId;
    }

    public final int getAudioTraits() {
        return this.audioTraits;
    }

    public final boolean getBookmarkPlaybackPosition() {
        return this.bookmarkPlaybackPosition;
    }

    public final int getContainerCollaboratorStatus() {
        return this.containerCollaboratorStatus;
    }

    public final long getDateAdded() {
        return this.dateAdded;
    }

    public final long getDateDownloaded() {
        return this.dateDownloaded;
    }

    public final long getDatePlayed() {
        return this.datePlayed;
    }

    public final String getDownloadLocation() {
        return this.downloadLocation;
    }

    public final String getDownloadParams() {
        return this.downloadParams;
    }

    public final Integer getEndPointType() {
        return this.endPointType;
    }

    public final boolean getHasCustomLyrics() {
        return this.hasCustomLyrics;
    }

    public final String getItemUUID() {
        return this.itemUUID;
    }

    public final long getPlayCount() {
        return this.playCount;
    }

    public final String getPlaybackId() {
        return this.playbackId;
    }

    public final Long getPlaylistItemPersistentId() {
        return this.playlistItemPersistentId;
    }

    public final int getPositionInPlaylist() {
        return this.positionInPlaylist;
    }

    public final String getPositionUUID() {
        return this.positionUUID;
    }

    public final boolean getShouldReportPlaybackActivity() {
        return this.shouldReportPlaybackActivity;
    }

    /* JADX INFO: renamed from: isAvailable, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: isExplicit, reason: from getter */
    public final boolean getIsExplicit() {
        return this.isExplicit;
    }

    /* JADX INFO: renamed from: isFromCollaborativeContainer, reason: from getter */
    public final boolean getIsFromCollaborativeContainer() {
        return this.isFromCollaborativeContainer;
    }

    public final void setAlbumPersistentId(Long l) {
        this.albumPersistentId = l;
    }

    public final void setAlbumStoreId(String str) {
        this.albumStoreId = str;
    }

    public final void setArtistId(String str) {
        this.artistId = str;
    }

    public final void setArtistItemCount(long j10) {
        this.artistItemCount = j10;
    }

    public final void setArtistPersistentId(Long l) {
        this.artistPersistentId = l;
    }

    public final void setAssetAdamId(long j10) {
        this.assetAdamId = j10;
    }

    public final void setAudioTraits(int i10) {
        this.audioTraits = i10;
    }

    public final void setAvailable(boolean z10) {
        this.isAvailable = z10;
    }

    public final void setBookmarkPlaybackPosition(boolean z10) {
        this.bookmarkPlaybackPosition = z10;
    }

    public final void setContainerCollaboratorStatus(int i10) {
        this.containerCollaboratorStatus = i10;
    }

    public final void setDateAdded(long j10) {
        this.dateAdded = j10;
    }

    public final void setDateDownloaded(long j10) {
        this.dateDownloaded = j10;
    }

    public final void setDatePlayed(long j10) {
        this.datePlayed = j10;
    }

    public final void setDownloadLocation(String str) {
        this.downloadLocation = str;
    }

    public final void setDownloadParams(String str) {
        this.downloadParams = str;
    }

    public final void setEndPointType(Integer num) {
        this.endPointType = num;
    }

    public final void setExplicit(boolean z10) {
        this.isExplicit = z10;
    }

    public final void setFromCollaborativeContainer(boolean z10) {
        this.isFromCollaborativeContainer = z10;
    }

    public final void setHasCustomLyrics(boolean z10) {
        this.hasCustomLyrics = z10;
    }

    public final void setItemUUID(String str) {
        this.itemUUID = str;
    }

    public final void setPlayCount(long j10) {
        this.playCount = j10;
    }

    public final void setPlaybackId(String str) {
        this.playbackId = str;
    }

    public final void setPlaylistItemPersistentId(Long l) {
        this.playlistItemPersistentId = l;
    }

    public final void setPositionInPlaylist(int i10) {
        this.positionInPlaylist = i10;
    }

    public final void setPositionUUID(String str) {
        this.positionUUID = str;
    }

    public final void setShouldReportPlaybackActivity(boolean z10) {
        this.shouldReportPlaybackActivity = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ItemLibraryAttributes(BasePlaybackItem item) {
        this(item.getPersistentId());
        C19981l.m26525g(item, "item");
        this.isAvailable = item.isAvailable();
        this.isExplicit = item.isExplicit();
        this.hasCustomLyrics = item.hasCustomLyrics();
        this.shouldReportPlaybackActivity = item.shouldReportPlayActivity();
        this.downloadParams = item.getDownloadParams();
        this.downloadLocation = item.getDownloadLocation();
        this.artistId = item.getArtistId();
        this.artistPersistentId = Long.valueOf(item.getArtistPersistentId());
        this.albumStoreId = item.getCollectionId();
        this.albumPersistentId = Long.valueOf(item.getCollectionPersistentId());
        this.endPointType = Integer.valueOf(item.getPlaybackEndpointType());
        this.playbackId = item.getId();
        this.bookmarkPlaybackPosition = item.shouldBookmarkPlayPosition();
        setActionButtonState(LibraryAttributesKt.getItemLibraryButtonState(Boolean.valueOf(item.isInLibrary()), Boolean.valueOf(item.isDownloaded())));
        setUniversalCloudId(item.getCloudLibraryUniversalId());
        setInMyLibrary(item.isInLibrary());
        setDownloaded(item.isDownloaded());
        setFileSize(item.getFileSize());
        setLikeState(item.getLikeState());
        setPinAction(item.getPinAction());
        setFetchableArtworkToken(item.getArtworkToken());
        setAllArtworkTokens(item.getAllArtworkTokens());
        this.playlistItemPersistentId = Long.valueOf(item.getPlaylistItemPersistentId());
        this.positionInPlaylist = item.getPositionInPlaylist();
        this.audioTraits = item.getAudioTraits();
        setCloudId(String.valueOf(item.getCloudId()));
        Date dateAdded = item.getDateAdded();
        this.dateAdded = dateAdded != null ? dateAdded.getTime() : 0L;
        Date dateDownloaded = item.getDateDownloaded();
        this.dateDownloaded = dateDownloaded != null ? dateDownloaded.getTime() : 0L;
        Date datePlayed = item.getDatePlayed();
        this.datePlayed = datePlayed != null ? datePlayed.getTime() : 0L;
        this.playCount = item.getPlayCount();
        this.isFromCollaborativeContainer = item.isFromCollaborativeContainer();
        this.containerCollaboratorStatus = item.containerCollaboratorStatus();
        this.assetAdamId = item.getAssetAdamId();
        this.positionUUID = item.getPositionUUID();
        this.itemUUID = item.getItemUUID();
    }

    public ItemLibraryAttributes() {
        this(0L);
    }
}
