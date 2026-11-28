package T9;

import com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache;
import java.io.File;
import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return MediaHlsAssetCache.scanAssets$lambda$4$lambda$3((File) obj, (File) obj2);
    }
}
