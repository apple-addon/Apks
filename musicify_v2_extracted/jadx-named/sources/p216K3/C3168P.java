package p216K3;

import android.os.Build;
import com.apple.android.music.playback.C13449BR;
import p434Uf.AbstractC6772L;

/* JADX INFO: renamed from: K3.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3168P {

    /* JADX INFO: renamed from: a */
    public static final AbstractC6772L<Integer> f10385a;

    static {
        int i10 = Build.VERSION.SDK_INT;
        Integer numValueOf = Integer.valueOf(C13449BR.isSelectAllChecked);
        f10385a = i10 < 32 ? AbstractC6772L.m9152u(4, 12, numValueOf, 6396, 4) : AbstractC6772L.m9150B(12, numValueOf, 6396, 4, 3145980, 82172, 737532, 9126140, 33904892, 202070268, 744444, 67108860, 743676, 3152124, 88316, 81980, 205215996, 3890172);
    }
}
