package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RadioStation extends com.apple.android.music.model.BaseContentItem implements com.apple.android.music.model.PlaybackItem {
    private static final int DEFAULT_EPISODE_NUM = -1;
    public static final java.lang.String EPISODE = "Episode";
    public static final int STATION_TYPE_HLS = 5;
    private static final java.lang.String WIDEVINE_DRM = "widevine";

    @com.google.gson.annotations.SerializedName("airTime")
    private com.apple.android.music.model.AirTime airTime;
    private java.lang.String containerId;

    @com.google.gson.annotations.SerializedName("contentRatingsBySystem")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ContentRatingsTypeAdapter.class)
    protected com.apple.android.music.model.ContentRating contentRating;

    @com.google.gson.annotations.SerializedName("episodeNumber")
    private int episodeNumber;
    protected boolean explicit;
    private java.lang.String hashId;
    boolean isLikeEnabled;
    private boolean isLiveEventNow;

    @com.google.gson.annotations.SerializedName("isLive")
    protected boolean isLiveRadio;
    private boolean isMediaKindVideo;

    @com.google.gson.annotations.SerializedName("mediaKind")
    private java.lang.String mediaKind;
    private java.util.Map<?, ?> playActivityTrackInfo;

    @com.google.gson.annotations.SerializedName("radioStationTypeId")
    private int radioStationTypeId;

    @com.google.gson.annotations.SerializedName("stationProviderName")
    private java.lang.String stationProviderName;
    private com.apple.android.music.model.RadioStation.StreamType streamType;

    @com.google.gson.annotations.SerializedName("streamingRadioSubType")
    private java.lang.String streamingRadioSubType;

    @com.google.gson.annotations.SerializedName("supportedDrms")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.SupportedDrmsTypeAdapter.class)
    private java.util.List<java.lang.String> supportedDrms;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum StationType extends java.lang.Enum<com.apple.android.music.model.RadioStation.StationType> {
        private static final /* synthetic */ com.apple.android.music.model.RadioStation.StationType[] $VALUES = null;
        public static final com.apple.android.music.model.RadioStation.StationType ArtistSeeded = null;
        public static final com.apple.android.music.model.RadioStation.StationType Editorial = null;
        public static final com.apple.android.music.model.RadioStation.StationType Format = null;
        public static final com.apple.android.music.model.RadioStation.StationType GracenoteGenre = null;
        public static final com.apple.android.music.model.RadioStation.StationType Siri = null;
        public static final com.apple.android.music.model.RadioStation.StationType SongSeeded = null;
        public static final com.apple.android.music.model.RadioStation.StationType Streaming = null;
        public static final com.apple.android.music.model.RadioStation.StationType User = null;
        public final int typeId;

        private static /* synthetic */ com.apple.android.music.model.RadioStation.StationType[] $values() {
                com.apple.android.music.model.RadioStation$StationType r0 = com.apple.android.music.model.RadioStation.StationType.SongSeeded
                com.apple.android.music.model.RadioStation$StationType r1 = com.apple.android.music.model.RadioStation.StationType.ArtistSeeded
                com.apple.android.music.model.RadioStation$StationType r2 = com.apple.android.music.model.RadioStation.StationType.Format
                com.apple.android.music.model.RadioStation$StationType r3 = com.apple.android.music.model.RadioStation.StationType.Editorial
                com.apple.android.music.model.RadioStation$StationType r4 = com.apple.android.music.model.RadioStation.StationType.Streaming
                com.apple.android.music.model.RadioStation$StationType r5 = com.apple.android.music.model.RadioStation.StationType.GracenoteGenre
                com.apple.android.music.model.RadioStation$StationType r6 = com.apple.android.music.model.RadioStation.StationType.Siri
                com.apple.android.music.model.RadioStation$StationType r7 = com.apple.android.music.model.RadioStation.StationType.User
                com.apple.android.music.model.RadioStation$StationType[] r0 = new com.apple.android.music.model.RadioStation.StationType[]{r0, r1, r2, r3, r4, r5, r6, r7}
                return r0
        }

        static {
                com.apple.android.music.model.RadioStation$StationType r0 = new com.apple.android.music.model.RadioStation$StationType
                java.lang.String r1 = "SongSeeded"
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3)
                com.apple.android.music.model.RadioStation.StationType.SongSeeded = r0
                com.apple.android.music.model.RadioStation$StationType r0 = new com.apple.android.music.model.RadioStation$StationType
                java.lang.String r1 = "ArtistSeeded"
                r2 = 2
                r0.<init>(r1, r3, r2)
                com.apple.android.music.model.RadioStation.StationType.ArtistSeeded = r0
                com.apple.android.music.model.RadioStation$StationType r0 = new com.apple.android.music.model.RadioStation$StationType
                java.lang.String r1 = "Format"
                r3 = 3
                r0.<init>(r1, r2, r3)
                com.apple.android.music.model.RadioStation.StationType.Format = r0
                com.apple.android.music.model.RadioStation$StationType r0 = new com.apple.android.music.model.RadioStation$StationType
                java.lang.String r1 = "Editorial"
                r2 = 4
                r0.<init>(r1, r3, r2)
                com.apple.android.music.model.RadioStation.StationType.Editorial = r0
                com.apple.android.music.model.RadioStation$StationType r0 = new com.apple.android.music.model.RadioStation$StationType
                java.lang.String r1 = "Streaming"
                r3 = 5
                r0.<init>(r1, r2, r3)
                com.apple.android.music.model.RadioStation.StationType.Streaming = r0
                com.apple.android.music.model.RadioStation$StationType r0 = new com.apple.android.music.model.RadioStation$StationType
                java.lang.String r1 = "GracenoteGenre"
                r2 = 6
                r0.<init>(r1, r3, r2)
                com.apple.android.music.model.RadioStation.StationType.GracenoteGenre = r0
                com.apple.android.music.model.RadioStation$StationType r0 = new com.apple.android.music.model.RadioStation$StationType
                java.lang.String r1 = "Siri"
                r3 = 7
                r0.<init>(r1, r2, r3)
                com.apple.android.music.model.RadioStation.StationType.Siri = r0
                com.apple.android.music.model.RadioStation$StationType r0 = new com.apple.android.music.model.RadioStation$StationType
                java.lang.String r1 = "User"
                r2 = 8
                r0.<init>(r1, r3, r2)
                com.apple.android.music.model.RadioStation.StationType.User = r0
                com.apple.android.music.model.RadioStation$StationType[] r0 = $values()
                com.apple.android.music.model.RadioStation.StationType.$VALUES = r0
                return
        }

        private StationType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.typeId = r3
                return
        }

        public static com.apple.android.music.model.RadioStation.StationType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.RadioStation$StationType> r0 = com.apple.android.music.model.RadioStation.StationType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.RadioStation$StationType r1 = (com.apple.android.music.model.RadioStation.StationType) r1
                return r1
        }

        public static com.apple.android.music.model.RadioStation.StationType[] values() {
                com.apple.android.music.model.RadioStation$StationType[] r0 = com.apple.android.music.model.RadioStation.StationType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.RadioStation$StationType[] r0 = (com.apple.android.music.model.RadioStation.StationType[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum StreamType extends java.lang.Enum<com.apple.android.music.model.RadioStation.StreamType> {
        private static final /* synthetic */ com.apple.android.music.model.RadioStation.StreamType[] $VALUES = null;
        public static final com.apple.android.music.model.RadioStation.StreamType HLS = null;
        public static final com.apple.android.music.model.RadioStation.StreamType M3U = null;
        public static final com.apple.android.music.model.RadioStation.StreamType Other = null;
        public static final com.apple.android.music.model.RadioStation.StreamType PLS = null;
        public static final com.apple.android.music.model.RadioStation.StreamType Shoutcast = null;

        private static /* synthetic */ com.apple.android.music.model.RadioStation.StreamType[] $values() {
                com.apple.android.music.model.RadioStation$StreamType r0 = com.apple.android.music.model.RadioStation.StreamType.Other
                com.apple.android.music.model.RadioStation$StreamType r1 = com.apple.android.music.model.RadioStation.StreamType.HLS
                com.apple.android.music.model.RadioStation$StreamType r2 = com.apple.android.music.model.RadioStation.StreamType.PLS
                com.apple.android.music.model.RadioStation$StreamType r3 = com.apple.android.music.model.RadioStation.StreamType.M3U
                com.apple.android.music.model.RadioStation$StreamType r4 = com.apple.android.music.model.RadioStation.StreamType.Shoutcast
                com.apple.android.music.model.RadioStation$StreamType[] r0 = new com.apple.android.music.model.RadioStation.StreamType[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.android.music.model.RadioStation$StreamType r0 = new com.apple.android.music.model.RadioStation$StreamType
                java.lang.String r1 = "Other"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.model.RadioStation.StreamType.Other = r0
                com.apple.android.music.model.RadioStation$StreamType r0 = new com.apple.android.music.model.RadioStation$StreamType
                java.lang.String r1 = "HLS"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.model.RadioStation.StreamType.HLS = r0
                com.apple.android.music.model.RadioStation$StreamType r0 = new com.apple.android.music.model.RadioStation$StreamType
                java.lang.String r1 = "PLS"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.model.RadioStation.StreamType.PLS = r0
                com.apple.android.music.model.RadioStation$StreamType r0 = new com.apple.android.music.model.RadioStation$StreamType
                java.lang.String r1 = "M3U"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.model.RadioStation.StreamType.M3U = r0
                com.apple.android.music.model.RadioStation$StreamType r0 = new com.apple.android.music.model.RadioStation$StreamType
                java.lang.String r1 = "Shoutcast"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.model.RadioStation.StreamType.Shoutcast = r0
                com.apple.android.music.model.RadioStation$StreamType[] r0 = $values()
                com.apple.android.music.model.RadioStation.StreamType.$VALUES = r0
                return
        }

        private StreamType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.model.RadioStation.StreamType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.RadioStation$StreamType> r0 = com.apple.android.music.model.RadioStation.StreamType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.RadioStation$StreamType r1 = (com.apple.android.music.model.RadioStation.StreamType) r1
                return r1
        }

        public static com.apple.android.music.model.RadioStation.StreamType[] values() {
                com.apple.android.music.model.RadioStation$StreamType[] r0 = com.apple.android.music.model.RadioStation.StreamType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.RadioStation$StreamType[] r0 = (com.apple.android.music.model.RadioStation.StreamType[]) r0
                return r0
        }
    }

    public RadioStation() {
            r1 = this;
            r0 = 9
            r1.<init>(r0)
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.playActivityTrackInfo = r0
            r0 = -1
            r1.episodeNumber = r0
            r0 = 0
            r1.isLiveRadio = r0
            r1.isLiveEventNow = r0
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String customLyrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    public com.apple.android.music.model.AirTime getAirTime() {
            r0 = this;
            com.apple.android.music.model.AirTime r0 = r0.airTime
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getAlbumDiscNumber() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem
    public java.lang.String getArtistName() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getAssetUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getCloudId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getCloudLibraryUniversalId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getCollectionName() {
            r0 = this;
            java.lang.String r0 = r0.getTitle()
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getContainerId() {
            r0 = this;
            java.lang.String r0 = r0.containerId
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r0 = this;
            com.apple.android.music.model.Notes r0 = r0.notes
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getStandardNotes()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getDownloadLocation() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getDownloadParams() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int getEpisodeNumber() {
            r0 = this;
            int r0 = r0.episodeNumber
            return r0
    }

    public java.lang.String getHashId() {
            r0 = this;
            java.lang.String r0 = r0.hashId
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean getIsMediaKindVideo() {
            r1 = this;
            boolean r0 = r1.isMediaKindVideo
            if (r0 != 0) goto L13
            java.lang.String r1 = r1.mediaKind
            if (r1 == 0) goto L11
            java.lang.String r0 = "video"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getNowPlayingSubtitle() {
            r0 = this;
            java.lang.String r0 = r0.getStationProviderName()
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getNowPlayingTitle() {
            r0 = this;
            java.lang.String r0 = r0.getTitle()
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.util.Map<?, ?> getPlayActivityTrackInfo() {
            r0 = this;
            java.util.Map<?, ?> r0 = r0.playActivityTrackInfo
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getPlaybackDuration() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getPlaybackEndpointType() {
            r0 = this;
            r0 = 3
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long getQueueId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getRadioLikeState() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int getRadioStationTypeId() {
            r0 = this;
            int r0 = r0.radioStationTypeId
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getStationProviderName() {
            r0 = this;
            java.lang.String r0 = r0.stationProviderName
            return r0
    }

    public com.apple.android.music.model.RadioStation.StreamType getStreamType() {
            r0 = this;
            com.apple.android.music.model.RadioStation$StreamType r0 = r0.streamType
            return r0
    }

    public java.lang.String getStreamingRadioSubType() {
            r0 = this;
            java.lang.String r0 = r0.streamingRadioSubType
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r3 = this;
            boolean r0 = r3.isLiveRadio()
            r1 = 0
            if (r0 == 0) goto L10
            com.apple.android.music.model.Notes r0 = r3.notes
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.getTagline()
            goto L11
        L10:
            r0 = r1
        L11:
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 == 0) goto L21
            com.apple.android.music.model.Notes r3 = r3.notes
            if (r3 == 0) goto L20
            java.lang.String r3 = r3.getShortNotes()
            return r3
        L20:
            return r1
        L21:
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String getSubscriptionStoreId() {
            r0 = this;
            java.lang.String r0 = r0.f45523id
            return r0
    }

    public java.util.List<java.lang.String> getSupportedDrms() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.supportedDrms
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public int getTrackNumber() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasCustomLyrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasLyrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasOfflineLyrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasTimeSyncedLyrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean hasVideo() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean hasWidevineEncryption() {
            r3 = this;
            java.util.List<java.lang.String> r3 = r3.supportedDrms
            r0 = 0
            if (r3 != 0) goto L6
            return r0
        L6:
            java.util.Iterator r3 = r3.iterator()
        La:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "widevine"
            boolean r1 = r1.equalsIgnoreCase(r2)
            if (r1 == 0) goto La
            r3 = 1
            return r3
        L20:
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isAvailable() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isContinuousPlayback() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isDownloaded() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
            r2 = this;
            com.apple.android.music.model.ContentRating r0 = r2.contentRating
            if (r0 == 0) goto L15
            boolean r0 = r0.isExplicit()
            if (r0 == 0) goto L15
            boolean r0 = r2.explicit
            com.apple.android.music.model.ContentRating r1 = r2.contentRating
            boolean r1 = r1.isExplicit()
            r0 = r0 | r1
            r2.explicit = r0
        L15:
            boolean r2 = r2.explicit
            return r2
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isInLibrary() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isLikeEnabled() {
            r0 = this;
            boolean r0 = r0.isLikeEnabled
            return r0
    }

    public boolean isLiveEventNow() {
            r0 = this;
            boolean r0 = r0.isLiveEventNow
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isLiveRadio() {
            r2 = this;
            com.apple.android.music.model.RadioStation$StreamType r0 = r2.streamType
            com.apple.android.music.model.RadioStation$StreamType r1 = com.apple.android.music.model.RadioStation.StreamType.HLS
            if (r0 == r1) goto Ld
            boolean r2 = r2.isLiveRadio
            if (r2 == 0) goto Lb
            goto Ld
        Lb:
            r2 = 0
            return r2
        Ld:
            r2 = 1
            return r2
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isOfflineLyricsExpired() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlayableContent() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlaying() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean isVocalAttenuationAllowed() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public long offlineLyricsExpirationDateMillis() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public java.lang.String offlineLyricsFilePath() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean requiresSubscriptionForPlayback() {
            r1 = this;
            com.apple.android.music.model.RadioStation$StreamType r1 = r1.streamType
            com.apple.android.music.model.RadioStation$StreamType r0 = com.apple.android.music.model.RadioStation.StreamType.HLS
            if (r1 == r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public void setAirTime(com.apple.android.music.model.AirTime r1) {
            r0 = this;
            r0.airTime = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setArtistName(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCollectionId(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCollectionName(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setContainerId(java.lang.String r1) {
            r0 = this;
            r0.containerId = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setCustomLyrics(java.lang.String r1) {
            r0 = this;
            return
    }

    public void setEpisodeNumber(java.lang.Integer r1) {
            r0 = this;
            if (r1 == 0) goto L7
            int r1 = r1.intValue()
            goto L8
        L7:
            r1 = -1
        L8:
            r0.episodeNumber = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setExplicitContent(boolean r1) {
            r0 = this;
            r0.explicit = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasCustomLyrics(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasLyrics(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setHasTimeSyncedLyrics(boolean r1) {
            r0 = this;
            return
    }

    public void setHashId(java.lang.String r1) {
            r0 = this;
            r0.hashId = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setIsContinuousPlayback(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setIsLiveRadio(boolean r1) {
            r0 = this;
            r0.isLiveRadio = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setIsMediaKindVideo(boolean r1) {
            r0 = this;
            r0.isMediaKindVideo = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setIsVocalAttenuationAllowed(boolean r1) {
            r0 = this;
            return
    }

    public void setLikeEnabled(boolean r1) {
            r0 = this;
            r0.isLikeEnabled = r1
            return
    }

    public void setLiveEventNow(boolean r1) {
            r0 = this;
            r0.isLiveEventNow = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setOfflineLyricsExpirationDateMillis(long r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setOfflineLyricsFilePath(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setPlayActivityTrackInfo(java.util.Map<?, ?> r1) {
            r0 = this;
            r0.playActivityTrackInfo = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setPlaybackDuration(long r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setQueueId(long r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setRadioLikeState(int r1) {
            r0 = this;
            return
    }

    public void setRadioStationTypeId(int r1) {
            r0 = this;
            r0.radioStationTypeId = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setStationProviderName(java.lang.String r1) {
            r0 = this;
            r0.stationProviderName = r1
            return
    }

    public void setStreamType(com.apple.android.music.model.RadioStation.StreamType r1) {
            r0 = this;
            r0.streamType = r1
            return
    }

    public void setStreamingRadioSubType(java.lang.String r1) {
            r0 = this;
            r0.streamingRadioSubType = r1
            return
    }

    public void setSupportedDrms(java.util.List<java.lang.String> r1) {
            r0 = this;
            r0.supportedDrms = r1
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public void setTrackNumber(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean shouldBookmarkPlayPosition() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.PlaybackItem
    public boolean shouldReportPlayActivity() {
            r0 = this;
            r0 = 1
            return r0
    }
}
