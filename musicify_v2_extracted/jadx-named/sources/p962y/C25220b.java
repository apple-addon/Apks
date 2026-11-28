package p962y;

import androidx.car.app.model.CarIcon;
import androidx.core.graphics.drawable.IconCompat;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import p118F9.C1357c;

/* JADX INFO: renamed from: y.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25220b {

    /* JADX INFO: renamed from: b */
    public static final C25220b f86038b = new C25220b(new int[]{1, 2});

    /* JADX INFO: renamed from: a */
    public final int[] f86039a;

    public C25220b(int[] iArr) {
        this.f86039a = iArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m31327a(CarIcon carIcon) {
        if (carIcon == null || carIcon.getType() != 1) {
            return;
        }
        IconCompat icon = carIcon.getIcon();
        if (icon == null) {
            throw new IllegalStateException("Custom icon does not have a backing IconCompat");
        }
        int iM11643f = icon.m11643f();
        for (int i10 : this.f86039a) {
            if (iM11643f == i10) {
                if (iM11643f != 4 || GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equalsIgnoreCase(icon.m11644g().getScheme())) {
                    return;
                }
                throw new IllegalArgumentException("Unsupported URI scheme for: " + icon);
            }
        }
        throw new IllegalArgumentException(C1357c.m2282a(iM11643f, "Custom icon type is not allowed: "));
    }
}
