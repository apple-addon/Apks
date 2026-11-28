package com.apple.android.music.playback.queue.radio.parser;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0014J\u001c\u0010\u0017\u001a\u00020\u000f2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J*\u0010\u0019\u001a\u00020\u000f2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0014J\u001c\u0010\u001b\u001a\u00020\u000f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020 H\u0002J$\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050$2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006)"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;", "Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;", "station", "Lcom/apple/android/music/model/RadioStation;", "containerStoreId", "", "<init>", "(Lcom/apple/android/music/model/RadioStation;Ljava/lang/String;)V", "streamItem", "Lcom/apple/android/music/playback/model/RadioMediaItem;", "getStreamItem", "()Lcom/apple/android/music/playback/model/RadioMediaItem;", "setStreamItem", "(Lcom/apple/android/music/playback/model/RadioMediaItem;)V", "parseContentDictionaryKey", "", "key", "payload", "", "", "items", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "parseStationDictionary", "stationDictionary", "parseTrackDictionary", "trackDictionary", "parseTrackAssetInfo", "assetInfoDictionary", "radioStreamTypeFromDetectorStreamType", "Lcom/apple/android/music/model/RadioStation$StreamType;", "streamType", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "radioMediaItemStreamTypeFromDetectorStreamType", "Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;", "peekStream", "Lkotlin/Pair;", "streamUrl", "peekLength", "", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioPlaybackResponseParser extends com.apple.android.music.playback.queue.radio.parser.GetTracksPlaybackResponseParser {
    public static final int $stable = 0;
    public static final com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser.Companion Companion = null;
    public static final java.lang.String TAG = "RadioPlaybackParser";
    private final java.lang.String containerStoreId;
    private final com.apple.android.music.model.RadioStation station;
    private volatile com.apple.android.music.playback.model.RadioMediaItem streamItem;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser$Companion;", "", "<init>", "()V", "TAG", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType[] r0 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r1 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.M3U8     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r1 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.M3U     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r1 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.PLS     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r1 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.Shoutcast     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r1 = com.apple.android.music.playback.queue.StreamTypeDetector.StreamType.Unknown     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser$Companion r0 = new com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser.Companion = r0
            r0 = 8
            com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser.$stable = r0
            return
    }

    public RadioPlaybackResponseParser(com.apple.android.music.model.RadioStation r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "station"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.station = r2
            r1.containerStoreId = r3
            return
    }

    private final void parseStationDictionary(java.util.Map<java.lang.String, ? extends java.lang.Object> r6) {
            r5 = this;
            java.util.Objects.toString(r6)
            java.lang.String r0 = "name"
            java.lang.String r0 = r5.parseString(r6, r0)
            if (r0 != 0) goto L11
            com.apple.android.music.model.RadioStation r0 = r5.station
            java.lang.String r0 = r0.getTitle()
        L11:
            java.lang.String r1 = "artwork-url"
            java.lang.String r1 = r5.parseString(r6, r1)
            if (r1 != 0) goto L1f
            com.apple.android.music.model.RadioStation r1 = r5.station
            java.lang.String r1 = r1.getImageUrl()
        L1f:
            java.lang.String r2 = "is-explicit"
            java.lang.Boolean r2 = r5.parseBoolean(r6, r2)
            if (r2 == 0) goto L2c
            boolean r2 = r2.booleanValue()
            goto L32
        L2c:
            com.apple.android.music.model.RadioStation r2 = r5.station
            boolean r2 = r2.isExplicit()
        L32:
            com.apple.android.music.model.RadioStation r3 = r5.station
            java.lang.String r4 = r5.containerStoreId
            r3.setId(r4)
            com.apple.android.music.model.RadioStation r3 = r5.station
            r3.setTitle(r0)
            com.apple.android.music.model.RadioStation r3 = r5.station
            r3.setImageUrl(r1)
            com.apple.android.music.model.RadioStation r1 = r5.station
            r1.setExplicitContent(r2)
            com.apple.android.music.model.RadioStation r1 = r5.station
            java.lang.String r1 = r1.getStationProviderName()
            if (r1 == 0) goto L56
            int r1 = r1.length()
            if (r1 != 0) goto L5b
        L56:
            com.apple.android.music.model.RadioStation r1 = r5.station
            r1.setStationProviderName(r0)
        L5b:
            java.lang.String r0 = "rules"
            boolean r1 = r6.containsKey(r0)
            if (r1 == 0) goto L89
            java.lang.Object r6 = r6.get(r0)
            boolean r0 = r6 instanceof java.util.Map
            if (r0 == 0) goto L6e
            java.util.Map r6 = (java.util.Map) r6
            goto L6f
        L6e:
            r6 = 0
        L6f:
            if (r6 == 0) goto L89
            java.lang.String r0 = "like-enabled"
            java.lang.Boolean r6 = r5.parseBoolean(r6, r0)     // Catch: java.lang.ClassCastException -> L89
            if (r6 == 0) goto L7e
            boolean r6 = r6.booleanValue()     // Catch: java.lang.ClassCastException -> L89
            goto L84
        L7e:
            com.apple.android.music.model.RadioStation r6 = r5.station     // Catch: java.lang.ClassCastException -> L89
            boolean r6 = r6.isLikeEnabled()     // Catch: java.lang.ClassCastException -> L89
        L84:
            com.apple.android.music.model.RadioStation r5 = r5.station     // Catch: java.lang.ClassCastException -> L89
            r5.setLikeEnabled(r6)     // Catch: java.lang.ClassCastException -> L89
        L89:
            return
    }

    private final void parseTrackAssetInfo(java.util.Map<java.lang.String, ? extends java.lang.Object> r8) {
            r7 = this;
            java.lang.String r0 = "assets"
            java.lang.Object r8 = r8.get(r0)
            boolean r0 = r8 instanceof java.util.List
            r1 = 0
            if (r0 == 0) goto Le
            java.util.List r8 = (java.util.List) r8
            goto Lf
        Le:
            r8 = r1
        Lf:
            if (r8 != 0) goto L13
            goto Lcb
        L13:
            r8.size()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L1c:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r8.next()
            boolean r2 = r0 instanceof java.util.Map
            if (r2 == 0) goto L2d
            java.util.Map r0 = (java.util.Map) r0
            goto L2e
        L2d:
            r0 = r1
        L2e:
            if (r0 != 0) goto L31
            goto L1c
        L31:
            java.lang.String r2 = "stream-url"
            java.lang.String r2 = r7.parseString(r0, r2)
            java.lang.String r3 = "flavor"
            java.lang.String r3 = r7.parseString(r0, r3)
            if (r3 != 0) goto L41
            java.lang.String r3 = ""
        L41:
            java.lang.String r4 = "stream-protocol"
            r7.parseString(r0, r4)
            java.lang.String r4 = "stream-key-server-url"
            java.lang.String r4 = r7.parseString(r0, r4)
            java.lang.String r5 = "stream-key-cert-url"
            java.lang.String r0 = r7.parseString(r0, r5)
            if (r2 != 0) goto L55
            goto L1c
        L55:
            com.apple.android.music.playback.model.RadioMediaItem r5 = r7.getStreamItem()
            if (r5 != 0) goto L69
            com.apple.android.music.playback.model.RadioMediaItemCollection r5 = new com.apple.android.music.playback.model.RadioMediaItemCollection
            com.apple.android.music.model.RadioStation r6 = r7.station
            com.apple.android.music.playback.model.PlayerRadioStation r6 = com.apple.android.music.playback.queue.UtilsKt.convertToPlaybackRadioStation(r6)
            r5.<init>(r6)
            r7.setStreamItem(r5)
        L69:
            com.apple.android.music.playback.model.MediaItemAsset r5 = new com.apple.android.music.playback.model.MediaItemAsset
            r5.<init>()
            r5.setStreamUrl(r2)
            if (r4 == 0) goto L78
            java.lang.String r6 = com.apple.android.music.playback.model.HlsRadioMediaItem.KEY_SERVER_URL
            r5.putExtra(r6, r4)
        L78:
            if (r0 == 0) goto L7f
            java.lang.String r4 = com.apple.android.music.playback.model.HlsRadioMediaItem.KEY_CERT_URL
            r5.putExtra(r4, r0)
        L7f:
            r0 = 350(0x15e, float:4.9E-43)
            kotlin.Pair r0 = r7.peekStream(r2, r0)
            java.lang.Object r2 = r0.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r0.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            com.apple.android.music.playback.queue.StreamTypeDetector$Companion r4 = com.apple.android.music.playback.queue.StreamTypeDetector.Companion
            com.apple.android.music.playback.queue.StreamTypeDetector$StreamType r0 = r4.streamTypeFromResponseBody(r2, r0)
            r0.name()
            com.apple.android.music.model.RadioStation r2 = r7.station
            com.apple.android.music.model.RadioStation$StreamType r4 = r7.radioStreamTypeFromDetectorStreamType(r0)
            r2.setStreamType(r4)
            com.apple.android.music.playback.model.RadioMediaItem r2 = r7.getStreamItem()
            if (r2 == 0) goto Lb0
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r4 = r7.radioMediaItemStreamTypeFromDetectorStreamType(r0)
            r2.setStreamType(r4)
        Lb0:
            com.apple.android.music.playback.queue.RadioMediaItemFactory$Companion r2 = com.apple.android.music.playback.queue.RadioMediaItemFactory.Companion
            com.apple.android.music.model.RadioStation r4 = r7.station
            com.apple.android.music.playback.model.RadioMediaItem r0 = r2.create(r0, r4)
            r0.addAssetForFlavor(r3, r5)
            com.apple.android.music.playback.model.RadioMediaItem r2 = r7.getStreamItem()
            java.lang.String r4 = "null cannot be cast to non-null type com.apple.android.music.playback.model.RadioMediaItemCollection"
            kotlin.jvm.internal.l.e(r2, r4)
            com.apple.android.music.playback.model.RadioMediaItemCollection r2 = (com.apple.android.music.playback.model.RadioMediaItemCollection) r2
            r2.addRadioMediaItem(r0, r3)
            goto L1c
        Lcb:
            return
    }

    private final kotlin.Pair<java.lang.String, java.lang.String> peekStream(java.lang.String r2, int r3) {
            r1 = this;
            com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser$peekStream$result$1 r1 = new com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser$peekStream$result$1
            r0 = 0
            r1.<init>(r2, r3, r0)
            ei.f r2 = p108ei.f.f57341a
            java.lang.Object r1 = Nj.C1699g.d(r2, r1)
            com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult r1 = (com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult) r1
            java.util.Objects.toString(r1)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = r1.getBody()
            java.lang.String r1 = r1.getContentType()
            r2.<init>(r3, r1)
            return r2
    }

    private final com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType radioMediaItemStreamTypeFromDetectorStreamType(com.apple.android.music.playback.queue.StreamTypeDetector.StreamType r1) {
            r0 = this;
            java.util.Objects.toString(r1)
            int[] r0 = com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L2c
            r1 = 2
            if (r0 == r1) goto L29
            r1 = 3
            if (r0 == r1) goto L26
            r1 = 4
            if (r0 == r1) goto L23
            r1 = 5
            if (r0 != r1) goto L1d
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Other
            return r0
        L1d:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L23:
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Shoutcast
            return r0
        L26:
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.PLS
            return r0
        L29:
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.M3U
            return r0
        L2c:
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.HLS
            return r0
    }

    private final com.apple.android.music.model.RadioStation.StreamType radioStreamTypeFromDetectorStreamType(com.apple.android.music.playback.queue.StreamTypeDetector.StreamType r1) {
            r0 = this;
            java.util.Objects.toString(r1)
            int[] r0 = com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L2c
            r1 = 2
            if (r0 == r1) goto L29
            r1 = 3
            if (r0 == r1) goto L26
            r1 = 4
            if (r0 == r1) goto L23
            r1 = 5
            if (r0 != r1) goto L1d
            com.apple.android.music.model.RadioStation$StreamType r0 = com.apple.android.music.model.RadioStation.StreamType.Other
            return r0
        L1d:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L23:
            com.apple.android.music.model.RadioStation$StreamType r0 = com.apple.android.music.model.RadioStation.StreamType.Shoutcast
            return r0
        L26:
            com.apple.android.music.model.RadioStation$StreamType r0 = com.apple.android.music.model.RadioStation.StreamType.PLS
            return r0
        L29:
            com.apple.android.music.model.RadioStation$StreamType r0 = com.apple.android.music.model.RadioStation.StreamType.M3U
            return r0
        L2c:
            com.apple.android.music.model.RadioStation$StreamType r0 = com.apple.android.music.model.RadioStation.StreamType.HLS
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.GetTracksPlaybackResponseParser, com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public com.apple.android.music.playback.model.RadioMediaItem getStreamItem() {
            r0 = this;
            com.apple.android.music.playback.model.RadioMediaItem r0 = r0.streamItem
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.GetTracksPlaybackResponseParser
    public void parseContentDictionaryKey(java.lang.String r2, java.util.Map<java.lang.String, ? extends java.lang.Object> r3, java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r4) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "payload"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.toString()
            r4.toString()
            super.parseContentDictionaryKey(r2, r3, r4)
            java.lang.String r4 = "station-dict"
            boolean r4 = r2.equalsIgnoreCase(r4)
            if (r4 == 0) goto L23
            r1.parseStationDictionary(r3)
        L23:
            java.lang.String r1 = "station-track-dict"
            r2.equalsIgnoreCase(r1)
            return
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.GetTracksPlaybackResponseParser
    public void parseTrackDictionary(java.util.Map<java.lang.String, ? extends java.lang.Object> r4, java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r5) {
            r3 = this;
            java.lang.String r0 = "trackDictionary"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.toString()
            r5.toString()
            java.lang.String r0 = "asset-info"
            boolean r1 = r4.containsKey(r0)
            r2 = 0
            if (r1 == 0) goto L2a
            java.lang.Object r0 = r4.get(r0)
            boolean r1 = r0 instanceof java.util.Map
            if (r1 == 0) goto L24
            java.util.Map r0 = (java.util.Map) r0
            goto L25
        L24:
            r0 = r2
        L25:
            if (r0 == 0) goto L2a
            r3.parseTrackAssetInfo(r0)
        L2a:
            com.apple.android.music.playback.model.RadioMediaItem r0 = r3.getStreamItem()
            if (r0 == 0) goto L34
            java.lang.String r0 = r0.toString()
        L34:
            com.apple.android.music.playback.model.RadioMediaItem r0 = r3.getStreamItem()
            if (r0 != 0) goto L3e
            super.parseTrackDictionary(r4, r5)
            return
        L3e:
            java.lang.String r5 = "adam-id"
            java.lang.Integer r5 = r3.parseInt(r4, r5)
            if (r5 == 0) goto L4b
            int r5 = r5.intValue()
            goto L4c
        L4b:
            r5 = 0
        L4c:
            java.lang.String r0 = "track-info"
            boolean r1 = r4.containsKey(r0)
            if (r1 == 0) goto L6c
            java.lang.Object r4 = r4.get(r0)
            boolean r0 = r4 instanceof java.util.Map
            if (r0 == 0) goto L5f
            r2 = r4
            java.util.Map r2 = (java.util.Map) r2
        L5f:
            if (r2 == 0) goto L6c
            java.util.Map r3 = r3.getTrackInfoById()
            java.lang.String r4 = java.lang.String.valueOf(r5)
            r3.put(r4, r2)
        L6c:
            return
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.GetTracksPlaybackResponseParser
    public void setStreamItem(com.apple.android.music.playback.model.RadioMediaItem r1) {
            r0 = this;
            r0.streamItem = r1
            return
    }
}
