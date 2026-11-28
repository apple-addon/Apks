package p215k2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lk2/f;", "Landroid/app/Activity;", "Landroidx/lifecycle/C;", "Lx2/g;", "<init>", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class f extends android.app.Activity implements androidx.lifecycle.C, p468x2.InterfaceC6763g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.D f61764a;

    public f() {
            r1 = this;
            r1.<init>()
            androidx.lifecycle.D r0 = new androidx.lifecycle.D
            r0.<init>(r1)
            r1.f61764a = r0
            return
    }

    public void H(android.content.Intent r1) {
            r0 = this;
            r0.navigateUpTo(r1)
            return
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(android.view.KeyEvent r3) {
            r2 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r3, r0)
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.lang.String r1 = "window.decorView"
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            boolean r2 = super.dispatchKeyEvent(r3)
            return r2
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(android.view.KeyEvent r3) {
            r2 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r3, r0)
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.lang.String r1 = "window.decorView"
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            boolean r2 = super.dispatchKeyShortcutEvent(r3)
            return r2
    }

    public void f(int r1, int r2, android.content.Intent r3) {
            r0 = this;
            r0.onActivityResult(r1, r2, r3)
            return
    }

    public androidx.lifecycle.AbstractC2922u getLifecycle() {
            r0 = this;
            androidx.lifecycle.D r0 = r0.f61764a
            return r0
    }

    @Override // android.app.Activity
    public void onCreate(android.os.Bundle r1) {
            r0 = this;
            super.onCreate(r1)
            int r1 = androidx.lifecycle.Q.f31493a
            androidx.lifecycle.Q.a.b(r0)
            return
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.lifecycle.D r0 = r2.f61764a
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.CREATED
            r0.i(r1)
            super.onSaveInstanceState(r3)
            return
    }
}
