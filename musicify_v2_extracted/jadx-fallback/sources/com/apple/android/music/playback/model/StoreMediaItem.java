package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class StoreMediaItem implements com.apple.android.music.playback.model.PlayerMediaItem, java.io.Externalizable {
    private static final int ARTWORK_URL_GROUP_CROP_TYPE = 3;
    private static final int ARTWORK_URL_GROUP_FORMAT = 4;
    private static final int ARTWORK_URL_GROUP_HEIGHT = 2;
    private static final int ARTWORK_URL_GROUP_WIDTH = 1;
    private static final java.util.regex.Pattern ARTWORK_URL_PATTERN = null;
    public static final android.os.Parcelable.Creator<com.apple.android.music.playback.model.StoreMediaItem> CREATOR = null;
    private static final java.lang.String DEFAULT_ARTWORK_CROP_TYPE = "bb";
    private static final java.lang.String DEFAULT_ARTWORK_FORMAT = "jpg";
    private static final int DEFAULT_ARTWORK_HEIGHT = 512;
    private static final int DEFAULT_ARTWORK_WIDTH = 512;
    static final int RIAA_CONTENT_RATING_CLEAN = 100;
    static final int RIAA_CONTENT_RATING_EXPLICIT = 500;
    private static final java.lang.String TAG = "StoreMediaItem";
    private static final long serialVersionUID = 3;
    java.lang.String albumArtistName;
    int albumDiscCount;
    int albumDiscNumber;
    java.lang.String albumId;
    java.lang.String albumTitle;
    int albumTrackCount;
    int albumTrackNumber;
    java.lang.String artistId;
    java.lang.String artistName;
    int artworkBgColor;
    java.lang.String[] artworkJoeColors;
    java.lang.String artworkUrl;
    java.lang.String assetUrl;
    java.lang.String assetsRootDir;
    java.lang.String attribution;
    int audioTraits;
    boolean available;
    java.lang.String cloudLibraryUniversalId;
    java.lang.String composerName;
    java.lang.String downloadParams;
    long duration;
    java.util.Map<java.lang.String, java.lang.Object> editorialVideos;
    int explicitContentRating;
    java.lang.String genreName;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    java.lang.String f45707id;
    boolean isFromContinuousPlayback;
    boolean isVocalAttenuationAllowed;
    boolean lyricsAvailable;
    long persistentId;
    int playbackEndpointType;
    java.lang.String playbackQueryParams;
    java.lang.String playlistId;
    java.lang.String radioStationId;
    java.util.Date releaseDate;
    long reportingAdamId;
    boolean shouldBookmarkPlayPosition;
    boolean shouldShowComposerAsArtist;
    com.apple.android.music.model.SocialProfile socialProfile;
    java.lang.String stationProviderName;
    java.lang.String subscriptionStoreId;
    java.lang.String title;
    int type;
    java.lang.String url;


    static {
            com.apple.android.music.playback.model.StoreMediaItem$1 r0 = new com.apple.android.music.playback.model.StoreMediaItem$1
            r0.<init>()
            com.apple.android.music.playback.model.StoreMediaItem.CREATOR = r0
            java.lang.String r0 = "(\\{w\\})|(\\{h\\})|(\\{c\\})|(\\{f\\})"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.model.StoreMediaItem.ARTWORK_URL_PATTERN = r0
            return
    }

    public StoreMediaItem() {
            r6 = this;
            r6.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r6.editorialVideos = r0
            r0 = 0
            r6.f45707id = r0
            r1 = 0
            r6.persistentId = r1
            r3 = 0
            r6.type = r3
            r6.title = r0
            r4 = 3
            r6.playbackEndpointType = r4
            r6.downloadParams = r0
            r6.albumId = r0
            r6.albumTitle = r0
            r6.artistId = r0
            r6.artistName = r0
            r6.albumArtistName = r0
            r6.url = r0
            r6.artworkUrl = r0
            r6.assetUrl = r0
            r6.genreName = r0
            r6.composerName = r0
            r6.available = r3
            r4 = -1
            r6.duration = r4
            r6.isVocalAttenuationAllowed = r3
            r6.releaseDate = r0
            r6.albumTrackNumber = r3
            r6.albumTrackCount = r3
            r6.albumDiscNumber = r3
            r6.albumDiscCount = r3
            r4 = 100
            r6.explicitContentRating = r4
            r6.lyricsAvailable = r3
            r6.shouldBookmarkPlayPosition = r3
            r4 = -1
            r6.artworkBgColor = r4
            r6.shouldShowComposerAsArtist = r3
            r6.isFromContinuousPlayback = r3
            r6.audioTraits = r3
            r6.attribution = r0
            r6.playbackQueryParams = r0
            r6.cloudLibraryUniversalId = r0
            r6.subscriptionStoreId = r0
            r6.reportingAdamId = r1
            r6.playlistId = r0
            r6.artworkJoeColors = r0
            r6.radioStationId = r0
            return
    }

    private StoreMediaItem(android.os.Parcel r6) {
            r5 = this;
            r5.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r5.editorialVideos = r0
            java.lang.String r0 = r6.readString()
            r5.f45707id = r0
            long r0 = r6.readLong()
            r5.persistentId = r0
            int r0 = r6.readInt()
            r5.type = r0
            java.lang.String r0 = r6.readString()
            r5.title = r0
            int r0 = r6.readInt()
            r5.playbackEndpointType = r0
            java.lang.String r0 = r6.readString()
            r5.downloadParams = r0
            java.lang.String r0 = r6.readString()
            r5.albumId = r0
            java.lang.String r0 = r6.readString()
            r5.albumTitle = r0
            java.lang.String r0 = r6.readString()
            r5.artistId = r0
            java.lang.String r0 = r6.readString()
            r5.artistName = r0
            java.lang.String r0 = r6.readString()
            r5.albumArtistName = r0
            java.lang.String r0 = r6.readString()
            r5.url = r0
            java.lang.String r0 = r6.readString()
            r5.artworkUrl = r0
            java.lang.String r0 = r6.readString()
            r5.assetUrl = r0
            java.lang.String r0 = r6.readString()
            r5.genreName = r0
            java.lang.String r0 = r6.readString()
            r5.composerName = r0
            byte r0 = r6.readByte()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L74
            r0 = r2
            goto L75
        L74:
            r0 = r1
        L75:
            r5.available = r0
            long r3 = r6.readLong()
            r5.duration = r3
            byte r0 = r6.readByte()
            if (r0 != r2) goto L85
            r0 = r2
            goto L86
        L85:
            r0 = r1
        L86:
            r5.isVocalAttenuationAllowed = r0
            java.io.Serializable r0 = r6.readSerializable()
            java.util.Date r0 = (java.util.Date) r0
            r5.releaseDate = r0
            int r0 = r6.readInt()
            r5.albumTrackNumber = r0
            int r0 = r6.readInt()
            r5.albumTrackCount = r0
            int r0 = r6.readInt()
            r5.albumDiscNumber = r0
            int r0 = r6.readInt()
            r5.albumDiscCount = r0
            int r0 = r6.readInt()
            r5.explicitContentRating = r0
            byte r0 = r6.readByte()
            if (r0 != r2) goto Lb6
            r0 = r2
            goto Lb7
        Lb6:
            r0 = r1
        Lb7:
            r5.lyricsAvailable = r0
            int r0 = r6.readInt()
            if (r0 != r2) goto Lc1
            r0 = r2
            goto Lc2
        Lc1:
            r0 = r1
        Lc2:
            r5.shouldBookmarkPlayPosition = r0
            int r0 = r6.readInt()
            r5.artworkBgColor = r0
            int r0 = r6.readInt()
            if (r0 != r2) goto Ld2
            r0 = r2
            goto Ld3
        Ld2:
            r0 = r1
        Ld3:
            r5.shouldShowComposerAsArtist = r0
            int r0 = r6.readInt()
            if (r0 != r2) goto Ldc
            r1 = r2
        Ldc:
            r5.isFromContinuousPlayback = r1
            int r0 = r6.readInt()
            r5.audioTraits = r0
            java.lang.String r0 = r6.readString()
            r5.assetsRootDir = r0
            java.lang.String r0 = r6.readString()
            r5.attribution = r0
            java.util.Map<java.lang.String, java.lang.Object> r0 = r5.editorialVideos
            java.lang.Class<com.apple.android.music.playback.model.StoreMediaItem> r1 = com.apple.android.music.playback.model.StoreMediaItem.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            r6.readMap(r0, r1)
            java.lang.String r0 = r6.readString()
            r5.playbackQueryParams = r0
            java.lang.String r0 = r6.readString()
            r5.cloudLibraryUniversalId = r0
            java.lang.String r0 = r6.readString()
            r5.subscriptionStoreId = r0
            long r0 = r6.readLong()
            r5.reportingAdamId = r0
            java.lang.String r0 = r6.readString()
            r5.playlistId = r0
            java.lang.String r0 = r6.readString()
            if (r0 == 0) goto L125
            java.lang.String[] r0 = com.apple.android.music.playback.util.SerializationUtils.deserializeArtworkJoeColors(r0)
            r5.artworkJoeColors = r0
        L125:
            java.lang.String r6 = r6.readString()
            r5.radioStationId = r6
            return
    }

    public /* synthetic */ StoreMediaItem(android.os.Parcel r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private java.lang.String getAssetRootDir() {
            r2 = this;
            java.lang.String r2 = r2.assetUrl
            r0 = 0
            if (r2 != 0) goto L6
            return r0
        L6:
            android.net.Uri r2 = android.net.Uri.parse(r2)
            boolean r1 = com.apple.android.music.playback.util.PlaybackUtil.isFileUri(r2)
            if (r1 != 0) goto L11
            return r0
        L11:
            java.lang.String r2 = r2.getPath()
            if (r2 != 0) goto L18
            return r0
        L18:
            java.io.File r0 = new java.io.File
            r0.<init>(r2)
            java.lang.String r2 = r0.getParent()
            return r2
    }

    private java.lang.String getHlsAssetDir(java.lang.String r3) {
            r2 = this;
            java.lang.StringBuilder r3 = G3.f.c(r3)
            java.lang.String r0 = java.io.File.separator
            r3.append(r0)
            java.lang.String r1 = "HLS"
            java.lang.String r1 = r1.toLowerCase()
            r3.append(r1)
            r3.append(r0)
            java.lang.String r2 = r2.f45707id
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            return r2
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public void addAssetForFlavor(java.lang.String r1, com.apple.android.music.playback.model.MediaItemAsset r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String assetsRootDir() {
            r0 = this;
            java.lang.String r0 = r0.assetsRootDir
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int containerCollaboratorStatus() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getAlbumArtistName() {
            r0 = this;
            java.lang.String r0 = r0.albumArtistName
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAlbumDiscCount() {
            r0 = this;
            int r0 = r0.albumDiscCount
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAlbumDiscNumber() {
            r0 = this;
            int r0 = r0.albumDiscNumber
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getAlbumSubscriptionStoreId() {
            r0 = this;
            java.lang.String r0 = r0.albumId
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getAlbumTitle() {
            r0 = this;
            java.lang.String r0 = r0.albumTitle
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAlbumTrackCount() {
            r0 = this;
            int r0 = r0.albumTrackCount
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAlbumTrackNumber() {
            r0 = this;
            int r0 = r0.albumTrackNumber
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getArtistName() {
            r0 = this;
            java.lang.String r0 = r0.artistName
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getArtistSubscriptionStoreId() {
            r0 = this;
            java.lang.String r0 = r0.artistId
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getArtworkBackgroundColor() {
            r0 = this;
            int r0 = r0.artworkBgColor
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String[] getArtworkJoeColors() {
            r0 = this;
            java.lang.String[] r0 = r0.artworkJoeColors
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getArtworkUrl() {
            r1 = this;
            r0 = 512(0x200, float:7.17E-43)
            java.lang.String r1 = r1.getArtworkUrl(r0, r0)
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getArtworkUrl(int r2, int r3) {
            r1 = this;
            java.lang.String r1 = r1.artworkUrl
            if (r1 != 0) goto L6
            r1 = 0
            return r1
        L6:
            java.lang.String r0 = "bb"
            java.lang.String r1 = com.apple.android.music.playback.util.MetadataUtil.replaceArtworkUrlDimensions(r1, r2, r3, r0)
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getAssetUrl() {
            r0 = this;
            java.lang.String r0 = r0.assetUrl
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public android.util.Pair<java.lang.String, java.lang.String> getAssetUrlForPreferredFlavor(java.lang.String[] r3) {
            r2 = this;
            android.util.Pair r0 = new android.util.Pair
            java.lang.String r2 = r2.assetUrl
            int r1 = r3.length
            if (r1 <= 0) goto Lb
            r1 = 0
            r3 = r3[r1]
            goto Lc
        Lb:
            r3 = 0
        Lc:
            r0.<init>(r2, r3)
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getAttribution() {
            r0 = this;
            java.lang.String r0 = r0.attribution
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAudioTraits() {
            r0 = this;
            int r0 = r0.audioTraits
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getCloudLibraryUniversalId() {
            r0 = this;
            java.lang.String r0 = r0.cloudLibraryUniversalId
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getCollectionPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getComposerName() {
            r0 = this;
            java.lang.String r0 = r0.composerName
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getCustomLyrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getDownloadMediaAssetType() {
            r4 = this;
            java.lang.String r0 = r4.getAssetRootDir()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            java.lang.String r0 = r4.getHlsAssetDir(r0)
            com.apple.android.music.playback.util.HlsDownloadInfo$Companion r2 = com.apple.android.music.playback.util.HlsDownloadInfo.Companion
            java.io.File r3 = new java.io.File
            r3.<init>(r0)
            com.apple.android.music.playback.util.HlsDownloadInfo r0 = r2.deserializing(r3)
            boolean r2 = r0.isValid()
            r0.toString()
            if (r2 != 0) goto L40
            java.lang.String r4 = r4.assetUrl
            android.net.Uri r4 = android.net.Uri.parse(r4)
            boolean r0 = com.apple.android.music.playback.util.PlaybackUtil.isFileUri(r4)
            if (r0 == 0) goto L3f
            java.lang.String r4 = r4.getPath()
            if (r4 == 0) goto L3f
            java.io.File r0 = new java.io.File
            r0.<init>(r4)
            boolean r4 = r0.exists()
            if (r4 == 0) goto L3f
            r4 = 1
            return r4
        L3f:
            return r1
        L40:
            r4 = 2
            return r4
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getDownloadMediaAssetUrl() {
            r4 = this;
            int r0 = r4.getDownloadMediaAssetType()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            java.lang.String r2 = r4.getAssetRootDir()
            if (r2 == 0) goto L3b
            r3 = 2
            if (r0 != r3) goto L3b
            java.lang.String r4 = r4.getHlsAssetDir(r2)
            com.apple.android.music.playback.util.HlsDownloadInfo$Companion r0 = com.apple.android.music.playback.util.HlsDownloadInfo.Companion
            java.io.File r2 = new java.io.File
            r2.<init>(r4)
            com.apple.android.music.playback.util.HlsDownloadInfo r0 = r0.deserializing(r2)
            r0.isValid()
            boolean r2 = r0.isValid()
            if (r2 == 0) goto L57
            java.lang.String r0 = r0.getMasterManifest()
            java.io.File r1 = new java.io.File
            r1.<init>(r4, r0)
            android.net.Uri r4 = android.net.Uri.fromFile(r1)
            java.lang.String r1 = r4.toString()
            goto L57
        L3b:
            r2 = 1
            if (r0 != r2) goto L57
            java.lang.String r4 = r4.assetUrl
            android.net.Uri r4 = android.net.Uri.parse(r4)
            java.lang.String r4 = r4.getPath()
            if (r4 == 0) goto L57
            java.io.File r0 = new java.io.File
            r0.<init>(r4)
            android.net.Uri r4 = android.net.Uri.fromFile(r0)
            java.lang.String r1 = r4.toString()
        L57:
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getDownloadMediaAssetVariant() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getDuration() {
            r2 = this;
            long r0 = r2.duration
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.util.Map<java.lang.String, java.lang.Object> getEditorialVideos() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.editorialVideos
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getExplicitContentRating() {
            r0 = this;
            int r0 = r0.explicitContentRating
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getGenreName() {
            r0 = this;
            java.lang.String r0 = r0.genreName
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getLikeState() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getPersistentId() {
            r2 = this;
            long r0 = r2.persistentId
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getPlaybackEndpointParams() {
            r0 = this;
            java.lang.String r0 = r0.downloadParams
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getPlaybackEndpointType() {
            r0 = this;
            int r0 = r0.playbackEndpointType
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getPlaybackQueryParams() {
            r0 = this;
            java.lang.String r0 = r0.playbackQueryParams
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getPlaybackSource() {
            r2 = this;
            int r0 = r2.getDownloadMediaAssetType()
            if (r0 == 0) goto L9
            java.lang.String r2 = "downloaded"
            return r2
        L9:
            java.lang.String r0 = r2.getAssetUrl()
            if (r0 == 0) goto L20
            java.lang.String r1 = "file:"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L20
            boolean r0 = r2.isCacheable()
            if (r0 == 0) goto L20
            java.lang.String r2 = "cached"
            return r2
        L20:
            boolean r2 = r2.isCacheable()
            if (r2 == 0) goto L29
            java.lang.String r2 = "progressive-download"
            return r2
        L29:
            java.lang.String r2 = "url-streaming"
            return r2
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getPlaybackStoreId() {
            r0 = this;
            java.lang.String r0 = r0.f45707id
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getPlaylistItemPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getPlaylistSubscriptionStoreId() {
            r0 = this;
            java.lang.String r0 = r0.playlistId
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getRadioLikeState() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getRadioStationId() {
            r0 = this;
            java.lang.String r0 = r0.radioStationId
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.util.Date getReleaseDate() {
            r0 = this;
            java.util.Date r0 = r0.releaseDate
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getReportingAdamId() {
            r2 = this;
            long r0 = r2.reportingAdamId
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public com.apple.android.music.model.SocialProfile getSocialProfile() {
            r0 = this;
            com.apple.android.music.model.SocialProfile r0 = r0.socialProfile
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getStationProviderName() {
            r0 = this;
            java.lang.String r0 = r0.stationProviderName
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType getStreamType() {
            r0 = this;
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Other
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getSubscriptionStoreId() {
            r1 = this;
            java.lang.String r0 = r1.subscriptionStoreId
            if (r0 == 0) goto Le
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb
            goto Le
        Lb:
            java.lang.String r1 = r1.subscriptionStoreId
            return r1
        Le:
            java.lang.String r1 = r1.f45707id
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getType() {
            r0 = this;
            int r0 = r0.type
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean hasCustomLyrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean hasDynamicMetadata() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean hasLyricsAvailable() {
            r0 = this;
            boolean r0 = r0.lyricsAvailable
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean inLibrary() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isCacheable() {
            r1 = this;
            int r1 = r1.type
            r0 = 1
            if (r1 != r0) goto L6
            return r0
        L6:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isDownloadedAsset() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isExplicitContent() {
            r1 = this;
            int r1 = r1.explicitContentRating
            r0 = 500(0x1f4, float:7.0E-43)
            if (r1 < r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isFromCollaborativeContainer() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isFromContinuousPlayback() {
            r0 = this;
            boolean r0 = r0.isFromContinuousPlayback
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isLiveRadio() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isMediaKindVideo() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isPlayableContent() {
            r1 = this;
            int r0 = r1.type
            switch(r0) {
                case 1: goto L9;
                case 2: goto L9;
                case 3: goto L9;
                case 4: goto L9;
                case 5: goto L7;
                case 6: goto L7;
                case 7: goto L7;
                default: goto L5;
            }
        L5:
            r1 = 0
            return r1
        L7:
            r1 = 1
            return r1
        L9:
            boolean r1 = r1.available
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isRadioEpisode() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isVocalAttenuationAllowed() {
            r0 = this;
            boolean r0 = r0.isVocalAttenuationAllowed
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long reactionCount() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // java.io.Externalizable
    public void readExternal(java.io.ObjectInput r3) throws java.io.IOException, java.lang.ClassNotFoundException {
            r2 = this;
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.f45707id = r0
            long r0 = r3.readLong()
            r2.persistentId = r0
            int r0 = r3.readInt()
            r2.type = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.title = r0
            int r0 = r3.readInt()
            r2.playbackEndpointType = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.downloadParams = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.albumId = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.albumTitle = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.artistId = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.artistName = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.albumArtistName = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.url = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.artworkUrl = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.assetUrl = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.genreName = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.composerName = r0
            boolean r0 = r3.readBoolean()
            r2.available = r0
            long r0 = r3.readLong()
            r2.duration = r0
            boolean r0 = r3.readBoolean()
            r2.isVocalAttenuationAllowed = r0
            java.lang.Object r0 = r3.readObject()
            java.util.Date r0 = (java.util.Date) r0
            r2.releaseDate = r0
            int r0 = r3.readInt()
            r2.albumTrackNumber = r0
            int r0 = r3.readInt()
            r2.albumTrackCount = r0
            int r0 = r3.readInt()
            r2.albumDiscNumber = r0
            int r0 = r3.readInt()
            r2.albumDiscCount = r0
            int r0 = r3.readInt()
            r2.explicitContentRating = r0
            boolean r0 = r3.readBoolean()
            r2.lyricsAvailable = r0
            boolean r0 = r3.readBoolean()
            r2.shouldBookmarkPlayPosition = r0
            int r0 = r3.readInt()
            r2.artworkBgColor = r0
            boolean r0 = r3.readBoolean()
            r2.shouldShowComposerAsArtist = r0
            boolean r0 = r3.readBoolean()
            r2.isFromContinuousPlayback = r0
            int r0 = r3.readInt()
            r2.audioTraits = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.assetsRootDir = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.attribution = r0
            java.lang.Object r0 = r3.readObject()
            java.util.Map r0 = (java.util.Map) r0
            r2.editorialVideos = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.playbackQueryParams = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.cloudLibraryUniversalId = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.subscriptionStoreId = r0
            long r0 = r3.readLong()
            r2.reportingAdamId = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.playlistId = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String[] r0 = (java.lang.String[]) r0
            r2.artworkJoeColors = r0
            java.lang.Object r3 = r3.readObject()
            java.lang.String r3 = (java.lang.String) r3
            r2.radioStationId = r3
            return
    }

    public void setIsFromContinuousPlayback(boolean r1) {
            r0 = this;
            r0.isFromContinuousPlayback = r1
            return
    }

    public void setStationProviderName(java.lang.String r1) {
            r0 = this;
            r0.stationProviderName = r1
            return
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean shouldBookmarkPlayPosition() {
            r0 = this;
            boolean r0 = r0.shouldBookmarkPlayPosition
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean shouldShowComposerAsArtist() {
            r1 = this;
            java.lang.String r0 = r1.attribution
            if (r0 == 0) goto Ld
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld
            r0 = 1
            r1.shouldShowComposerAsArtist = r0
        Ld:
            boolean r1 = r1.shouldShowComposerAsArtist
            return r1
    }

    @Override // java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r3) throws java.io.IOException {
            r2 = this;
            java.lang.String r0 = r2.f45707id
            r3.writeObject(r0)
            long r0 = r2.persistentId
            r3.writeLong(r0)
            int r0 = r2.type
            r3.writeInt(r0)
            java.lang.String r0 = r2.title
            r3.writeObject(r0)
            int r0 = r2.playbackEndpointType
            r3.writeInt(r0)
            java.lang.String r0 = r2.downloadParams
            r3.writeObject(r0)
            java.lang.String r0 = r2.albumId
            r3.writeObject(r0)
            java.lang.String r0 = r2.albumTitle
            r3.writeObject(r0)
            java.lang.String r0 = r2.artistId
            r3.writeObject(r0)
            java.lang.String r0 = r2.artistName
            r3.writeObject(r0)
            java.lang.String r0 = r2.albumArtistName
            r3.writeObject(r0)
            java.lang.String r0 = r2.url
            r3.writeObject(r0)
            java.lang.String r0 = r2.artworkUrl
            r3.writeObject(r0)
            java.lang.String r0 = r2.assetUrl
            r3.writeObject(r0)
            java.lang.String r0 = r2.genreName
            r3.writeObject(r0)
            java.lang.String r0 = r2.composerName
            r3.writeObject(r0)
            boolean r0 = r2.available
            r3.writeBoolean(r0)
            long r0 = r2.duration
            r3.writeLong(r0)
            boolean r0 = r2.isVocalAttenuationAllowed
            r3.writeBoolean(r0)
            java.util.Date r0 = r2.releaseDate
            r3.writeObject(r0)
            int r0 = r2.albumTrackNumber
            r3.writeInt(r0)
            int r0 = r2.albumTrackCount
            r3.writeInt(r0)
            int r0 = r2.albumDiscNumber
            r3.writeInt(r0)
            int r0 = r2.albumDiscCount
            r3.writeInt(r0)
            int r0 = r2.explicitContentRating
            r3.writeInt(r0)
            boolean r0 = r2.lyricsAvailable
            r3.writeBoolean(r0)
            boolean r0 = r2.shouldBookmarkPlayPosition
            r3.writeBoolean(r0)
            int r0 = r2.artworkBgColor
            r3.writeInt(r0)
            boolean r0 = r2.shouldShowComposerAsArtist
            r3.writeBoolean(r0)
            boolean r0 = r2.isFromContinuousPlayback
            r3.writeBoolean(r0)
            int r0 = r2.audioTraits
            r3.writeInt(r0)
            java.lang.String r0 = r2.assetsRootDir
            r3.writeObject(r0)
            java.lang.String r0 = r2.attribution
            r3.writeObject(r0)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r2.editorialVideos
            r3.writeObject(r0)
            java.lang.String r0 = r2.playbackQueryParams
            r3.writeObject(r0)
            java.lang.String r0 = r2.cloudLibraryUniversalId
            r3.writeObject(r0)
            java.lang.String r0 = r2.subscriptionStoreId
            r3.writeObject(r0)
            long r0 = r2.reportingAdamId
            r3.writeLong(r0)
            java.lang.String r0 = r2.playlistId
            r3.writeObject(r0)
            java.lang.String[] r0 = r2.artworkJoeColors
            r3.writeObject(r0)
            java.lang.String r2 = r2.radioStationId
            r3.writeObject(r2)
            return
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            java.lang.String r4 = r2.f45707id
            r3.writeString(r4)
            long r0 = r2.persistentId
            r3.writeLong(r0)
            int r4 = r2.type
            r3.writeInt(r4)
            java.lang.String r4 = r2.title
            r3.writeString(r4)
            int r4 = r2.playbackEndpointType
            r3.writeInt(r4)
            java.lang.String r4 = r2.downloadParams
            r3.writeString(r4)
            java.lang.String r4 = r2.albumId
            r3.writeString(r4)
            java.lang.String r4 = r2.albumTitle
            r3.writeString(r4)
            java.lang.String r4 = r2.artistId
            r3.writeString(r4)
            java.lang.String r4 = r2.artistName
            r3.writeString(r4)
            java.lang.String r4 = r2.albumArtistName
            r3.writeString(r4)
            java.lang.String r4 = r2.url
            r3.writeString(r4)
            java.lang.String r4 = r2.artworkUrl
            r3.writeString(r4)
            java.lang.String r4 = r2.assetUrl
            r3.writeString(r4)
            java.lang.String r4 = r2.genreName
            r3.writeString(r4)
            java.lang.String r4 = r2.composerName
            r3.writeString(r4)
            boolean r4 = r2.available
            r3.writeByte(r4)
            long r0 = r2.duration
            r3.writeLong(r0)
            boolean r4 = r2.isVocalAttenuationAllowed
            r3.writeByte(r4)
            java.util.Date r4 = r2.releaseDate
            r3.writeSerializable(r4)
            int r4 = r2.albumTrackNumber
            r3.writeInt(r4)
            int r4 = r2.albumTrackCount
            r3.writeInt(r4)
            int r4 = r2.albumDiscNumber
            r3.writeInt(r4)
            int r4 = r2.albumDiscCount
            r3.writeInt(r4)
            int r4 = r2.explicitContentRating
            r3.writeInt(r4)
            boolean r4 = r2.lyricsAvailable
            r3.writeByte(r4)
            boolean r4 = r2.shouldBookmarkPlayPosition
            r3.writeInt(r4)
            int r4 = r2.artworkBgColor
            r3.writeInt(r4)
            boolean r4 = r2.shouldShowComposerAsArtist
            r3.writeInt(r4)
            boolean r4 = r2.isFromContinuousPlayback
            r3.writeInt(r4)
            int r4 = r2.audioTraits
            r3.writeInt(r4)
            java.lang.String r4 = r2.assetsRootDir
            r3.writeString(r4)
            java.lang.String r4 = r2.attribution
            r3.writeString(r4)
            java.util.Map<java.lang.String, java.lang.Object> r4 = r2.editorialVideos
            r3.writeMap(r4)
            java.lang.String r4 = r2.playbackQueryParams
            r3.writeString(r4)
            java.lang.String r4 = r2.cloudLibraryUniversalId
            r3.writeString(r4)
            java.lang.String r4 = r2.subscriptionStoreId
            r3.writeString(r4)
            long r0 = r2.reportingAdamId
            r3.writeLong(r0)
            java.lang.String r4 = r2.playlistId
            r3.writeString(r4)
            java.lang.String[] r4 = r2.artworkJoeColors
            java.lang.String r4 = com.apple.android.music.playback.util.SerializationUtils.serializeArtworkJoeColors(r4)
            r3.writeString(r4)
            java.lang.String r2 = r2.radioStationId
            r3.writeString(r2)
            return
    }
}
