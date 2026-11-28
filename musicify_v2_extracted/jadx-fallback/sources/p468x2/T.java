package p468x2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {
    public static void a(android.view.Window r2, boolean r3) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 35
            if (r0 < r1) goto La
            r2.setDecorFitsSystemWindows(r3)
            return
        La:
            android.view.View r0 = r2.getDecorView()
            int r1 = r0.getSystemUiVisibility()
            if (r3 == 0) goto L17
            r1 = r1 & (-257(0xfffffffffffffeff, float:NaN))
            goto L19
        L17:
            r1 = r1 | 256(0x100, float:3.59E-43)
        L19:
            r0.setSystemUiVisibility(r1)
            r2.setDecorFitsSystemWindows(r3)
            return
    }
}
