package com.apple.android.music.playback.player.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil;", "", "<init>", "()V", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaAssetCacheUtil {
    public static final com.apple.android.music.playback.player.cache.MediaAssetCacheUtil.Companion Companion = null;
    private static final java.lang.String FILE_HLS_MANIFEST_EXTENSION = ".m3u8";

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil$Companion;", "", "<init>", "()V", "FILE_HLS_MANIFEST_EXTENSION", "", "isInfoFile", "", "name", "isHlsManifestFile", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final boolean isHlsManifestFile(java.lang.String r2) {
                r1 = this;
                java.lang.String r1 = "name"
                kotlin.jvm.internal.l.g(r2, r1)
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.String r0 = "ROOT"
                kotlin.jvm.internal.l.f(r1, r0)
                java.lang.String r1 = r2.toLowerCase(r1)
                java.lang.String r2 = "toLowerCase(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                r2 = 0
                java.lang.String r0 = ".m3u8"
                boolean r1 = Gj.w.x(r1, r0, r2)
                return r1
        }

        public final boolean isInfoFile(java.lang.String r2) {
                r1 = this;
                java.lang.String r1 = "name"
                kotlin.jvm.internal.l.g(r2, r1)
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.String r0 = "ROOT"
                kotlin.jvm.internal.l.f(r1, r0)
                java.lang.String r1 = r2.toLowerCase(r1)
                java.lang.String r2 = "toLowerCase(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                r2 = 0
                java.lang.String r0 = ".nfo"
                boolean r1 = Gj.w.x(r1, r0, r2)
                return r1
        }
    }

    static {
            com.apple.android.music.playback.player.cache.MediaAssetCacheUtil$Companion r0 = new com.apple.android.music.playback.player.cache.MediaAssetCacheUtil$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.cache.MediaAssetCacheUtil.Companion = r0
            return
    }

    public MediaAssetCacheUtil() {
            r0 = this;
            r0.<init>()
            return
    }
}
