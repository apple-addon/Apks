package com.apple.android.music.playback.player.mediasource;

import Gj.v;
import Gj.w;
import J3.C1367y;
import Nj.C1699g;
import Nj.G;
import android.content.Context;
import android.util.Log;
import com.apple.android.music.mediaapi.models.internals.PlayAsset;
import com.apple.android.music.mediaapi.models.internals.PlayAssetResult;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.H;
import p042bi.n;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;
import p474x9.C6790d1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nB/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\n \u0015*\u0004\u0018\u00010\u00070\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010 ¨\u0006!"}, d2 = {"Lcom/apple/android/music/playback/player/mediasource/WebPlaybackRequest;", "", "Landroid/content/Context;", "context", "", "playbackStoreId", "", "", "additionalParameters", "<init>", "(Landroid/content/Context;JLjava/util/Map;)V", "cloudLibraryUniversalId", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V", "", "run", "()I", "adamId", "endpointType", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetInfoForFlavor", "(JLjava/lang/String;I)Lcom/apple/android/music/playback/model/MediaAssetInfo;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "id", "Landroid/content/Context;", "Lw9/a;", "mMediaApi", "Lw9/a;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;", "mediaApiPlayAssetResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;", "Ljava/util/Map;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebPlaybackRequest {
    private final String TAG;
    private Map<String, String> additionalParameters;
    private final Context context;
    private final String id;
    private final InterfaceC6589a mMediaApi;
    private MediaApiPlayAssetsResponse mediaApiPlayAssetResponse;

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.mediasource.WebPlaybackRequest$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)I"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.mediasource.WebPlaybackRequest$run$1", f = "WebPlaybackRequest.kt", l = {50}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Integer>, Object> {
        Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebPlaybackRequest.this.new AnonymousClass1(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Integer> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [T, java.util.Map] */
        /* JADX WARN: Type inference failed for: r1v9, types: [T, java.util.LinkedHashMap] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            WebPlaybackRequest webPlaybackRequest;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                F fA = C1367y.a(obj);
                fA.f62969a = H.s(new Pair("id", WebPlaybackRequest.this.id), new Pair("kind", Relationship.SONG_RELATIONSHIP_KEY), new Pair("hlsEncryption", "CBC"), new Pair("hlsProfile", "enhancedHls"));
                Map map = WebPlaybackRequest.this.additionalParameters;
                if (map != null) {
                    fA.f62969a = H.v(map, (Map) fA.f62969a);
                }
                WebPlaybackRequest webPlaybackRequest2 = WebPlaybackRequest.this;
                InterfaceC6589a interfaceC6589a = webPlaybackRequest2.mMediaApi;
                Map map2 = (Map) fA.f62969a;
                this.L$0 = webPlaybackRequest2;
                this.label = 1;
                obj = interfaceC6589a.m0(map2, this);
                if (obj == aVar) {
                    return aVar;
                }
                webPlaybackRequest = webPlaybackRequest2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                webPlaybackRequest = (WebPlaybackRequest) this.L$0;
                r.b(obj);
            }
            webPlaybackRequest.mediaApiPlayAssetResponse = (MediaApiPlayAssetsResponse) obj;
            String str = WebPlaybackRequest.this.TAG;
            gk.r rVar = C6790d1.a.f83405a;
            return new Integer(Log.d(str, "run() fetched play assets response is ".concat(rVar.d(p066ck.a.b(Eg.b.d(rVar.f58901b, kotlin.jvm.internal.G.f62970a.b(MediaApiPlayAssetsResponse.class))), WebPlaybackRequest.this.mediaApiPlayAssetResponse))));
        }
    }

    public WebPlaybackRequest(Context context, long j10, Map<String, String> map) {
        l.g(context, "context");
        this.TAG = "WebPlaybackRequest";
        this.context = context;
        this.id = String.valueOf(j10);
        this.additionalParameters = map;
        this.mMediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    public final MediaAssetInfo assetInfoForFlavor(long playbackStoreId, String adamId, int endpointType) {
        Long lR;
        PlayAssetResult results;
        PlayAsset[] assets;
        MediaApiPlayAssetsResponse mediaApiPlayAssetsResponse = this.mediaApiPlayAssetResponse;
        PlayAsset playAsset = (mediaApiPlayAssetsResponse == null || (results = mediaApiPlayAssetsResponse.getResults()) == null || (assets = results.getAssets()) == null) ? null : (PlayAsset) n.W(0, assets);
        if (playAsset == null) {
            return null;
        }
        long jLongValue = (adamId == null || (lR = v.r(adamId)) == null) ? 0L : lR.longValue();
        playAsset.toString();
        String url = playAsset.getUrl();
        if (url == null || !w.x(url, ".m3u8", false)) {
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
        return ((Number) C1699g.d(p108ei.f.f57341a, new AnonymousClass1(null))).intValue();
    }

    public WebPlaybackRequest(Context context, String cloudLibraryUniversalId, Map<String, String> map) {
        l.g(context, "context");
        l.g(cloudLibraryUniversalId, "cloudLibraryUniversalId");
        this.TAG = "WebPlaybackRequest";
        this.context = context;
        this.id = cloudLibraryUniversalId;
        this.additionalParameters = map;
        this.mMediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }
}
