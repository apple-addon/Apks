package p089e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class m extends android.app.Dialog implements androidx.lifecycle.C, p089e.C, p218k5.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.lifecycle.D f57033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p218k5.d f57034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p089e.y f57035c;

    public m(android.content.Context r2, int r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3)
            m5.b r2 = new m5.b
            I.x0 r3 = new I.x0
            r0 = 9
            r3.<init>(r1, r0)
            r2.<init>(r1, r3)
            k5.d r3 = new k5.d
            r3.<init>(r2)
            r1.f57034b = r3
            e.y r2 = new e.y
            R3.D r3 = new R3.D
            r0 = 2
            r3.<init>(r1, r0)
            r2.<init>(r3)
            r1.f57035c = r2
            return
    }

    public static void a(p089e.m r0) {
            super.onBackPressed()
            return
    }

    @Override // android.app.Dialog
    public void addContentView(android.view.View r2, android.view.ViewGroup.LayoutParams r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.b()
            super.addContentView(r2, r3)
            return
    }

    public final void b() {
            r2 = this;
            android.view.Window r0 = r2.getWindow()
            kotlin.jvm.internal.l.d(r0)
            android.view.View r0 = r0.getDecorView()
            java.lang.String r1 = "window!!.decorView"
            kotlin.jvm.internal.l.f(r0, r1)
            Jc.a.e(r0, r2)
            android.view.Window r0 = r2.getWindow()
            kotlin.jvm.internal.l.d(r0)
            android.view.View r0 = r0.getDecorView()
            kotlin.jvm.internal.l.f(r0, r1)
            Ei.N.h(r0, r2)
            android.view.Window r0 = r2.getWindow()
            kotlin.jvm.internal.l.d(r0)
            android.view.View r0 = r0.getDecorView()
            kotlin.jvm.internal.l.f(r0, r1)
            W.K.h(r0, r2)
            return
    }

    @Override // androidx.lifecycle.C
    public final androidx.lifecycle.AbstractC2922u getLifecycle() {
            r1 = this;
            androidx.lifecycle.D r0 = r1.f57033a
            if (r0 != 0) goto Lb
            androidx.lifecycle.D r0 = new androidx.lifecycle.D
            r0.<init>(r1)
            r1.f57033a = r0
        Lb:
            return r0
    }

    @Override // p218k5.e
    public final p218k5.c getSavedStateRegistry() {
            r0 = this;
            k5.d r0 = r0.f57034b
            k5.c r0 = r0.f61877b
            return r0
    }

    @Override // p089e.C
    public final p089e.y m0() {
            r0 = this;
            e.y r0 = r0.f57035c
            return r0
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
            r0 = this;
            e.y r0 = r0.f57035c
            r0.d()
            return
    }

    @Override // android.app.Dialog
    public void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L1b
            android.window.OnBackInvokedDispatcher r0 = X3.u.b(r2)
            java.lang.String r1 = "onBackInvokedDispatcher"
            kotlin.jvm.internal.l.f(r0, r1)
            e.y r1 = r2.f57035c
            r1.f57050e = r0
            boolean r0 = r1.f57052g
            r1.e(r0)
        L1b:
            k5.d r0 = r2.f57034b
            r0.a(r3)
            androidx.lifecycle.D r3 = r2.f57033a
            if (r3 != 0) goto L2b
            androidx.lifecycle.D r3 = new androidx.lifecycle.D
            r3.<init>(r2)
            r2.f57033a = r3
        L2b:
            androidx.lifecycle.u$a r2 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE
            r3.g(r2)
            return
    }

    @Override // android.app.Dialog
    public final android.os.Bundle onSaveInstanceState() {
            r2 = this;
            android.os.Bundle r0 = super.onSaveInstanceState()
            java.lang.String r1 = "super.onSaveInstanceState()"
            kotlin.jvm.internal.l.f(r0, r1)
            k5.d r2 = r2.f57034b
            r2.b(r0)
            return r0
    }

    @Override // android.app.Dialog
    public void onStart() {
            r1 = this;
            super.onStart()
            androidx.lifecycle.D r0 = r1.f57033a
            if (r0 != 0) goto Le
            androidx.lifecycle.D r0 = new androidx.lifecycle.D
            r0.<init>(r1)
            r1.f57033a = r0
        Le:
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_RESUME
            r0.g(r1)
            return
    }

    @Override // android.app.Dialog
    public void onStop() {
            r2 = this;
            androidx.lifecycle.D r0 = r2.f57033a
            if (r0 != 0) goto Lb
            androidx.lifecycle.D r0 = new androidx.lifecycle.D
            r0.<init>(r2)
            r2.f57033a = r0
        Lb:
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY
            r0.g(r1)
            r0 = 0
            r2.f57033a = r0
            super.onStop()
            return
    }

    @Override // android.app.Dialog
    public void setContentView(int r1) {
            r0 = this;
            r0.b()
            super.setContentView(r1)
            return
    }

    @Override // android.app.Dialog
    public void setContentView(android.view.View r2) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.b()
            super.setContentView(r2)
            return
    }

    @Override // android.app.Dialog
    public void setContentView(android.view.View r2, android.view.ViewGroup.LayoutParams r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.b()
            super.setContentView(r2, r3)
            return
    }
}
