package p195j3;

/* JADX INFO: renamed from: j3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5081a {
    public static boolean a(android.os.PowerManager r1) {
            boolean r0 = r1.isLowPowerStandbyEnabled()
            if (r0 != 0) goto Lf
            boolean r1 = r1.isDeviceLightIdleMode()
            if (r1 == 0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }
}
