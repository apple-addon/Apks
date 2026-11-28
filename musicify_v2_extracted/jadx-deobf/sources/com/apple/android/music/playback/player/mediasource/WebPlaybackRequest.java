package com.apple.android.music.playback.player.mediasource;

import ai.C8541r;
import android.content.Context;
import android.util.Log;
import bi.C10056H;
import bi.C10075n;
import ck.C10375a;
import com.apple.android.music.mediaapi.models.internals.PlayAsset;
import com.apple.android.music.mediaapi.models.internals.PlayAssetResult;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p104Eg.C1097b;
import p149Gj.C1731v;
import p149Gj.C1732w;
import p195J3.C2535y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p625ei.C18311f;
import p660gk.C18823r;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;
import p950x9.C25009d1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nB/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\n \u0015*\u0004\u0018\u00010\u00070\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010 ¨\u0006!"}, m26487d2 = {"Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;", "", "Landroid/content/Context;", "context", "", "playbackStoreId", "", "", "additionalParameters", "<init>", "(Landroid/content/Context;JLjava/util/Map;)V", "cloudLibraryUniversalId", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V", "", "run", "()I", "adamId", "endpointType", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetInfoForFlavor", "(JLjava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "id", "Landroid/content/Context;", "Lw9/a;", "mMediaApi", "Lw9/a;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;", "mediaApiPlayAssetResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;", "Ljava/util/Map;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebPlaybackRequest {
    private final String TAG;
    private Map<String, String> additionalParameters;
    private final Context context;
    private final String id;
    private final InterfaceC24474a mMediaApi;
    private MediaApiPlayAssetsResponse mediaApiPlayAssetResponse;

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.mediasource.WebPlaybackRequest$run$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)I"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.mediasource.WebPlaybackRequest$run$1", m24904f = "WebPlaybackRequest.kt", m24905l = {50}, m24906m = "invokeSuspend")
    public static final class C135311 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {
        Object L$0;
        int label;

        public C135311(Continuation<? super C135311> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebPlaybackRequest.this.new C135311(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
            return ((C135311) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [T, java.util.Map] */
        /* JADX WARN: Type inference failed for: r1v9, types: [T, java.util.LinkedHashMap] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            WebPlaybackRequest webPlaybackRequest;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C19964F c19964fM4050a = C2535y.m4050a(obj);
                c19964fM4050a.f64587a = C10056H.m14324s(new Pair("id", WebPlaybackRequest.this.id), new Pair("kind", Relationship.SONG_RELATIONSHIP_KEY), new Pair("hlsEncryption", "CBC"), new Pair("hlsProfile", "enhancedHls"));
                Map map = WebPlaybackRequest.this.additionalParameters;
                if (map != null) {
                    c19964fM4050a.f64587a = C10056H.m14327v(map, (Map) c19964fM4050a.f64587a);
                }
                WebPlaybackRequest webPlaybackRequest2 = WebPlaybackRequest.this;
                InterfaceC24474a interfaceC24474a = webPlaybackRequest2.mMediaApi;
                Map map2 = (Map) c19964fM4050a.f64587a;
                this.L$0 = webPlaybackRequest2;
                this.label = 1;
                obj = interfaceC24474a.mo30623m0(map2, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
                webPlaybackRequest = webPlaybackRequest2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                webPlaybackRequest = (WebPlaybackRequest) this.L$0;
                C8541r.m11034b(obj);
            }
            webPlaybackRequest.mediaApiPlayAssetResponse = (MediaApiPlayAssetsResponse) obj;
            String str = WebPlaybackRequest.this.TAG;
            C18823r c18823r = C25009d1.a.f85259a;
            return new Integer(Log.d(str, "run() fetched play assets response is ".concat(c18823r.m25053d(C10375a.m14870b(C1097b.m1804d(c18823r.f60461b, C19965G.f64588a.mo26494b(MediaApiPlayAssetsResponse.class))), WebPlaybackRequest.this.mediaApiPlayAssetResponse))));
        }
    }

    public WebPlaybackRequest(Context context, long j10, Map<String, String> map) {
        C19981l.m26525g(context, "context");
        this.TAG = "WebPlaybackRequest";
        this.context = context;
        this.id = String.valueOf(j10);
        this.additionalParameters = map;
        this.mMediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    public final MediaAssetInfo assetInfoForFlavor(long playbackStoreId, String adamId, int endpointType) {
        Long lM2968r;
        PlayAssetResult results;
        PlayAsset[] assets;
        MediaApiPlayAssetsResponse mediaApiPlayAssetsResponse = this.mediaApiPlayAssetResponse;
        PlayAsset playAsset = (mediaApiPlayAssetsResponse == null || (results = mediaApiPlayAssetsResponse.getResults()) == null || (assets = results.getAssets()) == null) ? null : (PlayAsset) C10075n.m14363W(0, assets);
        if (playAsset == null) {
            return null;
        }
        long jLongValue = (adamId == null || (lM2968r = C1731v.m2968r(adamId)) == null) ? 0L : lM2968r.longValue();
        playAsset.toString();
        String url = playAsset.getUrl();
        if (url == null || !C1732w.m2979x(url, ".m3u8", false)) {
            MediaAssetInfo mediaAssetInfo = new MediaAssetInfo(playbackStoreId, jLongValue, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_LOW_BITRATE, endpointType, 1, MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD);
            String url2 = playAsset.getUrl();
            mediaAssetInfo.setDownloadUrl(url2 != null ? url2 : "");
            return mediaAssetInfo;
        }
        MediaAssetInfo mediaAssetInfo2 = new MediaAssetInfo(playbackStoreId, jLongValue, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS, endpointType, 7, MediaAssetInfo.MediaAssetInfoType.HLS_SUBPLAYBACK_DISPATCH);
        String fairPlayKeyCertificateUrl = playAsset.getFairPlayKeyCertificateUrl();
        if (fairPlayKeyCertificateUrl == null) {
            fairPlayKeyCertificateUrl = "https://s.mzstatic.com/skdtool_2021_certbundle.bin";
        }
        mediaAssetInfo2.setKeyCertUrl(fairPlayKeyCertificateUrl);
        String keyServerUrl = playAsset.getKeyServerUrl();
        if (keyServerUrl == null) {
            keyServerUrl = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps";
        }
        mediaAssetInfo2.setKeyServerUrl(keyServerUrl);
        String url3 = playAsset.getUrl();
        mediaAssetInfo2.setDownloadUrl(url3 != null ? url3 : "");
        mediaAssetInfo2.setKeyServerProtocolType("simplified");
        return mediaAssetInfo2;
    }

    public final int run() {
        return ((Number) C4101g.m6222d(C18311f.f58862a, new C135311(null))).intValue();
    }

    public WebPlaybackRequest(Context context, String cloudLibraryUniversalId, Map<String, String> map) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(cloudLibraryUniversalId, "cloudLibraryUniversalId");
        this.TAG = "WebPlaybackRequest";
        this.context = context;
        this.id = cloudLibraryUniversalId;
        this.additionalParameters = map;
        this.mMediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }
}
