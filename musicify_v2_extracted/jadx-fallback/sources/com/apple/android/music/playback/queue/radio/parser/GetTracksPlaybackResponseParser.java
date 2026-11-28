package com.apple.android.music.playback.queue.radio.parser;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 =2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u001e\u001a\u0002H\u001dH\u0016¢\u0006\u0002\u0010\u001fJ\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001e\u001a\u00020 H\u0002J2\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00062\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0'H\u0014J\u001c\u0010(\u001a\u00020\"2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u0007H\u0002J*\u0010*\u001a\u00020\"2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0'H\u0002J*\u0010,\u001a\u00020\"2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0'H\u0014J\u0018\u0010.\u001a\u00020\"2\u000e\u0010/\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0007H\u0002J*\u00100\u001a\u00020\"2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0'H\u0002J\"\u00101\u001a\u0004\u0018\u00010\u00062\u000e\u00102\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00072\u0006\u0010#\u001a\u00020\u0006H\u0004J'\u00103\u001a\u0004\u0018\u0001042\u000e\u00102\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00072\u0006\u0010#\u001a\u00020\u0006H\u0004¢\u0006\u0002\u00105J'\u00106\u001a\u0004\u0018\u0001072\u000e\u00102\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00072\u0006\u0010#\u001a\u00020\u0006H\u0004¢\u0006\u0002\u00108J\u0018\u00109\u001a\u00020\"2\u0006\u0010:\u001a\u0002072\u0006\u0010;\u001a\u00020<H\u0014R.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00070\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006>"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;", "Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;", "<init>", "()V", "trackInfoById", "", "", "", "getTrackInfoById", "()Ljava/util/Map;", "setTrackInfoById", "(Ljava/util/Map;)V", "stationId", "getStationId", "()Ljava/lang/String;", "setStationId", "(Ljava/lang/String;)V", "stationHash", "getStationHash", "setStationHash", "streamItem", "Lcom/apple/android/music/playback/model/RadioMediaItem;", "getStreamItem", "()Lcom/apple/android/music/playback/model/RadioMediaItem;", "setStreamItem", "(Lcom/apple/android/music/playback/model/RadioMediaItem;)V", "parseTracksResponse", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "T", "response", "(Ljava/lang/Object;)Ljava/util/List;", "Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;", "parseContentDictionaryKey", "", "key", "payload", "", "items", "", "parseStationDictionary", "stationDictionary", "parseTracksDictionary", "tracksDictionary", "parseTrackDictionary", "trackDictionary", "parseTrackInfo", "trackInfoDictionary", "parseTrackId", "parseString", "map", "parseInt", "", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Integer;", "parseBoolean", "", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;", "checkTrueOrThrow", "condition", "exception", "Ljava/io/IOException;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class GetTracksPlaybackResponseParser implements com.apple.android.music.playback.queue.radio.parser.ResponseParser {
    public static final int $stable = 0;
    public static final com.apple.android.music.playback.queue.radio.parser.GetTracksPlaybackResponseParser.Companion Companion = null;
    private static final java.lang.String TAG = "GetTracksMapParser";
    private java.lang.String stationHash;
    private java.lang.String stationId;
    private com.apple.android.music.playback.model.RadioMediaItem streamItem;
    private java.util.Map<java.lang.String, java.util.Map<?, ?>> trackInfoById;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser$Companion;", "", "<init>", "()V", "TAG", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            com.apple.android.music.playback.queue.radio.parser.GetTracksPlaybackResponseParser$Companion r0 = new com.apple.android.music.playback.queue.radio.parser.GetTracksPlaybackResponseParser$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.queue.radio.parser.GetTracksPlaybackResponseParser.Companion = r0
            r0 = 8
            com.apple.android.music.playback.queue.radio.parser.GetTracksPlaybackResponseParser.$stable = r0
            return
    }

    public GetTracksPlaybackResponseParser() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.trackInfoById = r0
            return
    }

    private final void parseStationDictionary(java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.String r0 = "station-hash"
            java.lang.String r0 = r1.parseString(r2, r0)
            if (r0 != 0) goto Lc
            java.lang.String r0 = r1.getStationHash()
        Lc:
            r1.setStationHash(r0)
            java.lang.String r0 = "radio-station-id"
            java.lang.String r2 = r1.parseString(r2, r0)
            if (r2 != 0) goto L1b
            java.lang.String r2 = r1.getStationId()
        L1b:
            r1.setStationId(r2)
            r1.getStationHash()
            r1.getStationId()
            return
    }

    private final void parseTrackId(java.util.Map<java.lang.String, ? extends java.lang.Object> r3, java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r4) {
            r2 = this;
            com.apple.android.music.playback.model.StoreMediaItemRadioMapParser r0 = com.apple.android.music.playback.model.StoreMediaItemRadioMapParser.INSTANCE
            com.apple.android.music.playback.model.StoreMediaItem r0 = r0.deserializeFromMap(r3)
            r4.add(r0)
            r0.getTitle()
            java.lang.String r4 = r0.getSubscriptionStoreId()
            if (r4 == 0) goto L2f
            java.lang.String r0 = "track-info"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L2f
            java.lang.Object r3 = r3.get(r0)
            boolean r0 = r3 instanceof java.util.Map
            if (r0 == 0) goto L25
            java.util.Map r3 = (java.util.Map) r3
            goto L26
        L25:
            r3 = 0
        L26:
            if (r3 == 0) goto L2f
            java.util.Map r2 = r2.getTrackInfoById()
            r2.put(r4, r3)
        L2f:
            return
    }

    private final void parseTrackInfo(java.util.Map<?, ?> r2) {
            r1 = this;
            java.lang.String r0 = "adam-id"
            java.lang.Integer r0 = r1.parseInt(r2, r0)
            if (r0 == 0) goto Ld
            int r0 = r0.intValue()
            goto Le
        Ld:
            r0 = 0
        Le:
            java.util.Map r1 = r1.getTrackInfoById()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1.put(r0, r2)
            return
    }

    private final void parseTracksDictionary(java.util.Map<java.lang.String, ? extends java.lang.Object> r4, java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r5) {
            r3 = this;
            java.lang.String r0 = r3.getStationId()
            r1 = 0
            if (r0 == 0) goto L22
            java.lang.String r0 = r3.getStationId()
            boolean r0 = r4.containsKey(r0)
            if (r0 == 0) goto L22
            java.lang.String r0 = r3.getStationId()
            java.lang.Object r4 = r4.get(r0)
            boolean r0 = r4 instanceof java.util.List
            if (r0 == 0) goto L20
            java.util.List r4 = (java.util.List) r4
            goto L40
        L20:
            r4 = r1
            goto L40
        L22:
            java.lang.String r0 = r3.getStationHash()
            if (r0 == 0) goto L76
            java.lang.String r0 = r3.getStationHash()
            boolean r0 = r4.containsKey(r0)
            if (r0 == 0) goto L76
            java.lang.String r0 = r3.getStationHash()
            java.lang.Object r4 = r4.get(r0)
            boolean r0 = r4 instanceof java.util.List
            if (r0 == 0) goto L20
            java.util.List r4 = (java.util.List) r4
        L40:
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L6c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L4c
            goto L6c
        L4c:
            r4.size()
            java.util.Iterator r4 = r4.iterator()
        L53:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r4.next()
            boolean r2 = r0 instanceof java.util.Map
            if (r2 == 0) goto L64
            java.util.Map r0 = (java.util.Map) r0
            goto L65
        L64:
            r0 = r1
        L65:
            if (r0 == 0) goto L53
            r3.parseTrackDictionary(r0, r5)
            goto L53
        L6b:
            return
        L6c:
            java.lang.String r4 = r3.getStationId()
            if (r4 != 0) goto L75
            r3.getStationHash()
        L75:
            return
        L76:
            r3.getStationId()
            r3.getStationHash()
            return
    }

    private final java.util.List<com.apple.android.music.playback.model.StoreMediaItem> parseTracksResponse(com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse r8) throws java.io.IOException {
            r7 = this;
            java.lang.String r0 = "station-dict"
            java.lang.String r1 = "station-track-dict"
            java.lang.String r2 = "getTracks server error code: "
            java.util.Objects.toString(r8)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4 = 1
            com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse$Companion r5 = com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse.Companion     // Catch: java.lang.Exception -> L22
            boolean r6 = r5.hasError(r8)     // Catch: java.lang.Exception -> L22
            if (r6 == 0) goto L37
            java.lang.Integer r7 = r5.getErrorCode(r8)     // Catch: java.lang.Exception -> L22
            if (r7 == 0) goto L24
            int r7 = r7.intValue()     // Catch: java.lang.Exception -> L22
            goto L25
        L22:
            r7 = move-exception
            goto L68
        L24:
            r7 = 0
        L25:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L22
            r8.<init>(r2)     // Catch: java.lang.Exception -> L22
            r8.append(r7)     // Catch: java.lang.Exception -> L22
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Exception -> L22
            com.apple.android.music.playback.model.ErrorConditionException r0 = new com.apple.android.music.playback.model.ErrorConditionException     // Catch: java.lang.Exception -> L22
            r0.<init>(r8, r7, r4)     // Catch: java.lang.Exception -> L22
            throw r0     // Catch: java.lang.Exception -> L22
        L37:
            java.util.Map r8 = r8.getContent()     // Catch: java.lang.Exception -> L22
            bi.x r2 = p042bi.x.f36258a
            if (r8 != 0) goto L40
            return r2
        L40:
            boolean r5 = r8.containsKey(r1)     // Catch: java.lang.Exception -> L22
            if (r5 != 0) goto L47
            return r2
        L47:
            boolean r2 = r8.containsKey(r0)     // Catch: java.lang.Exception -> L22
            if (r2 == 0) goto L5a
            java.lang.Object r2 = r8.get(r0)     // Catch: java.lang.Exception -> L22
            boolean r5 = r2 instanceof java.util.Map     // Catch: java.lang.Exception -> L22
            if (r5 == 0) goto L5a
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Exception -> L22 java.lang.ClassCastException -> L5a
            r7.parseContentDictionaryKey(r0, r2, r3)     // Catch: java.lang.Exception -> L22 java.lang.ClassCastException -> L5a
        L5a:
            java.lang.Object r8 = r8.get(r1)     // Catch: java.lang.Exception -> L22
            boolean r0 = r8 instanceof java.util.Map     // Catch: java.lang.Exception -> L22
            if (r0 == 0) goto L67
            java.util.Map r8 = (java.util.Map) r8     // Catch: java.lang.Exception -> L22 java.lang.ClassCastException -> L67
            r7.parseContentDictionaryKey(r1, r8, r3)     // Catch: java.lang.Exception -> L22 java.lang.ClassCastException -> L67
        L67:
            return r3
        L68:
            boolean r8 = r7 instanceof java.io.IOException
            if (r8 == 0) goto L6d
            throw r7
        L6d:
            com.apple.android.music.playback.model.ErrorConditionException r8 = new com.apple.android.music.playback.model.ErrorConditionException
            java.lang.String r7 = r7.getMessage()
            java.lang.String r0 = "Error parsing response: "
            java.lang.String r7 = A.b.e(r0, r7)
            r0 = 500(0x1f4, float:7.0E-43)
            r8.<init>(r7, r0, r4)
            throw r8
    }

    public void checkTrueOrThrow(boolean r1, java.io.IOException r2) throws java.io.IOException {
            r0 = this;
            java.lang.String r0 = "exception"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r1 == 0) goto L8
            return
        L8:
            throw r2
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

    public final java.lang.Boolean parseBoolean(java.util.Map<?, ?> r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r1.get(r2)
            boolean r1 = r0 instanceof java.lang.Boolean
            if (r1 == 0) goto L15
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            return r0
        L15:
            r0 = 0
            return r0
    }

    public void parseContentDictionaryKey(java.lang.String r2, java.util.Map<java.lang.String, ? extends java.lang.Object> r3, java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r4) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "payload"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "station-dict"
            boolean r0 = r2.equalsIgnoreCase(r0)
            if (r0 == 0) goto L1a
            r1.parseStationDictionary(r3)
        L1a:
            java.lang.String r0 = "station-track-dict"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto L25
            r1.parseTracksDictionary(r3, r4)
        L25:
            return
    }

    public final java.lang.Integer parseInt(java.util.Map<?, ?> r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r1.get(r2)
            r1 = 0
            if (r0 != 0) goto L12
            return r1
        L12:
            boolean r2 = r0 instanceof java.lang.Number
            if (r2 == 0) goto L21
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L21:
            boolean r2 = r0 instanceof java.lang.String
            if (r2 == 0) goto L2c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Integer r0 = Gj.v.q(r0)
            return r0
        L2c:
            return r1
    }

    public final java.lang.String parseString(java.util.Map<?, ?> r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r1.get(r2)
            if (r0 == 0) goto L15
            java.lang.String r0 = r0.toString()
            return r0
        L15:
            r0 = 0
            return r0
    }

    public void parseTrackDictionary(java.util.Map<java.lang.String, ? extends java.lang.Object> r3, java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r4) {
            r2 = this;
            java.lang.String r0 = "trackDictionary"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "track-info"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L23
            java.lang.Object r0 = r3.get(r0)
            boolean r1 = r0 instanceof java.util.Map
            if (r1 == 0) goto L1d
            java.util.Map r0 = (java.util.Map) r0
            goto L1e
        L1d:
            r0 = 0
        L1e:
            if (r0 == 0) goto L23
            r2.parseTrackInfo(r0)
        L23:
            java.lang.String r0 = "adam-id"
            boolean r0 = r3.containsKey(r0)
            if (r0 == 0) goto L2e
            r2.parseTrackId(r3, r4)
        L2e:
            return
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public <T> java.util.List<com.apple.android.music.playback.model.StoreMediaItem> parseTracksResponse(T r2) throws java.io.IOException, java.lang.IllegalArgumentException {
            r1 = this;
            boolean r0 = r2 instanceof com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse
            if (r0 == 0) goto Lb
            com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse r2 = (com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse) r2
            java.util.List r1 = r1.parseTracksResponse(r2)
            return r1
        Lb:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "GetTracksPlaybackResponseParser::parseTracksResponse invalid response type "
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
