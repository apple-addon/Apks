package com.apple.android.music.playback.queue.radio.parser;

import ai.C8537n;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.model.HlsRadioMediaItem;
import com.apple.android.music.playback.model.MediaItemAsset;
import com.apple.android.music.playback.model.PlayerRadioMediaItem;
import com.apple.android.music.playback.model.RadioMediaItem;
import com.apple.android.music.playback.model.RadioMediaItemCollection;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.queue.RadioMediaItemFactory;
import com.apple.android.music.playback.queue.StreamTypeDetector;
import com.apple.android.music.playback.queue.UtilsKt;
import com.apple.android.music.storeapi.model.responses.radio.StreamPeekResult;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p625ei.C18311f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0014J\u001c\u0010\u0017\u001a\u00020\u000f2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J*\u0010\u0019\u001a\u00020\u000f2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0014J\u001c\u0010\u001b\u001a\u00020\u000f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020 H\u0002J$\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050$2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006)"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/radio/parser/RadioPlaybackResponseParser;", "Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;", Relationship.STATION_RELATIONSHIP_KEY, "Lcom/apple/android/music/model/RadioStation;", "containerStoreId", "", "<init>", "(Lcom/apple/android/music/model/RadioStation;Ljava/lang/String;)V", "streamItem", "Lcom/apple/android/music/playback/model/RadioMediaItem;", "getStreamItem", "()Lcom/apple/android/music/playback/model/RadioMediaItem;", "setStreamItem", "(Lcom/apple/android/music/playback/model/RadioMediaItem;)V", "parseContentDictionaryKey", "", "key", "payload", "", "", "items", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "parseStationDictionary", "stationDictionary", "parseTrackDictionary", "trackDictionary", "parseTrackAssetInfo", "assetInfoDictionary", "radioStreamTypeFromDetectorStreamType", "Lcom/apple/android/music/model/RadioStation$StreamType;", "streamType", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "radioMediaItemStreamTypeFromDetectorStreamType", "Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;", "peekStream", "Lkotlin/Pair;", "streamUrl", "peekLength", "", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RadioPlaybackResponseParser extends GetTracksPlaybackResponseParser {
    public static final String TAG = "RadioPlaybackParser";
    private final String containerStoreId;
    private final RadioStation station;
    private volatile RadioMediaItem streamItem;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StreamTypeDetector.StreamType.values().length];
            try {
                iArr[StreamTypeDetector.StreamType.M3U8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StreamTypeDetector.StreamType.M3U.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StreamTypeDetector.StreamType.PLS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StreamTypeDetector.StreamType.Shoutcast.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StreamTypeDetector.StreamType.Unknown.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RadioPlaybackResponseParser(RadioStation station, String str) {
        C19981l.m26525g(station, "station");
        this.station = station;
        this.containerStoreId = str;
    }

    private final void parseStationDictionary(Map<String, ? extends Object> stationDictionary) {
        Objects.toString(stationDictionary);
        String string = parseString(stationDictionary, "name");
        if (string == null) {
            string = this.station.getTitle();
        }
        String string2 = parseString(stationDictionary, GetTracksResponseConstants.RESPONSE_KEY_STATION_IMAGE_URL);
        if (string2 == null) {
            string2 = this.station.getImageUrl();
        }
        Boolean bool = parseBoolean(stationDictionary, GetTracksResponseConstants.RESPONSE_KEY_STATION_IS_EXPLICIT);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.station.isExplicit();
        this.station.setId(this.containerStoreId);
        this.station.setTitle(string);
        this.station.setImageUrl(string2);
        this.station.setExplicitContent(zBooleanValue);
        String stationProviderName = this.station.getStationProviderName();
        if (stationProviderName == null || stationProviderName.length() == 0) {
            this.station.setStationProviderName(string);
        }
        if (stationDictionary.containsKey(GetTracksResponseConstants.RESPONSE_KEY_STATION_RULES_DICTIONARY)) {
            Object obj = stationDictionary.get(GetTracksResponseConstants.RESPONSE_KEY_STATION_RULES_DICTIONARY);
            Map<?, ?> map = obj instanceof Map ? (Map) obj : null;
            if (map != null) {
                try {
                    Boolean bool2 = parseBoolean(map, GetTracksResponseConstants.RESPONSE_KEY_STATION_RULES_LIKE_ENABLED);
                    this.station.setLikeEnabled(bool2 != null ? bool2.booleanValue() : this.station.isLikeEnabled());
                } catch (ClassCastException unused) {
                }
            }
        }
    }

    private final void parseTrackAssetInfo(Map<String, ? extends Object> assetInfoDictionary) {
        Object obj = assetInfoDictionary.get(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS);
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return;
        }
        list.size();
        for (Object obj2 : list) {
            Map<?, ?> map = obj2 instanceof Map ? (Map) obj2 : null;
            if (map != null) {
                String string = parseString(map, GetTracksResponseConstants.RESPONSE_KEY_STREAM_URL);
                String string2 = parseString(map, GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR);
                if (string2 == null) {
                    string2 = "";
                }
                parseString(map, GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_STREAM_PROTOCOL);
                String string3 = parseString(map, GetTracksResponseConstants.RESPONSE_KEY_STREAM_KEY_SERVER_URL);
                String string4 = parseString(map, GetTracksResponseConstants.RESPONSE_KEY_STREAM_KEY_CERT_URL);
                if (string != null) {
                    if (getStreamItem() == null) {
                        setStreamItem(new RadioMediaItemCollection(UtilsKt.convertToPlaybackRadioStation(this.station)));
                    }
                    MediaItemAsset mediaItemAsset = new MediaItemAsset();
                    mediaItemAsset.setStreamUrl(string);
                    if (string3 != null) {
                        mediaItemAsset.putExtra(HlsRadioMediaItem.KEY_SERVER_URL, string3);
                    }
                    if (string4 != null) {
                        mediaItemAsset.putExtra(HlsRadioMediaItem.KEY_CERT_URL, string4);
                    }
                    Pair<String, String> pairPeekStream = peekStream(string, C13449BR.queueItem);
                    StreamTypeDetector.StreamType streamTypeStreamTypeFromResponseBody = StreamTypeDetector.INSTANCE.streamTypeFromResponseBody(pairPeekStream.getFirst(), pairPeekStream.getSecond());
                    streamTypeStreamTypeFromResponseBody.name();
                    this.station.setStreamType(radioStreamTypeFromDetectorStreamType(streamTypeStreamTypeFromResponseBody));
                    RadioMediaItem streamItem = getStreamItem();
                    if (streamItem != null) {
                        streamItem.setStreamType(radioMediaItemStreamTypeFromDetectorStreamType(streamTypeStreamTypeFromResponseBody));
                    }
                    RadioMediaItem radioMediaItemCreate = RadioMediaItemFactory.INSTANCE.create(streamTypeStreamTypeFromResponseBody, this.station);
                    radioMediaItemCreate.addAssetForFlavor(string2, mediaItemAsset);
                    RadioMediaItem streamItem2 = getStreamItem();
                    C19981l.m26523e(streamItem2, "null cannot be cast to non-null type com.apple.android.music.playback.model.RadioMediaItemCollection");
                    ((RadioMediaItemCollection) streamItem2).addRadioMediaItem(radioMediaItemCreate, string2);
                }
            }
        }
    }

    private final Pair<String, String> peekStream(String streamUrl, int peekLength) {
        StreamPeekResult streamPeekResult = (StreamPeekResult) C4101g.m6222d(C18311f.f58862a, new RadioPlaybackResponseParser$peekStream$result$1(streamUrl, peekLength, null));
        Objects.toString(streamPeekResult);
        return new Pair<>(streamPeekResult.getBody(), streamPeekResult.getContentType());
    }

    private final PlayerRadioMediaItem.StreamType radioMediaItemStreamTypeFromDetectorStreamType(StreamTypeDetector.StreamType streamType) {
        Objects.toString(streamType);
        int i10 = WhenMappings.$EnumSwitchMapping$0[streamType.ordinal()];
        if (i10 == 1) {
            return PlayerRadioMediaItem.StreamType.HLS;
        }
        if (i10 == 2) {
            return PlayerRadioMediaItem.StreamType.M3U;
        }
        if (i10 == 3) {
            return PlayerRadioMediaItem.StreamType.PLS;
        }
        if (i10 == 4) {
            return PlayerRadioMediaItem.StreamType.Shoutcast;
        }
        if (i10 == 5) {
            return PlayerRadioMediaItem.StreamType.Other;
        }
        throw new C8537n();
    }

    private final RadioStation.StreamType radioStreamTypeFromDetectorStreamType(StreamTypeDetector.StreamType streamType) {
        Objects.toString(streamType);
        int i10 = WhenMappings.$EnumSwitchMapping$0[streamType.ordinal()];
        if (i10 == 1) {
            return RadioStation.StreamType.HLS;
        }
        if (i10 == 2) {
            return RadioStation.StreamType.M3U;
        }
        if (i10 == 3) {
            return RadioStation.StreamType.PLS;
        }
        if (i10 == 4) {
            return RadioStation.StreamType.Shoutcast;
        }
        if (i10 == 5) {
            return RadioStation.StreamType.Other;
        }
        throw new C8537n();
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.GetTracksPlaybackResponseParser, com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public RadioMediaItem getStreamItem() {
        return this.streamItem;
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.GetTracksPlaybackResponseParser
    public void parseContentDictionaryKey(String key, Map<String, ? extends Object> payload, List<StoreMediaItem> items) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(payload, "payload");
        C19981l.m26525g(items, "items");
        payload.toString();
        items.toString();
        super.parseContentDictionaryKey(key, payload, items);
        if (key.equalsIgnoreCase(GetTracksResponseConstants.RESPONSE_KEY_STATION_DICTIONARY)) {
            parseStationDictionary(payload);
        }
        key.equalsIgnoreCase(GetTracksResponseConstants.RESPONSE_KEY_STATION_TRACK_DICTIONARY);
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.GetTracksPlaybackResponseParser
    public void parseTrackDictionary(Map<String, ? extends Object> trackDictionary, List<StoreMediaItem> items) {
        C19981l.m26525g(trackDictionary, "trackDictionary");
        C19981l.m26525g(items, "items");
        trackDictionary.toString();
        items.toString();
        if (trackDictionary.containsKey(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSET_INFO)) {
            Object obj = trackDictionary.get(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSET_INFO);
            Map<String, ? extends Object> map = obj instanceof Map ? (Map) obj : null;
            if (map != null) {
                parseTrackAssetInfo(map);
            }
        }
        RadioMediaItem streamItem = getStreamItem();
        if (streamItem != null) {
            streamItem.toString();
        }
        if (getStreamItem() == null) {
            super.parseTrackDictionary(trackDictionary, items);
            return;
        }
        Integer num = parseInt(trackDictionary, GetTracksResponseConstants.RESPONSE_KEY_TRACK_ID);
        int iIntValue = num != null ? num.intValue() : 0;
        if (trackDictionary.containsKey(GetTracksResponseConstants.RESPONSE_KEY_TRACK_INFO)) {
            Object obj2 = trackDictionary.get(GetTracksResponseConstants.RESPONSE_KEY_TRACK_INFO);
            Map<?, ?> map2 = obj2 instanceof Map ? (Map) obj2 : null;
            if (map2 != null) {
                getTrackInfoById().put(String.valueOf(iIntValue), map2);
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.GetTracksPlaybackResponseParser
    public void setStreamItem(RadioMediaItem radioMediaItem) {
        this.streamItem = radioMediaItem;
    }
}
