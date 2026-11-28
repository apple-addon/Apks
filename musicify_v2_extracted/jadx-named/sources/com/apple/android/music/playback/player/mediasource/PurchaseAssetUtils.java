package com.apple.android.music.playback.player.mediasource;

import ai.C8541r;
import android.util.Base64;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.foothill.impl.C12383e;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.util.PlaybackUtil;
import com.apple.android.music.storeapi.bplist.C15325a;
import com.apple.android.music.storeapi.bplist.C15333i;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p056Cc.C0620a;
import p067D1.C0767v;
import p149Gj.C1723n;
import p149Gj.C1732w;
import p152H1.C1878n;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p386S8.C5752a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p852rb.C22942a;
import p883tb.AbstractC23310c;
import p883tb.C23313f;
import p883tb.C23314g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J=\u0010%\u001a\u0004\u0018\u00010 2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010+R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010+R\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010+R\u0014\u00100\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010+¨\u00061"}, m26487d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetUtils;", "", "<init>", "()V", "", "bagKey", "requestParameters", "Ltb/c;", "createRequestOperation", "(Ljava/lang/String;Ljava/lang/String;)Ltb/c;", "operation", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "run", "(Ltb/c;)Ltb/f;", "", "accountId", "params", "", "createRequestBody", "(JLjava/lang/String;Ljava/lang/String;)[B", "queryString", "", "parseQueryParams", "(Ljava/lang/String;)Ljava/util/Map;", "playbackId", "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;", "purchaseResponse", "", "preferredFlavors", "", "endpointType", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetInfoForFlavor", "(JLcom/apple/android/music/playback/player/mediasource/PurchaseResponse;[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "requestDownloadableAsset", "(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;", "requestPlaybackAsset", "(JLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetFlavor", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR, "(Ljava/lang/String;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "GUID", "KB_SYNC", "SB_SYNC", "SUBDOWNLOAD_KEY", "PLAYBACK_PARAMS", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PurchaseAssetUtils {
    private static final String GUID = "guid";
    public static final PurchaseAssetUtils INSTANCE = new PurchaseAssetUtils();
    private static final String KB_SYNC = "kbsync";
    private static final String PLAYBACK_PARAMS = "lightweight=1&playback=1";
    private static final String SB_SYNC = "sbsync";
    private static final String SUBDOWNLOAD_KEY = "subDownload";
    private static final String TAG = "PurchaseAssetUtils";

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils$run$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LNj/G;", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "<anonymous>", "(LNj/G;)Ltb/f;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.mediasource.PurchaseAssetUtils$run$1", m24904f = "PurchaseAssetUtils.kt", m24905l = {C13449BR.invitee_first_name}, m24906m = "invokeSuspend")
    public static final class C135301 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C23313f<? extends Response>>, Object> {
        final /* synthetic */ AbstractC23310c $operation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C135301(AbstractC23310c abstractC23310c, Continuation<? super C135301> continuation) {
            super(2, continuation);
            this.$operation = abstractC23310c;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C135301(this.$operation, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C23313f<? extends Response>> continuation) {
            return ((C135301) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws IOException {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            AbstractC23310c abstractC23310c = this.$operation;
            this.label = 1;
            abstractC23310c.getClass();
            Object objM29616a = AbstractC23310c.m29616a(abstractC23310c, this);
            return objM29616a == enumC18475a ? enumC18475a : objM29616a;
        }
    }

    private PurchaseAssetUtils() {
    }

    private final MediaAssetInfo assetInfoForFlavor(long playbackId, PurchaseResponse purchaseResponse, String[] preferredFlavors, int endpointType) {
        PurchaseAsset purchaseAssetAssetForFlavor = purchaseResponse.assetForFlavor(C10076o.m14390t(Arrays.copyOf(preferredFlavors, preferredFlavors.length)));
        if (purchaseAssetAssetForFlavor == null) {
            return null;
        }
        purchaseAssetAssetForFlavor.flavor();
        if (C1732w.m2980y(purchaseAssetAssetForFlavor.flavor(), MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS, true)) {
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
        C12383e c12383e = C0767v.m1394e().m26796h().f65953b;
        ADIInterface.f44327a.getClass();
        byte[] bArrM16352g = c12383e.m16352g((int) ADIInterface.f44335i, accountId);
        HashMap map = new HashMap();
        if (C19981l.m26521c(bagKey, SUBDOWNLOAD_KEY)) {
            C5752a c5752aM16337a = C0767v.m1394e().m26796h().f65954c.m16337a(ADIInterface.f44332f);
            map.put(SB_SYNC, Base64.encodeToString(C0767v.m1394e().m26796h().f65953b.m16355j(accountId, c5752aM16337a.f19429a, (int) ADIInterface.f44328b), 2));
        }
        map.put(GUID, C20236f0.m26744z().m6894a().m16345a());
        map.put(KB_SYNC, Base64.encode(bArrM16352g, 0));
        Set setEntrySet = map.entrySet();
        final C0620a c0620a = new C0620a(8);
        setEntrySet.removeIf(new Predicate() { // from class: com.apple.android.music.playback.player.mediasource.e
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return PurchaseAssetUtils.createRequestBody$lambda$1(c0620a, obj);
            }
        });
        if (params != null) {
            map.putAll(parseQueryParams(params));
        }
        C15325a c15325a = new C15325a();
        c15325a.m19187a(map);
        String strM19208a = C15333i.m19208a(c15325a);
        C19981l.m26524f(strM19208a, "serialize(...)");
        Charset charsetForName = Charset.forName(C16311C.UTF8_NAME);
        C19981l.m26524f(charsetForName, "forName(...)");
        byte[] bytes = strM19208a.getBytes(charsetForName);
        C19981l.m26524f(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createRequestBody$lambda$0(Map.Entry entry) {
        C19981l.m26525g(entry, "entry");
        Object value = entry.getValue();
        return (value instanceof String) && ((CharSequence) value).length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createRequestBody$lambda$1(InterfaceC21233l interfaceC21233l, Object obj) {
        return ((Boolean) interfaceC21233l.invoke(obj)).booleanValue();
    }

    private final AbstractC23310c createRequestOperation(String bagKey, String requestParameters) throws IOException {
        Account accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
        if (accountActiveAccount == null) {
            throw new IOException("Cannot retrieve active account");
        }
        long dsid = accountActiveAccount.getDsid();
        AbstractC23310c.a aVar = new AbstractC23310c.a();
        aVar.m29622e(Request.Method.POST);
        C19981l.m26525g(bagKey, "keyName");
        aVar.f77934a = bagKey;
        aVar.m29620c("Content-Type", AppleHeaderName.ContentTypePlist);
        aVar.m29619b(createRequestBody(dsid, requestParameters, bagKey));
        aVar.f77943j.streamMode();
        return aVar.m29618a();
    }

    private final Map<String, String> parseQueryParams(String queryString) {
        Collection collectionM14420G0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (queryString != null && queryString.length() != 0) {
            if (C1732w.m2973E(queryString, "?", false)) {
                queryString = queryString.substring(1);
                C19981l.m26524f(queryString, "substring(...)");
            }
            List listM2941h = new C1723n("&").m2941h(0, queryString);
            if (listM2941h.isEmpty()) {
                collectionM14420G0 = C10085x.f36819a;
                break;
            }
            ListIterator listIterator = listM2941h.listIterator(listM2941h.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    collectionM14420G0 = C10085x.f36819a;
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    collectionM14420G0 = C10083v.m14420G0(listM2941h, listIterator.nextIndex() + 1);
                    break;
                }
            }
            for (String str : (String[]) collectionM14420G0.toArray(new String[0])) {
                String[] strArr = (String[]) new C1723n("=").m2941h(2, str).toArray(new String[0]);
                if (strArr.length == 2) {
                    try {
                        linkedHashMap.put(URLDecoder.decode(strArr[0], C16311C.UTF8_NAME), URLDecoder.decode(strArr[1], C16311C.UTF8_NAME));
                    } catch (UnsupportedEncodingException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private final C23313f<Response> run(AbstractC23310c operation) throws IOException {
        try {
            C23313f<Response> c23313f = (C23313f) C4101g.m6222d(C4087Y.f13771b, new C135301(operation, null));
            C1878n.m3126i(c23313f);
            return c23313f;
        } catch (IOException e10) {
            throw e10;
        } catch (C23314g e11) {
            throw e11;
        } catch (Exception e12) {
            throw new RuntimeException("Failed to execute purchase request", e12);
        }
    }

    public final String flavor(String assetFlavor) {
        C19981l.m26525g(assetFlavor, "assetFlavor");
        return PlaybackUtil.isValidAssetFlavor(assetFlavor) ? assetFlavor : MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HIGH_BITRATE;
    }

    public final PurchaseResponse requestDownloadableAsset(String bagKey, String requestParameters) {
        C19981l.m26525g(bagKey, "bagKey");
        C19981l.m26525g(requestParameters, "requestParameters");
        try {
            Map<String, Object> mapBodyAsMap = run(createRequestOperation(bagKey, requestParameters)).f77956b.bodyAsMap();
            Object obj = mapBodyAsMap != null ? mapBodyAsMap.get("subKeyBag") : null;
            byte[] bArr = obj instanceof byte[] ? (byte[]) obj : null;
            if (bArr == null) {
                bArr = new byte[0];
            }
            if (bArr.length != 0) {
                C0767v.m1394e().m26796h().f65953b.m16350e(bArr);
            }
            return PurchaseResponse.INSTANCE.fromProtocolDictionary(mapBodyAsMap);
        } catch (C22942a e10) {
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
        } catch (C23314g e12) {
            return PurchaseResponse.INSTANCE.fromError(new PurchaseResponse.StoreErrorCondition(PurchaseResponse.ErrorCode.PLATFORM, e12.getMessage(), e12.f77957a));
        }
    }

    public final MediaAssetInfo requestPlaybackAsset(long playbackId, String bagKey, String requestParameters, String[] preferredFlavors, int endpointType) {
        C19981l.m26525g(bagKey, "bagKey");
        C19981l.m26525g(requestParameters, "requestParameters");
        C19981l.m26525g(preferredFlavors, "preferredFlavors");
        return assetInfoForFlavor(playbackId, PurchaseResponse.INSTANCE.fromProtocolDictionary(run(createRequestOperation(bagKey, requestParameters.length() > 0 ? requestParameters.concat("&lightweight=1&playback=1") : PLAYBACK_PARAMS)).f77956b.bodyAsMap()), preferredFlavors, endpointType);
    }
}
