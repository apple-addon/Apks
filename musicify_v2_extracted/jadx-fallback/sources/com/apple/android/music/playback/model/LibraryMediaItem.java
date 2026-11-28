package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LibraryMediaItem implements com.apple.android.music.playback.model.PlayerMediaItem, java.io.Serializable {
    public static final android.os.Parcelable.Creator<com.apple.android.music.playback.model.LibraryMediaItem> CREATOR = null;
    public static final java.lang.String IMAGE_URI_PREFIX = "library:///";
    private java.lang.String downloadMediaAssetUrl;
    java.util.Map<java.lang.String, java.lang.Object> editorialVideos;
    private com.apple.android.music.model.PlaybackItem playbackItem;


    static {
            com.apple.android.music.playback.model.LibraryMediaItem$1 r0 = new com.apple.android.music.playback.model.LibraryMediaItem$1
            r0.<init>()
            com.apple.android.music.playback.model.LibraryMediaItem.CREATOR = r0
            return
    }

    private LibraryMediaItem(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.editorialVideos = r0
            r0 = 0
            r1.downloadMediaAssetUrl = r0
            java.io.Serializable r2 = r2.readSerializable()
            com.apple.android.music.model.PlaybackItem r2 = (com.apple.android.music.model.PlaybackItem) r2
            r1.playbackItem = r2
            return
    }

    public /* synthetic */ LibraryMediaItem(android.os.Parcel r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public LibraryMediaItem(com.apple.android.music.model.PlaybackItem r2) {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.editorialVideos = r0
            r0 = 0
            r1.downloadMediaAssetUrl = r0
            r1.playbackItem = r2
            return
    }

    private int placeholderImageId() {
            r2 = this;
            com.apple.android.music.model.PlaybackItem r0 = r2.playbackItem
            int r0 = r0.getContentType()
            r1 = 2
            if (r0 == r1) goto L4b
            r1 = 4
            if (r0 == r1) goto L2f
            r2 = 6
            if (r0 == r2) goto L2b
            r2 = 14
            if (r0 == r2) goto L4b
            r2 = 30
            if (r0 == r2) goto L27
            r2 = 33
            if (r0 == r2) goto L4b
            r2 = 26
            if (r0 == r2) goto L4b
            r2 = 27
            if (r0 == r2) goto L4b
            r2 = 2131232650(0x7f08078a, float:1.8081415E38)
            return r2
        L27:
            r2 = 2131232649(0x7f080789, float:1.8081413E38)
            return r2
        L2b:
            r2 = 2131232645(0x7f080785, float:1.8081405E38)
            return r2
        L2f:
            com.apple.android.music.model.PlaybackItem r0 = r2.playbackItem
            boolean r0 = r0.isSmart()
            if (r0 == 0) goto L3b
            r2 = 2131232653(0x7f08078d, float:1.8081421E38)
            return r2
        L3b:
            com.apple.android.music.model.PlaybackItem r2 = r2.playbackItem
            boolean r2 = r2.isSmartGenius()
            if (r2 == 0) goto L47
            r2 = 2131232651(0x7f08078b, float:1.8081417E38)
            return r2
        L47:
            r2 = 2131232647(0x7f080787, float:1.808141E38)
            return r2
        L4b:
            r2 = 2131232654(0x7f08078e, float:1.8081423E38)
            return r2
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public void addAssetForFlavor(java.lang.String r1, com.apple.android.music.playback.model.MediaItemAsset r2) {
            r0 = this;
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Not implemented"
            r0.<init>(r1)
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String assetsRootDir() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int containerCollaboratorStatus() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            int r0 = r0.containerCollaboratorStatus()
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
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.getArtistName()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAlbumDiscCount() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAlbumDiscNumber() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            int r0 = r0.getAlbumDiscNumber()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getAlbumSubscriptionStoreId() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.getCollectionId()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getAlbumTitle() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.getCollectionName()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAlbumTrackCount() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAlbumTrackNumber() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            int r0 = r0.getTrackNumber()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getArtistName() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.getArtistName()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getArtistSubscriptionStoreId() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            com.apple.android.music.model.BasePlaybackItem r0 = (com.apple.android.music.model.BasePlaybackItem) r0
            java.lang.String r0 = r0.getArtistId()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getArtworkBackgroundColor() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.getArtworkBGColor()
            int r0 = com.apple.android.music.utils.F.o(r0)
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String[] getArtworkJoeColors() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String[] r0 = r0.getArtworkJoeColors()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getArtworkUrl() {
            r1 = this;
            r0 = 600(0x258, float:8.41E-43)
            java.lang.String r1 = r1.getArtworkUrl(r0, r0)
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getArtworkUrl(int r7, int r8) {
            r6 = this;
            com.apple.android.music.model.PlaybackItem r7 = r6.playbackItem
            int r7 = r7.getContentType()
            r8 = 2
            if (r7 == r8) goto L19
            r8 = 27
            if (r7 == r8) goto L19
            r8 = 30
            if (r7 == r8) goto L19
            com.apple.android.music.model.PlaybackItem r7 = r6.playbackItem
            long r7 = r7.getCollectionPersistentId()
            r0 = 3
            goto L25
        L19:
            com.apple.android.music.model.PlaybackItem r7 = r6.playbackItem
            long r7 = r7.getPersistentId()
            com.apple.android.music.model.PlaybackItem r0 = r6.playbackItem
            int r0 = r0.getContentType()
        L25:
            r1 = 0
            int r3 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r3 != 0) goto L2d
            r6 = 0
            return r6
        L2d:
            android.net.Uri$Builder r3 = new android.net.Uri$Builder
            r3.<init>()
            java.lang.String r4 = "content"
            android.net.Uri$Builder r4 = r3.scheme(r4)
            java.lang.String r5 = "com.apple.android.music.provider.ArtworkProvider"
            android.net.Uri$Builder r4 = r4.authority(r5)
            java.lang.String r5 = "library"
            android.net.Uri$Builder r4 = r4.appendPath(r5)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            android.net.Uri$Builder r0 = r4.appendPath(r0)
            java.lang.String r4 = java.lang.String.valueOf(r7)
            android.net.Uri$Builder r0 = r0.appendPath(r4)
            int r4 = r6.placeholderImageId()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r0.appendPath(r4)
            com.apple.android.music.model.PlaybackItem r0 = r6.playbackItem
            java.util.Map r0 = r0.getAllArtworkTokens()
            com.apple.android.music.model.ArtworkVariantType r4 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L7a
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L7a
            java.lang.String r4 = "token"
            r3.appendQueryParameter(r4, r0)
        L7a:
            com.apple.android.music.model.PlaybackItem r6 = r6.playbackItem
            long r4 = r6.getPersistentId()
            int r6 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r6 == 0) goto L91
            int r6 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r6 == 0) goto L91
            java.lang.String r6 = "trackPid"
            java.lang.String r7 = java.lang.String.valueOf(r4)
            r3.appendQueryParameter(r6, r7)
        L91:
            android.net.Uri r6 = r3.build()
            java.lang.String r6 = r6.toString()
            return r6
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getAssetUrl() {
            r0 = this;
            java.lang.String r0 = r0.getDownloadMediaAssetUrl()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public android.util.Pair<java.lang.String, java.lang.String> getAssetUrlForPreferredFlavor(java.lang.String[] r1) {
            r0 = this;
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Not implemented"
            r0.<init>(r1)
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getAttribution() {
            r0 = this;
            java.lang.String r0 = r0.getComposerName()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAudioTraits() {
            r1 = this;
            com.apple.android.music.model.PlaybackItem r1 = r1.playbackItem
            boolean r0 = r1 instanceof com.apple.android.music.model.Song
            if (r0 == 0) goto Ld
            com.apple.android.music.model.Song r1 = (com.apple.android.music.model.Song) r1
            int r1 = r1.getAudioTraits()
            return r1
        Ld:
            r1 = 0
            return r1
    }

    public long getCloudId() {
            r2 = this;
            com.apple.android.music.model.PlaybackItem r2 = r2.playbackItem
            long r0 = r2.getCloudId()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getCloudLibraryUniversalId() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.getCloudLibraryUniversalId()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getCollectionPersistentId() {
            r2 = this;
            com.apple.android.music.model.PlaybackItem r2 = r2.playbackItem
            long r0 = r2.getCollectionPersistentId()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getComposerName() {
            r1 = this;
            com.apple.android.music.model.PlaybackItem r1 = r1.playbackItem
            boolean r0 = r1 instanceof com.apple.android.music.model.Song
            if (r0 == 0) goto Ld
            com.apple.android.music.model.Song r1 = (com.apple.android.music.model.Song) r1
            java.lang.String r1 = r1.getComposerName()
            return r1
        Ld:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getCustomLyrics() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.customLyrics()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getDownloadMediaAssetType() {
            r4 = this;
            com.apple.android.music.model.PlaybackItem r0 = r4.playbackItem
            java.lang.String r0 = r0.getDownloadLocation()
            if (r0 == 0) goto L52
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            java.io.File r1 = com.apple.android.music.download.a.b(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "HLS"
            java.lang.String r3 = r3.toLowerCase()
            r2.append(r3)
            java.lang.String r3 = java.io.File.separator
            r2.append(r3)
            com.apple.android.music.model.PlaybackItem r4 = r4.playbackItem
            java.lang.String r4 = r4.getId()
            r2.append(r4)
            r2.append(r3)
            r2.append(r0)
            java.lang.String r4 = r2.toString()
            java.io.File r2 = new java.io.File
            r2.<init>(r1, r4)
            boolean r4 = r2.exists()
            if (r4 == 0) goto L45
            r4 = 2
            return r4
        L45:
            java.io.File r4 = new java.io.File
            r4.<init>(r1, r0)
            boolean r4 = r4.exists()
            if (r4 == 0) goto L52
            r4 = 1
            return r4
        L52:
            r4 = 0
            return r4
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getDownloadMediaAssetUrl() {
            r5 = this;
            java.lang.String r0 = r5.downloadMediaAssetUrl
            if (r0 == 0) goto L5
            return r0
        L5:
            int r0 = r5.getDownloadMediaAssetType()
            if (r0 != 0) goto Ld
            r5 = 0
            return r5
        Ld:
            com.apple.android.music.model.PlaybackItem r1 = r5.playbackItem
            java.lang.String r1 = r1.getDownloadLocation()
            if (r1 == 0) goto L6a
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            java.io.File r2 = com.apple.android.music.download.a.b(r2)
            r3 = 2
            if (r0 != r3) goto L58
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "HLS"
            java.lang.String r3 = r3.toLowerCase()
            r0.append(r3)
            java.lang.String r3 = java.io.File.separator
            r0.append(r3)
            com.apple.android.music.model.PlaybackItem r4 = r5.playbackItem
            java.lang.String r4 = r4.getId()
            r0.append(r4)
            r0.append(r3)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.io.File r1 = new java.io.File
            r1.<init>(r2, r0)
            android.net.Uri r0 = android.net.Uri.fromFile(r1)
            java.lang.String r0 = r0.toString()
            r5.downloadMediaAssetUrl = r0
            goto L6a
        L58:
            r3 = 1
            if (r0 != r3) goto L6a
            java.io.File r0 = new java.io.File
            r0.<init>(r2, r1)
            android.net.Uri r0 = android.net.Uri.fromFile(r0)
            java.lang.String r0 = r0.toString()
            r5.downloadMediaAssetUrl = r0
        L6a:
            java.lang.String r5 = r5.downloadMediaAssetUrl
            return r5
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getDownloadMediaAssetVariant() {
            r4 = this;
            com.apple.android.music.model.PlaybackItem r0 = r4.playbackItem
            java.lang.String r0 = r0.getDownloadLocation()
            if (r0 == 0) goto L48
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.io.File r0 = com.apple.android.music.download.a.b(r0)
            java.io.File r1 = new java.io.File
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "HLS"
            java.lang.String r3 = r3.toLowerCase()
            r2.append(r3)
            java.lang.String r3 = java.io.File.separator
            r2.append(r3)
            com.apple.android.music.model.PlaybackItem r4 = r4.playbackItem
            java.lang.String r4 = r4.getId()
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r1.<init>(r0, r4)
            com.apple.android.music.playback.util.HlsDownloadInfo$Companion r4 = com.apple.android.music.playback.util.HlsDownloadInfo.Companion
            com.apple.android.music.playback.util.HlsDownloadInfo r4 = r4.deserializing(r1)
            boolean r0 = r4.isValid()
            if (r0 == 0) goto L48
            int r4 = r4.getVariantIndex()
            return r4
        L48:
            r4 = -1
            return r4
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getDuration() {
            r4 = this;
            com.apple.android.music.model.PlaybackItem r0 = r4.playbackItem
            long r0 = r0.getPlaybackDuration()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L24
            com.apple.android.music.model.PlaybackItem r2 = r4.playbackItem
            int r2 = r2.getContentType()
            r3 = 27
            if (r2 == r3) goto L23
            com.apple.android.music.model.PlaybackItem r4 = r4.playbackItem
            int r4 = r4.getContentType()
            r2 = 30
            if (r4 == r2) goto L23
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r2
        L23:
            return r0
        L24:
            r0 = -1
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
            r1 = this;
            com.apple.android.music.model.PlaybackItem r1 = r1.playbackItem
            com.apple.android.music.model.BasePlaybackItem r1 = (com.apple.android.music.model.BasePlaybackItem) r1
            com.apple.android.music.model.ContentRating r1 = r1.getContentRating()
            if (r1 == 0) goto L19
            java.lang.Integer r0 = r1.getValue()
            if (r0 == 0) goto L19
            java.lang.Integer r1 = r1.getValue()
            int r1 = r1.intValue()
            return r1
        L19:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getGenreName() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getLikeState() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            int r0 = r0.getLikeState()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getPersistentId() {
            r2 = this;
            com.apple.android.music.model.PlaybackItem r2 = r2.playbackItem
            long r0 = r2.getPersistentId()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getPlaybackEndpointParams() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.getDownloadParams()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getPlaybackEndpointType() {
            r1 = this;
            com.apple.android.music.model.PlaybackItem r1 = r1.playbackItem
            int r1 = r1.getPlaybackEndpointType()
            r0 = 1
            if (r1 == r0) goto L11
            r0 = 2
            if (r1 == r0) goto L11
            r0 = 3
            if (r1 == r0) goto L11
            r1 = 0
            return r1
        L11:
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getPlaybackQueryParams() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getPlaybackSource() {
            r2 = this;
            boolean r0 = r2.isDownloadedAsset()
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
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.getId()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getPlaylistItemPersistentId() {
            r2 = this;
            com.apple.android.music.model.PlaybackItem r2 = r2.playbackItem
            long r0 = r2.getPlaylistItemPersistentId()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getPlaylistSubscriptionStoreId() {
            r0 = this;
            r0 = 0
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
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.getRadioStationId()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.util.Date getReleaseDate() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getReportingAdamId() {
            r2 = this;
            com.apple.android.music.model.PlaybackItem r2 = r2.playbackItem
            long r0 = r2.getReportingAdamId()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public com.apple.android.music.model.SocialProfile getSocialProfile() {
            r1 = this;
            com.apple.android.music.model.PlaybackItem r0 = r1.playbackItem
            java.util.Collection r0 = r0.getSocialProfiles()
            if (r0 == 0) goto L1f
            com.apple.android.music.model.PlaybackItem r1 = r1.playbackItem
            java.util.Collection r1 = r1.getSocialProfiles()
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L1f
            java.util.Iterator r1 = r1.iterator()
            java.lang.Object r1 = r1.next()
            com.apple.android.music.model.SocialProfile r1 = (com.apple.android.music.model.SocialProfile) r1
            return r1
        L1f:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getStationProviderName() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.getStationProviderName()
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
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.getSubscriptionStoreId()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getTitle() {
            r2 = this;
            com.apple.android.music.model.PlaybackItem r0 = r2.playbackItem
            int r0 = r0.getShowWorkAsDisplayName()
            r1 = 1
            if (r0 != r1) goto L30
            com.apple.android.music.model.PlaybackItem r0 = r2.playbackItem
            java.lang.String r0 = r0.getWorkName()
            if (r0 == 0) goto L30
            com.apple.android.music.model.PlaybackItem r0 = r2.playbackItem
            java.lang.String r0 = r0.getMovementName()
            if (r0 == 0) goto L30
            com.apple.android.music.model.PlaybackItem r0 = r2.playbackItem
            java.lang.String r0 = r0.getWorkName()
            java.lang.String r1 = ": "
            java.lang.String r0 = r0.concat(r1)
            com.apple.android.music.model.PlaybackItem r2 = r2.playbackItem
            java.lang.String r2 = r2.getMovementName()
            java.lang.String r2 = r0.concat(r2)
            return r2
        L30:
            com.apple.android.music.model.PlaybackItem r2 = r2.playbackItem
            java.lang.String r2 = r2.getTitle()
            return r2
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getType() {
            r2 = this;
            com.apple.android.music.model.PlaybackItem r2 = r2.playbackItem
            int r2 = r2.getContentType()
            r0 = 1
            if (r2 == r0) goto L2b
            r1 = 2
            if (r2 == r1) goto L2a
            r1 = 14
            if (r2 == r1) goto L28
            r1 = 27
            if (r2 == r1) goto L26
            r1 = 30
            if (r2 == r1) goto L24
            r1 = 36
            if (r2 == r1) goto L2b
            r0 = 42
            if (r2 == r0) goto L22
            r2 = 0
            return r2
        L22:
            r2 = 5
            return r2
        L24:
            r2 = 3
            return r2
        L26:
            r2 = 4
            return r2
        L28:
            r2 = 6
            return r2
        L2a:
            return r1
        L2b:
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getUrl() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.getUrl()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean hasCustomLyrics() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            boolean r0 = r0.hasCustomLyrics()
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
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            boolean r0 = r0.hasLyrics()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean hasOfflineLyrics() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            boolean r0 = r0.hasOfflineLyrics()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean inLibrary() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            boolean r0 = r0.isInLibrary()
            return r0
    }

    public boolean isAvailable() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            boolean r0 = r0.isAvailable()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isCacheable() {
            r2 = this;
            com.apple.android.music.model.PlaybackItem r2 = r2.playbackItem
            int r2 = r2.getContentType()
            r0 = 1
            if (r2 == r0) goto Lf
            r1 = 36
            if (r2 == r1) goto Lf
            r2 = 0
            return r2
        Lf:
            return r0
    }

    public boolean isDownloaded() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            boolean r0 = r0.isDownloaded()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isDownloadedAsset() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.getDownloadLocation()
            if (r0 == 0) goto L10
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L10
            r0 = 1
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isExplicitContent() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            boolean r0 = r0.isExplicit()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isFromCollaborativeContainer() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            boolean r0 = r0.isFromCollaborativeContainer()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isFromContinuousPlayback() {
            r0 = this;
            r0 = 0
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
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            boolean r0 = r0.isAvailable()
            return r0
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
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            boolean r0 = r0.isVocalAttenuationAllowed()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String offlineLyricsFilePath() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            java.lang.String r0 = r0.offlineLyricsFilePath()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long reactionCount() {
            r2 = this;
            com.apple.android.music.model.PlaybackItem r2 = r2.playbackItem
            long r0 = r2.reactionCount()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean shouldBookmarkPlayPosition() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            boolean r0 = r0.shouldBookmarkPlayPosition()
            return r0
    }

    public boolean shouldReportPlayActivity() {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            boolean r0 = r0.shouldReportPlayActivity()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean shouldShowComposerAsArtist() {
            r1 = this;
            com.apple.android.music.model.PlaybackItem r1 = r1.playbackItem
            boolean r0 = r1 instanceof com.apple.android.music.model.Song
            if (r0 == 0) goto Ld
            com.apple.android.music.model.Song r1 = (com.apple.android.music.model.Song) r1
            boolean r1 = r1.isShowComposer()
            return r1
        Ld:
            r1 = 0
            return r1
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            com.apple.android.music.model.PlaybackItem r0 = r0.playbackItem
            r1.writeSerializable(r0)
            return
    }
}
