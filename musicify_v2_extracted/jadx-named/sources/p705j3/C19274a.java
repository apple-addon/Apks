package p705j3;

import android.os.PowerManager;

/* JADX INFO: renamed from: j3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19274a {
    /* JADX INFO: renamed from: a */
    public static boolean m25624a(PowerManager powerManager) {
        return powerManager.isLowPowerStandbyEnabled() || powerManager.isDeviceLightIdleMode();
    }
}
