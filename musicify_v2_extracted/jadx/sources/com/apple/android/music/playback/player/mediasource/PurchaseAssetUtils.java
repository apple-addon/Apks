package com.apple.android.music.playback.player.mediasource;

import D1.v;
import Gj.n;
import Gj.w;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import android.util.Base64;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.util.PlaybackUtil;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.o;
import p042bi.x;
import p150gi.i;
import p242la.C5335f0;
import p308oi.p;
import p400tb.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J=\u0010%\u001a\u0004\u0018\u00010 2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010+R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010+R\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010+R\u0014\u00100\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010+¨\u00061"}, d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;", "", "<init>", "()V", "", "bagKey", "requestParameters", "Ltb/c;", "createRequestOperation", "(Ljava/lang/String;Ljava/lang/String;)Ltb/c;", "operation", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "run", "(Ltb/c;)Ltb/f;", "", "accountId", "params", "", "createRequestBody", "(JLjava/lang/String;Ljava/lang/String;)[B", "queryString", "", "parseQueryParams", "(Ljava/lang/String;)Ljava/util/Map;", "playbackId", "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;", "purchaseResponse", "", "preferredFlavors", "", "endpointType", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetInfoForFlavor", "(JLcom/apple/android/music/playback/player/mediasource/PurchaseResponse;[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "requestDownloadableAsset", "(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;", "requestPlaybackAsset", "(JLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetFlavor", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR, "(Ljava/lang/String;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "GUID", "KB_SYNC", "SB_SYNC", "SUBDOWNLOAD_KEY", "PLAYBACK_PARAMS", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PurchaseAssetUtils {
    private static final String GUID = "guid";
    public static final PurchaseAssetUtils INSTANCE = new PurchaseAssetUtils();
    private static final String KB_SYNC = "kbsync";
    private static final String PLAYBACK_PARAMS = "lightweight=1&playback=1";
    private static final String SB_SYNC = "sbsync";
    private static final String SUBDOWNLOAD_KEY = "subDownload";
    private static final String TAG = "PurchaseAssetUtils";

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LNj/G;", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "<anonymous>", "(LNj/G;)Ltb/f;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils$run$1", f = "PurchaseAssetUtils.kt", l = {BR.invitee_first_name}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super p400tb.f<? extends Response>>, Object> {
        final /* synthetic */ p400tb.c $operation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(p400tb.c cVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$operation = cVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$operation, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super p400tb.f<? extends Response>> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws IOException {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            p400tb.c cVar = this.$operation;
            this.label = 1;
            cVar.getClass();
            Object objA = p400tb.c.a(cVar, this);
            return objA == aVar ? aVar : objA;
        }
    }

    private PurchaseAssetUtils() {
    }

    private final MediaAssetInfo assetInfoForFlavor(long playbackId, PurchaseResponse purchaseResponse, String[] preferredFlavors, int endpointType) {
        PurchaseAsset purchaseAssetAssetForFlavor = purchaseResponse.assetForFlavor(o.t(Arrays.copyOf(preferredFlavors, preferredFlavors.length)));
        if (purchaseAssetAssetForFlavor == null) {
            return null;
        }
        purchaseAssetAssetForFlavor.flavor();
        if (w.y(purchaseAssetAssetForFlavor.flavor(), MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS, true)) {
            MediaAssetInfo mediaAssetInfo = new MediaAssetInfo(playbackId, purchaseAssetAssetForFlavor.get_itemId(), purchaseAssetAssetForFlavor.flavor(), endpointType, 7, MediaAssetInfo.MediaAssetInfoType.HLS_SUBPLAYBACK_DISPATCH);
            mediaAssetInfo.setKeyCertUrl(purchaseAssetAssetForFlavor.get_hlsKeyCertUrl());
            mediaAssetInfo.setKeyServerUrl(purchaseAssetAssetForFlavor.get_hlsKeyServerUrl());
            mediaAssetInfo.setDownloadUrl(purchaseAssetAssetForFlavor.url());
            mediaAssetInfo.setKeyServerProtocolType(purchaseAssetAssetForFlavor.get_hlsKeyServerProtocolType());
            return mediaAssetInfo;
        }
        Long[] lArrSinfIdentifiers = purchaseAssetAssetForFlavor.sinfIdentifiers();
        if (lArrSinfIdentifiers.length == 0) {
            MediaAssetInfo mediaAssetInfo2 = new MediaAssetInfo(playbackId, playbackId, flavor(purchaseAssetAssetForFlavor.flavor()), endpointType, 1, MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD);
            mediaAssetInfo2.setDownloadUrl(purchaseAssetAssetForFlavor.url());
            mediaAssetInfo2.setDownloadKey(purchaseAssetAssetForFlavor.downloadKey());
            mediaAssetInfo2.setFileSize(purchaseAssetAssetForFlavor.fileSize());
            return mediaAssetInfo2;
        }
        MediaAssetInfo mediaAssetInfo3 = new MediaAssetInfo(playbackId, playbackId, flavor(purchaseAssetAssetForFlavor.flavor()), endpointType, 1, MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD);
        mediaAssetInfo3.setDownloadUrl(purchaseAssetAssetForFlavor.url());
        mediaAssetInfo3.setDownloadKey(purchaseAssetAssetForFlavor.downloadKey());
        mediaAssetInfo3.setFileSize(purchaseAssetAssetForFlavor.fileSize());
        for (Long l : lArrSinfIdentifiers) {
            long jLongValue = l.longValue();
            byte[] bArrDpInfoById = purchaseAssetAssetForFlavor.dpInfoById(jLongValue);
            byte[] bArrSinfById = purchaseAssetAssetForFlavor.sinfById(jLongValue);
            if (bArrDpInfoById != null && bArrDpInfoById.length > 0) {
                mediaAssetInfo3.addDpInfo((int) jLongValue, bArrDpInfoById);
                mediaAssetInfo3.setProtectionType(2);
            } else if (bArrSinfById != null && bArrSinfById.length > 0) {
                mediaAssetInfo3.addSinf((int) jLongValue, bArrSinfById, new byte[0]);
                mediaAssetInfo3.setProtectionType(6);
            }
        }
        return mediaAssetInfo3;
    }

    private final byte[] createRequestBody(long accountId, String params, String bagKey) throws UnsupportedEncodingException {
        com.apple.android.music.foothill.impl.e eVar = v.e().h().f64311b;
        ADIInterface.f43113a.getClass();
        byte[] bArrG = eVar.g((int) ADIInterface.f43121i, accountId);
        HashMap map = new HashMap();
        if (l.c(bagKey, SUBDOWNLOAD_KEY)) {
            S8.a aVarA = v.e().h().f64312c.a(ADIInterface.f43118f);
            map.put(SB_SYNC, Base64.encodeToString(v.e().h().f64311b.j(accountId, aVarA.f19182a, (int) ADIInterface.f43114b), 2));
        }
        map.put(GUID, C5335f0.z().a().a());
        map.put(KB_SYNC, Base64.encode(bArrG, 0));
        Set setEntrySet = map.entrySet();
        final Cc.a aVar = new Cc.a(8);
        setEntrySet.removeIf(new Predicate() { // from class: com.apple.android.music.playback.player.mediasource.e
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return PurchaseAssetUtils.createRequestBody$lambda$1(aVar, obj);
            }
        });
        if (params != null) {
            map.putAll(parseQueryParams(params));
        }
        com.apple.android.music.storeapi.bplist.a aVar2 = new com.apple.android.music.storeapi.bplist.a();
        aVar2.a(map);
        String strA = com.apple.android.music.storeapi.bplist.i.a(aVar2);
        l.f(strA, "serialize(...)");
        Charset charsetForName = Charset.forName(C.UTF8_NAME);
        l.f(charsetForName, "forName(...)");
        byte[] bytes = strA.getBytes(charsetForName);
        l.f(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createRequestBody$lambda$0(Map.Entry entry) {
        l.g(entry, "entry");
        Object value = entry.getValue();
        return (value instanceof String) && ((CharSequence) value).length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createRequestBody$lambda$1(p308oi.l lVar, Object obj) {
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    private final p400tb.c createRequestOperation(String bagKey, String requestParameters) throws IOException {
        Account accountActiveAccount = v.e().a().activeAccount();
        if (accountActiveAccount == null) {
            throw new IOException("Cannot retrieve active account");
        }
        long dsid = accountActiveAccount.getDsid();
        tb.c.a aVar = new tb.c.a();
        aVar.e(Request.Method.POST);
        l.g(bagKey, "keyName");
        aVar.f76189a = bagKey;
        aVar.c("Content-Type", AppleHeaderName.ContentTypePlist);
        aVar.b(createRequestBody(dsid, requestParameters, bagKey));
        aVar.f76198j.streamMode();
        return aVar.a();
    }

    private final Map<String, String> parseQueryParams(String queryString) {
        Collection collectionG0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (queryString != null && queryString.length() != 0) {
            if (w.E(queryString, "?", false)) {
                queryString = queryString.substring(1);
                l.f(queryString, "substring(...)");
            }
            List listH = new n("&").h(0, queryString);
            if (listH.isEmpty()) {
                collectionG0 = x.f36258a;
                break;
            }
            ListIterator listIterator = listH.listIterator(listH.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    collectionG0 = x.f36258a;
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    collectionG0 = p042bi.v.G0(listH, listIterator.nextIndex() + 1);
                    break;
                }
            }
            for (String str : (String[]) collectionG0.toArray(new String[0])) {
                String[] strArr = (String[]) new n("=").h(2, str).toArray(new String[0]);
                if (strArr.length == 2) {
                    try {
                        linkedHashMap.put(URLDecoder.decode(strArr[0], C.UTF8_NAME), URLDecoder.decode(strArr[1], C.UTF8_NAME));
                    } catch (UnsupportedEncodingException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private final p400tb.f<Response> run(p400tb.c operation) throws IOException {
        try {
            p400tb.f<Response> fVar = (p400tb.f) C1699g.d(Y.f13597b, new AnonymousClass1(operation, null));
            H1.n.i(fVar);
            return fVar;
        } catch (IOException e10) {
            throw e10;
        } catch (g e11) {
            throw e11;
        } catch (Exception e12) {
            throw new RuntimeException("Failed to execute purchase request", e12);
        }
    }

    public final String flavor(String assetFlavor) {
        l.g(assetFlavor, "assetFlavor");
        return PlaybackUtil.isValidAssetFlavor(assetFlavor) ? assetFlavor : MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HIGH_BITRATE;
    }

    public final PurchaseResponse requestDownloadableAsset(String bagKey, String requestParameters) {
        l.g(bagKey, "bagKey");
        l.g(requestParameters, "requestParameters");
        try {
            Map<String, Object> mapBodyAsMap = run(createRequestOperation(bagKey, requestParameters)).f76211b.bodyAsMap();
            Object obj = mapBodyAsMap != null ? mapBodyAsMap.get("subKeyBag") : null;
            byte[] bArr = obj instanceof byte[] ? (byte[]) obj : null;
            if (bArr == null) {
                bArr = new byte[0];
            }
            if (bArr.length != 0) {
                v.e().h().f64311b.e(bArr);
            }
            return PurchaseResponse.INSTANCE.fromProtocolDictionary(mapBodyAsMap);
        } catch (p361rb.a e10) {
            PurchaseResponse.Companion companion = PurchaseResponse.INSTANCE;
            PurchaseResponse.ErrorCode errorCode = PurchaseResponse.ErrorCode.PLATFORM;
            String message = e10.getMessage();
            if (message == null) {
                message = "Network unavailable";
            }
            return companion.fromError(new PurchaseResponse.StoreErrorCondition(errorCode, message, 0L));
        } catch (IOException e11) {
            PurchaseResponse.Companion companion2 = PurchaseResponse.INSTANCE;
            PurchaseResponse.ErrorCode errorCode2 = PurchaseResponse.ErrorCode.PLATFORM;
            String message2 = e11.getMessage();
            if (message2 == null) {
                message2 = "I/O error";
            }
            return companion2.fromError(new PurchaseResponse.StoreErrorCondition(errorCode2, message2, 0L));
        } catch (g e12) {
            return PurchaseResponse.INSTANCE.fromError(new PurchaseResponse.StoreErrorCondition(PurchaseResponse.ErrorCode.PLATFORM, e12.getMessage(), e12.f76212a));
        }
    }

    public final MediaAssetInfo requestPlaybackAsset(long playbackId, String bagKey, String requestParameters, String[] preferredFlavors, int endpointType) {
        l.g(bagKey, "bagKey");
        l.g(requestParameters, "requestParameters");
        l.g(preferredFlavors, "preferredFlavors");
        return assetInfoForFlavor(playbackId, PurchaseResponse.INSTANCE.fromProtocolDictionary(run(createRequestOperation(bagKey, requestParameters.length() > 0 ? requestParameters.concat("&lightweight=1&playback=1") : PLAYBACK_PARAMS)).f76211b.bodyAsMap()), preferredFlavors, endpointType);
    }
}
