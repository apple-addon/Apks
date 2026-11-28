package com.apple.android.music.playback.player.cache;

import Gj.w;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil;", "", "<init>", "()V", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaAssetCacheUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String FILE_HLS_MANIFEST_EXTENSION = ".m3u8";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil$Companion;", "", "<init>", "()V", "FILE_HLS_MANIFEST_EXTENSION", "", "isInfoFile", "", "name", "isHlsManifestFile", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final boolean isHlsManifestFile(String name) {
            l.g(name, "name");
            Locale ROOT = Locale.ROOT;
            l.f(ROOT, "ROOT");
            String lowerCase = name.toLowerCase(ROOT);
            l.f(lowerCase, "toLowerCase(...)");
            return w.x(lowerCase, MediaAssetCacheUtil.FILE_HLS_MANIFEST_EXTENSION, false);
        }

        public final boolean isInfoFile(String name) {
            l.g(name, "name");
            Locale ROOT = Locale.ROOT;
            l.f(ROOT, "ROOT");
            String lowerCase = name.toLowerCase(ROOT);
            l.f(lowerCase, "toLowerCase(...)");
            return w.x(lowerCase, MediaAssetCacheManager.FILE_INFO_EXTENSION, false);
        }

        private Companion() {
        }
    }
}
