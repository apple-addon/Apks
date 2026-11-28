package p179i7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements android.view.ViewTreeObserver.OnPreDrawListener, android.view.View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.ref.WeakReference<android.view.View> f59719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i7.k.a f59720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59723e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    public static i7.k.a a(android.view.View r2) {
            r0 = 2131364699(0x7f0a0b5b, float:1.8349242E38)
            java.lang.Object r2 = r2.getTag(r0)
            boolean r0 = r2 instanceof p179i7.k
            r1 = 0
            if (r0 == 0) goto L13
            i7.k r2 = (p179i7.k) r2
            i7.k$a r0 = r2.f59720b
            r2.f59720b = r1
            return r0
        L13:
            return r1
    }

    public final void b() {
            r2 = this;
            r0 = -1
            r2.f59721c = r0
            r2.f59722d = r0
            java.lang.ref.WeakReference<android.view.View> r0 = r2.f59719a
            java.lang.Object r1 = r0.get()
            android.view.View r1 = (android.view.View) r1
            android.os.IBinder r1 = r1.getWindowToken()
            if (r1 == 0) goto L20
            boolean r1 = r2.f59723e
            if (r1 != 0) goto L20
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            r2.onViewAttachedToWindow(r0)
        L20:
            r2.onPreDraw()
            return
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
            r7 = this;
            java.lang.ref.WeakReference<android.view.View> r0 = r7.f59719a
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            r1 = 1
            if (r0 != 0) goto Lc
            return r1
        Lc:
            android.view.ViewTreeObserver r2 = r0.getViewTreeObserver()
            if (r2 == 0) goto L19
            boolean r2 = r2.isAlive()
            if (r2 != 0) goto L19
            return r1
        L19:
            int r2 = r0.getWidth()
            int r3 = r0.getHeight()
            if (r2 <= 0) goto L4e
            if (r3 > 0) goto L26
            goto L4e
        L26:
            i7.k$a r4 = r7.f59720b
            if (r4 != 0) goto L2e
            a(r0)
            return r1
        L2e:
            int r0 = r7.f59722d
            if (r0 != r3) goto L36
            int r5 = r7.f59721c
            if (r5 == r2) goto L4e
        L36:
            int r5 = r7.f59721c
            i7.e$b r4 = (i7.e.b) r4
            r4.getClass()
            r6 = -1
            if (r5 == r6) goto L42
            if (r0 != r6) goto L4a
        L42:
            r0 = 0
            r4.f59698a = r0
            bd.h r0 = r4.f59699b
            r0.c(r2, r3)
        L4a:
            r7.f59722d = r3
            r7.f59721c = r2
        L4e:
            return r1
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            r1.addOnPreDrawListener(r0)
            r1 = 1
            r0.f59723e = r1
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r1) {
            r0 = this;
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            r1.removeOnPreDrawListener(r0)
            r1 = 0
            r0.f59723e = r1
            return
    }
}
