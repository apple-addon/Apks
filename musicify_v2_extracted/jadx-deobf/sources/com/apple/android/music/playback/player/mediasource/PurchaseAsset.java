package com.apple.android.music.playback.player.mediasource;

import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1731v;
import p149Gj.C1732w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B1\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\rJ\u0006\u0010\u0017\u001a\u00020\u0004J\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003J\u0006\u0010\u0019\u001a\u00020\u0004J\u0006\u0010\u001a\u001a\u00020\bJ\u0006\u0010\u001b\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\bJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\u0011\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0#¢\u0006\u0002\u0010$J\b\u0010%\u001a\u0004\u0018\u00010&J\u0010\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010(\u001a\u00020\bJ\b\u0010)\u001a\u0004\u0018\u00010&J\u0010\u0010*\u001a\u0004\u0018\u00010&2\u0006\u0010(\u001a\u00020\bJ\b\u0010+\u001a\u0004\u0018\u00010&J\u0010\u0010,\u001a\u0004\u0018\u00010&2\u0006\u0010(\u001a\u00020\bJ\u0006\u0010-\u001a\u00020\u0004J#\u0010.\u001a\u0004\u0018\u00010\u00012\u0012\u0010/\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040#\"\u00020\u0004H\u0002¢\u0006\u0002\u00100J\u0012\u00101\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u00103\u001a\u00020\u001e2\b\u00102\u001a\u0004\u0018\u00010\u0001H\u0002R\u001e\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, m26487d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;", "", "dictionary", "", "", "<init>", "(Ljava/util/Map;)V", PlayerConstants.KEY_ITEMID, "", "hlsManifest", "hlsKeyServerUrl", "hlsKeyCertUrl", "hlsKeyServerProtocolType", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "_itemId", "_hlsUrl", "_hlsKeyServerUrl", "_hlsKeyCertUrl", "_hlsKeyServerProtocolType", "_flavor", "_sinfs", "", "Lcom/apple/android/music/playback/player/mediasource/FairPlaySinf;", "artworkURL", "getDictionary", "downloadKey", "fileSize", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR, "hashStrings", "isHighDefinition", "", "numberOfBytesToHash", "parseSinfs", "sinfs", "sinfIdentifiers", "", "()[Ljava/lang/Long;", "sinf", "", "sinfById", AMSStableIdentifier.COLUMN_IDENTIFIER, "sinf2", "sinf2ById", "dpInfo", "dpInfoById", "url", "firstValueForKeys", "keys", "([Ljava/lang/String;)Ljava/lang/Object;", "longValueForAny", "value", "boolValueForAny", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PurchaseAsset {
    private final String _flavor;
    private final String _hlsKeyCertUrl;
    private final String _hlsKeyServerProtocolType;
    private final String _hlsKeyServerUrl;
    private final String _hlsUrl;
    private final long _itemId;
    private final List<FairPlaySinf> _sinfs;
    private final Map<String, Object> dictionary;

    public PurchaseAsset(Map<String, ? extends Object> dictionary) {
        C19981l.m26525g(dictionary, "dictionary");
        this.dictionary = dictionary;
        this._itemId = 0L;
        this._hlsUrl = "";
        this._hlsKeyServerUrl = "";
        this._hlsKeyCertUrl = "";
        this._hlsKeyServerProtocolType = "";
        this._flavor = "";
        this._sinfs = parseSinfs();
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

    private final Object firstValueForKeys(String... keys) {
        Object obj;
        Object obj2;
        Map<String, Object> map = this.dictionary;
        if (map == null) {
            return null;
        }
        Object obj3 = map.get(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSET_INFO);
        Map map2 = obj3 instanceof Map ? (Map) obj3 : null;
        Object obj4 = this.dictionary.get(TtmlNode.TAG_METADATA);
        Map map3 = obj4 instanceof Map ? (Map) obj4 : null;
        for (String str : keys) {
            Object obj5 = this.dictionary.get(str);
            if (obj5 != null) {
                return obj5;
            }
            if (map2 != null && (obj2 = map2.get(str)) != null) {
                return obj2;
            }
            if (map3 != null && (obj = map3.get(str)) != null) {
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

    public final String artworkURL() {
        Object objFirstValueForKeys = firstValueForKeys("artworkURL");
        String str = objFirstValueForKeys instanceof String ? (String) objFirstValueForKeys : null;
        return str == null ? "" : str;
    }

    public final String downloadKey() {
        if (this._flavor.length() != 0) {
            return "";
        }
        Object objFirstValueForKeys = firstValueForKeys("downloadKey");
        String str = objFirstValueForKeys instanceof String ? (String) objFirstValueForKeys : null;
        return str == null ? "" : str;
    }

    public final byte[] dpInfo() {
        FairPlaySinf fairPlaySinf = (FairPlaySinf) C10083v.m14448d0(sinfs());
        if (fairPlaySinf != null) {
            return fairPlaySinf.get_dpInfoData();
        }
        return null;
    }

    public final byte[] dpInfoById(long identifier) {
        Object next;
        Iterator<T> it = sinfs().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((FairPlaySinf) next).get_identifier() != identifier);
        FairPlaySinf fairPlaySinf = (FairPlaySinf) next;
        if (fairPlaySinf != null) {
            return fairPlaySinf.get_dpInfoData();
        }
        return null;
    }

    public final long fileSize() {
        if (this._flavor.length() == 0) {
            return longValueForAny(firstValueForKeys("file-size"));
        }
        return -1L;
    }

    public final String flavor() {
        if (this._flavor.length() != 0) {
            return this._flavor;
        }
        Object objFirstValueForKeys = firstValueForKeys(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR);
        String str = objFirstValueForKeys instanceof String ? (String) objFirstValueForKeys : null;
        return str == null ? "" : str;
    }

    public final Map<String, Object> getDictionary() {
        return this.dictionary;
    }

    public final List<String> hashStrings() {
        ArrayList arrayList = new ArrayList();
        Object objFirstValueForKeys = firstValueForKeys("chunks");
        Map map = objFirstValueForKeys instanceof Map ? (Map) objFirstValueForKeys : null;
        if (map == null) {
            Object objFirstValueForKeys2 = firstValueForKeys("md5");
            if (objFirstValueForKeys2 instanceof String) {
                arrayList.add(objFirstValueForKeys2);
                return arrayList;
            }
        } else {
            Object obj = map.get("hashes");
            List list = obj instanceof List ? (List) obj : null;
            if (list != null) {
                for (Object obj2 : list) {
                    if (obj2 instanceof String) {
                        arrayList.add(obj2);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: hlsKeyCertUrl, reason: from getter */
    public final String get_hlsKeyCertUrl() {
        return this._hlsKeyCertUrl;
    }

    /* JADX INFO: renamed from: hlsKeyServerProtocolType, reason: from getter */
    public final String get_hlsKeyServerProtocolType() {
        return this._hlsKeyServerProtocolType;
    }

    /* JADX INFO: renamed from: hlsKeyServerUrl, reason: from getter */
    public final String get_hlsKeyServerUrl() {
        return this._hlsKeyServerUrl;
    }

    public final boolean isHighDefinition() {
        return boolValueForAny(firstValueForKeys("high-definition"));
    }

    /* JADX INFO: renamed from: itemId, reason: from getter */
    public final long get_itemId() {
        return this._itemId;
    }

    public final long numberOfBytesToHash() {
        Object objFirstValueForKeys = firstValueForKeys("chunks");
        Map map = objFirstValueForKeys instanceof Map ? (Map) objFirstValueForKeys : null;
        return map != null ? longValueForAny(map.get("chunkSize")) : fileSize();
    }

    public final List<FairPlaySinf> parseSinfs() {
        ArrayList arrayList = new ArrayList();
        Object objFirstValueForKeys = firstValueForKeys("sinfs");
        List list = objFirstValueForKeys instanceof List ? (List) objFirstValueForKeys : null;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof Map) {
                    Map map = next != null ? (Map) next : null;
                    if (map != null) {
                        arrayList.add(new FairPlaySinf(map));
                    }
                }
            }
        }
        return arrayList;
    }

    public final byte[] sinf() {
        FairPlaySinf fairPlaySinf = (FairPlaySinf) C10083v.m14448d0(sinfs());
        if (fairPlaySinf != null) {
            return fairPlaySinf.get_sinfData();
        }
        return null;
    }

    public final byte[] sinf2() {
        FairPlaySinf fairPlaySinf = (FairPlaySinf) C10083v.m14448d0(sinfs());
        if (fairPlaySinf != null) {
            return fairPlaySinf.get_sinf2Data();
        }
        return null;
    }

    public final byte[] sinf2ById(long identifier) {
        Object next;
        Iterator<T> it = sinfs().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((FairPlaySinf) next).get_identifier() != identifier);
        FairPlaySinf fairPlaySinf = (FairPlaySinf) next;
        if (fairPlaySinf != null) {
            return fairPlaySinf.get_sinf2Data();
        }
        return null;
    }

    public final byte[] sinfById(long identifier) {
        Object next;
        Iterator<T> it = sinfs().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((FairPlaySinf) next).get_identifier() != identifier);
        FairPlaySinf fairPlaySinf = (FairPlaySinf) next;
        if (fairPlaySinf != null) {
            return fairPlaySinf.get_sinfData();
        }
        return null;
    }

    public final Long[] sinfIdentifiers() {
        List<FairPlaySinf> listSinfs = sinfs();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listSinfs, 10));
        Iterator<T> it = listSinfs.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((FairPlaySinf) it.next()).get_identifier()));
        }
        return (Long[]) arrayList.toArray(new Long[0]);
    }

    public final List<FairPlaySinf> sinfs() {
        return this._sinfs;
    }

    public final String url() {
        if (this._flavor.length() != 0) {
            return this._hlsUrl;
        }
        Object objFirstValueForKeys = firstValueForKeys("URL");
        String str = objFirstValueForKeys instanceof String ? (String) objFirstValueForKeys : null;
        return str == null ? "" : str;
    }

    public PurchaseAsset(long j10, String hlsManifest, String hlsKeyServerUrl, String hlsKeyCertUrl, String hlsKeyServerProtocolType) {
        C19981l.m26525g(hlsManifest, "hlsManifest");
        C19981l.m26525g(hlsKeyServerUrl, "hlsKeyServerUrl");
        C19981l.m26525g(hlsKeyCertUrl, "hlsKeyCertUrl");
        C19981l.m26525g(hlsKeyServerProtocolType, "hlsKeyServerProtocolType");
        this.dictionary = null;
        this._itemId = j10;
        this._hlsUrl = hlsManifest;
        this._hlsKeyServerUrl = hlsKeyServerUrl;
        this._hlsKeyCertUrl = hlsKeyCertUrl;
        this._hlsKeyServerProtocolType = hlsKeyServerProtocolType;
        this._flavor = MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS;
        this._sinfs = C10085x.f36819a;
    }
}
