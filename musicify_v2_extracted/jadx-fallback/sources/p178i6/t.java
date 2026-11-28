package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t implements android.view.View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View f59673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p178i6.q f59674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f59675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p178i6.r f59676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59677e;

    public t(android.view.View r1) {
            r0 = this;
            r0.<init>()
            r0.f59673a = r1
            return
    }

    public final synchronized p178i6.q a(Nj.O r4) {
            r3 = this;
            monitor-enter(r3)
            i6.q r0 = r3.f59674b     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L20
            android.graphics.Bitmap$Config[] r1 = p276n6.g.f65741a     // Catch: java.lang.Throwable -> L1e
            android.os.Looper r1 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L1e
            android.os.Looper r2 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L1e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)     // Catch: java.lang.Throwable -> L1e
            if (r1 == 0) goto L20
            boolean r1 = r3.f59677e     // Catch: java.lang.Throwable -> L1e
            if (r1 == 0) goto L20
            r4 = 0
            r3.f59677e = r4     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r3)
            return r0
        L1e:
            r4 = move-exception
            goto L35
        L20:
            Nj.r0 r0 = r3.f59675c     // Catch: java.lang.Throwable -> L1e
            r1 = 0
            if (r0 == 0) goto L28
            r0.a(r1)     // Catch: java.lang.Throwable -> L1e
        L28:
            r3.f59675c = r1     // Catch: java.lang.Throwable -> L1e
            i6.q r0 = new i6.q     // Catch: java.lang.Throwable -> L1e
            android.view.View r1 = r3.f59673a     // Catch: java.lang.Throwable -> L1e
            r0.<init>(r1, r4)     // Catch: java.lang.Throwable -> L1e
            r3.f59674b = r0     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r3)
            return r0
        L35:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1e
            throw r4
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r4) {
            r3 = this;
            i6.r r4 = r3.f59676d
            if (r4 != 0) goto L5
            return
        L5:
            r0 = 1
            r3.f59677e = r0
            X5.n r3 = r4.f59667a
            X5.i r0 = new X5.i
            i6.g r4 = r4.f59668b
            r1 = 0
            r0.<init>(r3, r4, r1)
            r2 = 3
            Uj.d r3 = r3.f25839f
            Nj.O r3 = Nj.C1699g.a(r3, r1, r1, r0, r2)
            k6.a r4 = r4.f59592c
            boolean r0 = r4 instanceof p219k6.b
            if (r0 == 0) goto L2c
            k6.b r4 = (p219k6.b) r4
            android.view.View r4 = r4.getView()
            i6.t r4 = p276n6.g.c(r4)
            r4.a(r3)
        L2c:
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r3) {
            r2 = this;
            i6.r r2 = r2.f59676d
            if (r2 == 0) goto L1a
            Nj.r0 r3 = r2.f59671e
            r0 = 0
            r3.a(r0)
            k6.b<?> r3 = r2.f59669c
            boolean r0 = r3 instanceof androidx.lifecycle.B
            androidx.lifecycle.u r1 = r2.f59670d
            if (r0 == 0) goto L17
            androidx.lifecycle.B r3 = (androidx.lifecycle.B) r3
            r1.d(r3)
        L17:
            r1.d(r2)
        L1a:
            return
    }
}
