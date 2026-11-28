package p468x2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.ref.WeakReference<android.view.View> f82807a;

    public Q(android.view.View r2) {
            r1 = this;
            r1.<init>()
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.f82807a = r0
            return
    }

    public final void a(float r1) {
            r0 = this;
            java.lang.ref.WeakReference<android.view.View> r0 = r0.f82807a
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L11
            android.view.ViewPropertyAnimator r0 = r0.animate()
            r0.alpha(r1)
        L11:
            return
    }

    public final void b() {
            r0 = this;
            java.lang.ref.WeakReference<android.view.View> r0 = r0.f82807a
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L11
            android.view.ViewPropertyAnimator r0 = r0.animate()
            r0.cancel()
        L11:
            return
    }

    public final void c(long r1) {
            r0 = this;
            java.lang.ref.WeakReference<android.view.View> r0 = r0.f82807a
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L11
            android.view.ViewPropertyAnimator r0 = r0.animate()
            r0.setDuration(r1)
        L11:
            return
    }

    public final void d(p468x2.S r3) {
            r2 = this;
            java.lang.ref.WeakReference<android.view.View> r2 = r2.f82807a
            java.lang.Object r2 = r2.get()
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto L21
            if (r3 == 0) goto L19
            android.view.ViewPropertyAnimator r0 = r2.animate()
            x2.P r1 = new x2.P
            r1.<init>(r3, r2)
            r0.setListener(r1)
            return
        L19:
            android.view.ViewPropertyAnimator r2 = r2.animate()
            r3 = 0
            r2.setListener(r3)
        L21:
            return
    }

    public final void e(float r1) {
            r0 = this;
            java.lang.ref.WeakReference<android.view.View> r0 = r0.f82807a
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L11
            android.view.ViewPropertyAnimator r0 = r0.animate()
            r0.translationY(r1)
        L11:
            return
    }
}
