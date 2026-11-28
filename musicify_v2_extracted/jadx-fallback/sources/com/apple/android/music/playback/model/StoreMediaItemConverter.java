package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class StoreMediaItemConverter {
    public StoreMediaItemConverter() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void applyArtworkJoeColors(com.apple.android.music.playback.model.StoreMediaItem r0, java.lang.String[] r1) {
            r0.artworkJoeColors = r1
            return
    }

    public static com.apple.android.music.playback.model.LibraryMediaItem applyEditorialVideo(com.apple.android.music.playback.model.LibraryMediaItem r0, java.util.Map<java.lang.String, java.lang.Object> r1) {
            r0.editorialVideos = r1
            return r0
    }

    public static com.apple.android.music.playback.model.StoreMediaItem applyEditorialVideo(com.apple.android.music.playback.model.StoreMediaItem r0, java.util.Map<java.lang.String, java.lang.Object> r1) {
            r0.editorialVideos = r1
            return r0
    }

    public static void applyEditorialVideo(com.apple.android.music.model.Song r0, java.util.Map<java.lang.String, java.lang.Object> r1) {
            r0.setEditorialVideos(r1)
            return
    }

    private static int convertContentRating(com.apple.android.music.model.PlaybackItem r3) {
            boolean r0 = r3 instanceof com.apple.android.music.model.BasePlaybackItem
            r1 = 100
            r2 = 500(0x1f4, float:7.0E-43)
            if (r0 == 0) goto L29
            com.apple.android.music.model.BasePlaybackItem r3 = (com.apple.android.music.model.BasePlaybackItem) r3
            com.apple.android.music.model.ContentRating r3 = r3.getContentRating()
            if (r3 != 0) goto L12
            r3 = 0
            return r3
        L12:
            java.lang.Integer r0 = r3.getValue()
            if (r0 == 0) goto L21
            java.lang.Integer r3 = r3.getValue()
            int r3 = r3.intValue()
            return r3
        L21:
            boolean r3 = r3.isExplicit()
            if (r3 == 0) goto L28
            return r2
        L28:
            return r1
        L29:
            boolean r3 = r3.isExplicit()
            if (r3 == 0) goto L30
            return r2
        L30:
            return r1
    }

    private static int convertType(int r2) {
            r0 = 1
            if (r2 == r0) goto L2b
            r1 = 2
            if (r2 == r1) goto L2a
            r1 = 14
            if (r2 == r1) goto L28
            r1 = 27
            if (r2 == r1) goto L26
            r1 = 36
            if (r2 == r1) goto L2b
            r0 = 42
            if (r2 == r0) goto L24
            r0 = 30
            if (r2 == r0) goto L22
            r0 = 31
            if (r2 == r0) goto L20
            r2 = 0
            return r2
        L20:
            r2 = 7
            return r2
        L22:
            r2 = 3
            return r2
        L24:
            r2 = 5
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

    public static com.apple.android.music.playback.model.StoreMediaItem fromPlaybackItem(com.apple.android.music.model.PlaybackItem r8) {
            java.lang.String r0 = r8.getSubscriptionStoreId()
            if (r0 == 0) goto Le
            java.lang.String r1 = "0"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L12
        Le:
            java.lang.String r0 = r8.getId()
        L12:
            com.apple.android.music.playback.model.StoreMediaItem r1 = new com.apple.android.music.playback.model.StoreMediaItem
            r1.<init>()
            r1.f45707id = r0
            long r2 = r8.getPersistentId()
            r1.persistentId = r2
            int r0 = r8.getContentType()
            int r0 = convertType(r0)
            r1.type = r0
            int r0 = r8.getPlaybackEndpointType()
            r1.playbackEndpointType = r0
            java.lang.String r0 = r8.getDownloadParams()
            r1.downloadParams = r0
            java.lang.String r0 = r8.getTitle()
            r1.title = r0
            java.lang.String r0 = r8.getCollectionId()
            r1.albumId = r0
            java.lang.String r0 = r8.getCollectionName()
            r1.albumTitle = r0
            java.lang.String r0 = r8.getArtistName()
            r1.artistName = r0
            java.lang.String r0 = r8.getArtistName()
            r1.albumArtistName = r0
            java.lang.String r0 = r8.getUrl()
            r1.url = r0
            java.lang.String r0 = r8.getImageUrl()
            r1.artworkUrl = r0
            java.lang.String r0 = r8.getArtworkBGColor()
            int r0 = com.apple.android.music.utils.F.o(r0)
            r1.artworkBgColor = r0
            java.lang.String[] r0 = r8.getArtworkJoeColors()
            r1.artworkJoeColors = r0
            r0 = 0
            r1.genreName = r0
            java.lang.String r2 = getComposerName(r8)
            r1.composerName = r2
            boolean r2 = r8.isAvailable()
            r1.available = r2
            long r2 = r8.getPlaybackDuration()
            r1.duration = r2
            java.lang.String r2 = getAttribution(r8)
            r1.attribution = r2
            boolean r2 = r8.isVocalAttenuationAllowed()
            r1.isVocalAttenuationAllowed = r2
            boolean r2 = r8 instanceof com.apple.android.music.model.BasePlaybackItem
            r3 = 0
            if (r2 == 0) goto La3
            r2 = r8
            com.apple.android.music.model.BasePlaybackItem r2 = (com.apple.android.music.model.BasePlaybackItem) r2
            java.lang.String r4 = r2.getArtistId()
            r1.artistId = r4
            boolean r2 = r2.isStrictLibraryInstance()
            goto La4
        La3:
            r2 = r3
        La4:
            r4 = 1000(0x3e8, double:4.94E-321)
            if (r2 == 0) goto Lbe
            int r2 = r8.getContentType()
            r6 = 27
            if (r2 == r6) goto Lc3
            int r2 = r8.getContentType()
            r6 = 30
            if (r2 == r6) goto Lc3
            long r6 = r1.duration
            long r6 = r6 * r4
            r1.duration = r6
            goto Lc3
        Lbe:
            long r6 = r1.duration
            long r6 = r6 * r4
            r1.duration = r6
        Lc3:
            long r4 = r1.duration
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 > 0) goto Lcf
            r4 = -1
            r1.duration = r4
        Lcf:
            r1.releaseDate = r0
            int r0 = r8.getTrackNumber()
            r1.albumTrackNumber = r0
            int r0 = r8.getAlbumDiscNumber()
            r1.albumDiscNumber = r0
            r1.albumDiscCount = r3
            int r0 = convertContentRating(r8)
            r1.explicitContentRating = r0
            boolean r0 = r8.hasLyrics()
            r1.lyricsAvailable = r0
            java.lang.String r0 = r8.getDownloadLocation()
            if (r0 == 0) goto L10b
            java.io.File r2 = new java.io.File
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            java.io.File r4 = com.apple.android.music.download.a.b(r4)
            r2.<init>(r4, r0)
            android.net.Uri r0 = android.net.Uri.fromFile(r2)
            java.lang.String r0 = r0.toString()
            r1.assetUrl = r0
            goto L111
        L10b:
            java.lang.String r0 = r8.getAssetUrl()
            r1.assetUrl = r0
        L111:
            boolean r0 = r8.shouldBookmarkPlayPosition()
            r1.shouldBookmarkPlayPosition = r0
            int r0 = r8.getContentType()
            r2 = 1
            if (r0 == r2) goto L127
            int r0 = r8.getContentType()
            r2 = 36
            if (r0 == r2) goto L127
            goto L12e
        L127:
            r0 = r8
            com.apple.android.music.model.Song r0 = (com.apple.android.music.model.Song) r0
            boolean r3 = r0.isShowComposer()
        L12e:
            r1.shouldShowComposerAsArtist = r3
            int r0 = r8.getAudioTraits()
            r1.audioTraits = r0
            java.lang.String r0 = r8.getAssetRootDir()
            r1.assetsRootDir = r0
            boolean r0 = r8.isContinuousPlayback()
            r1.isFromContinuousPlayback = r0
            boolean r0 = r8 instanceof com.apple.android.music.model.Song
            if (r0 == 0) goto L14f
            r0 = r8
            com.apple.android.music.model.Song r0 = (com.apple.android.music.model.Song) r0
            java.util.Map r0 = r0.getEditorialVideos()
            r1.editorialVideos = r0
        L14f:
            java.util.Collection r0 = r8.getSocialProfiles()
            if (r0 == 0) goto L169
            java.util.Iterator r0 = r0.iterator()
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L169
            java.lang.Object r0 = r0.next()
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            com.apple.android.music.model.SocialProfile r0 = (com.apple.android.music.model.SocialProfile) r0
            r1.socialProfile = r0
        L169:
            java.lang.String r8 = r8.getRadioStationId()
            r1.radioStationId = r8
            return r1
    }

    private static java.lang.String getAttribution(com.apple.android.music.model.PlaybackItem r1) {
            boolean r0 = r1 instanceof com.apple.android.music.model.Song
            if (r0 == 0) goto Lb
            com.apple.android.music.model.Song r1 = (com.apple.android.music.model.Song) r1
            java.lang.String r1 = r1.getAttribution()
            return r1
        Lb:
            r1 = 0
            return r1
    }

    private static java.lang.String getComposerName(com.apple.android.music.model.PlaybackItem r1) {
            boolean r0 = r1 instanceof com.apple.android.music.model.Song
            if (r0 == 0) goto Lb
            com.apple.android.music.model.Song r1 = (com.apple.android.music.model.Song) r1
            java.lang.String r1 = r1.getComposerName()
            return r1
        Lb:
            r1 = 0
            return r1
    }
}
