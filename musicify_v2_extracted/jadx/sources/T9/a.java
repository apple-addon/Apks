package T9;

import com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache;
import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return MediaHlsAssetCache.evict$lambda$16$lambda$15(file, str);
    }
}
