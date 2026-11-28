package com.apple.android.music.playback.player.mediasource;

import android.util.Base64;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.foothill.impl.C12383e;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.foothill.javanative.FootHillPublic;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils;
import com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse;
import com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponseExtensionKt;
import com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset;
import com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem;
import com.apple.android.music.playback.player.kotlinlease.lease.Sinf;
import com.apple.android.music.storeapi.bplist.C15325a;
import com.apple.android.music.storeapi.bplist.C15333i;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.google.android.exoplayer2.C16311C;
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
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import p053C9.C0588d;
import p067D1.C0767v;
import p152H1.C1865a;
import p292Nj.C4087Y;
import p326Pb.C4603e;
import p803oi.InterfaceC21233l;
import p883tb.AbstractC23310c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u000bH\u0002J\u001b\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/playback/player/mediasource/AccountlessPlaybackRequest;", "", "playbackId", "", "<init>", "(J)V", "response", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "run", "", "createRequestBody", "", "assetInfoForFlavor", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "preferredFlavors", "", "", "([Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetForFlavor", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", "desiredFlavorTypes", "", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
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
        if (leasePlaybackResponse != null && (playbackItemList = leasePlaybackResponse.getPlaybackItemList()) != null && (playbackItem = (PlaybackItem) C10083v.m14448d0(playbackItemList)) != null) {
            Iterator<String> it = desiredFlavorTypes.iterator();
            while (it.hasNext()) {
                PlaybackAsset playbackAssetAssetForFlavor = playbackItem.assetForFlavor(it.next());
                if (playbackAssetAssetForFlavor != null) {
                    return playbackAssetAssetForFlavor;
                }
            }
            List<PlaybackAsset> assets = playbackItem.getAssets();
            if (assets != null) {
                return (PlaybackAsset) C10083v.m14448d0(assets);
            }
        }
        return null;
    }

    private final byte[] createRequestBody() throws UnsupportedEncodingException {
        HashMap map = new HashMap();
        C12383e c12383e = C0767v.m1394e().m26796h().f65953b;
        ADIInterface.f44327a.getClass();
        long j10 = ADIInterface.f44332f;
        int i10 = (int) ADIInterface.f44331e;
        int iM16353h = c12383e.m16353h();
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
        C1865a.m3098n(companion.FairPlayGenerateSubscriptionLeaseRequest(iM16353h, j10, i10, null, 0, null, 0, null, null, bytePointer, intPointer));
        byte[] bArrM6905f = C4603e.m6905f(bytePointer, intPointer.get());
        companion.FairPlayDisposeStorage(bytePointer);
        map.put(GUID, C20236f0.m26744z().m6894a().m16345a());
        map.put(SB_SYNC, Base64.encode(bArrM6905f, 0));
        map.put(SALABLE_ADAMID, String.valueOf(this.playbackId));
        map.put(ACTION, ACCOUNTLESS_STREAMING);
        Set setEntrySet = map.entrySet();
        final C0588d c0588d = new C0588d(1);
        setEntrySet.removeIf(new Predicate() { // from class: com.apple.android.music.playback.player.mediasource.a
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return AccountlessPlaybackRequest.createRequestBody$lambda$2(c0588d, obj);
            }
        });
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
    public static final boolean createRequestBody$lambda$1(Map.Entry entry) {
        C19981l.m26525g(entry, "entry");
        Object value = entry.getValue();
        return (value instanceof String) && ((CharSequence) value).length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createRequestBody$lambda$2(InterfaceC21233l interfaceC21233l, Object obj) {
        return ((Boolean) interfaceC21233l.invoke(obj)).booleanValue();
    }

    public final MediaAssetInfo assetInfoForFlavor(String[] preferredFlavors) {
        C19981l.m26525g(preferredFlavors, "preferredFlavors");
        PlaybackAsset playbackAssetAssetForFlavor = assetForFlavor(C10076o.m14390t(Arrays.copyOf(preferredFlavors, preferredFlavors.length)));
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
        Sinf sinf = (Sinf) C10083v.m14446b0(sinfs);
        Integer id2 = sinf.getId();
        mediaAssetInfo2.addSinf(id2 != null ? id2.intValue() : 0, sinf.getSinf(), sinf.getSinf2());
        return mediaAssetInfo2;
    }

    public final void run() {
        AbstractC23310c.a aVar = new AbstractC23310c.a();
        aVar.m29622e(Request.Method.POST);
        String keyName = SUBDOWNLOAD_KEY;
        C19981l.m26525g(keyName, "keyName");
        aVar.f77934a = keyName;
        aVar.m29620c("Content-Type", AppleHeaderName.ContentTypePlist);
        aVar.m29619b(createRequestBody());
        aVar.f77943j.streamMode();
        LeasePlaybackResponse leasePlaybackResponse = LeasePlaybackResponseExtensionKt.toLeasePlaybackResponse(aVar.m29618a().m29617b(C4087Y.f13771b));
        this.response = leasePlaybackResponse;
        if (leasePlaybackResponse != null) {
            LeaseAssetRequestUtils.INSTANCE.importKeyBagIfPresent(leasePlaybackResponse);
            LeaseAssetRequestUtils.importSubKeyBagIfPresent(leasePlaybackResponse, false);
        }
    }
}
