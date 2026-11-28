package com.apple.android.music.playback.player.cache;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil;", "", "<init>", "()V", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaAssetCacheUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String FILE_HLS_MANIFEST_EXTENSION = ".m3u8";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil$Companion;", "", "<init>", "()V", "FILE_HLS_MANIFEST_EXTENSION", "", "isInfoFile", "", "name", "isHlsManifestFile", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final boolean isHlsManifestFile(String name) {
            C19981l.m26525g(name, "name");
            Locale ROOT = Locale.ROOT;
            C19981l.m26524f(ROOT, "ROOT");
            String lowerCase = name.toLowerCase(ROOT);
            C19981l.m26524f(lowerCase, "toLowerCase(...)");
            return C1732w.m2979x(lowerCase, MediaAssetCacheUtil.FILE_HLS_MANIFEST_EXTENSION, false);
        }

        public final boolean isInfoFile(String name) {
            C19981l.m26525g(name, "name");
            Locale ROOT = Locale.ROOT;
            C19981l.m26524f(ROOT, "ROOT");
            String lowerCase = name.toLowerCase(ROOT);
            C19981l.m26524f(lowerCase, "toLowerCase(...)");
            return C1732w.m2979x(lowerCase, MediaAssetCacheManager.FILE_INFO_EXTENSION, false);
        }

        private Companion() {
        }
    }
}
