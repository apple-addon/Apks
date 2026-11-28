package Q0;

import android.content.ClipData;
import android.media.MediaDrm;
import android.view.ContentInfo;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ MediaDrm.PlaybackComponent a(Object obj) {
        return (MediaDrm.PlaybackComponent) obj;
    }

    public static /* synthetic */ ContentInfo.Builder b(ClipData clipData, int i10) {
        return new ContentInfo.Builder(clipData, i10);
    }
}
