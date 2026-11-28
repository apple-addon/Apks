package com.apple.android.music.playback.player.cache;

import D1.c;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.Y;
import Vb.B;
import Xj.b;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache;
import com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData;
import java.io.File;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5258b;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.r;
import p108ei.f;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0003\u0018\u0019\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;", "", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "playerContext", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;", "updateListener", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;)V", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;", "listener", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;", "cacheControl", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;", "Lcom/apple/android/music/playback/player/cache/MediaAssetCache;", "mediaAssetCache", "Lcom/apple/android/music/playback/player/cache/MediaAssetCache;", "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;", "mediaHlsAssetCache", "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;", "LNj/r0;", "scanJob", "LNj/r0;", "Companion", "Listener", "UpdatedListener", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaAssetCacheManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String FILE_INFO_EXTENSION = ".nfo";
    public static final String FILE_MP4_EXTENSION = ".mp4";
    public static final long FULLY_DOWNLOADED = -1;
    private static final String TAG = "MediaAssetCacheManager";
    private static volatile MediaAssetCacheManager instance;
    private final MediaAssetCacheControl cacheControl;
    private final Listener listener;
    private final MediaAssetCache mediaAssetCache;
    private final MediaHlsAssetCache mediaHlsAssetCache;
    private InterfaceC1721r0 scanJob;

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2", f = "MediaAssetCacheManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements p<G, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @e(c = "com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$1", f = "MediaAssetCacheManager.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MediaAssetCacheManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(MediaAssetCacheManager mediaAssetCacheManager, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = mediaAssetCacheManager;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                this.this$0.mediaHlsAssetCache.scanAssets();
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @e(c = "com.apple.android.music.playback.player.cache.MediaAssetCacheManager$2$2", f = "MediaAssetCacheManager.kt", l = {}, m = "invokeSuspend")
        public static final class C05482 extends i implements p<G, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MediaAssetCacheManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05482(MediaAssetCacheManager mediaAssetCacheManager, Continuation<? super C05482> continuation) {
                super(2, continuation);
                this.this$0 = mediaAssetCacheManager;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C05482(this.this$0, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C05482) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                this.this$0.mediaAssetCache.scanAssets();
                return Unit.f62964a;
            }
        }

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = MediaAssetCacheManager.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            G g10 = (G) this.L$0;
            C1699g.c(g10, null, null, new AnonymousClass1(MediaAssetCacheManager.this, null), 3);
            C1699g.c(g10, null, null, new C05482(MediaAssetCacheManager.this, null), 3);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0007J\u0016\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0018J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0007J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0007J&\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007J.\u0010!\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0014J\u0018\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0005J\u0010\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0007J\u0010\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010'\u001a\u00020(J$\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010-\u001a\u0004\u0018\u00010(2\u0006\u0010\u0015\u001a\u00020\u0007H\u0007J\u0012\u0010.\u001a\u0004\u0018\u00010$2\u0006\u0010/\u001a\u00020\u0005H\u0007J\u000e\u00100\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u0005J\u0018\u00101\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u00102\u001a\u00020+H\u0007J\u000e\u00101\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u0005J\u000e\u00103\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u0005J \u00104\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u00105\u001a\u00020+2\b\u00106\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;", "", "<init>", "()V", "TAG", "", "FULLY_DOWNLOADED", "", "FILE_MP4_EXTENSION", "FILE_INFO_EXTENSION", "instance", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;", "initialize", "", "context", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "listener", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;", "release", "removeAsset", "", "playbackStoreId", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR, "getHlsAssetData", "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "setHlsAssetData", "assetData", "isAssetCached", "hasFullHlsAsset", "isHlsChunkCached", "fileName", "byteStart", "byteEnd", "setHlsChunkCached", "reset", "getHlsAssetFile", "Ljava/io/File;", "getHlsAssetName", "addAssetInfo", "assetInfo", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "getAssetInfo", "protectionType", "", "minimumFlavorType", "getHlsAssetInfo", "getAssetFile", "key", "setAssetFullyCached", "hasFullAsset", "endpointType", "invalidateCache", "getCacheKey", "assetProtectionType", "assetFlavor", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final String addAssetInfo(MediaAssetInfo assetInfo) {
            MediaAssetCache mediaAssetCache;
            l.g(assetInfo, "assetInfo");
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (mediaAssetCache = mediaAssetCacheManager.mediaAssetCache) == null) {
                return null;
            }
            return mediaAssetCache.addEntry(assetInfo);
        }

        public final File getAssetFile(String key) {
            MediaAssetCache mediaAssetCache;
            l.g(key, "key");
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (mediaAssetCache = mediaAssetCacheManager.mediaAssetCache) == null) {
                return null;
            }
            return mediaAssetCache.getAssetFile(key);
        }

        public final MediaAssetInfo getAssetInfo(long playbackStoreId, int protectionType, String minimumFlavorType) {
            MediaAssetCache mediaAssetCache;
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (mediaAssetCache = mediaAssetCacheManager.mediaAssetCache) == null) {
                return null;
            }
            return mediaAssetCache.getAssetInfo(playbackStoreId, protectionType, minimumFlavorType);
        }

        public final String getCacheKey(long playbackStoreId, int assetProtectionType, String assetFlavor) {
            String strCacheKey = MediaAssetCache.cacheKey(playbackStoreId, assetProtectionType, assetFlavor);
            l.f(strCacheKey, "cacheKey(...)");
            return strCacheKey;
        }

        public final MediaHlsAssetData getHlsAssetData(long playbackStoreId) {
            MediaHlsAssetCache mediaHlsAssetCache;
            MediaHlsAssetData assetData;
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            return (mediaAssetCacheManager == null || (mediaHlsAssetCache = mediaAssetCacheManager.mediaHlsAssetCache) == null || (assetData = mediaHlsAssetCache.getAssetData(playbackStoreId)) == null) ? new MediaHlsAssetData((String) null, (String) null, 0, (String) null, (String) null, (String) null, (String) null, 127, (C5263g) null) : assetData;
        }

        public final File getHlsAssetFile(long playbackStoreId, String fileName) {
            MediaHlsAssetCache mediaHlsAssetCache;
            l.g(fileName, "fileName");
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (mediaHlsAssetCache = mediaAssetCacheManager.mediaHlsAssetCache) == null) {
                return null;
            }
            return mediaHlsAssetCache.getAssetFile(playbackStoreId, fileName);
        }

        public final MediaAssetInfo getHlsAssetInfo(long playbackStoreId) {
            try {
                MediaHlsAssetData hlsAssetData = getHlsAssetData(playbackStoreId);
                hlsAssetData.isValid();
                hlsAssetData.toString();
                if (hlsAssetData.isValid()) {
                    MediaAssetInfo mediaAssetInfo = new MediaAssetInfo(playbackStoreId, hlsAssetData.getAdamIdLong(), MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS, hlsAssetData.getEndpointType(), 7, MediaAssetInfo.MediaAssetInfoType.HLS_FAST_PATH);
                    mediaAssetInfo.setKeyCertUrl(hlsAssetData.getKeyCertUrl());
                    mediaAssetInfo.setKeyServerUrl(hlsAssetData.getKeyServerUrl());
                    mediaAssetInfo.setKeyServerProtocolType(hlsAssetData.getKeyServerProtocolType());
                    mediaAssetInfo.setDownloadUrl(hlsAssetData.getManifest());
                    mediaAssetInfo.setAssetDownloadName(getHlsAssetName(playbackStoreId));
                    if (mediaAssetInfo.getAssetDownloadName() == null) {
                        return null;
                    }
                    return mediaAssetInfo;
                }
            } catch (Exception e10) {
                e10.toString();
            }
            return null;
        }

        public final String getHlsAssetName(long playbackStoreId) {
            MediaHlsAssetCache mediaHlsAssetCache;
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (mediaHlsAssetCache = mediaAssetCacheManager.mediaHlsAssetCache) == null) {
                return null;
            }
            return mediaHlsAssetCache.getAssetName(playbackStoreId);
        }

        public final boolean hasFullAsset(long playbackStoreId, int endpointType) {
            MediaAssetCache mediaAssetCache;
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (mediaAssetCache = mediaAssetCacheManager.mediaAssetCache) == null) {
                return false;
            }
            return mediaAssetCache.isFullyCached(playbackStoreId, endpointType);
        }

        public final boolean hasFullHlsAsset(long playbackStoreId) {
            MediaHlsAssetCache mediaHlsAssetCache;
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (mediaHlsAssetCache = mediaAssetCacheManager.mediaHlsAssetCache) == null) {
                return false;
            }
            return mediaHlsAssetCache.hasFullyCachedAsset(playbackStoreId);
        }

        public final void initialize(MediaPlayerContext context, UpdatedListener listener) {
            l.g(context, "context");
            l.g(listener, "listener");
            if (MediaAssetCacheManager.instance != null) {
                return;
            }
            synchronized (this) {
                try {
                    if (MediaAssetCacheManager.instance == null) {
                        MediaAssetCacheManager.instance = new MediaAssetCacheManager(context, listener);
                    }
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void invalidateCache(String key) {
            MediaAssetCache mediaAssetCache;
            l.g(key, "key");
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (mediaAssetCache = mediaAssetCacheManager.mediaAssetCache) == null) {
                return;
            }
            mediaAssetCache.invalidateCache(key);
        }

        public final boolean isAssetCached(long playbackStoreId) {
            MediaAssetCacheControl mediaAssetCacheControl;
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (mediaAssetCacheControl = mediaAssetCacheManager.cacheControl) == null) {
                return false;
            }
            return mediaAssetCacheControl.hasAsset(playbackStoreId);
        }

        public final boolean isHlsChunkCached(long playbackStoreId, String fileName, long byteStart, long byteEnd) {
            MediaHlsAssetCache mediaHlsAssetCache;
            l.g(fileName, "fileName");
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (mediaHlsAssetCache = mediaAssetCacheManager.mediaHlsAssetCache) == null) {
                return false;
            }
            return mediaHlsAssetCache.isChunkCached(playbackStoreId, fileName, byteStart, byteEnd);
        }

        public final void release() throws Throwable {
            InterfaceC1721r0 interfaceC1721r0;
            MediaAssetCache mediaAssetCache;
            MediaHlsAssetCache mediaHlsAssetCache;
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager != null && (mediaHlsAssetCache = mediaAssetCacheManager.mediaHlsAssetCache) != null) {
                mediaHlsAssetCache.cancelScanAsset();
            }
            MediaAssetCacheManager mediaAssetCacheManager2 = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager2 != null && (mediaAssetCache = mediaAssetCacheManager2.mediaAssetCache) != null) {
                mediaAssetCache.cancelScanAsset();
            }
            MediaAssetCacheManager mediaAssetCacheManager3 = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager3 != null && (interfaceC1721r0 = mediaAssetCacheManager3.scanJob) != null) {
                interfaceC1721r0.a(null);
            }
            C1699g.d(f.f57341a, new MediaAssetCacheManager$Companion$release$1(null));
            MediaAssetCacheManager mediaAssetCacheManager4 = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager4 != null) {
                mediaAssetCacheManager4.scanJob = null;
            }
        }

        public final boolean removeAsset(long playbackStoreId, String flavor) {
            MediaAssetCache mediaAssetCache;
            MediaHlsAssetCache mediaHlsAssetCache;
            l.g(flavor, "flavor");
            if (flavor.equals(MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
                MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
                if (mediaAssetCacheManager == null || (mediaHlsAssetCache = mediaAssetCacheManager.mediaHlsAssetCache) == null) {
                    return false;
                }
                return mediaHlsAssetCache.evict(playbackStoreId);
            }
            MediaAssetCacheManager mediaAssetCacheManager2 = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager2 == null || (mediaAssetCache = mediaAssetCacheManager2.mediaAssetCache) == null) {
                return false;
            }
            return mediaAssetCache.removeFlavorCached(playbackStoreId, flavor);
        }

        public final void setAssetFullyCached(String key) {
            MediaAssetCache mediaAssetCache;
            l.g(key, "key");
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (mediaAssetCache = mediaAssetCacheManager.mediaAssetCache) == null) {
                return;
            }
            mediaAssetCache.setFullyCached(key);
        }

        public final void setHlsAssetData(long playbackStoreId, MediaHlsAssetData assetData) {
            MediaHlsAssetCache mediaHlsAssetCache;
            l.g(assetData, "assetData");
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (mediaHlsAssetCache = mediaAssetCacheManager.mediaHlsAssetCache) == null) {
                return;
            }
            mediaHlsAssetCache.setAssetData(playbackStoreId, assetData);
        }

        public final void setHlsChunkCached(long playbackStoreId, String fileName, long byteStart, long byteEnd, boolean reset) {
            MediaHlsAssetCache mediaHlsAssetCache;
            l.g(fileName, "fileName");
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (mediaHlsAssetCache = mediaAssetCacheManager.mediaHlsAssetCache) == null) {
                return;
            }
            mediaHlsAssetCache.setChunkCached(playbackStoreId, fileName, byteStart, byteEnd, reset);
        }

        private Companion() {
        }

        public final boolean hasFullAsset(String key) {
            MediaAssetCache mediaAssetCache;
            l.g(key, "key");
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (mediaAssetCache = mediaAssetCacheManager.mediaAssetCache) == null) {
                return false;
            }
            return mediaAssetCache.isFullyCached(key);
        }

        public final boolean removeAsset(long playbackStoreId) {
            C5258b c5258bS = c.s(MediaAssetFlavorType.AUDIO_FLAVORS_SORTED);
            while (true) {
                boolean z10 = true;
                while (c5258bS.hasNext()) {
                    String str = (String) c5258bS.next();
                    if (z10) {
                        l.d(str);
                        if (removeAsset(playbackStoreId, str)) {
                        }
                    }
                    z10 = false;
                }
                return z10;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH&J\"\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u000bH&J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000bH&J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000bH&J(\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H&¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;", "", "onCacheDisabled", "", "isCacheAvailable", "", "touch", "key", "", "put", "value", "Ljava/io/File;", "isScan", "remove", "onAssetEvicted", "playbackStoreId", "", "oldFile", "isFullyCachedAsset", "mediaAssetInfo", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetFile", "getCachedAssetAudioQuality", "Lcom/apple/android/music/playback/model/AudioQuality;", "onMediaAssetCacheUpdated", "audioQuality", PlaybackSource.CACHED, "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Listener {
        AudioQuality getCachedAssetAudioQuality(MediaAssetInfo mediaAssetInfo, File assetFile);

        boolean isCacheAvailable();

        boolean isFullyCachedAsset(MediaAssetInfo mediaAssetInfo, File assetFile);

        void onAssetEvicted(long playbackStoreId, String key, File oldFile);

        void onCacheDisabled();

        void onMediaAssetCacheUpdated(MediaAssetInfo mediaAssetInfo, AudioQuality audioQuality, boolean cached, boolean isScan);

        void put(String key, File value, boolean isScan);

        void remove(String key, File value);

        void touch(String key);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH&¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;", "", "onMediaAssetCacheUpdated", "", "mediaAssetInfo", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "audioQuality", "Lcom/apple/android/music/playback/model/AudioQuality;", PlaybackSource.CACHED, "", "isScan", "onMediaAssetCacheScanCompleted", "cause", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface UpdatedListener {
        void onMediaAssetCacheScanCompleted(Throwable cause);

        void onMediaAssetCacheUpdated(MediaAssetInfo mediaAssetInfo, AudioQuality audioQuality, boolean cached, boolean isScan);
    }

    public MediaAssetCacheManager(MediaPlayerContext playerContext, final UpdatedListener updateListener) {
        l.g(playerContext, "playerContext");
        l.g(updateListener, "updateListener");
        MediaAssetCacheControl mediaAssetCacheControl = new MediaAssetCacheControl(playerContext);
        this.cacheControl = mediaAssetCacheControl;
        MediaAssetCache mediaAssetCache = new MediaAssetCache(playerContext);
        this.mediaAssetCache = mediaAssetCache;
        MediaHlsAssetCache mediaHlsAssetCache = new MediaHlsAssetCache(playerContext);
        this.mediaHlsAssetCache = mediaHlsAssetCache;
        Listener listener = new Listener() { // from class: com.apple.android.music.playback.player.cache.MediaAssetCacheManager.1
            @Override // com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener
            public AudioQuality getCachedAssetAudioQuality(MediaAssetInfo mediaAssetInfo, File assetFile) {
                l.g(mediaAssetInfo, "mediaAssetInfo");
                l.g(assetFile, "assetFile");
                return l.c(mediaAssetInfo.getFlavor(), MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS) ? MediaAssetCacheManager.this.mediaHlsAssetCache.getAssetAudioQuality(mediaAssetInfo.getStoreId(), assetFile) : AudioQuality.NONE;
            }

            @Override // com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener
            public boolean isCacheAvailable() {
                return MediaAssetCacheManager.this.cacheControl.isCacheable();
            }

            @Override // com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener
            public boolean isFullyCachedAsset(MediaAssetInfo mediaAssetInfo, File assetFile) {
                l.g(mediaAssetInfo, "mediaAssetInfo");
                l.g(assetFile, "assetFile");
                return l.c(mediaAssetInfo.getFlavor(), MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS) ? MediaAssetCacheManager.this.mediaHlsAssetCache.isFullyCached(mediaAssetInfo.getStoreId(), assetFile) : MediaAssetCacheManager.this.mediaAssetCache.isFullyCached(MediaAssetCache.cacheKey(mediaAssetInfo));
            }

            @Override // com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener
            public void onAssetEvicted(long playbackStoreId, String key, File oldFile) {
                l.g(oldFile, "oldFile");
                MediaAssetCacheManager.this.mediaHlsAssetCache.evict(oldFile);
                if (key != null) {
                    MediaAssetCacheManager.this.mediaAssetCache.removeInfo(key);
                    MediaAssetCacheManager.this.mediaAssetCache.removeAsset(key);
                }
            }

            @Override // com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener
            public void onCacheDisabled() {
                MediaAssetCacheManager.this.mediaAssetCache.clearAssetInfo();
            }

            @Override // com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener
            public void onMediaAssetCacheUpdated(MediaAssetInfo mediaAssetInfo, AudioQuality audioQuality, boolean cached, boolean isScan) {
                l.g(mediaAssetInfo, "mediaAssetInfo");
                l.g(audioQuality, "audioQuality");
                updateListener.onMediaAssetCacheUpdated(mediaAssetInfo, audioQuality, cached, isScan);
            }

            @Override // com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener
            public void put(String key, File value, boolean isScan) {
                l.g(key, "key");
                l.g(value, "value");
                MediaAssetCacheManager.this.cacheControl.put(key, value, isScan);
            }

            @Override // com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener
            public void remove(String key, File value) {
                l.g(key, "key");
                l.g(value, "value");
                MediaAssetCacheManager.this.cacheControl.remove(key, value);
            }

            @Override // com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener
            public void touch(String key) {
                l.g(key, "key");
                MediaAssetCacheManager.this.cacheControl.touch(key);
            }
        };
        this.listener = listener;
        mediaAssetCache.setListener(listener);
        mediaHlsAssetCache.setListener(listener);
        mediaAssetCacheControl.setListener(listener);
        Xj.c cVar = Y.f13596a;
        J0 j0C = C1699g.c(H.a(b.f26480b), null, null, new AnonymousClass2(null), 3);
        this.scanJob = j0C;
        j0C.G(new B(updateListener, 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(UpdatedListener updatedListener, Throwable th2) {
        Objects.toString(th2);
        updatedListener.onMediaAssetCacheScanCompleted(th2);
        return Unit.f62964a;
    }

    public static final File getAssetFile(String str) {
        return INSTANCE.getAssetFile(str);
    }

    public static final MediaAssetInfo getAssetInfo(long j10, int i10, String str) {
        return INSTANCE.getAssetInfo(j10, i10, str);
    }

    public static final MediaAssetInfo getHlsAssetInfo(long j10) {
        return INSTANCE.getHlsAssetInfo(j10);
    }

    public static final boolean hasFullAsset(long j10, int i10) {
        return INSTANCE.hasFullAsset(j10, i10);
    }

    public static final boolean hasFullHlsAsset(long j10) {
        return INSTANCE.hasFullHlsAsset(j10);
    }

    public static final boolean isAssetCached(long j10) {
        return INSTANCE.isAssetCached(j10);
    }
}
