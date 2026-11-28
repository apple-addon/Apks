package K5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements K5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K5.f f10691a = null;

    static {
            K5.f r0 = new K5.f
            r0.<init>()
            K5.f.f10691a = r0
            return
    }

    @Override // K5.d
    public final G5.o a(android.content.Context r2, K5.a r3) {
            r1 = this;
            java.lang.String r1 = "densityCompatHelper"
            kotlin.jvm.internal.l.g(r3, r1)
            boolean r1 = r2.isUiContext()
            java.lang.Class<android.view.WindowManager> r3 = android.view.WindowManager.class
            if (r1 == 0) goto L14
            java.lang.Object r1 = r2.getSystemService(r3)
            android.view.WindowManager r1 = (android.view.WindowManager) r1
            goto L1e
        L14:
            android.content.Context r1 = r2.getApplicationContext()
            java.lang.Object r1 = r1.getSystemService(r3)
            android.view.WindowManager r1 = (android.view.WindowManager) r1
        L1e:
            G5.o r2 = new G5.o
            android.view.WindowMetrics r3 = r1.getCurrentWindowMetrics()
            android.graphics.Rect r3 = r3.getBounds()
            java.lang.String r0 = "getBounds(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            android.view.WindowMetrics r1 = r1.getCurrentWindowMetrics()
            float r1 = r1.getDensity()
            r2.<init>(r3, r1)
            return r2
    }
}
