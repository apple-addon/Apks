package K3;

import android.os.Build;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uf.L<Integer> f10268a;

    static {
        int i10 = Build.VERSION.SDK_INT;
        Integer numValueOf = Integer.valueOf(BR.isSelectAllChecked);
        f10268a = i10 < 32 ? Uf.L.u(4, 12, numValueOf, 6396, 4) : Uf.L.B(12, numValueOf, 6396, 4, 3145980, 82172, 737532, 9126140, 33904892, 202070268, 744444, 67108860, 743676, 3152124, 88316, 81980, 205215996, 3890172);
    }
}
