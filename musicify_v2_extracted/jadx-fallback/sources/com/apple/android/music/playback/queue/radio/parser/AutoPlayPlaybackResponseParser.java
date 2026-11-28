package com.apple.android.music.playback.queue.radio.parser;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u001e\u001a\u0002H\u001dH\u0016¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001e\u001a\u00020!H\u0002J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001e\u001a\u00020#H\u0002R.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00070\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006%"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;", "Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;", "<init>", "()V", "trackInfoById", "", "", "", "getTrackInfoById", "()Ljava/util/Map;", "setTrackInfoById", "(Ljava/util/Map;)V", "stationId", "getStationId", "()Ljava/lang/String;", "setStationId", "(Ljava/lang/String;)V", "stationHash", "getStationHash", "setStationHash", "streamItem", "Lcom/apple/android/music/playback/model/RadioMediaItem;", "getStreamItem", "()Lcom/apple/android/music/playback/model/RadioMediaItem;", "setStreamItem", "(Lcom/apple/android/music/playback/model/RadioMediaItem;)V", "parseTracksResponse", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "T", "response", "(Ljava/lang/Object;)Ljava/util/List;", "parseTracksMediaApiResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "parseTracksMediaApiAutoPlayResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AutoPlayPlaybackResponseParser implements com.apple.android.music.playback.queue.radio.parser.ResponseParser {
    public static final com.apple.android.music.playback.queue.radio.parser.AutoPlayPlaybackResponseParser.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private java.lang.String stationHash;
    private java.lang.String stationId;
    private com.apple.android.music.playback.model.RadioMediaItem streamItem;
    private java.util.Map<java.lang.String, java.util.Map<?, ?>> trackInfoById;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.playback.queue.radio.parser.AutoPlayPlaybackResponseParser$Companion r0 = new com.apple.android.music.playback.queue.radio.parser.AutoPlayPlaybackResponseParser$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.queue.radio.parser.AutoPlayPlaybackResponseParser.Companion = r0
            java.lang.String r0 = "AutoPlayPlaybackResponseParser"
            com.apple.android.music.playback.queue.radio.parser.AutoPlayPlaybackResponseParser.TAG = r0
            return
    }

    public AutoPlayPlaybackResponseParser() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.trackInfoById = r0
            return
    }

    private final java.util.List<com.apple.android.music.playback.model.StoreMediaItem> parseTracksMediaApiAutoPlayResponse(com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse r4) {
            r3 = this;
            com.apple.android.music.mediaapi.models.AutoPlay r0 = r4.getAutoPlayResponse()
            if (r0 == 0) goto La
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getTracks()
        La:
            com.apple.android.music.mediaapi.models.AutoPlay r0 = r4.getAutoPlayResponse()
            if (r0 == 0) goto L36
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getStation()
            if (r0 == 0) goto L36
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L36
            com.apple.android.music.mediaapi.models.internals.PlayParams r0 = r0.getPlayParams()
            if (r0 == 0) goto L36
            r0.getStationHash()
            r0.getId()
            java.lang.String r1 = r0.getStationHash()
            r3.setStationHash(r1)
            java.lang.String r0 = r0.getId()
            r3.setStationId(r0)
        L36:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.apple.android.music.mediaapi.models.AutoPlay r4 = r4.getAutoPlayResponse()
            if (r4 == 0) goto L57
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getTracks()
            if (r4 == 0) goto L57
            int r0 = r4.length
            r1 = 0
        L49:
            if (r1 >= r0) goto L57
            r2 = r4[r1]
            com.apple.android.music.playback.model.StoreMediaItem r2 = com.apple.android.music.playback.model.MediaEntityToStoreMediaItemExtensionKt.toStoreMediaItem(r2)
            r3.add(r2)
            int r1 = r1 + 1
            goto L49
        L57:
            r3.size()
            return r3
    }

    private final java.util.List<com.apple.android.music.playback.model.StoreMediaItem> parseTracksMediaApiResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r4) {
            r3 = this;
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getData()
            if (r4 == 0) goto L1b
            int r0 = r4.length
            r1 = 0
        Ld:
            if (r1 >= r0) goto L1b
            r2 = r4[r1]
            com.apple.android.music.playback.model.StoreMediaItem r2 = com.apple.android.music.playback.model.MediaEntityToStoreMediaItemExtensionKt.toStoreMediaItem(r2)
            r3.add(r2)
            int r1 = r1 + 1
            goto Ld
        L1b:
            return r3
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public java.lang.String getStationHash() {
            r0 = this;
            java.lang.String r0 = r0.stationHash
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public java.lang.String getStationId() {
            r0 = this;
            java.lang.String r0 = r0.stationId
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public com.apple.android.music.playback.model.RadioMediaItem getStreamItem() {
            r0 = this;
            com.apple.android.music.playback.model.RadioMediaItem r0 = r0.streamItem
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public java.util.Map<java.lang.String, java.util.Map<?, ?>> getTrackInfoById() {
            r0 = this;
            java.util.Map<java.lang.String, java.util.Map<?, ?>> r0 = r0.trackInfoById
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public <T> java.util.List<com.apple.android.music.playback.model.StoreMediaItem> parseTracksResponse(T r2) throws java.io.IOException, java.lang.IllegalArgumentException {
            r1 = this;
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.repository.MediaApiResponse
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
            java.util.List r1 = r1.parseTracksMediaApiResponse(r2)
            return r1
        Lb:
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse
            if (r0 == 0) goto L16
            com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse) r2
            java.util.List r1 = r1.parseTracksMediaApiAutoPlayResponse(r2)
            return r1
        L16:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "AutoPlayPlaybackResponseParser::parseTracksResponse invalid response type "
            java.lang.String r2 = G4.A.b(r2, r0)
            r1.<init>(r2)
            throw r1
    }

    public void setStationHash(java.lang.String r1) {
            r0 = this;
            r0.stationHash = r1
            return
    }

    public void setStationId(java.lang.String r1) {
            r0 = this;
            r0.stationId = r1
            return
    }

    public void setStreamItem(com.apple.android.music.playback.model.RadioMediaItem r1) {
            r0 = this;
            r0.streamItem = r1
            return
    }

    public void setTrackInfoById(java.util.Map<java.lang.String, java.util.Map<?, ?>> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.trackInfoById = r2
            return
    }
}
