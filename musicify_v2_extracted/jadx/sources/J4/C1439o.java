package J4;

import android.content.res.Resources;
import android.os.Build;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: J4.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1439o implements Tf.r {
    @Override // Tf.r
    public final Object get() {
        int dimensionPixelSize;
        Resources system = Resources.getSystem();
        try {
            dimensionPixelSize = system.getDimensionPixelSize(system.getIdentifier("notification_right_icon_size", "dimen", "android"));
            if (Build.VERSION.SDK_INT < 31) {
                dimensionPixelSize = Integer.max(Integer.max(dimensionPixelSize, system.getDimensionPixelSize(system.getIdentifier("notification_media_image_max_width", "dimen", "android"))), system.getDimensionPixelSize(system.getIdentifier("notification_media_image_max_height", "dimen", "android")));
            }
        } catch (Resources.NotFoundException unused) {
            dimensionPixelSize = (int) ((Build.VERSION.SDK_INT < 31 ? BR.margin : 48) * system.getDisplayMetrics().density);
        }
        return Integer.valueOf(dimensionPixelSize);
    }
}
