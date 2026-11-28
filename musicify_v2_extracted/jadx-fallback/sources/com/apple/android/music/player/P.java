package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.player.P f46089a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.Gson f46090b = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ p169hi.b f46091a = null;

        static {
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType[] r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.player.P.a.f46091a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46092a = null;

        static {
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType[] r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r1 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.HLS     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r1 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.PLS     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r1 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.M3U     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r1 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Shoutcast     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.player.P.b.f46092a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.apple.android.music.model.BasePlaybackItem {
        @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
        public final boolean hasVideo() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends com.apple.android.music.model.BasePlaybackItem {
        @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
        public final boolean hasVideo() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    static {
            com.apple.android.music.player.P r0 = new com.apple.android.music.player.P
            r0.<init>()
            com.apple.android.music.player.P.f46089a = r0
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            com.apple.android.music.player.P.f46090b = r0
            return
    }

    public static final com.apple.android.music.model.BaseContentItem a(p509z3.y r8) {
            r0 = 0
            if (r8 == 0) goto Le
            android.os.Bundle r1 = r8.f87167J
            if (r1 == 0) goto Le
            java.lang.String r2 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_TYPE"
            int r1 = r1.getInt(r2, r0)
            goto Lf
        Le:
            r1 = r0
        Lf:
            r2 = 0
            r3 = 4
            r4 = 3
            r5 = 2
            if (r1 == 0) goto L47
            r0 = 6
            if (r1 == r0) goto L30
            if (r1 == r5) goto L2a
            if (r1 == r4) goto L30
            if (r1 == r3) goto L24
            com.apple.android.music.model.Album r0 = new com.apple.android.music.model.Album
            r0.<init>()
            goto L4d
        L24:
            com.apple.android.music.model.Artist r0 = new com.apple.android.music.model.Artist
            r0.<init>()
            goto L4d
        L2a:
            com.apple.android.music.model.Playlist r0 = new com.apple.android.music.model.Playlist
            r0.<init>()
            goto L4d
        L30:
            com.apple.android.music.model.RadioStation r0 = new com.apple.android.music.model.RadioStation
            r0.<init>()
            if (r8 == 0) goto L42
            android.os.Bundle r1 = r8.f87167J
            if (r1 == 0) goto L42
            java.lang.String r6 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_HASH_ID"
            java.lang.String r1 = r1.getString(r6)
            goto L43
        L42:
            r1 = r2
        L43:
            r0.setHashId(r1)
            goto L4d
        L47:
            com.apple.android.music.model.BaseContentItem r1 = new com.apple.android.music.model.BaseContentItem
            r1.<init>(r0)
            r0 = r1
        L4d:
            if (r8 == 0) goto L7d
            android.os.Bundle r1 = r8.f87167J
            if (r1 == 0) goto L7d
            java.lang.String r6 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"
            java.lang.String r6 = r1.getString(r6)
            if (r6 == 0) goto L5e
            r0.setId(r6)
        L5e:
            java.lang.String r6 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_PERSISTENT_ID"
            long r6 = r1.getLong(r6)
            r0.setPersistentId(r6)
            java.lang.String r6 = "com.apple.android.music.playback.metadata.CONTAINER_ARTWORK_TOKEN"
            java.lang.String r6 = r1.getString(r6)
            if (r6 == 0) goto L72
            r0.setArtworkToken(r6)
        L72:
            java.lang.String r6 = "com.apple.android.music.playback.playbackstate.EXTRA_SOURCE_CONTAINER_TITLE"
            java.lang.String r1 = r1.getString(r6)
            if (r1 == 0) goto L7d
            r0.setTitle(r1)
        L7d:
            boolean r1 = r0 instanceof com.apple.android.music.model.RadioStation
            if (r1 == 0) goto Le3
            if (r8 == 0) goto L94
            android.os.Bundle r1 = r8.f87167J
            if (r1 == 0) goto L94
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r6 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Other
            int r6 = r6.ordinal()
            java.lang.String r7 = "com.apple.android.music.playback.metadata.METADATA_KEY_STREAM_TYPE"
            int r1 = r1.getInt(r7, r6)
            goto L9a
        L94:
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r1 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Other
            int r1 = r1.ordinal()
        L9a:
            hi.b r6 = com.apple.android.music.player.P.a.f46091a
            java.lang.Object r1 = p042bi.v.e0(r1, r6)
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r1 = (com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType) r1
            if (r1 != 0) goto La6
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r1 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Other
        La6:
            r6 = r0
            com.apple.android.music.model.RadioStation r6 = (com.apple.android.music.model.RadioStation) r6
            com.apple.android.music.player.P r7 = com.apple.android.music.player.P.f46089a
            r7.getClass()
            if (r1 != 0) goto Lb2
            r1 = -1
            goto Lba
        Lb2:
            int[] r7 = com.apple.android.music.player.P.b.f46092a
            int r1 = r1.ordinal()
            r1 = r7[r1]
        Lba:
            r7 = 1
            if (r1 == r7) goto Lcf
            if (r1 == r5) goto Lcc
            if (r1 == r4) goto Lc9
            if (r1 == r3) goto Lc6
            com.apple.android.music.model.RadioStation$StreamType r1 = com.apple.android.music.model.RadioStation.StreamType.Other
            goto Ld1
        Lc6:
            com.apple.android.music.model.RadioStation$StreamType r1 = com.apple.android.music.model.RadioStation.StreamType.Shoutcast
            goto Ld1
        Lc9:
            com.apple.android.music.model.RadioStation$StreamType r1 = com.apple.android.music.model.RadioStation.StreamType.M3U
            goto Ld1
        Lcc:
            com.apple.android.music.model.RadioStation$StreamType r1 = com.apple.android.music.model.RadioStation.StreamType.PLS
            goto Ld1
        Lcf:
            com.apple.android.music.model.RadioStation$StreamType r1 = com.apple.android.music.model.RadioStation.StreamType.HLS
        Ld1:
            r6.setStreamType(r1)
            if (r8 == 0) goto Le0
            android.os.Bundle r8 = r8.f87167J
            if (r8 == 0) goto Le0
            java.lang.String r1 = "com.apple.android.music.playback.metadata.STATION_PROVIDER_NAME"
            java.lang.String r2 = r8.getString(r1)
        Le0:
            r6.setStationProviderName(r2)
        Le3:
            return r0
    }

    public static final com.apple.android.music.model.PlaybackItem b(p509z3.y r10) {
            java.lang.String r0 = "metadata"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = 0
            android.os.Bundle r1 = r10.f87167J
            if (r1 != 0) goto L10
            com.apple.android.music.player.P$d r10 = new com.apple.android.music.player.P$d
            r10.<init>(r0)
            return r10
        L10:
            java.lang.String r2 = "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"
            int r2 = r1.getInt(r2)
            java.lang.String r3 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_TYPE"
            int r3 = r1.getInt(r3, r0)
            r4 = 1
            r5 = 2
            if (r2 == r4) goto L5c
            if (r2 == r5) goto L56
            r6 = 3
            if (r2 == r6) goto L50
            r7 = 5
            if (r2 == r7) goto L4a
            r7 = 6
            if (r2 == r7) goto L44
            if (r3 == r6) goto L35
            if (r3 == r7) goto L35
            com.apple.android.music.player.P$c r2 = new com.apple.android.music.player.P$c
            r2.<init>(r0)
            goto L61
        L35:
            com.apple.android.music.model.RadioStation r2 = new com.apple.android.music.model.RadioStation
            r2.<init>()
            java.lang.String r3 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_HASH_ID"
            java.lang.String r3 = r1.getString(r3)
            r2.setHashId(r3)
            goto L61
        L44:
            com.apple.android.music.model.UploadedVideo r2 = new com.apple.android.music.model.UploadedVideo
            r2.<init>()
            goto L61
        L4a:
            com.apple.android.music.model.UploadedSong r2 = new com.apple.android.music.model.UploadedSong
            r2.<init>()
            goto L61
        L50:
            com.apple.android.music.model.Movie r2 = new com.apple.android.music.model.Movie
            r2.<init>()
            goto L61
        L56:
            com.apple.android.music.model.MusicVideo r2 = new com.apple.android.music.model.MusicVideo
            r2.<init>()
            goto L61
        L5c:
            com.apple.android.music.model.Song r2 = new com.apple.android.music.model.Song
            r2.<init>()
        L61:
            java.lang.String r3 = "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"
            long r6 = r1.getLong(r3)
            r2.setQueueId(r6)
            boolean r3 = r2 instanceof com.apple.android.music.model.RadioStation
            java.lang.String r6 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"
            if (r3 == 0) goto L7b
            r3 = r2
            com.apple.android.music.model.RadioStation r3 = (com.apple.android.music.model.RadioStation) r3
            java.lang.String r7 = r1.getString(r6)
            r3.setId(r7)
            goto L84
        L7b:
            java.lang.String r3 = "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"
            java.lang.String r3 = r1.getString(r3)
            r2.setId(r3)
        L84:
            java.lang.String r3 = "com.apple.android.music.playback.metadata.IS_VOCAL_ATTENUATION_ALLOWED"
            boolean r3 = r1.getBoolean(r3)
            r2.setIsVocalAttenuationAllowed(r3)
            java.lang.String r3 = r1.getString(r6)
            r2.setContainerId(r3)
            java.lang.String r3 = "com.apple.android.music.playback.metadata.PERSISTENT_ID"
            long r6 = r1.getLong(r3)
            r2.setPersistentId(r6)
            java.lang.String r3 = "com.apple.android.music.playback.metadata.PLAYLIST_ITEM_PERSISTENT_ID"
            long r6 = r1.getLong(r3)
            r2.setPlaylistItemPersistentId(r6)
            java.lang.String r3 = "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_URI"
            java.lang.String r3 = r1.getString(r3)
            r2.setUrl(r3)
            r3 = 0
            java.lang.CharSequence r6 = r10.f87169a
            if (r6 == 0) goto Lb9
            java.lang.String r6 = r6.toString()
            goto Lba
        Lb9:
            r6 = r3
        Lba:
            r2.setTitle(r6)
            java.lang.CharSequence r6 = r10.f87170b
            if (r6 == 0) goto Lc6
            java.lang.String r6 = r6.toString()
            goto Lc7
        Lc6:
            r6 = r3
        Lc7:
            r2.setArtistName(r6)
            android.net.Uri r6 = r10.f87181n
            if (r6 == 0) goto Ld3
            java.lang.String r6 = r6.toString()
            goto Ld4
        Ld3:
            r6 = r3
        Ld4:
            r2.setImageUrl(r6)
            java.lang.Integer r6 = r10.f87182o
            if (r6 == 0) goto Ldf
            int r0 = r6.intValue()
        Ldf:
            r2.setTrackNumber(r0)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.ALBUM_ID"
            java.lang.String r0 = r1.getString(r0)
            r2.setCollectionId(r0)
            java.lang.CharSequence r0 = r10.f87171c
            if (r0 == 0) goto Lf4
            java.lang.String r0 = r0.toString()
            goto Lf5
        Lf4:
            r0 = r3
        Lf5:
            r2.setCollectionName(r0)
            java.lang.String r0 = "android.media.IS_EXPLICIT"
            boolean r0 = r1.getBoolean(r0)
            r2.setExplicitContent(r0)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.RADIO_LIKE_STATE"
            int r0 = r1.getInt(r0)
            r2.setRadioLikeState(r0)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.IS_LIVE_RADIO_STATION"
            boolean r0 = r1.getBoolean(r0)
            r2.setIsLiveRadio(r0)
            java.lang.Long r0 = r10.f87176h
            if (r0 == 0) goto L11f
            long r6 = r0.longValue()
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 / r8
            goto L121
        L11f:
            r6 = -1
        L121:
            r2.setPlaybackDuration(r6)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.HAS_LYRICS"
            boolean r0 = r1.getBoolean(r0)
            r2.setHasLyrics(r0)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.HAS_CUSTOM_LYRICS"
            boolean r0 = r1.getBoolean(r0)
            r2.setHasCustomLyrics(r0)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.CUSTOM_LYRICS"
            java.lang.String r0 = r1.getString(r0)
            r2.setCustomLyrics(r0)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.STATION_PROVIDER_NAME"
            java.lang.String r0 = r1.getString(r0)
            r2.setStationProviderName(r0)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.OFFLINE_LYRICS_FILE_PATH"
            java.lang.String r0 = r1.getString(r0)
            r2.setOfflineLyricsFilePath(r0)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.ARTIST_ID"
            java.lang.String r0 = r1.getString(r0)
            r2.setArtistId(r0)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.COLLECTION_PERSISTENT_ID"
            long r6 = r1.getLong(r0)
            r2.setCollectionPersistentId(r6)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.IS_PLAYLIST_COLLABORATIVE"
            boolean r0 = r1.getBoolean(r0)
            r2.setIsFromCollaborativeContainer(r0)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.CONTAINER_COLLABORATOR_STATUS"
            int r0 = r1.getInt(r0)
            r2.setContainerCollaboratorStatus(r0)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.ITEM_REACTION_COUNT"
            long r6 = r1.getLong(r0)
            r2.setReactionCount(r6)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.LIKE_STATE"
            r6 = -1
            int r0 = r1.getInt(r0, r6)
            int r7 = r2.getContentType()
            if (r7 == r4) goto L191
            int r4 = r2.getContentType()
            if (r4 != r5) goto L19d
        L191:
            if (r0 == r6) goto L19d
            boolean r4 = r2 instanceof com.apple.android.music.model.BasePlaybackItem
            if (r4 == 0) goto L19d
            r4 = r2
            com.apple.android.music.model.BasePlaybackItem r4 = (com.apple.android.music.model.BasePlaybackItem) r4
            r4.setLikeState(r0)
        L19d:
            java.lang.String r0 = "com.apple.android.music.playback.metadata.ARTWORK_BACKGROUND_COLOR"
            int r0 = r1.getInt(r0)
            long r6 = (long) r0
            java.lang.String r0 = com.apple.android.music.utils.F.j(r6)
            r2.setArtworkBGColor(r0)
            java.lang.String r0 = "com.apple.android.music.playback.metadata.ARTWORK_JOE_COLORS"
            java.lang.String r0 = r1.getString(r0)
            if (r0 == 0) goto L1d6
            gk.r r4 = com.apple.android.music.utils.B0.f51059a     // Catch: java.lang.Exception -> L1d2
            r4.getClass()     // Catch: java.lang.Exception -> L1d2
            fk.i0 r6 = new fk.i0     // Catch: java.lang.Exception -> L1d2
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            kotlin.jvm.internal.H r8 = kotlin.jvm.internal.G.f62970a     // Catch: java.lang.Exception -> L1d2
            vi.d r7 = r8.b(r7)     // Catch: java.lang.Exception -> L1d2
            fk.o0 r8 = fk.o0.f58340a     // Catch: java.lang.Exception -> L1d2
            bk.c r8 = p066ck.a.b(r8)     // Catch: java.lang.Exception -> L1d2
            r6.<init>(r7, r8)     // Catch: java.lang.Exception -> L1d2
            java.lang.Object r0 = r4.b(r6, r0)     // Catch: java.lang.Exception -> L1d2
            java.lang.String[] r0 = (java.lang.String[]) r0     // Catch: java.lang.Exception -> L1d2
            goto L1d3
        L1d2:
            r0 = r3
        L1d3:
            r2.setArtworkJoeColors(r0)
        L1d6:
            boolean r0 = r2 instanceof com.apple.android.music.model.Song
            if (r0 == 0) goto L210
            r0 = r2
            com.apple.android.music.model.Song r0 = (com.apple.android.music.model.Song) r0
            java.lang.String r4 = "com.apple.android.music.playback.metadata.SHOW_COMPOSER_AS_ARTIST"
            boolean r4 = r1.getBoolean(r4)
            r0.setShowComposer(r4)
            java.lang.CharSequence r10 = r10.f87159B
            if (r10 == 0) goto L1ee
            java.lang.String r3 = r10.toString()
        L1ee:
            r0.setDescription(r3)
            java.lang.String r10 = "com.apple.android.music.playback.metadata.ALBUM_EDITORIAL_VIDEOS"
            java.lang.String r10 = r1.getString(r10)
            boolean r3 = android.text.TextUtils.isEmpty(r10)
            if (r3 != 0) goto L20b
            boolean r3 = p202ja.C5143u0.c()
            if (r3 == 0) goto L20b
            java.util.Map r10 = com.apple.android.music.playback.util.SerializationUtils.deserializeStringObjectMap(r10)
            r0.setEditorialVideos(r10)
            goto L210
        L20b:
            java.util.Map r10 = java.util.Collections.EMPTY_MAP
            r0.setEditorialVideos(r10)
        L210:
            boolean r10 = r2 instanceof com.apple.android.music.model.BasePlaybackItem
            if (r10 == 0) goto L22d
            r10 = r2
            com.apple.android.music.model.BasePlaybackItem r10 = (com.apple.android.music.model.BasePlaybackItem) r10
            java.lang.String r0 = "com.apple.android.music.playback.metadata.METADATA_KEY_PLAYBACK_ENDPOINT_TYPE"
            int r0 = r1.getInt(r0)
            r10.setPlaybackEndpointType(r0)
            int r0 = r10.getPlaybackEndpointType()
            if (r0 == r5) goto L22d
            java.lang.String r0 = r10.getId()
            r10.setSubscriptionStoreId(r0)
        L22d:
            return r2
    }

    public static android.os.Bundle c(com.apple.android.music.playback.model.PlayerMediaItem r4, com.apple.android.music.playback.controller.MediaPlayerController r5) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            long r1 = r4.getPersistentId()
            java.lang.String r3 = "com.apple.android.music.playback.metadata.PERSISTENT_ID"
            r0.putLong(r3, r1)
            java.lang.String r1 = r4.getSubscriptionStoreId()
            if (r1 != 0) goto L1c
            long r1 = r4.getPersistentId()
            java.lang.String r1 = java.lang.String.valueOf(r1)
        L1c:
            java.lang.String r2 = "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"
            r0.putString(r2, r1)
            java.lang.String r1 = "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_URI"
            java.lang.String r2 = r4.getUrl()
            r0.putString(r1, r2)
            java.lang.String r1 = "com.apple.android.music.playback.metadata.PLAYLIST_ITEM_PERSISTENT_ID"
            long r2 = r4.getPlaylistItemPersistentId()
            r0.putLong(r1, r2)
            java.lang.String r1 = "com.apple.android.music.playback.metadata.COLLECTION_PERSISTENT_ID"
            long r2 = r4.getCollectionPersistentId()
            r0.putLong(r1, r2)
            java.lang.String r1 = "com.apple.android.music.playback.metadata.METADATA_KEY_PLAYBACK_ENDPOINT_TYPE"
            int r2 = r4.getPlaybackEndpointType()
            r0.putInt(r1, r2)
            if (r5 == 0) goto L7d
            java.lang.String r1 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"
            java.lang.String r2 = r5.getCurrentContainerStoreId()
            r0.putString(r1, r2)
            java.lang.String r1 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_PERSISTENT_ID"
            long r2 = r5.getCurrentContainerPersistentId()
            r0.putLong(r1, r2)
            java.lang.String r1 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_HASH_ID"
            java.lang.String r2 = r5.getCurrentContainerHashId()
            r0.putString(r1, r2)
            java.lang.String r1 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_TYPE"
            int r2 = r5.getCurrentContainerType()
            r0.putInt(r1, r2)
            java.lang.String r1 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_INDEX"
            int r2 = r5.getCurrentContainerIndex()
            r0.putInt(r1, r2)
            java.lang.String r1 = "com.apple.android.music.playback.metadata.CONTAINER_ARTWORK_TOKEN"
            java.lang.String r5 = r5.getContainerArtworkToken()
            r0.putString(r1, r5)
        L7d:
            java.lang.String r5 = "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"
            int r1 = r4.getType()
            r0.putInt(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.ARTIST_ID"
            java.lang.String r1 = r4.getArtistSubscriptionStoreId()
            r0.putString(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.ALBUM_ID"
            java.lang.String r1 = r4.getAlbumSubscriptionStoreId()
            r0.putString(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.HAS_LYRICS"
            boolean r1 = r4.hasLyricsAvailable()
            r0.putBoolean(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.HAS_CUSTOM_LYRICS"
            boolean r1 = r4.hasCustomLyrics()
            r0.putBoolean(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.CUSTOM_LYRICS"
            java.lang.String r1 = r4.getCustomLyrics()
            r0.putString(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.ARTWORK_BACKGROUND_COLOR"
            int r1 = r4.getArtworkBackgroundColor()
            r0.putInt(r5, r1)
            java.lang.String r5 = "android.media.IS_EXPLICIT"
            boolean r1 = r4.isExplicitContent()
            r0.putBoolean(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.RADIO_LIKE_STATE"
            int r1 = r4.getRadioLikeState()
            r0.putInt(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.IS_LIVE_RADIO_STATION"
            boolean r1 = r4.isLiveRadio()
            r0.putBoolean(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.IS_LIBRARY_ITEM"
            boolean r1 = r4 instanceof com.apple.android.music.playback.model.LibraryMediaItem
            r0.putBoolean(r5, r1)
            boolean r5 = r4.inLibrary()
            if (r5 == 0) goto Le6
            r5 = 1
            goto Le7
        Le6:
            r5 = 2
        Le7:
            java.lang.String r1 = "com.apple.android.music.playback.metadata.IN_LIBRARY"
            r0.putInt(r1, r5)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.LIKE_STATE"
            int r1 = r4.getLikeState()
            r0.putInt(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.STATION_PROVIDER_NAME"
            java.lang.String r1 = r4.getStationProviderName()
            r0.putString(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.SHOW_COMPOSER_AS_ARTIST"
            boolean r1 = r4.shouldShowComposerAsArtist()
            r0.putBoolean(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK"
            boolean r1 = r4.isFromContinuousPlayback()
            r0.putBoolean(r5, r1)
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r5 = r4.getStreamType()
            int r5 = r5.ordinal()
            java.lang.String r1 = "com.apple.android.music.playback.metadata.METADATA_KEY_STREAM_TYPE"
            r0.putInt(r1, r5)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.METADATA_KEY_AUDIO_FLAVOR"
            int r1 = r4.getAudioTraits()
            r0.putInt(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.IS_VOCAL_ATTENUATION_ALLOWED"
            r1 = 0
            r0.putBoolean(r5, r1)
            java.util.Map r5 = r4.getEditorialVideos()
            java.lang.String r5 = com.apple.android.music.playback.util.SerializationUtils.serializeStringObjectMap(r5)
            java.lang.String r1 = "com.apple.android.music.playback.metadata.ALBUM_EDITORIAL_VIDEOS"
            r0.putString(r1, r5)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.IS_PLAYLIST_COLLABORATIVE"
            boolean r1 = r4.isFromCollaborativeContainer()
            r0.putBoolean(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.CONTAINER_COLLABORATOR_STATUS"
            int r1 = r4.containerCollaboratorStatus()
            r0.putInt(r5, r1)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.ITEM_REACTION_COUNT"
            long r1 = r4.reactionCount()
            r0.putLong(r5, r1)
            java.lang.String[] r5 = r4.getArtworkJoeColors()
            r1 = 0
            com.google.gson.Gson r2 = com.apple.android.music.player.P.f46090b
            if (r5 == 0) goto L162
            java.lang.String r5 = r2.toJson(r5)
            goto L163
        L162:
            r5 = r1
        L163:
            java.lang.String r3 = "com.apple.android.music.playback.metadata.ARTWORK_JOE_COLORS"
            r0.putString(r3, r5)
            java.lang.String r5 = "com.apple.android.music.playback.metadata.OFFLINE_LYRICS_FILE_PATH"
            java.lang.String r3 = r4.offlineLyricsFilePath()
            r0.putString(r5, r3)
            com.apple.android.music.model.SocialProfile r4 = r4.getSocialProfile()
            java.lang.String r5 = "com.apple.android.music.playback.metadata.METADATA_KEY_SOCIAL_PROFILE"
            if (r4 == 0) goto L181
            java.lang.String r4 = r2.toJson(r4)
            r0.putString(r5, r4)
            return r0
        L181:
            r0.putString(r5, r1)
            return r0
    }

    public static p509z3.C7059w d(com.apple.android.music.mediaapi.models.MediaEntity r21) {
            java.lang.String r0 = "mediaEntity"
            r1 = r21
            kotlin.jvm.internal.l.g(r1, r0)
            z3.w$c$a r0 = new z3.w$c$a
            r0.<init>()
            z3.w$e$a r2 = new z3.w$e$a
            r2.<init>()
            java.util.List r8 = java.util.Collections.EMPTY_LIST
            Uf.l0 r10 = Uf.l0.f22820e
            z3.w$f$a r13 = new z3.w$f$a
            r13.<init>()
            z3.w$h r20 = p509z3.C7059w.h.f87090d
            java.lang.String r3 = r1.getId()
            if (r3 != 0) goto L24
            java.lang.String r3 = ""
        L24:
            r15 = r3
            java.lang.String r3 = r1.getUrl()
            r4 = 0
            if (r3 != 0) goto L2e
            r3 = r4
            goto L32
        L2e:
            android.net.Uri r3 = android.net.Uri.parse(r3)
        L32:
            z3.y$a r5 = new z3.y$a
            r5.<init>()
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r1.getAttributes()
            if (r6 == 0) goto L42
            java.lang.String r6 = r6.getName()
            goto L43
        L42:
            r6 = r4
        L43:
            r5.f87203a = r6
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r1.getAttributes()
            if (r6 == 0) goto L50
            java.lang.String r6 = r6.getArtistName()
            goto L51
        L50:
            r6 = r4
        L51:
            r5.f87204b = r6
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r1.getAttributes()
            if (r6 == 0) goto L5e
            java.lang.String r6 = r6.getAlbumName()
            goto L5f
        L5e:
            r6 = r4
        L5f:
            r5.f87205c = r6
            java.lang.String r6 = r1.getType()
            java.lang.String r7 = "SONGS"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            r9 = 0
            r11 = 1
            java.lang.String r12 = "MUSIC_VIDEOS"
            if (r6 != 0) goto L89
            java.lang.String r6 = r1.getType()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r12)
            if (r6 != 0) goto L89
            java.lang.String r6 = r1.getType()
            java.lang.String r14 = "TVEPISODE"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r14)
            if (r6 != 0) goto L89
            r6 = r11
            goto L8a
        L89:
            r6 = r9
        L8a:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r5.f87219r = r6
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r5.f87220s = r6
            java.lang.String r6 = r1.getType()
            if (r6 == 0) goto Leb
            int r14 = r6.hashCode()
            switch(r14) {
                case -2014930109: goto Ldf;
                case -1544186158: goto Ld6;
                case -14379540: goto Lca;
                case 79082974: goto Lc6;
                case 920766657: goto Lba;
                case 1933132772: goto Lae;
                case 2098797392: goto La2;
                default: goto La1;
            }
        La1:
            goto Leb
        La2:
            java.lang.String r7 = "GENRES"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto Lab
            goto Leb
        Lab:
            r6 = 12
            goto Lec
        Lae:
            java.lang.String r7 = "ALBUMS"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto Lb7
            goto Leb
        Lb7:
            r6 = 10
            goto Lec
        Lba:
            java.lang.String r7 = "PLAYLISTS"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto Lc3
            goto Leb
        Lc3:
            r6 = 13
            goto Lec
        Lc6:
            r6.equals(r7)
            goto Leb
        Lca:
            java.lang.String r7 = "ARTISTS"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto Ld3
            goto Leb
        Ld3:
            r6 = 11
            goto Lec
        Ld6:
            boolean r6 = r6.equals(r12)
            if (r6 != 0) goto Ldd
            goto Leb
        Ldd:
            r6 = 6
            goto Lec
        Ldf:
            java.lang.String r7 = "MOVIES"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto Le8
            goto Leb
        Le8:
            r6 = 8
            goto Lec
        Leb:
            r6 = r11
        Lec:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.f87200H = r6
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r1.getAttributes()
            if (r6 == 0) goto L10a
            com.apple.android.music.mediaapi.models.internals.Artwork r6 = r6.getArtwork()
            if (r6 == 0) goto L10a
            java.lang.String r6 = r6.getUrl()
            if (r6 == 0) goto L10a
            android.net.Uri r6 = android.net.Uri.parse(r6)
            if (r6 != 0) goto L10c
        L10a:
            android.net.Uri r6 = android.net.Uri.EMPTY
        L10c:
            r5.f87215n = r6
            z3.t r6 = new z3.t
            boolean r1 = r1.isFavorite()
            r6.<init>(r1)
            r5.f87211i = r6
            z3.y r1 = new z3.y
            r1.<init>(r5)
            android.net.Uri r5 = r2.f87052b
            if (r5 == 0) goto L126
            java.util.UUID r5 = r2.f87051a
            if (r5 == 0) goto L127
        L126:
            r9 = r11
        L127:
            F3.m.y(r9)
            r5 = r4
            if (r3 == 0) goto L148
            r4 = r3
            z3.w$g r3 = new z3.w$g
            java.util.UUID r6 = r2.f87051a
            if (r6 == 0) goto L139
            z3.w$e r5 = new z3.w$e
            r5.<init>(r2)
        L139:
            r6 = r5
            r9 = 0
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = 0
            r7 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r17 = r3
            goto L14a
        L148:
            r17 = r5
        L14a:
            z3.w r14 = new z3.w
            z3.w$d r2 = new z3.w$d
            r2.<init>(r0)
            z3.w$f r0 = new z3.w$f
            r0.<init>(r13)
            r18 = r0
            r19 = r1
            r16 = r2
            r14.<init>(r15, r16, r17, r18, r19, r20)
            return r14
    }

    public static p509z3.C7059w e(com.apple.android.music.playback.controller.MediaPlayerController r21, com.apple.android.music.playback.model.PlayerQueueItem r22) {
            r0 = 0
            if (r22 == 0) goto L80
            z3.w$c$a r1 = new z3.w$c$a
            r1.<init>()
            z3.w$e$a r2 = new z3.w$e$a
            r2.<init>()
            java.util.List r8 = java.util.Collections.EMPTY_LIST
            Uf.l0 r10 = Uf.l0.f22820e
            z3.w$f$a r13 = new z3.w$f$a
            r13.<init>()
            z3.w$h r20 = p509z3.C7059w.h.f87090d
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r22.getItem()
            java.lang.String r3 = r3.getUrl()
            if (r3 == 0) goto L2b
            android.net.Uri r3 = android.net.Uri.parse(r3)
            if (r3 != 0) goto L29
            goto L2b
        L29:
            r4 = r3
            goto L2e
        L2b:
            android.net.Uri r3 = android.net.Uri.EMPTY
            goto L29
        L2e:
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r22.getItem()
            java.lang.String r3 = r3.getSubscriptionStoreId()
            if (r3 != 0) goto L3a
            java.lang.String r3 = ""
        L3a:
            r15 = r3
            z3.y r19 = f(r21, r22)
            android.net.Uri r3 = r2.f87052b
            if (r3 == 0) goto L4a
            java.util.UUID r3 = r2.f87051a
            if (r3 == 0) goto L48
            goto L4a
        L48:
            r3 = 0
            goto L4b
        L4a:
            r3 = 1
        L4b:
            F3.m.y(r3)
            if (r4 == 0) goto L6a
            z3.w$g r3 = new z3.w$g
            java.util.UUID r5 = r2.f87051a
            if (r5 == 0) goto L5b
            z3.w$e r0 = new z3.w$e
            r0.<init>(r2)
        L5b:
            r6 = r0
            r9 = 0
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = 0
            r7 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r17 = r3
            goto L6c
        L6a:
            r17 = r0
        L6c:
            z3.w r14 = new z3.w
            z3.w$d r0 = new z3.w$d
            r0.<init>(r1)
            z3.w$f r1 = new z3.w$f
            r1.<init>(r13)
            r16 = r0
            r18 = r1
            r14.<init>(r15, r16, r17, r18, r19, r20)
            return r14
        L80:
            return r0
    }

    public static p509z3.y f(com.apple.android.music.playback.controller.MediaPlayerController r8, com.apple.android.music.playback.model.PlayerQueueItem r9) {
            if (r9 == 0) goto Le6
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r9.getItem()
            r0.getTitle()
            r0.getAlbumTitle()
            r0.getAlbumArtistName()
            com.apple.android.music.player.P r1 = com.apple.android.music.player.P.f46089a
            r1.getClass()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r9.getItem()
            java.lang.String r3 = "getItem(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            android.os.Bundle r2 = c(r2, r8)
            r1.putAll(r2)
            java.lang.String r2 = "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"
            long r3 = r9.getPlaybackQueueId()
            r1.putLong(r2, r3)
            java.lang.String r2 = "com.apple.android.music.playback.metadata.METADATA_KEY_IS_IN_QUEUE_SECTION"
            boolean r9 = r9.isInQueueSection()
            r1.putBoolean(r2, r9)
            java.lang.String r9 = "com.apple.android.music.playback.metadata.LIKE_STATE"
            r2 = -1
            int r9 = r1.getInt(r9, r2)
            com.apple.android.medialibrary.library.MediaLibrary$f r2 = com.apple.android.medialibrary.library.MediaLibrary.f.Liked
            int r2 = r2.e()
            r3 = 1
            if (r9 != r2) goto L4d
            r9 = r3
            goto L4e
        L4d:
            r9 = 0
        L4e:
            z3.y$a r2 = new z3.y$a
            r2.<init>()
            java.lang.String r4 = r0.getTitle()
            r2.f87203a = r4
            r2.f87201I = r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r2.f87200H = r1
            java.lang.String r1 = r0.getAlbumTitle()
            r2.f87205c = r1
            java.lang.String r1 = r0.getArtworkUrl()
            if (r1 == 0) goto L73
            android.net.Uri r1 = android.net.Uri.parse(r1)
            if (r1 != 0) goto L75
        L73:
            android.net.Uri r1 = android.net.Uri.EMPTY
        L75:
            r2.f87215n = r1
            java.lang.String r1 = r0.getAlbumArtistName()
            r2.f87206d = r1
            java.lang.String r1 = r0.getArtistName()
            r2.f87204b = r1
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r2.f87220s = r1
            z3.t r1 = new z3.t
            r1.<init>(r9)
            r2.f87211i = r1
            long r4 = r0.getDuration()
            r6 = -1
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r1 = 0
            if (r9 == 0) goto La2
            long r4 = r0.getDuration()
            java.lang.Long r9 = java.lang.Long.valueOf(r4)
            goto Lb6
        La2:
            if (r8 == 0) goto Lb5
            long r4 = r8.getDuration()
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 == 0) goto Lb5
            long r4 = r8.getDuration()
            java.lang.Long r9 = java.lang.Long.valueOf(r4)
            goto Lb6
        Lb5:
            r9 = r1
        Lb6:
            r2.c(r9)
            java.lang.String r9 = r0.getGenreName()
            r2.f87197E = r9
            java.lang.String r9 = r0.getComposerName()
            r2.f87193A = r9
            if (r8 == 0) goto Ld1
            int r9 = r8.getPlaybackQueueIndex()
            int r9 = r9 + r3
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto Ld2
        Ld1:
            r9 = r1
        Ld2:
            r2.f87216o = r9
            if (r8 == 0) goto Lde
            int r8 = r8.getPlaybackQueueItemCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
        Lde:
            r2.f87217p = r1
            z3.y r8 = new z3.y
            r8.<init>(r2)
            return r8
        Le6:
            z3.y r8 = p509z3.y.f87122L
            java.lang.String r9 = "EMPTY"
            kotlin.jvm.internal.l.f(r8, r9)
            return r8
    }
}
