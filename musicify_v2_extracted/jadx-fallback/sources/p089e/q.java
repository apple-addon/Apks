package p089e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class q extends p089e.p {
    @Override // p089e.o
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
            int r0 = r2.f56986c
            if (r0 != 0) goto L1e
            r2 = r1
            goto L25
        L1e:
            if (r6 == 0) goto L23
            int r2 = r2.f56985b
            goto L25
        L23:
            int r2 = r2.f56984a
        L25:
            r4.setStatusBarColor(r2)
            int r2 = r3.f56986c
            if (r2 != 0) goto L2e
            r3 = r1
            goto L35
        L2e:
            if (r7 == 0) goto L33
            int r3 = r3.f56985b
            goto L35
        L33:
            int r3 = r3.f56984a
        L35:
            r4.setNavigationBarColor(r3)
            r4.setStatusBarContrastEnforced(r1)
            if (r2 != 0) goto L3f
            r2 = 1
            goto L40
        L3f:
            r2 = r1
        L40:
            r4.setNavigationBarContrastEnforced(r2)
            x2.v r2 = new x2.v
            r2.<init>(r5)
            int r3 = android.os.Build.VERSION.SDK_INT
            r5 = 35
            if (r3 < r5) goto L54
            x2.W$c r3 = new x2.W$c
            r3.<init>(r4, r2)
            goto L59
        L54:
            x2.W$a r3 = new x2.W$a
            r3.<init>(r4, r2)
        L59:
            android.view.Window r2 = r3.f82837c
            android.view.WindowInsetsController r4 = r3.f82835a
            r5 = 8192(0x2000, float:1.148E-41)
            r0 = 8
            if (r6 != 0) goto L6c
            if (r2 == 0) goto L68
            r3.d(r5)
        L68:
            r4.setSystemBarsAppearance(r0, r0)
            goto L74
        L6c:
            if (r2 == 0) goto L71
            r3.e(r5)
        L71:
            r4.setSystemBarsAppearance(r1, r0)
        L74:
            android.view.Window r2 = r3.f82837c
            r5 = 16
            if (r7 != 0) goto L83
            if (r2 == 0) goto L7f
            r3.d(r5)
        L7f:
            r4.setSystemBarsAppearance(r5, r5)
            goto L8b
        L83:
            if (r2 == 0) goto L88
            r3.e(r5)
        L88:
            r4.setSystemBarsAppearance(r1, r5)
        L8b:
            return
    }
}
