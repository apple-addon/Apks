package p240L7;

import android.content.Context;
import android.widget.ImageView;
import com.apple.android.music.R;

/* JADX INFO: renamed from: L7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3479b {

    /* JADX INFO: renamed from: a */
    public static final C3479b f11759a = new C3479b();

    /* JADX INFO: renamed from: a */
    public static String m5405a(Context context, int i10) {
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

    /* JADX INFO: renamed from: b */
    public static void m5406b(ImageView imageView) {
        imageView.setAccessibilityDelegate(new C3478a());
    }
}
