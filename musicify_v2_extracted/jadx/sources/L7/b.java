package L7;

import android.content.Context;
import android.widget.ImageView;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f11625a = new b();

    public static String a(Context context, int i10) {
        if (i10 == 3) {
            return context.getString(R.string.ax_downloaded_song);
        }
        if (i10 == 4) {
            return context.getString(R.string.ax_downloading_song);
        }
        if (i10 == 8) {
            return context.getString(R.string.ax_added_download_queued_song);
        }
        if (i10 != 9) {
            return null;
        }
        return context.getString(R.string.ax_download_pause_song);
    }

    public static void b(ImageView imageView) {
        imageView.setAccessibilityDelegate(new a());
    }
}
