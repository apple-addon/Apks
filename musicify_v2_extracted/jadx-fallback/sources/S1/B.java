package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S1.B f18969a = null;

    static {
            S1.B r0 = new S1.B
            r0.<init>()
            S1.B.f18969a = r0
            return
    }

    public final int a(android.view.Window r2) {
            r1 = this;
            android.view.WindowManager r1 = r2.getWindowManager()
            android.view.WindowMetrics r1 = r1.getCurrentWindowMetrics()
            android.view.WindowInsets r2 = r1.getWindowInsets()
            int r0 = android.view.WindowInsets.Type.systemBars()
            android.graphics.Insets r2 = r2.getInsets(r0)
            int r0 = r2.top
            int r2 = r2.bottom
            int r0 = r0 + r2
            android.graphics.Rect r1 = r1.getBounds()
            int r1 = r1.height()
            int r1 = r1 - r0
            return r1
    }

    public final void b(android.view.WindowManager.LayoutParams r1, int r2) {
            r0 = this;
            r1.setFitInsetsSides(r2)
            return
    }

    public final void c(android.view.WindowManager.LayoutParams r1, int r2) {
            r0 = this;
            r1.setFitInsetsTypes(r2)
            return
    }
}
