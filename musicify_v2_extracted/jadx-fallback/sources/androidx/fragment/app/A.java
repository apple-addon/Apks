package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A.a> f30848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.fragment.app.G f30849b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.fragment.app.G.m f30850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f30851b;

        public a(androidx.fragment.app.G.m r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f30850a = r1
                r0.f30851b = r2
                return
        }
    }

    public A(androidx.fragment.app.G r2) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r1.f30848a = r0
            r1.f30849b = r2
            return
    }

    public final void a(androidx.fragment.app.ComponentCallbacksC2867o r3, android.os.Bundle r4, boolean r5) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.f30849b
            androidx.fragment.app.o r0 = r0.f30902x
            if (r0 == 0) goto L10
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            androidx.fragment.app.A r0 = r0.f30893n
            r1 = 1
            r0.a(r3, r4, r1)
        L10:
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r2 = r2.f30848a
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L2e
            java.lang.Object r4 = r2.next()
            androidx.fragment.app.A$a r4 = (androidx.fragment.app.A.a) r4
            if (r5 == 0) goto L28
            boolean r0 = r4.f30851b
            if (r0 == 0) goto L16
        L28:
            androidx.fragment.app.G$m r4 = r4.f30850a
            r4.a(r3)
            goto L16
        L2e:
            return
    }

    public final void b(androidx.fragment.app.ComponentCallbacksC2867o r3, boolean r4) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.f30849b
            androidx.fragment.app.y<?> r1 = r0.f30901v
            androidx.fragment.app.t r1 = r1.f31160b
            androidx.fragment.app.o r0 = r0.f30902x
            if (r0 == 0) goto L14
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            androidx.fragment.app.A r0 = r0.f30893n
            r1 = 1
            r0.b(r3, r1)
        L14:
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r2 = r2.f30848a
            java.util.Iterator r2 = r2.iterator()
        L1a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L32
            java.lang.Object r3 = r2.next()
            androidx.fragment.app.A$a r3 = (androidx.fragment.app.A.a) r3
            if (r4 == 0) goto L2c
            boolean r0 = r3.f30851b
            if (r0 == 0) goto L1a
        L2c:
            androidx.fragment.app.G$m r3 = r3.f30850a
            r3.getClass()
            goto L1a
        L32:
            return
    }

    public final void c(androidx.fragment.app.ComponentCallbacksC2867o r3, android.os.Bundle r4, boolean r5) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.f30849b
            androidx.fragment.app.o r0 = r0.f30902x
            if (r0 == 0) goto L10
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            androidx.fragment.app.A r0 = r0.f30893n
            r1 = 1
            r0.c(r3, r4, r1)
        L10:
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r2 = r2.f30848a
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L2e
            java.lang.Object r4 = r2.next()
            androidx.fragment.app.A$a r4 = (androidx.fragment.app.A.a) r4
            if (r5 == 0) goto L28
            boolean r0 = r4.f30851b
            if (r0 == 0) goto L16
        L28:
            androidx.fragment.app.G$m r4 = r4.f30850a
            r4.b(r3)
            goto L16
        L2e:
            return
    }

    public final void d(androidx.fragment.app.ComponentCallbacksC2867o r3, boolean r4) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.f30849b
            androidx.fragment.app.o r0 = r0.f30902x
            if (r0 == 0) goto L10
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            androidx.fragment.app.A r0 = r0.f30893n
            r1 = 1
            r0.d(r3, r1)
        L10:
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r2 = r2.f30848a
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r2.next()
            androidx.fragment.app.A$a r0 = (androidx.fragment.app.A.a) r0
            if (r4 == 0) goto L28
            boolean r1 = r0.f30851b
            if (r1 == 0) goto L16
        L28:
            androidx.fragment.app.G$m r0 = r0.f30850a
            r0.c(r3)
            goto L16
        L2e:
            return
    }

    public final void e(androidx.fragment.app.ComponentCallbacksC2867o r3, boolean r4) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.f30849b
            androidx.fragment.app.o r0 = r0.f30902x
            if (r0 == 0) goto L10
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            androidx.fragment.app.A r0 = r0.f30893n
            r1 = 1
            r0.e(r3, r1)
        L10:
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r2 = r2.f30848a
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2e
            java.lang.Object r3 = r2.next()
            androidx.fragment.app.A$a r3 = (androidx.fragment.app.A.a) r3
            if (r4 == 0) goto L28
            boolean r0 = r3.f30851b
            if (r0 == 0) goto L16
        L28:
            androidx.fragment.app.G$m r3 = r3.f30850a
            r3.getClass()
            goto L16
        L2e:
            return
    }

    public final void f(androidx.fragment.app.ComponentCallbacksC2867o r3, boolean r4) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.f30849b
            androidx.fragment.app.o r0 = r0.f30902x
            if (r0 == 0) goto L10
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            androidx.fragment.app.A r0 = r0.f30893n
            r1 = 1
            r0.f(r3, r1)
        L10:
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r2 = r2.f30848a
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2e
            java.lang.Object r3 = r2.next()
            androidx.fragment.app.A$a r3 = (androidx.fragment.app.A.a) r3
            if (r4 == 0) goto L28
            boolean r0 = r3.f30851b
            if (r0 == 0) goto L16
        L28:
            androidx.fragment.app.G$m r3 = r3.f30850a
            r3.getClass()
            goto L16
        L2e:
            return
    }

    public final void g(androidx.fragment.app.ComponentCallbacksC2867o r3, boolean r4) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.f30849b
            androidx.fragment.app.y<?> r1 = r0.f30901v
            androidx.fragment.app.t r1 = r1.f31160b
            androidx.fragment.app.o r0 = r0.f30902x
            if (r0 == 0) goto L14
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            androidx.fragment.app.A r0 = r0.f30893n
            r1 = 1
            r0.g(r3, r1)
        L14:
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r2 = r2.f30848a
            java.util.Iterator r2 = r2.iterator()
        L1a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L32
            java.lang.Object r3 = r2.next()
            androidx.fragment.app.A$a r3 = (androidx.fragment.app.A.a) r3
            if (r4 == 0) goto L2c
            boolean r0 = r3.f30851b
            if (r0 == 0) goto L1a
        L2c:
            androidx.fragment.app.G$m r3 = r3.f30850a
            r3.getClass()
            goto L1a
        L32:
            return
    }

    public final void h(boolean r3) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.f30849b
            androidx.fragment.app.o r0 = r0.f30902x
            if (r0 == 0) goto L10
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            androidx.fragment.app.A r0 = r0.f30893n
            r1 = 1
            r0.h(r1)
        L10:
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r2 = r2.f30848a
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r2.next()
            androidx.fragment.app.A$a r0 = (androidx.fragment.app.A.a) r0
            if (r3 == 0) goto L28
            boolean r1 = r0.f30851b
            if (r1 == 0) goto L16
        L28:
            androidx.fragment.app.G$m r0 = r0.f30850a
            r0.getClass()
            goto L16
        L2e:
            return
    }

    public final void i(androidx.fragment.app.ComponentCallbacksC2867o r3, boolean r4) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.f30849b
            androidx.fragment.app.o r0 = r0.f30902x
            if (r0 == 0) goto L10
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            androidx.fragment.app.A r0 = r0.f30893n
            r1 = 1
            r0.i(r3, r1)
        L10:
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r2 = r2.f30848a
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2e
            java.lang.Object r3 = r2.next()
            androidx.fragment.app.A$a r3 = (androidx.fragment.app.A.a) r3
            if (r4 == 0) goto L28
            boolean r0 = r3.f30851b
            if (r0 == 0) goto L16
        L28:
            androidx.fragment.app.G$m r3 = r3.f30850a
            r3.getClass()
            goto L16
        L2e:
            return
    }

    public final void j(androidx.fragment.app.ComponentCallbacksC2867o r3, android.os.Bundle r4, boolean r5) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.f30849b
            androidx.fragment.app.o r0 = r0.f30902x
            if (r0 == 0) goto L10
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            androidx.fragment.app.A r0 = r0.f30893n
            r1 = 1
            r0.j(r3, r4, r1)
        L10:
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r2 = r2.f30848a
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r2.next()
            androidx.fragment.app.A$a r0 = (androidx.fragment.app.A.a) r0
            if (r5 == 0) goto L28
            boolean r1 = r0.f30851b
            if (r1 == 0) goto L16
        L28:
            androidx.fragment.app.G$m r0 = r0.f30850a
            r0.d(r3, r4)
            goto L16
        L2e:
            return
    }

    public final void k(androidx.fragment.app.ComponentCallbacksC2867o r3, boolean r4) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.f30849b
            androidx.fragment.app.o r0 = r0.f30902x
            if (r0 == 0) goto L10
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            androidx.fragment.app.A r0 = r0.f30893n
            r1 = 1
            r0.k(r3, r1)
        L10:
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r2 = r2.f30848a
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r2.next()
            androidx.fragment.app.A$a r0 = (androidx.fragment.app.A.a) r0
            if (r4 == 0) goto L28
            boolean r1 = r0.f30851b
            if (r1 == 0) goto L16
        L28:
            androidx.fragment.app.G$m r0 = r0.f30850a
            r0.e(r3)
            goto L16
        L2e:
            return
    }

    public final void l(androidx.fragment.app.ComponentCallbacksC2867o r3, boolean r4) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.f30849b
            androidx.fragment.app.o r0 = r0.f30902x
            if (r0 == 0) goto L10
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            androidx.fragment.app.A r0 = r0.f30893n
            r1 = 1
            r0.l(r3, r1)
        L10:
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r2 = r2.f30848a
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r2.next()
            androidx.fragment.app.A$a r0 = (androidx.fragment.app.A.a) r0
            if (r4 == 0) goto L28
            boolean r1 = r0.f30851b
            if (r1 == 0) goto L16
        L28:
            androidx.fragment.app.G$m r0 = r0.f30850a
            r0.f(r3)
            goto L16
        L2e:
            return
    }

    public final void m(androidx.fragment.app.ComponentCallbacksC2867o r4, android.view.View r5, android.os.Bundle r6, boolean r7) {
            r3 = this;
            androidx.fragment.app.G r0 = r3.f30849b
            androidx.fragment.app.o r1 = r0.f30902x
            if (r1 == 0) goto L10
            androidx.fragment.app.G r1 = r1.getParentFragmentManager()
            androidx.fragment.app.A r1 = r1.f30893n
            r2 = 1
            r1.m(r4, r5, r6, r2)
        L10:
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r3 = r3.f30848a
            java.util.Iterator r3 = r3.iterator()
        L16:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r3.next()
            androidx.fragment.app.A$a r1 = (androidx.fragment.app.A.a) r1
            if (r7 == 0) goto L28
            boolean r2 = r1.f30851b
            if (r2 == 0) goto L16
        L28:
            androidx.fragment.app.G$m r1 = r1.f30850a
            r1.g(r0, r4, r5, r6)
            goto L16
        L2e:
            return
    }

    public final void n(androidx.fragment.app.ComponentCallbacksC2867o r3, boolean r4) {
            r2 = this;
            androidx.fragment.app.G r0 = r2.f30849b
            androidx.fragment.app.o r0 = r0.f30902x
            if (r0 == 0) goto L10
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            androidx.fragment.app.A r0 = r0.f30893n
            r1 = 1
            r0.n(r3, r1)
        L10:
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.A$a> r2 = r2.f30848a
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r2.next()
            androidx.fragment.app.A$a r0 = (androidx.fragment.app.A.a) r0
            if (r4 == 0) goto L28
            boolean r1 = r0.f30851b
            if (r1 == 0) goto L16
        L28:
            androidx.fragment.app.G$m r0 = r0.f30850a
            r0.h(r3)
            goto L16
        L2e:
            return
    }
}
