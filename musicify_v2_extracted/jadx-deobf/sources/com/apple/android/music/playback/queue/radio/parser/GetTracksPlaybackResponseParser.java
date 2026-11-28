package com.apple.android.music.playback.queue.radio.parser;

import bi.C10085x;
import com.apple.android.music.playback.model.ErrorConditionException;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.model.RadioMediaItem;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.model.StoreMediaItemRadioMapParser;
import com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p134G4.C1505A;
import p149Gj.C1731v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 =2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u001e\u001a\u0002H\u001dH\u0016¢\u0006\u0002\u0010\u001fJ\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001e\u001a\u00020 H\u0002J2\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00062\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0'H\u0014J\u001c\u0010(\u001a\u00020\"2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u0007H\u0002J*\u0010*\u001a\u00020\"2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0'H\u0002J*\u0010,\u001a\u00020\"2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0'H\u0014J\u0018\u0010.\u001a\u00020\"2\u000e\u0010/\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0007H\u0002J*\u00100\u001a\u00020\"2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0'H\u0002J\"\u00101\u001a\u0004\u0018\u00010\u00062\u000e\u00102\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00072\u0006\u0010#\u001a\u00020\u0006H\u0004J'\u00103\u001a\u0004\u0018\u0001042\u000e\u00102\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00072\u0006\u0010#\u001a\u00020\u0006H\u0004¢\u0006\u0002\u00105J'\u00106\u001a\u0004\u0018\u0001072\u000e\u00102\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00072\u0006\u0010#\u001a\u00020\u0006H\u0004¢\u0006\u0002\u00108J\u0018\u00109\u001a\u00020\"2\u0006\u0010:\u001a\u0002072\u0006\u0010;\u001a\u00020<H\u0014R.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00070\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006>"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/radio/parser/GetTracksPlaybackResponseParser;", "Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;", "<init>", "()V", "trackInfoById", "", "", "", "getTrackInfoById", "()Ljava/util/Map;", "setTrackInfoById", "(Ljava/util/Map;)V", "stationId", "getStationId", "()Ljava/lang/String;", "setStationId", "(Ljava/lang/String;)V", "stationHash", "getStationHash", "setStationHash", "streamItem", "Lcom/apple/android/music/playback/model/RadioMediaItem;", "getStreamItem", "()Lcom/apple/android/music/playback/model/RadioMediaItem;", "setStreamItem", "(Lcom/apple/android/music/playback/model/RadioMediaItem;)V", "parseTracksResponse", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "T", "response", "(Ljava/lang/Object;)Ljava/util/List;", "Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;", "parseContentDictionaryKey", "", "key", "payload", "", "items", "", "parseStationDictionary", "stationDictionary", "parseTracksDictionary", "tracksDictionary", "parseTrackDictionary", "trackDictionary", "parseTrackInfo", "trackInfoDictionary", "parseTrackId", "parseString", "map", "parseInt", "", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Integer;", "parseBoolean", "", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;", "checkTrueOrThrow", "condition", "exception", "Ljava/io/IOException;", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class GetTracksPlaybackResponseParser implements ResponseParser {
    private static final String TAG = "GetTracksMapParser";
    private String stationHash;
    private String stationId;
    private RadioMediaItem streamItem;
    private Map<String, Map<?, ?>> trackInfoById = new LinkedHashMap();
    public static final int $stable = 8;

    private final void parseStationDictionary(Map<String, ? extends Object> stationDictionary) {
        String string = parseString(stationDictionary, GetTracksResponseConstants.RESPONSE_KEY_STATION_HASH);
        if (string == null) {
            string = getStationHash();
        }
        setStationHash(string);
        String string2 = parseString(stationDictionary, GetTracksResponseConstants.RESPONSE_KEY_STATION_ID);
        if (string2 == null) {
            string2 = getStationId();
        }
        setStationId(string2);
        getStationHash();
        getStationId();
    }

    private final void parseTrackId(Map<String, ? extends Object> trackDictionary, List<StoreMediaItem> items) {
        StoreMediaItem storeMediaItemDeserializeFromMap = StoreMediaItemRadioMapParser.INSTANCE.deserializeFromMap(trackDictionary);
        items.add(storeMediaItemDeserializeFromMap);
        storeMediaItemDeserializeFromMap.getTitle();
        String subscriptionStoreId = storeMediaItemDeserializeFromMap.getSubscriptionStoreId();
        if (subscriptionStoreId == null || !trackDictionary.containsKey(GetTracksResponseConstants.RESPONSE_KEY_TRACK_INFO)) {
            return;
        }
        Object obj = trackDictionary.get(GetTracksResponseConstants.RESPONSE_KEY_TRACK_INFO);
        Map<?, ?> map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            getTrackInfoById().put(subscriptionStoreId, map);
        }
    }

    private final void parseTrackInfo(Map<?, ?> trackInfoDictionary) {
        Integer num = parseInt(trackInfoDictionary, GetTracksResponseConstants.RESPONSE_KEY_TRACK_ID);
        getTrackInfoById().put(String.valueOf(num != null ? num.intValue() : 0), trackInfoDictionary);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    private final void parseTracksDictionary(Map<String, ? extends Object> tracksDictionary, List<StoreMediaItem> items) {
        List list;
        if (getStationId() != null && tracksDictionary.containsKey(getStationId())) {
            Object obj = tracksDictionary.get(getStationId());
            if (obj instanceof List) {
                list = (List) obj;
            } else {
                list = null;
            }
        } else if (getStationHash() == null || !tracksDictionary.containsKey(getStationHash())) {
            getStationId();
            getStationHash();
            return;
        } else {
            Object obj2 = tracksDictionary.get(getStationHash());
            if (obj2 instanceof List) {
                list = (List) obj2;
            } else {
                list = null;
            }
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            if (getStationId() == null) {
                getStationHash();
                return;
            }
            return;
        }
        list.size();
        for (Object obj3 : list) {
            Map<String, ? extends Object> map = obj3 instanceof Map ? (Map) obj3 : null;
            if (map != null) {
                parseTrackDictionary(map, items);
            }
        }
    }

    public void checkTrueOrThrow(boolean condition, IOException exception) throws IOException {
        C19981l.m26525g(exception, "exception");
        if (!condition) {
            throw exception;
        }
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public String getStationHash() {
        return this.stationHash;
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public String getStationId() {
        return this.stationId;
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public RadioMediaItem getStreamItem() {
        return this.streamItem;
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public Map<String, Map<?, ?>> getTrackInfoById() {
        return this.trackInfoById;
    }

    public final Boolean parseBoolean(Map<?, ?> map, String key) {
        C19981l.m26525g(map, "map");
        C19981l.m26525g(key, "key");
        Object obj = map.get(key);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    public void parseContentDictionaryKey(String key, Map<String, ? extends Object> payload, List<StoreMediaItem> items) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(payload, "payload");
        C19981l.m26525g(items, "items");
        if (key.equalsIgnoreCase(GetTracksResponseConstants.RESPONSE_KEY_STATION_DICTIONARY)) {
            parseStationDictionary(payload);
        }
        if (key.equalsIgnoreCase(GetTracksResponseConstants.RESPONSE_KEY_STATION_TRACK_DICTIONARY)) {
            parseTracksDictionary(payload, items);
        }
    }

    public final Integer parseInt(Map<?, ?> map, String key) {
        C19981l.m26525g(map, "map");
        C19981l.m26525g(key, "key");
        Object obj = map.get(key);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            return C1731v.m2967q((String) obj);
        }
        return null;
    }

    public final String parseString(Map<?, ?> map, String key) {
        C19981l.m26525g(map, "map");
        C19981l.m26525g(key, "key");
        Object obj = map.get(key);
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public void parseTrackDictionary(Map<String, ? extends Object> trackDictionary, List<StoreMediaItem> items) {
        C19981l.m26525g(trackDictionary, "trackDictionary");
        C19981l.m26525g(items, "items");
        if (trackDictionary.containsKey(GetTracksResponseConstants.RESPONSE_KEY_TRACK_INFO)) {
            Object obj = trackDictionary.get(GetTracksResponseConstants.RESPONSE_KEY_TRACK_INFO);
            Map<?, ?> map = obj instanceof Map ? (Map) obj : null;
            if (map != null) {
                parseTrackInfo(map);
            }
        }
        if (trackDictionary.containsKey(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ID)) {
            parseTrackId(trackDictionary, items);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public <T> List<StoreMediaItem> parseTracksResponse(T response) throws IOException, IllegalArgumentException {
        if (response instanceof RadioGetTracksResponse) {
            return parseTracksResponse((RadioGetTracksResponse) response);
        }
        throw new IllegalArgumentException(C1505A.m2595b(response, "GetTracksPlaybackResponseParser::parseTracksResponse invalid response type "));
    }

    public void setStationHash(String str) {
        this.stationHash = str;
    }

    public void setStationId(String str) {
        this.stationId = str;
    }

    public void setStreamItem(RadioMediaItem radioMediaItem) {
        this.streamItem = radioMediaItem;
    }

    public void setTrackInfoById(Map<String, Map<?, ?>> map) {
        C19981l.m26525g(map, "<set-?>");
        this.trackInfoById = map;
    }

    private final List<StoreMediaItem> parseTracksResponse(RadioGetTracksResponse response) throws Exception {
        Objects.toString(response);
        ArrayList arrayList = new ArrayList();
        try {
            RadioGetTracksResponse.Companion companion = RadioGetTracksResponse.INSTANCE;
            if (companion.hasError(response)) {
                Integer errorCode = companion.getErrorCode(response);
                int iIntValue = errorCode != null ? errorCode.intValue() : 0;
                throw new ErrorConditionException("getTracks server error code: " + iIntValue, iIntValue, true);
            }
            Map<String, Object> content = response.getContent();
            C10085x c10085x = C10085x.f36819a;
            if (content == null || !content.containsKey(GetTracksResponseConstants.RESPONSE_KEY_STATION_TRACK_DICTIONARY)) {
                return c10085x;
            }
            if (content.containsKey(GetTracksResponseConstants.RESPONSE_KEY_STATION_DICTIONARY)) {
                Object obj = content.get(GetTracksResponseConstants.RESPONSE_KEY_STATION_DICTIONARY);
                if (obj instanceof Map) {
                    try {
                        parseContentDictionaryKey(GetTracksResponseConstants.RESPONSE_KEY_STATION_DICTIONARY, (Map) obj, arrayList);
                    } catch (ClassCastException unused) {
                    }
                }
            }
            Object obj2 = content.get(GetTracksResponseConstants.RESPONSE_KEY_STATION_TRACK_DICTIONARY);
            if (obj2 instanceof Map) {
                try {
                    parseContentDictionaryKey(GetTracksResponseConstants.RESPONSE_KEY_STATION_TRACK_DICTIONARY, (Map) obj2, arrayList);
                } catch (ClassCastException unused2) {
                }
            }
            return arrayList;
        } catch (Exception e10) {
            if (e10 instanceof IOException) {
                throw e10;
            }
            throw new ErrorConditionException(C0001b.m5e("Error parsing response: ", e10.getMessage()), 500, true);
        }
    }
}
