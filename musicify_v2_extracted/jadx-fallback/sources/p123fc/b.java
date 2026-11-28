package p123fc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static int a(int r3, int r4) {
            int r0 = r3 >> 24
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r1 = r3 >> 16
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r2 = r3 >> 8
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r0 = r0 * r4
            int r3 = android.graphics.Color.argb(r0, r1, r2, r3)
            return r3
    }
}
