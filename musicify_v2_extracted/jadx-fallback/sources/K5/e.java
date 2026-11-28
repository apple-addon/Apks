package K5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements K5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K5.e f10690a = null;

    static {
            K5.e r0 = new K5.e
            r0.<init>()
            K5.e.f10690a = r0
            return
    }

    @Override // K5.d
    public final G5.o a(android.content.Context r2, K5.a r3) {
            r1 = this;
            java.lang.String r1 = "densityCompatHelper"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.Class<android.view.WindowManager> r1 = android.view.WindowManager.class
            java.lang.Object r1 = r2.getSystemService(r1)
            android.view.WindowManager r1 = (android.view.WindowManager) r1
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            float r2 = r2.density
            G5.o r3 = new G5.o
            android.view.WindowMetrics r1 = r1.getCurrentWindowMetrics()
            android.graphics.Rect r1 = r1.getBounds()
            java.lang.String r0 = "getBounds(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            r3.<init>(r1, r2)
            return r3
    }
}
