package p485y;

import F9.c;
import androidx.car.app.model.CarIcon;
import androidx.core.graphics.drawable.IconCompat;
import com.apple.android.music.playback.model.GetTracksResponseConstants;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f84176b = new b(new int[]{1, 2});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f84177a;

    public b(int[] iArr) {
        this.f84177a = iArr;
    }

    public final void a(CarIcon carIcon) {
        if (carIcon == null || carIcon.getType() != 1) {
            return;
        }
        IconCompat icon = carIcon.getIcon();
        if (icon == null) {
            throw new IllegalStateException("Custom icon does not have a backing IconCompat");
        }
        int iF = icon.f();
        for (int i10 : this.f84177a) {
            if (iF == i10) {
                if (iF != 4 || GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equalsIgnoreCase(icon.g().getScheme())) {
                    return;
                }
                throw new IllegalArgumentException("Unsupported URI scheme for: " + icon);
            }
        }
        throw new IllegalArgumentException(c.a(iF, "Custom icon type is not allowed: "));
    }
}
