package com.apple.android.music.playback.model;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.download.C12348a;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1731v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bJ$\u0010\f\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u000f\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u0010\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u0011\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u0012\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J\u001c\u0010\u0013\u001a\u00020\u00142\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bH\u0002J\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bH\u0002J\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bH\u0002J$\u0010\u0018\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u0019\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u001a\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J+\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u001eJ+\u0010\u001f\u001a\u0004\u0018\u00010 2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010!J&\u0010\"\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, m26487d2 = {"Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;", "", "<init>", "()V", "TAG", "", "RELEASE_DATE_FORMAT", "Ljava/text/DateFormat;", "deserializeFromMap", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "dictionary", "", "parseAdamId", "", "result", "parseAlbumId", "parseExplicit", "parseArtistId", "parseMetadata", "parseKind", "", "parseArtwork", "parseReleaseDate", "Ljava/util/Date;", "parseOffers", "parseDuration", "parseLyricsFlag", "parseBoolean", "", "key", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;", "parseLong", "", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;", "parseString", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class StoreMediaItemRadioMapParser {
    public static final StoreMediaItemRadioMapParser INSTANCE = new StoreMediaItemRadioMapParser();
    private static final String TAG = "StoreMediaItemRadioMapParser";
    private static final DateFormat RELEASE_DATE_FORMAT = new SimpleDateFormat("MMM dd, yyyy", Locale.US);
    public static final int $stable = 8;

    private StoreMediaItemRadioMapParser() {
    }

    private final void parseAdamId(Map<String, ? extends Object> dictionary, StoreMediaItem result) {
        if (result.f46961id != null) {
            return;
        }
        Long l = parseLong(dictionary, GetTracksResponseConstants.RESPONSE_KEY_TRACK_ID);
        if (l == null) {
            l = parseLong(dictionary, "id");
        }
        if (l != null) {
            result.f46961id = l.toString();
        }
    }

    private final void parseAlbumId(Map<String, ? extends Object> dictionary, StoreMediaItem result) {
        Long l;
        if (result.albumId == null && (l = parseLong(dictionary, "album-id")) != null) {
            result.albumId = l.toString();
        }
    }

    private final void parseArtistId(Map<String, ? extends Object> dictionary, StoreMediaItem result) {
        Long l = parseLong(dictionary, ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID);
        if (l != null) {
            result.artistId = l.toString();
        }
    }

    private final String parseArtwork(Map<String, ? extends Object> dictionary) {
        Object obj = dictionary.get("artwork");
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof List)) {
            if (obj instanceof Map) {
                return parseString((Map) obj, "url");
            }
            return null;
        }
        String string = null;
        long j10 = 0;
        for (Object obj2 : (Iterable) obj) {
            Map<String, ? extends Object> map = obj2 instanceof Map ? (Map) obj2 : null;
            if (map != null) {
                try {
                    StoreMediaItemRadioMapParser storeMediaItemRadioMapParser = INSTANCE;
                    Long l = storeMediaItemRadioMapParser.parseLong(map, "width");
                    long jLongValue = l != null ? l.longValue() : 0L;
                    if (jLongValue > j10) {
                        try {
                            string = storeMediaItemRadioMapParser.parseString(map, "url");
                        } catch (ClassCastException unused) {
                        }
                        j10 = jLongValue;
                    }
                } catch (ClassCastException unused2) {
                }
            }
        }
        return string;
    }

    private final Boolean parseBoolean(Map<String, ? extends Object> dictionary, String key) {
        Object obj = dictionary.get(key);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    private final void parseDuration(Map<String, ? extends Object> dictionary, StoreMediaItem result) {
        Long l;
        Object obj = dictionary.get(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS);
        List list = obj instanceof List ? (List) obj : null;
        if (list == null || list.isEmpty()) {
            return;
        }
        Object obj2 = list.get(0);
        Map<String, ? extends Object> map = obj2 instanceof Map ? (Map) obj2 : null;
        if (map == null || (l = parseLong(map, "duration")) == null) {
            return;
        }
        result.duration = l.longValue() * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
    }

    private final void parseExplicit(Map<String, ? extends Object> dictionary, StoreMediaItem result) {
        Boolean bool = parseBoolean(dictionary, GetTracksResponseConstants.RESPONSE_KEY_STATION_IS_EXPLICIT);
        if (bool != null) {
            result.explicitContentRating = bool.booleanValue() ? 500 : 100;
        }
    }

    private final int parseKind(Map<String, ? extends Object> dictionary) {
        return "Song".equals(parseString(dictionary, "kind")) ? 1 : 0;
    }

    private final Long parseLong(Map<String, ? extends Object> dictionary, String key) {
        Object obj = dictionary.get(key);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            return C1731v.m2968r((String) obj);
        }
        return null;
    }

    private final void parseLyricsFlag(Map<String, ? extends Object> dictionary, StoreMediaItem result) {
        Boolean bool = parseBoolean(dictionary, "hasLyrics");
        if (bool != null) {
            result.lyricsAvailable = bool.booleanValue();
        }
    }

    private final void parseMetadata(Map<String, ? extends Object> dictionary, StoreMediaItem result) {
        parseAdamId(dictionary, result);
        parseAlbumId(dictionary, result);
        result.type = parseKind(dictionary);
        result.title = parseString(dictionary, "name");
        result.albumTitle = parseString(dictionary, "collectionName");
        parseArtistId(dictionary, result);
        result.artistName = parseString(dictionary, "artistName");
        result.url = parseString(dictionary, "url");
        result.artworkUrl = parseArtwork(dictionary);
        result.releaseDate = parseReleaseDate(dictionary);
        result.isVocalAttenuationAllowed = dictionary.containsKey("isVocalAttenuationAllowed") ? C19981l.m26521c(parseBoolean(dictionary, "isVocalAttenuationAllowed"), Boolean.TRUE) : false;
        parseOffers(dictionary, result);
        parseLyricsFlag(dictionary, result);
        result.artworkBgColor = 0;
    }

    private final void parseOffers(Map<String, ? extends Object> dictionary, StoreMediaItem result) {
        Object obj = dictionary.get("offers");
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return;
        }
        for (Object obj2 : list) {
            Map<String, ? extends Object> map = obj2 instanceof Map ? (Map) obj2 : null;
            if (map != null && OfferKt.SUBSCRIPTION_OFFER.equals(parseString(map, "type"))) {
                result.available = true;
                parseDuration(map, result);
                return;
            }
        }
    }

    private final Date parseReleaseDate(Map<String, ? extends Object> dictionary) {
        String string = parseString(dictionary, "releaseDate");
        if (string != null && string.length() != 0) {
            try {
                return RELEASE_DATE_FORMAT.parse(string);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private final String parseString(Map<String, ? extends Object> dictionary, String key) {
        Object obj = dictionary.get(key);
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final StoreMediaItem deserializeFromMap(Map<String, ? extends Object> dictionary) {
        C19981l.m26525g(dictionary, "dictionary");
        dictionary.toString();
        StoreMediaItem storeMediaItem = new StoreMediaItem();
        parseAdamId(dictionary, storeMediaItem);
        parseAlbumId(dictionary, storeMediaItem);
        parseExplicit(dictionary, storeMediaItem);
        if (dictionary.containsKey(TtmlNode.TAG_METADATA)) {
            Object obj = dictionary.get(TtmlNode.TAG_METADATA);
            if (obj instanceof Map) {
                try {
                    parseMetadata((Map) obj, storeMediaItem);
                } catch (ClassCastException unused) {
                    parseMetadata(dictionary, storeMediaItem);
                }
            } else {
                parseMetadata(dictionary, storeMediaItem);
            }
        } else {
            parseMetadata(dictionary, storeMediaItem);
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        storeMediaItem.assetsRootDir = C12348a.m16286b(AppleMusicApplication.C10541a.m15193a()).getAbsolutePath();
        return storeMediaItem;
    }
}
