package com.apple.android.music.playback.player.mediasource;

import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.mediaapi.models.internals.ContentRating;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1731v;
import p149Gj.C1732w;
import p437V.C6938j;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\tJ\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\tJ\r\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u000bJ\u001b\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\tJ\r\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u000bJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010\u001dJ\r\u0010 \u001a\u00020\u001b¢\u0006\u0004\b \u0010\u001dJ\r\u0010!\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\tJ\r\u0010\"\u001a\u00020\u0003¢\u0006\u0004\b\"\u0010\u000bJ\r\u0010#\u001a\u00020\u0003¢\u0006\u0004\b#\u0010\u000bJ\r\u0010$\u001a\u00020\u0003¢\u0006\u0004\b$\u0010\u000bJ\r\u0010%\u001a\u00020\u0003¢\u0006\u0004\b%\u0010\u000bJ\r\u0010&\u001a\u00020\u0007¢\u0006\u0004\b&\u0010\tJ\r\u0010'\u001a\u00020\u0003¢\u0006\u0004\b'\u0010\u000bJ\r\u0010(\u001a\u00020\u0007¢\u0006\u0004\b(\u0010\tJ\r\u0010)\u001a\u00020\u0003¢\u0006\u0004\b)\u0010\u000bJ\r\u0010*\u001a\u00020\u0003¢\u0006\u0004\b*\u0010\u000bJ\r\u0010+\u001a\u00020\u0003¢\u0006\u0004\b+\u0010\u000bJ\r\u0010,\u001a\u00020\u0003¢\u0006\u0004\b,\u0010\u000bJ\r\u0010-\u001a\u00020\u0003¢\u0006\u0004\b-\u0010\u000bJ\r\u0010.\u001a\u00020\u0003¢\u0006\u0004\b.\u0010\u000bJ\r\u0010/\u001a\u00020\u0003¢\u0006\u0004\b/\u0010\u000bJ)\u00104\u001a\u0002022\u0018\u00103\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020200H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002H\u0002¢\u0006\u0004\b6\u0010\u0018J%\u00109\u001a\u0004\u0018\u00010\u00012\u0012\u00108\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000307\"\u00020\u0003H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u0003H\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u00020\u00072\b\u0010>\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\u001b2\b\u0010>\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\bA\u0010BR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010C¨\u0006D"}, m26487d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;", "", "", "", "_dictionary", "<init>", "(Ljava/util/Map;)V", "", "artistIdentifier", "()J", "artistName", "()Ljava/lang/String;", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR, "Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;", "assetForFlavor", "(Ljava/lang/String;)Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;", "", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS, "()Ljava/util/List;", "cloudIdentifier", "collectionIdentifier", "collectionName", "copyright", "dictionary", "()Ljava/util/Map;", "genreIdentifier", "genreName", "", "isAutomaticDownload", "()Z", "isExplicitContent", "isRedownload", "isRental", "itemIdentifier", "kind", "longDescription", "longSeasonDescription", "networkName", "preOrderIdentifier", "redownloadActionParameters", "seasonNumber", "seriesName", "shortDescription", "sortArtistName", "sortCollectionName", "sortTitle", "transactionIdentifier", "title", "Lkotlin/Function2;", "", "", "block", "enumerateAssets", "(Loi/p;)V", "firstAssetDictionary", "", "keys", "firstValueForKeys", "([Ljava/lang/String;)Ljava/lang/Object;", "key", "stringValueForKey", "(Ljava/lang/String;)Ljava/lang/String;", "value", "longValueForAny", "(Ljava/lang/Object;)J", "boolValueForAny", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PurchaseItem {
    private final Map<String, Object> _dictionary;

    public PurchaseItem(Map<String, ? extends Object> _dictionary) {
        C19981l.m26525g(_dictionary, "_dictionary");
        this._dictionary = _dictionary;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit assetForFlavor$lambda$0(String str, C19964F c19964f, PurchaseAsset asset, boolean[] stop) {
        C19981l.m26525g(asset, "asset");
        C19981l.m26525g(stop, "stop");
        if (C19981l.m26521c(asset.flavor(), str)) {
            c19964f.f64587a = asset;
            stop[0] = true;
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assets$lambda$1(List list, PurchaseAsset asset, boolean[] zArr) {
        C19981l.m26525g(asset, "asset");
        C19981l.m26525g(zArr, "<unused var>");
        list.add(asset);
        return Unit.f64582a;
    }

    private final boolean boolValueForAny(Object value) {
        if (value instanceof Boolean) {
            return ((Boolean) value).booleanValue();
        }
        if (value instanceof Number) {
            return ((Number) value).intValue() != 0;
        }
        if (value instanceof String) {
            return C1732w.m2980y((String) value, "true", true) || C19981l.m26521c(value, "1");
        }
        return false;
    }

    private final void enumerateAssets(InterfaceC21237p<? super PurchaseAsset, ? super boolean[], Unit> block) {
        Object objFirstValueForKeys = firstValueForKeys(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS);
        List list = objFirstValueForKeys instanceof List ? (List) objFirstValueForKeys : null;
        if (list != null) {
            boolean[] zArr = {false};
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (zArr[0]) {
                    break;
                }
                if (next instanceof Map) {
                    Map map = next != null ? (Map) next : null;
                    if (map != null) {
                        block.invoke(new PurchaseAsset(map), zArr);
                    }
                }
            }
        } else {
            block.invoke(new PurchaseAsset(this._dictionary), new boolean[]{false});
        }
        if (this._dictionary.containsKey("hls-playlist-url")) {
            boolean[] zArr2 = {false};
            long jItemIdentifier = itemIdentifier();
            Object obj = this._dictionary.get("hls-playlist-url");
            String str = obj instanceof String ? (String) obj : null;
            String str2 = str == null ? "" : str;
            Object obj2 = this._dictionary.get("hls-key-cert-url");
            String str3 = obj2 instanceof String ? (String) obj2 : null;
            String str4 = str3 == null ? "" : str3;
            Object obj3 = this._dictionary.get("hls-key-server-url");
            String str5 = obj3 instanceof String ? (String) obj3 : null;
            String str6 = str5 == null ? "" : str5;
            Object obj4 = this._dictionary.get("key-server-protocol-type");
            String str7 = obj4 instanceof String ? (String) obj4 : null;
            block.invoke(new PurchaseAsset(jItemIdentifier, str2, str6, str4, str7 == null ? "" : str7), zArr2);
        }
    }

    private final Map<String, Object> firstAssetDictionary() {
        Object obj = this._dictionary.get(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS);
        List list = obj instanceof List ? (List) obj : null;
        if (list != null && !list.isEmpty()) {
            Object obj2 = list.get(0);
            Map<String, Object> map = obj2 instanceof Map ? (Map) obj2 : null;
            if (map != null) {
                Object obj3 = map.get(TtmlNode.TAG_METADATA);
                Map<String, Object> map2 = obj3 instanceof Map ? (Map) obj3 : null;
                return map2 != null ? map2 : map;
            }
        }
        return null;
    }

    private final Object firstValueForKeys(String... keys) {
        Object obj;
        Object obj2;
        Map<String, Object> mapFirstAssetDictionary = firstAssetDictionary();
        Object obj3 = this._dictionary.get(TtmlNode.TAG_METADATA);
        Map map = obj3 instanceof Map ? (Map) obj3 : null;
        for (String str : keys) {
            Object obj4 = this._dictionary.get(str);
            if (obj4 != null) {
                return obj4;
            }
            if (map != null && (obj2 = map.get(str)) != null) {
                return obj2;
            }
            if (mapFirstAssetDictionary != null && (obj = mapFirstAssetDictionary.get(str)) != null) {
                return obj;
            }
        }
        return null;
    }

    private final long longValueForAny(Object value) {
        if (value instanceof Long) {
            return ((Number) value).longValue();
        }
        if (value instanceof Integer) {
            return ((Number) value).intValue();
        }
        if (!(value instanceof String)) {
            if (value instanceof Number) {
                return ((Number) value).longValue();
            }
            return 0L;
        }
        Long lM2968r = C1731v.m2968r((String) value);
        if (lM2968r != null) {
            return lM2968r.longValue();
        }
        return 0L;
    }

    private final String stringValueForKey(String key) {
        Object obj = this._dictionary.get(key);
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            return str;
        }
        Object obj2 = this._dictionary.get(TtmlNode.TAG_METADATA);
        Map map = obj2 instanceof Map ? (Map) obj2 : null;
        if (map != null) {
            Object obj3 = map.get(key);
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            if (str2 != null) {
                return str2;
            }
        }
        Map<String, Object> mapFirstAssetDictionary = firstAssetDictionary();
        if (mapFirstAssetDictionary == null) {
            return "";
        }
        Object obj4 = mapFirstAssetDictionary.get(key);
        String str3 = obj4 instanceof String ? (String) obj4 : null;
        return str3 != null ? str3 : "";
    }

    public final long artistIdentifier() {
        return longValueForAny(firstValueForKeys(ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, "artist-id"));
    }

    public final String artistName() {
        Object objFirstValueForKeys = firstValueForKeys("artistName", "artist-name");
        String str = objFirstValueForKeys instanceof String ? (String) objFirstValueForKeys : null;
        return str == null ? "" : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PurchaseAsset assetForFlavor(final String flavor) {
        C19981l.m26525g(flavor, "flavor");
        final C19964F c19964f = new C19964F();
        enumerateAssets(new InterfaceC21237p() { // from class: com.apple.android.music.playback.player.mediasource.f
            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Object obj, Object obj2) {
                return PurchaseItem.assetForFlavor$lambda$0(flavor, c19964f, (PurchaseAsset) obj, (boolean[]) obj2);
            }
        });
        return (PurchaseAsset) c19964f.f64587a;
    }

    public final List<PurchaseAsset> assets() {
        ArrayList arrayList = new ArrayList();
        enumerateAssets(new C6938j(arrayList, 1));
        return arrayList;
    }

    public final long cloudIdentifier() {
        return longValueForAny(firstValueForKeys("cloud-id", "sagaId"));
    }

    public final long collectionIdentifier() {
        return longValueForAny(firstValueForKeys("playlistId", "collection-id"));
    }

    public final String collectionName() {
        Object objFirstValueForKeys = firstValueForKeys("playlistName", "collection-name");
        String str = objFirstValueForKeys instanceof String ? (String) objFirstValueForKeys : null;
        return str == null ? "" : str;
    }

    public final String copyright() {
        return stringValueForKey("copyright");
    }

    public final Map<String, Object> dictionary() {
        return this._dictionary;
    }

    public final long genreIdentifier() {
        return longValueForAny(firstValueForKeys("genreId", "genre-id"));
    }

    public final String genreName() {
        Object objFirstValueForKeys = firstValueForKeys("genre", "genreName", "genre-name");
        String str = objFirstValueForKeys instanceof String ? (String) objFirstValueForKeys : null;
        return str == null ? "" : str;
    }

    public final boolean isAutomaticDownload() {
        return boolValueForAny(firstValueForKeys("is-auto-download"));
    }

    public final boolean isExplicitContent() {
        return boolValueForAny(firstValueForKeys(ContentRating.EXPLICIT_VALUE));
    }

    public final boolean isRedownload() {
        return boolValueForAny(firstValueForKeys("is-redownload"));
    }

    public final boolean isRental() {
        return boolValueForAny(firstValueForKeys("isRental"));
    }

    public final long itemIdentifier() {
        return longValueForAny(firstValueForKeys(PlayerConstants.KEY_ITEMID, "item-id", ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID));
    }

    public final String kind() {
        return stringValueForKey("kind");
    }

    public final String longDescription() {
        Object objFirstValueForKeys = firstValueForKeys("longDescription", "long-description");
        String str = objFirstValueForKeys instanceof String ? (String) objFirstValueForKeys : null;
        return str == null ? "" : str;
    }

    public final String longSeasonDescription() {
        return stringValueForKey("longSeasonDescription");
    }

    public final String networkName() {
        return stringValueForKey("network-name");
    }

    public final long preOrderIdentifier() {
        return longValueForAny(firstValueForKeys("preorder-id"));
    }

    public final String redownloadActionParameters() {
        Object objFirstValueForKeys = firstValueForKeys("buy-params-256", "buyParams", "action-params", "redownload-params");
        String str = objFirstValueForKeys instanceof String ? (String) objFirstValueForKeys : null;
        return str == null ? "" : str;
    }

    public final long seasonNumber() {
        return longValueForAny(firstValueForKeys("season-number"));
    }

    public final String seriesName() {
        return stringValueForKey("show-name");
    }

    public final String shortDescription() {
        return stringValueForKey(AMSException.ErrorDescription);
    }

    public final String sortArtistName() {
        String strStringValueForKey = stringValueForKey("sort-artist");
        return strStringValueForKey.length() == 0 ? artistName() : strStringValueForKey;
    }

    public final String sortCollectionName() {
        String strStringValueForKey = stringValueForKey("sort-album");
        return strStringValueForKey.length() == 0 ? collectionName() : strStringValueForKey;
    }

    public final String sortTitle() {
        String strStringValueForKey = stringValueForKey("sort-title");
        return strStringValueForKey.length() == 0 ? title() : strStringValueForKey;
    }

    public final String title() {
        Object objFirstValueForKeys = firstValueForKeys("unmodified-title", "title", "itemName");
        String str = objFirstValueForKeys instanceof String ? (String) objFirstValueForKeys : null;
        return str == null ? "" : str;
    }

    public final String transactionIdentifier() {
        return stringValueForKey("download-id");
    }
}
