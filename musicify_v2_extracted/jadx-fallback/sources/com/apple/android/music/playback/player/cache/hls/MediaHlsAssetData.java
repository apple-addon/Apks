package com.apple.android.music.playback.player.cache.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0087\b\u0018\u0000 92\u00020\u0001:\u00029:BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fB_\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0018J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0018JV\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010\u001cJ\u001a\u0010%\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&J'\u0010/\u001a\u00020,2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0001¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00100\u001a\u0004\b2\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b4\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b5\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b6\u0010\u0018R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b7\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b8\u0010\u0018¨\u0006;"}, d2 = {"Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "", "", "playbackStoreId", "adamId", "", "endpointType", "manifest", "keyServerProtocolType", "keyServerUrl", "keyCertUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "", "isValid", "()Z", "", "getAdamIdLong", "()J", "toString", "()Ljava/lang/String;", "component1", "component2", "component3", "()I", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getPlaybackStoreId", "getAdamId", "I", "getEndpointType", "getManifest", "getKeyServerProtocolType", "getKeyServerUrl", "getKeyCertUrl", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class MediaHlsAssetData {
    private static final java.lang.String ASSET_INFO_FILENAME = "asset.nfo";
    public static final com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.Companion Companion = null;
    private static final java.lang.String FILE_SCHEME = "file";
    private static final com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData INVALID_ASSET_DATA = null;
    private static final java.lang.String TAG = null;
    private static final gk.AbstractC5005c json = null;
    private final java.lang.String adamId;
    private final int endpointType;
    private final java.lang.String keyCertUrl;
    private final java.lang.String keyServerProtocolType;
    private final java.lang.String keyServerUrl;
    private final java.lang.String manifest;
    private final java.lang.String playbackStoreId;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;", "", "<init>", "()V", "Ljava/io/File;", "assetInfoFile", "cacheDir", "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "deserializeHlsAssetData", "(Ljava/io/File;Ljava/io/File;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "assetInfo", "", "serializing", "(Ljava/io/File;Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;)V", "deserializing", "(Ljava/io/File;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "Lbk/c;", "serializer", "()Lbk/c;", "INVALID_ASSET_DATA", "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "getINVALID_ASSET_DATA", "()Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "FILE_SCHEME", "ASSET_INFO_FILENAME", "Lgk/c;", "json", "Lgk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private final com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData deserializeHlsAssetData(java.io.File r5, java.io.File r6) {
                r4 = this;
                java.lang.String r0 = "Invalid cache asset "
                java.nio.charset.Charset r1 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L29
                java.lang.String r5 = li.d.j(r5, r1)     // Catch: java.lang.Exception -> L29
                monitor-enter(r4)     // Catch: java.lang.Exception -> L29
                gk.c r1 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.access$getJson$cp()     // Catch: java.lang.Throwable -> L2b
                r1.getClass()     // Catch: java.lang.Throwable -> L2b
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData$Companion r2 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.Companion     // Catch: java.lang.Throwable -> L2b
                bk.c r3 = r2.serializer()     // Catch: java.lang.Throwable -> L2b
                java.lang.Object r5 = r1.b(r3, r5)     // Catch: java.lang.Throwable -> L2b
                r1 = r5
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r1 = (com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData) r1     // Catch: java.lang.Throwable -> L2b
                boolean r1 = r1.isValid()     // Catch: java.lang.Throwable -> L2b
                if (r1 != 0) goto L2d
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r5 = r2.getINVALID_ASSET_DATA()     // Catch: java.lang.Throwable -> L2b
                monitor-exit(r4)     // Catch: java.lang.Exception -> L29
                return r5
            L29:
                r5 = move-exception
                goto L87
            L2b:
                r5 = move-exception
                goto L85
            L2d:
                r1 = r5
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r1 = (com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData) r1     // Catch: java.lang.Throwable -> L2b
                java.lang.String r1 = r1.getManifest()     // Catch: java.lang.Throwable -> L2b
                android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.Throwable -> L2b
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.access$getTAG$cp()     // Catch: java.lang.Throwable -> L2b
                r1.getScheme()     // Catch: java.lang.Throwable -> L2b
                java.lang.String r1 = r1.getScheme()     // Catch: java.lang.Throwable -> L2b
                java.lang.String r2 = "file"
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)     // Catch: java.lang.Throwable -> L2b
                if (r1 == 0) goto L81
                java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L2b
                r2 = r5
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r2 = (com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData) r2     // Catch: java.lang.Throwable -> L2b
                java.lang.String r2 = r2.getManifest()     // Catch: java.lang.Throwable -> L2b
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L2b
                boolean r1 = r1.exists()     // Catch: java.lang.Throwable -> L2b
                if (r1 == 0) goto L5d
                goto L81
            L5d:
                li.d.h(r6)     // Catch: java.lang.Throwable -> L2b
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.access$getTAG$cp()     // Catch: java.lang.Throwable -> L2b
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r5 = (com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData) r5     // Catch: java.lang.Throwable -> L2b
                r5.getManifest()     // Catch: java.lang.Throwable -> L2b
                r6.getAbsolutePath()     // Catch: java.lang.Throwable -> L2b
                java.lang.RuntimeException r5 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L2b
                java.lang.String r6 = r6.getAbsolutePath()     // Catch: java.lang.Throwable -> L2b
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2b
                r1.<init>(r0)     // Catch: java.lang.Throwable -> L2b
                r1.append(r6)     // Catch: java.lang.Throwable -> L2b
                java.lang.String r6 = r1.toString()     // Catch: java.lang.Throwable -> L2b
                r5.<init>(r6)     // Catch: java.lang.Throwable -> L2b
                throw r5     // Catch: java.lang.Throwable -> L2b
            L81:
                kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2b
                monitor-exit(r4)     // Catch: java.lang.Exception -> L29
                goto L96
            L85:
                monitor-exit(r4)     // Catch: java.lang.Exception -> L29
                throw r5     // Catch: java.lang.Exception -> L29
            L87:
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.access$getTAG$cp()
                r5.getMessage()
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r4 = r4.getINVALID_ASSET_DATA()
                boolean r6 = r5 instanceof java.util.concurrent.CancellationException
                if (r6 != 0) goto L99
                r5 = r4
            L96:
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r5 = (com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData) r5
                return r5
            L99:
                throw r5
        }

        public final synchronized com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData deserializing(java.io.File r3) {
                r2 = this;
                monitor-enter(r2)
                java.lang.String r0 = "cacheDir"
                kotlin.jvm.internal.l.g(r3, r0)     // Catch: java.lang.Throwable -> L25
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.access$getTAG$cp()     // Catch: java.lang.Throwable -> L25
                r3.toString()     // Catch: java.lang.Throwable -> L25
                java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L25
                java.lang.String r1 = "asset.nfo"
                r0.<init>(r3, r1)     // Catch: java.lang.Throwable -> L25
                boolean r1 = r0.exists()     // Catch: java.lang.Throwable -> L25
                if (r1 != 0) goto L27
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.access$getTAG$cp()     // Catch: java.lang.Throwable -> L25
                r0.getAbsolutePath()     // Catch: java.lang.Throwable -> L25
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r3 = r2.getINVALID_ASSET_DATA()     // Catch: java.lang.Throwable -> L25
                monitor-exit(r2)
                return r3
            L25:
                r3 = move-exception
                goto L39
            L27:
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.access$getTAG$cp()     // Catch: java.lang.Throwable -> L25
                r0.getAbsolutePath()     // Catch: java.lang.Throwable -> L25
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r3 = r2.deserializeHlsAssetData(r0, r3)     // Catch: java.lang.Throwable -> L25
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.access$getTAG$cp()     // Catch: java.lang.Throwable -> L25
                java.util.Objects.toString(r3)     // Catch: java.lang.Throwable -> L25
                monitor-exit(r2)
                return r3
            L39:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L25
                throw r3
        }

        public final com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData getINVALID_ASSET_DATA() {
                r0 = this;
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r0 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.access$getINVALID_ASSET_DATA$cp()
                return r0
        }

        public final p044bk.c<com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData> serializer() {
                r0 = this;
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData$$serializer r0 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData$$serializer.INSTANCE
                return r0
        }

        public final void serializing(java.io.File r3, com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r4) {
                r2 = this;
                java.lang.String r0 = "cacheDir"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "assetInfo"
                kotlin.jvm.internal.l.g(r4, r0)
                java.io.File r0 = new java.io.File
                java.lang.String r1 = "asset.nfo"
                r0.<init>(r3, r1)
                monitor-enter(r2)
                gk.c r3 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.access$getJson$cp()     // Catch: java.lang.Throwable -> L28
                r3.getClass()     // Catch: java.lang.Throwable -> L28
                com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData$Companion r1 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.Companion     // Catch: java.lang.Throwable -> L28
                bk.c r1 = r1.serializer()     // Catch: java.lang.Throwable -> L28
                java.lang.String r3 = r3.d(r1, r4)     // Catch: java.lang.Throwable -> L28
                monitor-exit(r2)
                li.d.l(r0, r3)
                return
            L28:
                r3 = move-exception
                monitor-exit(r2)
                throw r3
        }
    }

    static {
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData$Companion r0 = new com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.Companion = r0
            java.lang.String r0 = "MediaHlsAssetData"
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.TAG = r0
            K.f1 r0 = new K.f1
            r1 = 1
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.json = r0
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r1 = new com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData
            r7 = 0
            r8 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r9 = 127(0x7f, float:1.78E-43)
            r10 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.INVALID_ASSET_DATA = r1
            return
    }

    public MediaHlsAssetData() {
            r10 = this;
            r8 = 127(0x7f, float:1.78E-43)
            r9 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public /* synthetic */ MediaHlsAssetData(int r2, java.lang.String r3, java.lang.String r4, int r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, fk.k0 r10) {
            r1 = this;
            r1.<init>()
            r10 = r2 & 1
            java.lang.String r0 = ""
            if (r10 != 0) goto Lc
            r1.playbackStoreId = r0
            goto Le
        Lc:
            r1.playbackStoreId = r3
        Le:
            r3 = r2 & 2
            if (r3 != 0) goto L15
            r1.adamId = r0
            goto L17
        L15:
            r1.adamId = r4
        L17:
            r3 = r2 & 4
            if (r3 != 0) goto L1f
            r3 = 0
            r1.endpointType = r3
            goto L21
        L1f:
            r1.endpointType = r5
        L21:
            r3 = r2 & 8
            if (r3 != 0) goto L28
            r1.manifest = r0
            goto L2a
        L28:
            r1.manifest = r6
        L2a:
            r3 = r2 & 16
            if (r3 != 0) goto L31
            r1.keyServerProtocolType = r0
            goto L33
        L31:
            r1.keyServerProtocolType = r7
        L33:
            r3 = r2 & 32
            if (r3 != 0) goto L3a
            r1.keyServerUrl = r0
            goto L3c
        L3a:
            r1.keyServerUrl = r8
        L3c:
            r2 = r2 & 64
            if (r2 != 0) goto L43
            r1.keyCertUrl = r0
            return
        L43:
            r1.keyCertUrl = r9
            return
    }

    public MediaHlsAssetData(java.lang.String r2, java.lang.String r3, int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
            r1 = this;
            java.lang.String r0 = "playbackStoreId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "adamId"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "manifest"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "keyServerProtocolType"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "keyServerUrl"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "keyCertUrl"
            kotlin.jvm.internal.l.g(r8, r0)
            r1.<init>()
            r1.playbackStoreId = r2
            r1.adamId = r3
            r1.endpointType = r4
            r1.manifest = r5
            r1.keyServerProtocolType = r6
            r1.keyServerUrl = r7
            r1.keyCertUrl = r8
            return
    }

    public /* synthetic */ MediaHlsAssetData(java.lang.String r2, java.lang.String r3, int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, int r9, kotlin.jvm.internal.C5263g r10) {
            r1 = this;
            r10 = r9 & 1
            java.lang.String r0 = ""
            if (r10 == 0) goto L7
            r2 = r0
        L7:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            r3 = r0
        Lc:
            r10 = r9 & 4
            if (r10 == 0) goto L11
            r4 = 0
        L11:
            r10 = r9 & 8
            if (r10 == 0) goto L16
            r5 = r0
        L16:
            r10 = r9 & 16
            if (r10 == 0) goto L1b
            r6 = r0
        L1b:
            r10 = r9 & 32
            if (r10 == 0) goto L20
            r7 = r0
        L20:
            r9 = r9 & 64
            if (r9 == 0) goto L25
            r8 = r0
        L25:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static /* synthetic */ kotlin.Unit a(gk.g r0) {
            kotlin.Unit r0 = json$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData access$getINVALID_ASSET_DATA$cp() {
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r0 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.INVALID_ASSET_DATA
            return r0
    }

    public static final /* synthetic */ gk.AbstractC5005c access$getJson$cp() {
            gk.c r0 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.json
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.TAG
            return r0
    }

    public static /* synthetic */ com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData copy$default(com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, int r8, java.lang.Object r9) {
            r9 = r8 & 1
            if (r9 == 0) goto L6
            java.lang.String r1 = r0.playbackStoreId
        L6:
            r9 = r8 & 2
            if (r9 == 0) goto Lc
            java.lang.String r2 = r0.adamId
        Lc:
            r9 = r8 & 4
            if (r9 == 0) goto L12
            int r3 = r0.endpointType
        L12:
            r9 = r8 & 8
            if (r9 == 0) goto L18
            java.lang.String r4 = r0.manifest
        L18:
            r9 = r8 & 16
            if (r9 == 0) goto L1e
            java.lang.String r5 = r0.keyServerProtocolType
        L1e:
            r9 = r8 & 32
            if (r9 == 0) goto L24
            java.lang.String r6 = r0.keyServerUrl
        L24:
            r8 = r8 & 64
            if (r8 == 0) goto L2a
            java.lang.String r7 = r0.keyCertUrl
        L2a:
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    private static final kotlin.Unit json$lambda$0(gk.g r1) {
            java.lang.String r0 = "$this$Json"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            r1.f58912c = r0
            r1.f58913d = r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            java.lang.String r1 = ""
            if (r0 == 0) goto L9
            goto L11
        L9:
            java.lang.String r0 = r3.playbackStoreId
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L17
        L11:
            java.lang.String r0 = r3.playbackStoreId
            r2 = 0
            r4.w0(r5, r2, r0)
        L17:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1e
            goto L26
        L1e:
            java.lang.String r0 = r3.adamId
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2c
        L26:
            java.lang.String r0 = r3.adamId
            r2 = 1
            r4.w0(r5, r2, r0)
        L2c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L33
            goto L37
        L33:
            int r0 = r3.endpointType
            if (r0 == 0) goto L3d
        L37:
            int r0 = r3.endpointType
            r2 = 2
            r4.Y(r2, r0, r5)
        L3d:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L44
            goto L4c
        L44:
            java.lang.String r0 = r3.manifest
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L52
        L4c:
            java.lang.String r0 = r3.manifest
            r2 = 3
            r4.w0(r5, r2, r0)
        L52:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L59
            goto L61
        L59:
            java.lang.String r0 = r3.keyServerProtocolType
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L67
        L61:
            java.lang.String r0 = r3.keyServerProtocolType
            r2 = 4
            r4.w0(r5, r2, r0)
        L67:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L6e
            goto L76
        L6e:
            java.lang.String r0 = r3.keyServerUrl
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L7c
        L76:
            java.lang.String r0 = r3.keyServerUrl
            r2 = 5
            r4.w0(r5, r2, r0)
        L7c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L83
            goto L8b
        L83:
            java.lang.String r0 = r3.keyCertUrl
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L91
        L8b:
            java.lang.String r3 = r3.keyCertUrl
            r0 = 6
            r4.w0(r5, r0, r3)
        L91:
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.playbackStoreId
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.adamId
            return r0
    }

    public final int component3() {
            r0 = this;
            int r0 = r0.endpointType
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.manifest
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.keyServerProtocolType
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.keyServerUrl
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.keyCertUrl
            return r0
    }

    public final com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData copy(java.lang.String r9, java.lang.String r10, int r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15) {
            r8 = this;
            java.lang.String r8 = "playbackStoreId"
            kotlin.jvm.internal.l.g(r9, r8)
            java.lang.String r8 = "adamId"
            kotlin.jvm.internal.l.g(r10, r8)
            java.lang.String r8 = "manifest"
            kotlin.jvm.internal.l.g(r12, r8)
            java.lang.String r8 = "keyServerProtocolType"
            kotlin.jvm.internal.l.g(r13, r8)
            java.lang.String r8 = "keyServerUrl"
            kotlin.jvm.internal.l.g(r14, r8)
            java.lang.String r8 = "keyCertUrl"
            kotlin.jvm.internal.l.g(r15, r8)
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r0 = new com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r5 = (com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData) r5
            java.lang.String r1 = r4.playbackStoreId
            java.lang.String r3 = r5.playbackStoreId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.adamId
            java.lang.String r3 = r5.adamId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r4.endpointType
            int r3 = r5.endpointType
            if (r1 == r3) goto L29
            return r2
        L29:
            java.lang.String r1 = r4.manifest
            java.lang.String r3 = r5.manifest
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L34
            return r2
        L34:
            java.lang.String r1 = r4.keyServerProtocolType
            java.lang.String r3 = r5.keyServerProtocolType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3f
            return r2
        L3f:
            java.lang.String r1 = r4.keyServerUrl
            java.lang.String r3 = r5.keyServerUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4a
            return r2
        L4a:
            java.lang.String r4 = r4.keyCertUrl
            java.lang.String r5 = r5.keyCertUrl
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L55
            return r2
        L55:
            return r0
    }

    public final java.lang.String getAdamId() {
            r0 = this;
            java.lang.String r0 = r0.adamId
            return r0
    }

    public final long getAdamIdLong() {
            r2 = this;
            java.lang.String r2 = r2.adamId
            java.lang.Long r2 = Gj.v.r(r2)
            if (r2 == 0) goto Ld
            long r0 = r2.longValue()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final int getEndpointType() {
            r0 = this;
            int r0 = r0.endpointType
            return r0
    }

    public final java.lang.String getKeyCertUrl() {
            r0 = this;
            java.lang.String r0 = r0.keyCertUrl
            return r0
    }

    public final java.lang.String getKeyServerProtocolType() {
            r0 = this;
            java.lang.String r0 = r0.keyServerProtocolType
            return r0
    }

    public final java.lang.String getKeyServerUrl() {
            r0 = this;
            java.lang.String r0 = r0.keyServerUrl
            return r0
    }

    public final java.lang.String getManifest() {
            r0 = this;
            java.lang.String r0 = r0.manifest
            return r0
    }

    public final java.lang.String getPlaybackStoreId() {
            r0 = this;
            java.lang.String r0 = r0.playbackStoreId
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.playbackStoreId
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.adamId
            int r0 = J3.C.a(r0, r1, r2)
            int r2 = r3.endpointType
            int r0 = I.W.a(r2, r0, r1)
            java.lang.String r2 = r3.manifest
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.keyServerProtocolType
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.keyServerUrl
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r3 = r3.keyCertUrl
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final boolean isValid() {
            r1 = this;
            java.lang.String r0 = r1.manifest
            int r0 = r0.length()
            if (r0 != 0) goto L9
            goto L2c
        L9:
            java.lang.String r0 = r1.keyServerUrl
            int r0 = r0.length()
            if (r0 != 0) goto L12
            goto L2c
        L12:
            java.lang.String r0 = r1.keyCertUrl
            int r0 = r0.length()
            if (r0 != 0) goto L1b
            goto L2c
        L1b:
            java.lang.String r0 = r1.playbackStoreId
            int r0 = r0.length()
            if (r0 != 0) goto L24
            goto L2c
        L24:
            java.lang.String r1 = r1.adamId
            int r1 = r1.length()
            if (r1 != 0) goto L2e
        L2c:
            r1 = 0
            return r1
        L2e:
            r1 = 1
            return r1
    }

    public java.lang.String toString() {
            r6 = this;
            java.lang.String r0 = r6.playbackStoreId
            java.lang.String r1 = r6.adamId
            int r2 = r6.endpointType
            java.lang.String r6 = r6.manifest
            java.lang.String r3 = "MediaHlsAssetData(playbackStoreId="
            java.lang.String r4 = ", adamId="
            java.lang.String r5 = ", endpointType="
            java.lang.StringBuilder r0 = A6.m.b(r3, r0, r4, r1, r5)
            r0.append(r2)
            java.lang.String r1 = ", manifest="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = ")"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
