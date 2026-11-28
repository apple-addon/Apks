package com.apple.android.music.playback.player.mediasource;

import C9.C1011d;
import Nj.Y;
import android.util.Base64;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.foothill.javanative.FootHillPublic;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils;
import com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse;
import com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponseExtensionKt;
import com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset;
import com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem;
import com.apple.android.music.playback.player.kotlinlease.lease.Sinf;
import com.apple.android.music.storeapi.bplist.i;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import p042bi.o;
import p042bi.v;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u000bH\u0002J\u001b\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;", "", "playbackId", "", "<init>", "(J)V", "response", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "run", "", "createRequestBody", "", "assetInfoForFlavor", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "preferredFlavors", "", "", "([Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetForFlavor", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", "desiredFlavorTypes", "", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountlessPlaybackRequest {
    private final long playbackId;
    private LeasePlaybackResponse response;
    private static final String TAG = "AccountlessPlayback";
    private static final String SB_SYNC = "sbsync";
    private static final String GUID = "guid";
    private static final String SALABLE_ADAMID = "salableAdamId";
    private static final String ACTION = "action";
    private static final String ACCOUNTLESS_STREAMING = "accountless-streaming";
    private static final String SUBDOWNLOAD_KEY = "subDownload";

    public AccountlessPlaybackRequest(long j10) {
        this.playbackId = j10;
    }

    private final PlaybackAsset assetForFlavor(List<String> desiredFlavorTypes) {
        List<PlaybackItem> playbackItemList;
        PlaybackItem playbackItem;
        LeasePlaybackResponse leasePlaybackResponse = this.response;
        if (leasePlaybackResponse != null && (playbackItemList = leasePlaybackResponse.getPlaybackItemList()) != null && (playbackItem = (PlaybackItem) v.d0(playbackItemList)) != null) {
            Iterator<String> it = desiredFlavorTypes.iterator();
            while (it.hasNext()) {
                PlaybackAsset playbackAssetAssetForFlavor = playbackItem.assetForFlavor(it.next());
                if (playbackAssetAssetForFlavor != null) {
                    return playbackAssetAssetForFlavor;
                }
            }
            List<PlaybackAsset> assets = playbackItem.getAssets();
            if (assets != null) {
                return (PlaybackAsset) v.d0(assets);
            }
        }
        return null;
    }

    private final byte[] createRequestBody() throws UnsupportedEncodingException {
        HashMap map = new HashMap();
        com.apple.android.music.foothill.impl.e eVar = D1.v.e().h().f64311b;
        ADIInterface.f43113a.getClass();
        long j10 = ADIInterface.f43118f;
        int i10 = (int) ADIInterface.f43117e;
        int iH = eVar.h();
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
        H1.a.n(companion.FairPlayGenerateSubscriptionLeaseRequest(iH, j10, i10, null, 0, null, 0, null, null, bytePointer, intPointer));
        byte[] bArrF = Pb.e.f(bytePointer, intPointer.get());
        companion.FairPlayDisposeStorage(bytePointer);
        map.put(GUID, C5335f0.z().a().a());
        map.put(SB_SYNC, Base64.encode(bArrF, 0));
        map.put(SALABLE_ADAMID, String.valueOf(this.playbackId));
        map.put(ACTION, ACCOUNTLESS_STREAMING);
        Set setEntrySet = map.entrySet();
        final C1011d c1011d = new C1011d(1);
        setEntrySet.removeIf(new Predicate() { // from class: com.apple.android.music.playback.player.mediasource.a
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return AccountlessPlaybackRequest.createRequestBody$lambda$2(c1011d, obj);
            }
        });
        com.apple.android.music.storeapi.bplist.a aVar = new com.apple.android.music.storeapi.bplist.a();
        aVar.a(map);
        String strA = i.a(aVar);
        l.f(strA, "serialize(...)");
        Charset charsetForName = Charset.forName(C.UTF8_NAME);
        l.f(charsetForName, "forName(...)");
        byte[] bytes = strA.getBytes(charsetForName);
        l.f(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createRequestBody$lambda$1(Map.Entry entry) {
        l.g(entry, "entry");
        Object value = entry.getValue();
        return (value instanceof String) && ((CharSequence) value).length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createRequestBody$lambda$2(p308oi.l lVar, Object obj) {
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    public final MediaAssetInfo assetInfoForFlavor(String[] preferredFlavors) {
        l.g(preferredFlavors, "preferredFlavors");
        PlaybackAsset playbackAssetAssetForFlavor = assetForFlavor(o.t(Arrays.copyOf(preferredFlavors, preferredFlavors.length)));
        if (playbackAssetAssetForFlavor == null) {
            return null;
        }
        List<Sinf> sinfs = playbackAssetAssetForFlavor.getSinfs();
        if (sinfs != null) {
            sinfs.size();
        }
        playbackAssetAssetForFlavor.getFlavor();
        List<Sinf> list = sinfs;
        if (list == null || list.isEmpty()) {
            long j10 = this.playbackId;
            PurchaseAssetUtils purchaseAssetUtils = PurchaseAssetUtils.INSTANCE;
            String flavor = playbackAssetAssetForFlavor.getFlavor();
            MediaAssetInfo mediaAssetInfo = new MediaAssetInfo(j10, j10, purchaseAssetUtils.flavor(flavor != null ? flavor : ""), 3, 1, MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD);
            mediaAssetInfo.setDownloadUrl(playbackAssetAssetForFlavor.getURL());
            mediaAssetInfo.setDownloadKey(playbackAssetAssetForFlavor.getDownloadKey());
            Long fileSize = playbackAssetAssetForFlavor.getFileSize();
            mediaAssetInfo.setFileSize(fileSize != null ? fileSize.longValue() : 0L);
            return mediaAssetInfo;
        }
        long j11 = this.playbackId;
        PurchaseAssetUtils purchaseAssetUtils2 = PurchaseAssetUtils.INSTANCE;
        String flavor2 = playbackAssetAssetForFlavor.getFlavor();
        MediaAssetInfo mediaAssetInfo2 = new MediaAssetInfo(j11, j11, purchaseAssetUtils2.flavor(flavor2 != null ? flavor2 : ""), 3, 3, MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD);
        mediaAssetInfo2.setDownloadUrl(playbackAssetAssetForFlavor.getURL());
        mediaAssetInfo2.setDownloadKey(playbackAssetAssetForFlavor.getDownloadKey());
        Long fileSize2 = playbackAssetAssetForFlavor.getFileSize();
        mediaAssetInfo2.setFileSize(fileSize2 != null ? fileSize2.longValue() : 0L);
        Sinf sinf = (Sinf) v.b0(sinfs);
        Integer id2 = sinf.getId();
        mediaAssetInfo2.addSinf(id2 != null ? id2.intValue() : 0, sinf.getSinf(), sinf.getSinf2());
        return mediaAssetInfo2;
    }

    public final void run() {
        tb.c.a aVar = new tb.c.a();
        aVar.e(Request.Method.POST);
        String keyName = SUBDOWNLOAD_KEY;
        l.g(keyName, "keyName");
        aVar.f76189a = keyName;
        aVar.c("Content-Type", AppleHeaderName.ContentTypePlist);
        aVar.b(createRequestBody());
        aVar.f76198j.streamMode();
        LeasePlaybackResponse leasePlaybackResponse = LeasePlaybackResponseExtensionKt.toLeasePlaybackResponse(aVar.a().b(Y.f13597b));
        this.response = leasePlaybackResponse;
        if (leasePlaybackResponse != null) {
            LeaseAssetRequestUtils.INSTANCE.importKeyBagIfPresent(leasePlaybackResponse);
            LeaseAssetRequestUtils.importSubKeyBagIfPresent(leasePlaybackResponse, false);
        }
    }
}
