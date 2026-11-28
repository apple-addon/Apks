package p089e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class o {
    public void a(android.view.Window r1) {
            r0 = this;
            return
    }

    public void b(p089e.G r2, p089e.G r3, android.view.Window r4, android.view.View r5, boolean r6, boolean r7) {
            r1 = this;
            java.lang.String r1 = "statusBarStyle"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "navigationBarStyle"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "window"
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "view"
            kotlin.jvm.internal.l.g(r5, r1)
            r1 = 0
            p468x2.T.a(r4, r1)
            if (r6 == 0) goto L1d
            int r2 = r2.f56985b
            goto L1f
        L1d:
            int r2 = r2.f56984a
        L1f:
            r4.setStatusBarColor(r2)
            if (r7 == 0) goto L27
            int r2 = r3.f56985b
            goto L29
        L27:
            int r2 = r3.f56984a
        L29:
            r4.setNavigationBarColor(r2)
            x2.v r2 = new x2.v
            r2.<init>(r5)
            int r3 = android.os.Build.VERSION.SDK_INT
            r5 = 35
            if (r3 < r5) goto L3d
            x2.W$c r3 = new x2.W$c
            r3.<init>(r4, r2)
            goto L42
        L3d:
            x2.W$a r3 = new x2.W$a
            r3.<init>(r4, r2)
        L42:
            android.view.Window r2 = r3.f82837c
            android.view.WindowInsetsController r4 = r3.f82835a
            r5 = 8192(0x2000, float:1.148E-41)
            r0 = 8
            if (r6 != 0) goto L55
            if (r2 == 0) goto L51
            r3.d(r5)
        L51:
            r4.setSystemBarsAppearance(r0, r0)
            goto L5d
        L55:
            if (r2 == 0) goto L5a
            r3.e(r5)
        L5a:
            r4.setSystemBarsAppearance(r1, r0)
        L5d:
            android.view.Window r2 = r3.f82837c
            r5 = 16
            if (r7 != 0) goto L6c
            if (r2 == 0) goto L68
            r3.d(r5)
        L68:
            r4.setSystemBarsAppearance(r5, r5)
            goto L74
        L6c:
            if (r2 == 0) goto L71
            r3.e(r5)
        L71:
            r4.setSystemBarsAppearance(r1, r5)
        L74:
            return
    }
}
