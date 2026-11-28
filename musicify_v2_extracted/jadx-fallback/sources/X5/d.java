package X5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements p308oi.a<p138g6.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X5.g.a f25800a;

    public d(X5.g.a r1) {
            r0 = this;
            r0.f25800a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final p138g6.b invoke() {
            r6 = this;
            java.lang.Class<android.app.ActivityManager> r0 = android.app.ActivityManager.class
            X5.g$a r6 = r6.f25800a
            android.content.Context r6 = r6.f25803a
            android.graphics.Bitmap$Config[] r1 = p276n6.g.f65741a
            r1 = 4596373779694328218(0x3fc999999999999a, double:0.2)
            java.lang.Object r3 = r6.getSystemService(r0)     // Catch: java.lang.Exception -> L21
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Exception -> L21
            android.app.ActivityManager r3 = (android.app.ActivityManager) r3     // Catch: java.lang.Exception -> L21
            boolean r3 = r3.isLowRamDevice()     // Catch: java.lang.Exception -> L21
            if (r3 == 0) goto L21
            r1 = 4594572339843380019(0x3fc3333333333333, double:0.15)
        L21:
            g6.f r3 = new g6.f
            r3.<init>()
            r4 = 0
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 <= 0) goto L57
            android.graphics.Bitmap$Config[] r4 = p276n6.g.f65741a
            java.lang.Object r0 = r6.getSystemService(r0)     // Catch: java.lang.Exception -> L4c
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Exception -> L4c
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0     // Catch: java.lang.Exception -> L4c
            android.content.pm.ApplicationInfo r6 = r6.getApplicationInfo()     // Catch: java.lang.Exception -> L4c
            int r6 = r6.flags     // Catch: java.lang.Exception -> L4c
            r4 = 1048576(0x100000, float:1.469368E-39)
            r6 = r6 & r4
            if (r6 == 0) goto L47
            int r6 = r0.getLargeMemoryClass()     // Catch: java.lang.Exception -> L4c
            goto L4e
        L47:
            int r6 = r0.getMemoryClass()     // Catch: java.lang.Exception -> L4c
            goto L4e
        L4c:
            r6 = 256(0x100, float:3.59E-43)
        L4e:
            double r4 = (double) r6
            double r1 = r1 * r4
            r6 = 1024(0x400, float:1.435E-42)
            double r4 = (double) r6
            double r1 = r1 * r4
            double r1 = r1 * r4
            int r6 = (int) r1
            goto L58
        L57:
            r6 = 0
        L58:
            if (r6 <= 0) goto L60
            g6.e r0 = new g6.e
            r0.<init>(r6, r3)
            goto L65
        L60:
            g6.a r0 = new g6.a
            r0.<init>(r3)
        L65:
            g6.d r6 = new g6.d
            r6.<init>(r0, r3)
            return r6
    }
}
